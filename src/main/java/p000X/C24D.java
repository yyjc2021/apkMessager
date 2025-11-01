package p000X;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Handler;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.bugreporter.activity.BugReportActivity;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.quicklog.EventBuilder;
import com.facebook.secure.strictmodedi.StrictModeDI;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.24D, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C24D {
    public Context A00;
    public C24F A01;
    public C27E A02;
    public boolean A03;
    public final Context A04;

    /* JADX WARN: Removed duplicated region for block: B:18:0x00c7  */
    /* JADX WARN: Type inference failed for: r11v1, types: [X.24F] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C24D(Context context, final C24A c24a) {
        final long j;
        C271918d c271918d = new C271918d(16418);
        C273418w c273418wA00 = C273518x.A00(131091);
        this.A04 = context;
        this.A00 = context;
        C27801Bb c27801Bb = new C27801Bb(context, 131207);
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) ((InterfaceC88924Cq) c273418wA00.A00.get());
        int iAxI = (int) mobileConfigUnsafeContext.AxI(36592056213504362L);
        int iAxI2 = (int) mobileConfigUnsafeContext.AxI(36592056213438825L);
        final int iAxI3 = (int) mobileConfigUnsafeContext.AxI(36592056214159723L);
        if (iAxI3 <= 0) {
            C18960nH.A0P("FbRageShakeManager", "shakeDetectionDurationMs set to %d", AnonymousClass001.A1Z(iAxI3));
            iAxI3 = 1500;
        }
        final float fAkJ = (float) mobileConfigUnsafeContext.AkJ(37155006166270019L);
        if (fAkJ <= 0.0f) {
            C18960nH.A0P("FbRageShakeManager", "rageShakeForceThreshold set to %f", Float.valueOf(fAkJ));
            fAkJ = 35.0f;
        }
        final int iAxI4 = (int) mobileConfigUnsafeContext.AxI(36592056212914536L);
        if (iAxI4 <= 0) {
            C18960nH.A0P("FbRageShakeManager", "numRequiredOutliers set to %d", AnonymousClass001.A1Z(iAxI4));
            iAxI4 = 7;
        }
        long jAxI = mobileConfigUnsafeContext.AxI(36592056214356332L);
        if (jAxI != 0) {
            j = 1;
            if (jAxI != 1) {
                C18960nH.A0P("FbRageShakeManager", "rageShakeCountingStrategy set to %d", C18N.A1a(jAxI));
            } else {
                j = jAxI;
            }
        }
        this.A01 = new SensorEventListener(c24a, fAkJ, iAxI3, iAxI4, j) { // from class: X.24F
            public long A00 = System.currentTimeMillis();
            public final C24A A01;
            public final C24G A02;

            {
                this.A01 = c24a;
                this.A02 = new C24G(j, iAxI3, iAxI4, fAkJ);
            }

            @Override // android.hardware.SensorEventListener
            public void onAccuracyChanged(Sensor sensor, int i) {
            }

            /* JADX WARN: Removed duplicated region for block: B:48:0x00ce  */
            @Override // android.hardware.SensorEventListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void onSensorChanged(SensorEvent sensorEvent) {
                C24I[] c24iArr;
                C07720Bz c07720Bz;
                C123805sF c123805sF;
                C24750yX.A0G(sensorEvent, 0);
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis - this.A00 > 300000) {
                    this.A00 = jCurrentTimeMillis;
                }
                C24G c24g = this.A02;
                int i = 0;
                loop0: do {
                    float f = sensorEvent.values[i];
                    c24iArr = c24g.A02;
                    C24I c24i = c24iArr[i];
                    long j2 = sensorEvent.timestamp;
                    long j3 = j2 - c24i.A02;
                    while (true) {
                        c07720Bz = c24i.A03;
                        int i2 = c07720Bz.A01;
                        if (i2 != c07720Bz.A02) {
                            Object obj = c07720Bz.A03[i2];
                            if (obj != null) {
                                if (((C123805sF) obj).A00 >= j3) {
                                    break;
                                } else {
                                    c24i.A04.add(c07720Bz.A00());
                                }
                            } else {
                                break loop0;
                            }
                        } else {
                            break;
                        }
                    }
                    float f2 = c24i.A00;
                    Integer num = f > f2 ? C0RG.A01 : f < (-f2) ? C0RG.A0C : C0RG.A00;
                    int i3 = c07720Bz.A01;
                    int i4 = c07720Bz.A02;
                    if (i3 != i4) {
                        Object obj2 = c07720Bz.A03[(i4 - 1) & c07720Bz.A00];
                        if (obj2 == null) {
                            C24750yX.A08();
                            throw C0RU.createAndThrow();
                        }
                        C123805sF c123805sF2 = (C123805sF) obj2;
                        if (c123805sF2 != null && c123805sF2.A01 == num) {
                            c123805sF2.A00 = j2;
                        }
                    } else if (num != C0RG.A00) {
                        List list = c24i.A04;
                        if (list.isEmpty()) {
                            C24750yX.A0G(num, 2);
                            c123805sF = new C123805sF();
                            c123805sF.A00 = j2;
                        } else {
                            Object objA04 = AbstractC11850Vz.A04(list);
                            if (objA04 == null) {
                                throw AnonymousClass001.A0O();
                            }
                            c123805sF = (C123805sF) objA04;
                            c123805sF.A00 = j2;
                            C24750yX.A0G(num, 0);
                        }
                        c123805sF.A01 = num;
                        if (((c07720Bz.A02 - c07720Bz.A01) & c07720Bz.A00) == c24i.A01) {
                            c07720Bz.A00();
                        }
                        c07720Bz.A01(c123805sF);
                    }
                    i++;
                } while (i < 3);
                int i5 = 0;
                if (!c24g.A01) {
                    do {
                        C07720Bz c07720Bz2 = c24iArr[i5].A03;
                        i5++;
                        if (((c07720Bz2.A02 - c07720Bz2.A01) & c07720Bz2.A00) < c24g.A00) {
                        }
                    } while (i5 < 3);
                    return;
                }
                int i6 = 0;
                do {
                    C07720Bz c07720Bz3 = c24iArr[i5].A03;
                    i6 += (c07720Bz3.A02 - c07720Bz3.A01) & c07720Bz3.A00;
                    i5++;
                } while (i5 < 3);
                if (i6 < c24g.A00) {
                    return;
                }
                int i7 = 0;
                do {
                    C24I c24i2 = c24iArr[i7];
                    while (true) {
                        C07720Bz c07720Bz4 = c24i2.A03;
                        if (c07720Bz4.A01 == c07720Bz4.A02) {
                            break;
                        } else {
                            c24i2.A04.add(c07720Bz4.A00());
                        }
                    }
                    i7++;
                } while (i7 < 3);
                C24A c24a2 = this.A01;
                final C466523m c466523m = c24a2.A01;
                final FbUserSession fbUserSession = c24a2.A00;
                ((Handler) c466523m.A0C.get()).post(new Runnable() { // from class: X.OAo
                    public static final String __redex_internal_original_name = "RageShakeDetector$$ExternalSyntheticLambda1";

                    @Override // java.lang.Runnable
                    public final void run() throws NoSuchFieldException, ClassNotFoundException, SecurityException {
                        EventBuilder eventBuilderAnnotate;
                        String str;
                        WeakReference weakReference;
                        C466523m c466523m2 = c466523m;
                        ECH.A1I(c466523m2.A05);
                        C18960nH.A0F("RageShakeDetector", "onRageShake");
                        String strA01 = C19510oB.A01();
                        boolean z = !((FbUserSessionImpl) ((C19p) c466523m2.A0B.get()).A02()).A04;
                        EventBuilder eventBuilderAnnotate2 = C18N.A0V(c466523m2.A0D).markEventBuilder(30550184, "").annotate("endpoint", strA01).annotate(AbstractC76793hO.A00(176), z);
                        if (C18P.A1Q(100717)) {
                            C18960nH.A0F("RageShakeDetector", "Trying to show rage shake UI");
                            WeakReference weakReference2 = c466523m2.A02;
                            Context context2 = ((weakReference2 == null || weakReference2.get() == null) && (weakReference2 = c466523m2.A03) == null) ? null : (Context) weakReference2.get();
                            C0X0 c0x0A00 = c466523m2.A00;
                            if (c0x0A00 == null && (weakReference = c466523m2.A03) != null) {
                                c0x0A00 = AbstractC47094McC.A00((Context) weakReference.get());
                            }
                            if (context2 == null || c0x0A00 == null) {
                                C18960nH.A0F("RageShakeDetector", "Can't show rage shake - context incorrect");
                                C18960nH.A0O("RageShakeDetector", "Context: %s, FM: %s", context2, c0x0A00);
                                String string = StrictModeDI.empty;
                                EventBuilder eventBuilderAnnotate3 = eventBuilderAnnotate2.annotate("context", ECH.A10(StrictModeDI.empty, context2));
                                if (c0x0A00 != null) {
                                    string = c0x0A00.toString();
                                }
                                eventBuilderAnnotate = eventBuilderAnnotate3.annotate("fragment_manager", string).annotate("result", "context_incorrect");
                                eventBuilderAnnotate.report();
                            }
                            C0M4 c0m4 = c466523m2.A06;
                            C273418w.A0G(((C52W) c0m4.get()).A0E);
                            if (c0x0A00.A0a(AbstractC93724aA.A00(1012)) != null || (context2 instanceof BugReportActivity)) {
                                C18960nH.A0F("RageShakeDetector", "RageShake already showing");
                                str = "rageshake_already_showing";
                            } else if (((InterfaceC50562OYs) c466523m2.A07.get()).BYz().booleanValue() || z) {
                                C48703NLp c48703NLpA0L = AbstractC44810L6p.A0L(c466523m2.A08);
                                FN1 fn1 = FN1.A0Q;
                                c48703NLpA0L.A03(fn1);
                                C48703NLp.A01(c48703NLpA0L, C18M.A00(1056), C48703NLp.A00(fn1));
                                N3P n3p = new N3P();
                                n3p.A00(context2);
                                n3p.A01(fn1);
                                n3p.A0U = !z;
                                n3p.A02(true);
                                InterfaceC50586Ob2 interfaceC50586Ob2 = c466523m2.A0H;
                                if (interfaceC50586Ob2 != null) {
                                    n3p.A03 = interfaceC50586Ob2.Acj();
                                    n3p.A07 = interfaceC50586Ob2.Acg();
                                    View viewBNc = interfaceC50586Ob2.BNc();
                                    n3p.A0O = viewBNc != null ? AbstractC93734aB.A1C(viewBNc) : null;
                                }
                                ArrayList arrayListA00 = new N0C().A00();
                                if (arrayListA00 != null) {
                                    Iterator it = arrayListA00.iterator();
                                    while (it.hasNext()) {
                                        View view = ((MQQ) it.next()).A00;
                                        if (view != null) {
                                            WeakReference weakReferenceA1C = AbstractC93734aB.A1C(view);
                                            ArrayList arrayListA0t = n3p.A0P;
                                            if (arrayListA0t == null) {
                                                arrayListA0t = AnonymousClass001.A0t();
                                                n3p.A0P = arrayListA0t;
                                            }
                                            arrayListA0t.add(weakReferenceA1C);
                                        }
                                    }
                                }
                                ((C52W) c0m4.get()).A0C(new NE8(n3p));
                                C18960nH.A0F("RageShakeDetector", "Rage Shake UI is ready");
                                str = "ui_ready";
                            } else {
                                ECH.A1T(ECF.A10(c466523m2.A0E), 2132019464);
                                C18960nH.A0F("RageShakeDetector", "Can't show rage shake - not logged in");
                                str = "not_logged_in";
                            }
                        } else {
                            C18960nH.A0F("RageShakeDetector", "Rage Shake not enabled");
                            str = "not_enabled";
                        }
                        eventBuilderAnnotate = eventBuilderAnnotate2.annotate("result", str);
                        eventBuilderAnnotate.report();
                    }
                });
            }
        };
        this.A02 = new C27E((SensorManager) c27801Bb.get(), (Handler) c271918d.get(), iAxI, iAxI2);
    }
}
