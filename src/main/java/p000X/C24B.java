package p000X;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.os.Handler;
import java.util.concurrent.Future;

/* renamed from: X.24B, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C24B {
    public Future A00;
    public boolean A01;
    public final C24D A02;
    public final C0M4 A04 = new C271918d(16417);
    public final C0M4 A03 = new C271818c(65727);
    public final Runnable A05 = new Runnable() { // from class: X.24C
        public static final String __redex_internal_original_name = "RageShakeAsyncSensorRegistration$1";
        public boolean A00;

        /* JADX WARN: Code restructure failed: missing block: B:24:0x0052, code lost:
        
            if (r8 == null) goto L25;
         */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void run() {
            SensorManager sensorManager;
            Sensor defaultSensor;
            C27F c27f;
            C0CD c0cd;
            C24B c24b = this.A01;
            boolean z = c24b.A01;
            if (this.A00 != z) {
                try {
                    if (z) {
                        C24D c24d = c24b.A02;
                        C18960nH.A0O("RageShakeAsyncSensorRegistration", "doRegisterListener, algo: %s", c24d);
                        synchronized (c24d) {
                            try {
                                C18960nH.A0F("FbRageShakeManager", "starting");
                                if (c24d.A03) {
                                    throw AnonymousClass001.A0P("Already started");
                                }
                                C27E c27e = c24d.A02;
                                C24F c24f = c24d.A01;
                                synchronized (c27e) {
                                    try {
                                        C24750yX.A0G(c24f, 0);
                                        c27e.A06.add(c24f);
                                    } catch (Throwable th) {
                                        throw th;
                                    }
                                }
                                synchronized (c27e) {
                                    try {
                                        if (!c27e.A00 && (defaultSensor = (sensorManager = c27e.A03).getDefaultSensor(1)) != null) {
                                            int i = c27e.A02;
                                            int i2 = c27e.A01;
                                            Handler handler = c27e.A04;
                                            if (handler != null) {
                                                c27f = c27e.A05;
                                                if (sensorManager.registerListener(c27f, defaultSensor, i, i2, handler)) {
                                                    c0cd = C0CC.A00;
                                                }
                                                c27e.A00 = true;
                                            } else {
                                                c27f = c27e.A05;
                                                if (sensorManager.registerListener(c27f, defaultSensor, i, i2)) {
                                                    c0cd = C0CC.A00;
                                                    if (c27f == null) {
                                                        C24750yX.A08();
                                                        throw C0RU.createAndThrow();
                                                    }
                                                    c0cd.A05(c27f, defaultSensor);
                                                }
                                                c27e.A00 = true;
                                            }
                                        }
                                    } catch (Throwable th2) {
                                        throw th2;
                                    }
                                }
                                c24d.A03 = true;
                                C18960nH.A0F("FbRageShakeManager", "registered");
                            } finally {
                            }
                        }
                    } else {
                        C24D c24d2 = c24b.A02;
                        C18960nH.A0O("RageShakeAsyncSensorRegistration", "doUnregisterListener, algo: %s", c24d2);
                        synchronized (c24d2) {
                            try {
                                C18960nH.A0F("FbRageShakeManager", "stopping");
                                if (!c24d2.A03) {
                                    throw AnonymousClass001.A0P("Already stopped");
                                }
                                C27E c27e2 = c24d2.A02;
                                synchronized (c27e2) {
                                    try {
                                        if (c27e2.A00) {
                                            C0OL.A00(c27e2.A05, c27e2.A03);
                                            c27e2.A00 = false;
                                        }
                                    } catch (Throwable th3) {
                                        throw th3;
                                    }
                                }
                                C24F c24f2 = c24d2.A01;
                                synchronized (c27e2) {
                                    try {
                                        C24750yX.A0G(c24f2, 0);
                                        c27e2.A06.remove(c24f2);
                                    } catch (Throwable th4) {
                                        throw th4;
                                    }
                                }
                                c24d2.A03 = false;
                                C18960nH.A0F("FbRageShakeManager", "unregistered");
                            } catch (Throwable th5) {
                                throw th5;
                            }
                        }
                    }
                    this.A00 = z;
                } catch (Throwable th6) {
                    C18960nH.A0I("RageShakeAsyncSensorRegistration", "Exception in async: %s", th6);
                    C18N.A0I(c24b.A03).softReport("RageShakeAsyncSensorRegistration", "Async operation fail", th6);
                    throw th6;
                }
            }
        }
    };

    public C24B(Context context, C24A c24a) {
        AbstractC272018e.A0F((C4MP) new C271918d(16924).get());
        try {
            C24D c24d = new C24D(context, c24a);
            AbstractC272018e.A0D();
            this.A02 = c24d;
        } catch (Throwable th) {
            AbstractC272018e.A0D();
            throw th;
        }
    }
}
