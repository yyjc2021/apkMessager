package p000X;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.bluetooth.le.BluetoothLeScanner;
import android.bluetooth.le.ScanFilter;
import android.bluetooth.le.ScanSettings;
import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.SparseArray;
import com.facebook.blescan.BleScanOperation;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p000X.C273418w;
import p000X.C4C8;
import p000X.QWt;
import p000X.RLW;

/* loaded from: classes10.dex */
public final class RLU implements Runnable {
    public static final String __redex_internal_original_name = "BleScanOperation$1";
    public final /* synthetic */ BleScanOperation A00;

    public RLU(BleScanOperation bleScanOperation) {
        this.A00 = bleScanOperation;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0020 A[Catch: all -> 0x0197, TryCatch #8 {all -> 0x0197, blocks: (B:4:0x000a, B:6:0x000e, B:8:0x0012, B:10:0x0020, B:11:0x0022, B:14:0x0027, B:15:0x0029, B:17:0x002d, B:19:0x0031, B:21:0x0035, B:22:0x0038, B:30:0x0052, B:32:0x0074, B:33:0x007d, B:45:0x00a9, B:46:0x00aa, B:48:0x00b4, B:52:0x00de, B:61:0x00ed, B:60:0x00e6, B:109:0x0183, B:110:0x0196, B:108:0x017b), top: B:135:0x000a, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:129:0x007e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0051  */
    /* JADX WARN: Type inference failed for: r0v27, types: [android.app.Application$ActivityLifecycleCallbacks, com.facebook.blescan.providers.BleScannerFailsafeImpl$LifecycleCallback] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void run() throws C52305PkK, InterruptedException {
        int i;
        C09060Ih c09060Ih;
        int i2;
        ArrayList arrayListA0r;
        try {
            BleScanOperation bleScanOperation = this.A00;
            C53564QOg c53564QOg = bleScanOperation.A02;
            int i3 = bleScanOperation.A01.A01;
            synchronized (c53564QOg) {
                try {
                    if (c53564QOg.A0B) {
                        throw new C52305PkK(EnumC52186Per.SCAN_ALREADY_IN_PROGRESS);
                    }
                    if (c53564QOg.A06 != null) {
                        ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
                        ActivityManager.getMyMemoryState(runningAppProcessInfo);
                        if (runningAppProcessInfo.importance == 100) {
                            List list = c53564QOg.A0A;
                            synchronized (list) {
                                try {
                                    list.clear();
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                            c53564QOg.A00 = 0;
                            try {
                                if (c53564QOg.A02 == null || c53564QOg.A03 == null) {
                                    throw new C52305PkK(EnumC52186Per.UNKNOWN_ERROR);
                                }
                                if (c53564QOg.A05 != null) {
                                    c53564QOg.A01();
                                }
                                c53564QOg.A08.now();
                                c53564QOg.A05 = new Oqr(c53564QOg);
                                if (i3 == -1 || i3 == 0 || i3 == 1) {
                                    i = i3;
                                    c53564QOg.A01 = i;
                                    ScanSettings.Builder builder = new ScanSettings.Builder();
                                    builder.setScanMode(c53564QOg.A01);
                                    builder.setReportDelay(0L);
                                    BluetoothLeScanner bluetoothLeScanner = c53564QOg.A03;
                                    ScanSettings scanSettingsBuild = builder.build();
                                    Oqr oqr = c53564QOg.A05;
                                    boolean zA1P = AnonymousClass001.A1P(scanSettingsBuild.getScanMode(), -1);
                                    C24750yX.A0G(oqr, 0);
                                    c09060Ih = AbstractC09050Ig.A00;
                                    int iHashCode = oqr.hashCode();
                                    synchronized (c09060Ih) {
                                        try {
                                            SparseArray sparseArray = c09060Ih.A00;
                                            if (sparseArray.get(iHashCode) == null) {
                                                sparseArray.put(iHashCode, Boolean.valueOf(zA1P));
                                                C09070Ii c09070Ii = zA1P ? c09060Ih.A02 : c09060Ih.A01;
                                                int i4 = c09070Ii.A01;
                                                if (i4 == 0) {
                                                    c09070Ii.A03 = SystemClock.uptimeMillis();
                                                }
                                                c09070Ii.A00++;
                                                c09070Ii.A01 = i4 + 1;
                                            }
                                        } catch (Throwable th2) {
                                            throw th2;
                                        }
                                    }
                                    bluetoothLeScanner.startScan((List<ScanFilter>) null, scanSettingsBuild, oqr);
                                    c53564QOg.A0B = true;
                                    final QWt qWt = c53564QOg.A06;
                                    if (qWt != null) {
                                        synchronized (qWt) {
                                            try {
                                                List list2 = qWt.A01;
                                                list2.add(AbstractC93734aB.A1C(c53564QOg));
                                                if (list2.size() == 1) {
                                                    Context applicationContext = qWt.A02.getApplicationContext();
                                                    C24750yX.A0K(applicationContext, AnonymousClass000.A00(2));
                                                    ?? r0 = new Application.ActivityLifecycleCallbacks() { // from class: com.facebook.blescan.providers.BleScannerFailsafeImpl$LifecycleCallback
                                                        @Override // android.app.Application.ActivityLifecycleCallbacks
                                                        public void onActivityCreated(Activity activity, Bundle bundle) {
                                                        }

                                                        @Override // android.app.Application.ActivityLifecycleCallbacks
                                                        public void onActivityDestroyed(Activity activity) {
                                                        }

                                                        @Override // android.app.Application.ActivityLifecycleCallbacks
                                                        public void onActivityPaused(Activity activity) {
                                                            QWt qWt2 = qWt;
                                                            ((C4C8) C273418w.A0D(qWt2.A03)).Cht(new RLW(qWt2), 250L);
                                                        }

                                                        @Override // android.app.Application.ActivityLifecycleCallbacks
                                                        public void onActivityResumed(Activity activity) {
                                                        }

                                                        @Override // android.app.Application.ActivityLifecycleCallbacks
                                                        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
                                                        }

                                                        @Override // android.app.Application.ActivityLifecycleCallbacks
                                                        public void onActivityStarted(Activity activity) {
                                                        }

                                                        @Override // android.app.Application.ActivityLifecycleCallbacks
                                                        public void onActivityStopped(Activity activity) {
                                                        }
                                                    };
                                                    qWt.A00 = r0;
                                                    ((Application) applicationContext).registerActivityLifecycleCallbacks(r0);
                                                }
                                            } catch (Throwable th3) {
                                                throw th3;
                                            }
                                        }
                                    }
                                } else {
                                    i = 2;
                                    if (i3 == 2) {
                                    }
                                    c53564QOg.A01 = i;
                                    ScanSettings.Builder builder2 = new ScanSettings.Builder();
                                    builder2.setScanMode(c53564QOg.A01);
                                    builder2.setReportDelay(0L);
                                    BluetoothLeScanner bluetoothLeScanner2 = c53564QOg.A03;
                                    ScanSettings scanSettingsBuild2 = builder2.build();
                                    Oqr oqr2 = c53564QOg.A05;
                                    boolean zA1P2 = AnonymousClass001.A1P(scanSettingsBuild2.getScanMode(), -1);
                                    C24750yX.A0G(oqr2, 0);
                                    c09060Ih = AbstractC09050Ig.A00;
                                    int iHashCode2 = oqr2.hashCode();
                                    synchronized (c09060Ih) {
                                    }
                                }
                            } catch (Exception e) {
                                EnumC52186Per enumC52186Per = EnumC52186Per.UNKNOWN_ERROR;
                                C52305PkK c52305PkK = new C52305PkK(AnonymousClass001.A0Z(enumC52186Per, "Ble scan error: ", AnonymousClass001.A0k()), e);
                                c52305PkK.state = enumC52186Per;
                                throw c52305PkK;
                            }
                        }
                    }
                } catch (Throwable th4) {
                    throw th4;
                }
            }
            try {
                Thread.sleep(bleScanOperation.A01.A02);
            } catch (Exception unused) {
            }
            try {
                bleScanOperation.A02.A01();
            } catch (Exception e2) {
                C18960nH.A0H("com.facebook.blescan.BleScanOperation", "Exception stopping BLE scanning", e2);
            }
            C53564QOg c53564QOg2 = bleScanOperation.A02;
            synchronized (c53564QOg2) {
                try {
                    i2 = c53564QOg2.A00;
                } catch (Throwable th5) {
                    throw th5;
                }
            }
            if (i2 != 0) {
                throw new C52305PkK(EnumC52186Per.UNKNOWN_ERROR);
            }
            C53564QOg c53564QOg3 = bleScanOperation.A02;
            synchronized (c53564QOg3) {
                try {
                    List list3 = c53564QOg3.A0A;
                    synchronized (list3) {
                        arrayListA0r = C18O.A0r(list3);
                        arrayListA0r.addAll(list3);
                    }
                } catch (Throwable th6) {
                    throw th6;
                }
            }
            if (bleScanOperation.A01.A00 > 0 && arrayListA0r.size() > bleScanOperation.A01.A00) {
                Collections.sort(arrayListA0r, new RWs());
                arrayListA0r.subList(bleScanOperation.A01.A00, arrayListA0r.size()).clear();
            }
            byte[] bArr = AbstractC53840Qh6.A00;
            if (C18960nH.A01.BYv(3) && !arrayListA0r.isEmpty()) {
                arrayListA0r.size();
                Iterator it = arrayListA0r.iterator();
                while (it.hasNext()) {
                    it.next();
                }
            }
            BleScanOperation.A00(bleScanOperation);
            bleScanOperation.A03(arrayListA0r);
        } catch (C52305PkK e3) {
            BleScanOperation bleScanOperation2 = this.A00;
            BleScanOperation.A00(bleScanOperation2);
            bleScanOperation2.A04(e3);
        } catch (Exception unused2) {
            BleScanOperation bleScanOperation3 = this.A00;
            C52305PkK c52305PkK2 = new C52305PkK(EnumC52186Per.UNKNOWN_ERROR);
            BleScanOperation.A00(bleScanOperation3);
            bleScanOperation3.A04(c52305PkK2);
        }
    }
}
