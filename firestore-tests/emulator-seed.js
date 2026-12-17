// Yerel Firebase emülatörüne (Auth 9099 + Firestore 8080) demo hesap ve veri yükler.
// Canlı Firebase'e DOKUNMAZ: yalnızca 127.0.0.1 adreslerine istek atar.
//
// Kullanım:
//   1) firebase emulators:start --only auth,firestore --project diyaliz-ulasim
//   2) node emulator-seed.js
//   3) adb reverse tcp:9099 tcp:9099 && adb reverse tcp:8080 tcp:8080
//   4) gradlew installDebug -PfirebaseEmulator=127.0.0.1
//
// Demo hesaplar (yalnızca emülatörde vardır):
//   hasta@demo.test / koordinator@demo.test / gorevli@demo.test / yakin@demo.test
//   Şifre: DEMO_SIFRE

const PROJE = 'diyaliz-ulasim';
const DEMO_SIFRE = 'Demo2026test';
const AUTH = 'http://127.0.0.1:9099';
const FS = `http://127.0.0.1:8080/v1/projects/${PROJE}/databases/(default)/documents`;

function tarih(gunFarki) {
  const d = new Date();
  d.setDate(d.getDate() + gunFarki);
  return d.toISOString().slice(0, 10);
}

// JS değerini Firestore REST tipine çevirir.
function deger(v) {
  if (typeof v === 'string') return { stringValue: v };
  if (typeof v === 'boolean') return { booleanValue: v };
  if (Number.isInteger(v)) return { integerValue: String(v) };
  if (typeof v === 'number') return { doubleValue: v };
  if (Array.isArray(v)) return { arrayValue: { values: v.map(deger) } };
  throw new Error('Desteklenmeyen tip: ' + v);
}

async function belgeYaz(yol, veri) {
  const fields = Object.fromEntries(Object.entries(veri).map(([k, v]) => [k, deger(v)]));
  const r = await fetch(`${FS}/${yol}`, {
    method: 'PATCH',
    headers: { 'Content-Type': 'application/json', Authorization: 'Bearer owner' },
    body: JSON.stringify({ fields }),
  });
  if (!r.ok) throw new Error(`${yol}: ${r.status} ${await r.text()}`);
}

async function hesapAc(email) {
  const r = await fetch(`${AUTH}/identitytoolkit.googleapis.com/v1/accounts:signUp?key=demo`, {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify({ email, password: DEMO_SIFRE, returnSecureToken: true }),
  });
  const j = await r.json();
  if (!r.ok) throw new Error(`${email}: ${JSON.stringify(j)}`);
  return j.localId;
}

// Uygulamanın yazdığı talep belgesinin tüm alanları (varsayılanlar).
function talep(ek) {
  return {
    patientName: 'Ayşe Demo', patientPhone: '05551110001',
    sessionTime: '10:00', sessionDurationMinutes: 240, returnBufferMinutes: 15,
    centerName: 'Ankara Demo Diyaliz Merkezi', centerCapacity: 0,
    centerLat: 39.9208, centerLng: 32.8541,
    pickupAddress: 'Kızılay Mah. Demo Sok. No:1, Çankaya/Ankara',
    pickupLat: 39.9180, pickupLng: 32.8600,
    roundTrip: true, companionRequired: false, companionName: '', companionPhone: '',
    companionRelation: '', wheelchairRequired: false, note: '',
    status: 'REQUESTED', vehicleId: '', vehicleName: '', personnelId: '', personnel: '',
    personnelPhone: '', plannedPickupTime: '', readiness: 'NOT_SET', delayMinutes: 0,
    readinessUpdatedAt: 0, delayOverride: false, delayOverrideReason: '', delayOverrideBy: '',
    delayOverrideByName: '', delayOverrideAt: 0, delayRescheduled: false,
    delayPreviousSessionDate: '', delayPreviousSessionTime: '', delayPreviousPickupTime: '',
    delayDriverMessage: '', driverDelayMinutes: 0, driverDelayStatus: 'NONE',
    driverDelayTarget: 'NONE', driverDelayUpdatedAt: 0, driverDelayApprovedAt: 0,
    driverDelayApprovedBy: '', driverDelayApprovedByName: '', etaBaseMinutes: 0, etaMinutes: 0,
    etaTarget: 'NONE', etaUpdatedAt: 0, etaSource: '', centerArrivedAt: 0, returnPlannedAt: 0,
    returnPlanStatus: 'NONE', returnApprovedAt: 0, returnApprovedBy: '', returnApprovedByName: '',
    returnStartedAt: 0, cancelledBy: '', cancelReason: '', cancelledAt: 0,
    priorityCategory: 'NONE', priorityVerified: false, priorityVerifiedBy: '',
    priorityVerifiedByName: '', priorityVerifiedAt: 0, priorityVerificationNote: '',
    createdAt: Date.now(), updatedAt: Date.now(), slotId: '',
    ...ek,
  };
}

async function main() {
  const simdi = Date.now();
  const hasta = await hesapAc('hasta@demo.test');
  const koord = await hesapAc('koordinator@demo.test');
  const gorevli = await hesapAc('gorevli@demo.test');
  const yakin = await hesapAc('yakin@demo.test');

  await belgeYaz(`users/${hasta}`, { role: 'PATIENT', name: 'Ayşe Demo', email: 'hasta@demo.test', phone: '05551110001', linkedPatientId: '', personnelId: '', createdAt: simdi });
  await belgeYaz(`users/${koord}`, { role: 'COORDINATOR', name: 'Koray Demo', email: 'koordinator@demo.test', phone: '', linkedPatientId: '', personnelId: '', createdAt: simdi });
  await belgeYaz(`users/${gorevli}`, { role: 'DRIVER', name: 'Gökhan Demo', email: 'gorevli@demo.test', phone: '05552220002', linkedPatientId: '', personnelId: 'g1', createdAt: simdi });
  await belgeYaz(`users/${yakin}`, { role: 'RELATIVE', name: 'Yasin Demo', email: 'yakin@demo.test', phone: '', linkedPatientId: hasta, personnelId: '', createdAt: simdi });
  await belgeYaz(`relativeLinks/${yakin}`, { patientId: hasta, patientName: 'Ayşe Demo', createdAt: simdi });

  await belgeYaz('personnel/g1', { name: 'Gökhan Demo', phone: '05552220002', active: true, driverUid: gorevli });
  await belgeYaz('vehicles/v1', { name: 'Demo Araç 1', plate: '06 DEMO 01', wheelchairAccessible: true, capacity: 2, active: true });
  await belgeYaz('vehicles/v2', { name: 'Demo Araç 2', plate: '06 DEMO 02', wheelchairAccessible: false, capacity: 4, active: true });

  const atanmis = { vehicleId: 'v1', vehicleName: 'Demo Araç 1', personnelId: 'g1', personnel: 'Gökhan Demo', personnelPhone: '05552220002' };
  // Bugün: iki atanmış iş (görevli rotası), biri refakatçili.
  await belgeYaz('transportRequests/t1', talep({ patientId: hasta, createdBy: hasta, sessionDate: tarih(0), sessionTime: '11:00', status: 'PLANNED', plannedPickupTime: '10:15', companionRequired: true, companionName: 'Mehmet Demo', companionPhone: '05553330003', companionRelation: 'Eş', ...atanmis }));
  await belgeYaz('transportRequests/t2', talep({ patientId: hasta, createdBy: hasta, sessionDate: tarih(0), sessionTime: '08:00', status: 'PICKED_UP', plannedPickupTime: '07:20', pickupAddress: 'Bahçelievler Demo Cad. No:5, Ankara', pickupLat: 39.9220, pickupLng: 32.8240, ...atanmis }));
  // Yarın: atanmamış (koordinatör "işlem bekleyen", hasta düzenleme).
  await belgeYaz('transportRequests/t3', talep({ patientId: hasta, createdBy: hasta, sessionDate: tarih(1), sessionTime: '09:30', priorityCategory: 'AGE_65_PLUS' }));
  // Dün: tamamlandı.
  await belgeYaz('transportRequests/t4', talep({ patientId: hasta, createdBy: hasta, sessionDate: tarih(-1), status: 'DROPPED_HOME', ...atanmis }));

  console.log('Seed tamam:', { hasta, koord, gorevli, yakin });
}

main().catch((e) => { console.error(e); process.exitCode = 1; });
