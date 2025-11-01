package p000X;

import android.content.ContentResolver;
import android.content.Context;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import java.lang.reflect.Constructor;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;

/* renamed from: X.2CI */
/* loaded from: classes2.dex */
public final class C2CI {
    public static C2CI A0F;
    public static boolean A0G;
    public static boolean A0H;
    public static C2DT A0I;
    public C46K A00;
    public C89894Hg A01;
    public C2F9 A02;
    public InterfaceC75693dT A03;
    public InterfaceC872143w A04;
    public C4KU A05;
    public InterfaceC88984Cy A06;
    public InterfaceC88984Cy A07;
    public C2EL A08;
    public C2EL A09;
    public C4EU A0A;
    public final InterfaceC90384Js A0B;
    public final C2D0 A0C;
    public final C44S A0D;
    public final InterfaceC90594Kq A0E;

    public C2CI(C44S c44s) {
        if (C2B6.A00().Bc3()) {
            C2B6.A03("ImagePipelineConfig()");
        }
        if (c44s == null) {
            C0CO.A02(c44s);
            throw C0RU.createAndThrow();
        }
        this.A0D = c44s;
        boolean z = c44s.AnL().A0F;
        final Executor executorAVG = c44s.AnH().AVG();
        this.A0E = z ? new InterfaceC90594Kq(executorAVG) { // from class: X.3l1
            public final Executor A00;

            {
                if (executorAVG == null) {
                    throw AnonymousClass001.A0O();
                }
                this.A00 = executorAVG;
            }

            @Override // p000X.InterfaceC90594Kq
            public void A7n(Runnable runnable) {
                C24750yX.A0G(runnable, 0);
                this.A00.execute(runnable);
            }

            @Override // p000X.InterfaceC90594Kq
            public void Co1(Runnable runnable) {
            }
        } : new InterfaceC90594Kq(executorAVG) { // from class: X.2Cz
            public final Deque A00;
            public final Executor A01;

            public C48742Cz(final Executor executorAVG2) {
                C24750yX.A0G(executorAVG2, 1);
                this.A01 = executorAVG2;
                this.A00 = new ArrayDeque();
            }

            @Override // p000X.InterfaceC90594Kq
            public synchronized void A7n(Runnable runnable) {
                C24750yX.A0G(runnable, 0);
                this.A01.execute(runnable);
            }

            @Override // p000X.InterfaceC90594Kq
            public synchronized void Co1(Runnable runnable) {
                this.A00.remove(runnable);
            }
        };
        this.A0C = new C2D0(c44s.Aez());
        if (C2B6.A00().Bc3()) {
            C2B6.A02();
        }
        this.A0B = c44s.Ak9();
        c44s.AnL();
    }

    public static C2CI A00() {
        C2CI c2ci = A0F;
        if (c2ci != null) {
            return c2ci;
        }
        C0CO.A03(c2ci, "ImagePipelineFactory was not initialized!");
        throw C0RU.createAndThrow();
    }

    private C4EU A01() {
        C4EU c4eu = this.A0A;
        if (c4eu != null) {
            return c4eu;
        }
        C44S c44s = this.A0D;
        C4E1 c4e1B6Z = c44s.B6Z();
        boolean z = c44s.AnL().A0P;
        C48612Cd c48612Cd = c44s.AnL().A07;
        C24750yX.A0G(c4e1B6Z, 0);
        C24750yX.A0G(c48612Cd, 2);
        C48952Dv c48952Dv = new C48952Dv(AbstractC48942Du.A00(c4e1B6Z, z), c4e1B6Z.A00(), c48612Cd);
        this.A0A = c48952Dv;
        return c48952Dv;
    }

    public static synchronized void A02(Context context) {
        if (C2B6.A04()) {
            C2B6.A03("ImagePipelineFactory#initialize");
        }
        C24750yX.A0G(context, 0);
        A03(new C2CJ(new C2CZ(context)));
        C2B6.A01();
    }

    public static synchronized void A03(C44S c44s) {
        if (A0F != null) {
            AbstractC17300kB.A01(C2CI.class, "ImagePipelineFactory has already been initialized! `ImagePipelineFactory.initialize(...)` should only be called once to avoid unexpected behavior.");
            if (A0G) {
            }
        }
        A0F = new C2CI(c44s);
        if (A0H) {
            A0I = null;
        }
    }

    public static synchronized boolean A04() {
        return A0F != null;
    }

    public C4KU A05() {
        C4KU c4ku = this.A05;
        if (c4ku != null) {
            return c4ku;
        }
        C4E1 c4e1B6Z = this.A0D.B6Z();
        A01();
        C2D0 c2d0 = this.A0C;
        C24750yX.A0G(c4e1B6Z, 0);
        C24750yX.A0G(c2d0, 2);
        C48972Dx c48972Dx = new C48972Dx(c2d0, c4e1B6Z.A00());
        this.A05 = c48972Dx;
        return c48972Dx;
    }

    public InterfaceC88984Cy A06() {
        InterfaceC88984Cy interfaceC88984Cy = this.A06;
        if (interfaceC88984Cy != null) {
            return interfaceC88984Cy;
        }
        C44S c44s = this.A0D;
        InterfaceC88984Cy interfaceC88984CyAJP = c44s.AbZ().AJP(c44s.Aba(), c44s.Ayq(), c44s.AbY(), c44s.Abb(), c44s.AnL().A0O, c44s.AnL().A0N);
        this.A06 = interfaceC88984CyAJP;
        return interfaceC88984CyAJP;
    }

    public InterfaceC88984Cy A07() {
        InterfaceC88984Cy interfaceC88984Cy = this.A07;
        if (interfaceC88984Cy != null) {
            return interfaceC88984Cy;
        }
        C44S c44s = this.A0D;
        InterfaceC90384Js interfaceC90384JsAm2 = c44s.Am2();
        AnonymousClass456 anonymousClass456Ayq = c44s.Ayq();
        C2DO c2do = new C2DO(interfaceC90384JsAm2, null, c44s.Am3(), new C4JU() { // from class: X.2EQ
            @Override // p000X.C4JU
            public /* bridge */ /* synthetic */ int BEJ(Object obj) {
                return ((InterfaceC76753fy) obj).size();
            }
        }, false, false);
        anonymousClass456Ayq.CmS(c2do);
        this.A07 = c2do;
        return c2do;
    }

    public C2EL A08() {
        C2EL c2el = this.A08;
        if (c2el != null) {
            return c2el;
        }
        InterfaceC88984Cy interfaceC88984CyA06 = A06();
        InterfaceC89734Gm interfaceC89734GmAsL = this.A0D.AsL();
        interfaceC89734GmAsL.Cm9(interfaceC88984CyA06);
        C2EL c2el2 = new C2EL(interfaceC88984CyA06, new C4FS() { // from class: X.2EK
            public C2EK() {
            }

            @Override // p000X.C4FS
            public /* bridge */ /* synthetic */ void BsS() {
                interfaceC89734Gm.Brp();
            }

            @Override // p000X.C4FS
            public /* bridge */ /* synthetic */ void BsT() {
                interfaceC89734Gm.Brq();
            }

            @Override // p000X.C4FS
            public /* bridge */ /* synthetic */ void BsU() {
                interfaceC89734Gm.Brr();
            }
        });
        this.A08 = c2el2;
        return c2el2;
    }

    public C2EL A09() {
        C2EL c2el = this.A09;
        if (c2el != null) {
            return c2el;
        }
        C44S c44s = this.A0D;
        InterfaceC88984Cy interfaceC88984CyA07 = A07();
        InterfaceC89734Gm interfaceC89734GmAsL = c44s.AsL();
        interfaceC89734GmAsL.CmI(interfaceC88984CyA07);
        C2EL c2el2 = new C2EL(interfaceC88984CyA07, new C4FS() { // from class: X.2ER
            public C2ER() {
            }

            @Override // p000X.C4FS
            public /* bridge */ /* synthetic */ void BsS() {
                interfaceC89734Gm.CEb();
            }

            @Override // p000X.C4FS
            public /* bridge */ /* synthetic */ void BsT() {
                interfaceC89734Gm.CEc();
            }

            @Override // p000X.C4FS
            public /* bridge */ /* synthetic */ void BsU() {
                interfaceC89734Gm.CEd();
            }
        });
        this.A09 = c2el2;
        return c2el2;
    }

    public C2DT A0A() throws NoSuchMethodException, ClassNotFoundException, SecurityException {
        C2DT c2dt = A0I;
        if (c2dt != null) {
            return c2dt;
        }
        CancellationException cancellationException = C2DT.A0G;
        C44S c44s = this.A0D;
        boolean z = c44s.AnL().A0S;
        C2F9 c2f9 = this.A02;
        if (c2f9 == null) {
            Context context = c44s.getContext();
            ContentResolver contentResolver = context.getApplicationContext().getContentResolver();
            C89894Hg c89894HgALT = this.A01;
            if (c89894HgALT == null) {
                C47Q c47q = c44s.AnL().A06;
                C2DU c2du = (C2DU) c44s.B6Z().A07.getValue();
                InterfaceC75693dT anonymousClass459 = this.A03;
                if (anonymousClass459 == null) {
                    if (c44s.AsN() != null) {
                        anonymousClass459 = c44s.AsN();
                    } else {
                        c44s.AnL();
                        HashMap mapA0w = AnonymousClass001.A0w();
                        try {
                            Class<?> cls = Class.forName("com.facebook.animated.gif.GifImageDecoder");
                            Class cls2 = Boolean.TYPE;
                            Constructor<?> constructor = cls.getConstructor(C4KU.class, cls2, cls2, cls2);
                            C4KU c4kuA05 = A05();
                            Boolean boolValueOf = Boolean.valueOf(c44s.AnL().A0R);
                            c44s.AnL();
                            mapA0w.put(C2E0.A04, (InterfaceC75693dT) constructor.newInstance(c4kuA05, boolValueOf, false, true));
                        } catch (ClassNotFoundException unused) {
                        } catch (Exception e) {
                            AbstractC17300kB.A02(C2CI.class, "Failed to instantiate GIF decoder via reflection", e);
                        }
                        try {
                            Class<?> cls3 = Class.forName("com.facebook.animated.webp.WebPImageDecoder");
                            Class cls4 = Boolean.TYPE;
                            Constructor<?> constructor2 = cls3.getConstructor(C4KU.class, cls4, cls4, cls4);
                            C4KU c4kuA052 = A05();
                            Boolean boolValueOf2 = Boolean.valueOf(c44s.AnL().A0R);
                            c44s.AnL();
                            mapA0w.put(C2E0.A09, (InterfaceC75693dT) constructor2.newInstance(c4kuA052, boolValueOf2, false, true));
                        } catch (ClassNotFoundException unused2) {
                        } catch (Exception e2) {
                            AbstractC17300kB.A02(C2CI.class, "Failed to instantiate WebP decoder via reflection", e2);
                        }
                        anonymousClass459 = new AnonymousClass459(AbstractC33501c9.A00, A01(), mapA0w);
                    }
                    this.A03 = anonymousClass459;
                }
                InterfaceC878947p interfaceC878947pB7r = c44s.B7r();
                EnumC48592Cb enumC48592CbAkX = c44s.AkX();
                boolean zBad = c44s.Bad();
                boolean z2 = c44s.AnL().A0D;
                C4HZ c4hzAnH = c44s.AnH();
                C4E1 c4e1B6Z = c44s.B6Z();
                c44s.Ayp();
                C2EG c2egA01 = c4e1B6Z.A01();
                C2EF c2ef = (C2EF) c44s.B6Z().A06.getValue();
                C2EL c2elA08 = A08();
                C2EL c2elA09 = A09();
                InterfaceC90384Js interfaceC90384Js = this.A0B;
                C4KP c4kpAd5 = c44s.Ad5();
                C4KU c4kuA053 = A05();
                int i = c44s.AnL().A02;
                int i2 = c44s.AnL().A01;
                boolean z3 = c44s.AnL().A08;
                c44s.AnL();
                C2D0 c2d0 = this.A0C;
                boolean z4 = c44s.AnL().A0H;
                c44s.AnL();
                c89894HgALT = c47q.ALT(context, interfaceC90384Js, c2ef, c4kuA053, c4kpAd5, c2elA08, c2elA09, c2d0, enumC48592CbAkX, c4hzAnH, c44s, anonymousClass459, interfaceC878947pB7r, c2du, c2egA01, i, i2, zBad, z2, z3, z4);
                this.A01 = c89894HgALT;
            }
            C4GP c4gpB1i = c44s.B1i();
            boolean zBad2 = c44s.Bad();
            InterfaceC90594Kq interfaceC90594Kq = this.A0E;
            EnumC48592Cb enumC48592CbAkX2 = c44s.AkX();
            boolean z5 = c44s.AnL().A0G;
            boolean zBWU = c44s.BWU();
            InterfaceC872143w c2f4 = this.A04;
            if (c2f4 == null) {
                c44s.AnL();
                c44s.AnL();
                c44s.AnL();
                c44s.AnL();
                c2f4 = new C2F4();
                this.A04 = c2f4;
            }
            c44s.AnL();
            c44s.AnL();
            c44s.AnL();
            c2f9 = new C2F9(contentResolver, enumC48592CbAkX2, c89894HgALT, c4gpB1i, interfaceC90594Kq, c2f4, c44s.AiI(), c44s.AnL().A03, zBad2, z, z5, zBWU, c44s.AnL().A0I, c44s.AnL().A0J);
            this.A02 = c2f9;
        }
        Set setBAN = c44s.BAN();
        Set setBAM = c44s.BAM();
        C2DT c2dt2 = new C2DT(c44s.BaD(), this.A0B, c44s.AnL().A05, c44s.AnL().A04, c44s.AdT(), c44s.Ad5(), A08(), A09(), c44s, c2f9, this.A0E, setBAN, setBAM);
        A0I = c2dt2;
        return c2dt2;
    }

    public InterfaceC163537kc A0B() {
        Object objNewInstance;
        C46K c46k = this.A00;
        if (c46k == null) {
            C4KU c4kuA05 = A05();
            C44S c44s = this.A0D;
            C4HZ c4hzAnH = c44s.AnH();
            InterfaceC88984Cy interfaceC88984CyA06 = A06();
            c44s.AnL();
            boolean z = c44s.AnL().A0R;
            int i = c44s.AnL().A00;
            c44s.AnL();
            if (!C54B.A01) {
                try {
                    Class<?> cls = Class.forName("com.facebook.fresco.animation.factory.AnimatedFactoryV2Impl");
                    Class cls2 = Boolean.TYPE;
                    Class cls3 = Integer.TYPE;
                    objNewInstance = cls.getConstructor(C4KU.class, C4HZ.class, InterfaceC88984Cy.class, cls2, cls2, cls3, cls3, C4Jy.class).newInstance(c4kuA05, c4hzAnH, interfaceC88984CyA06, false, Boolean.valueOf(z), Integer.valueOf(i), Integer.valueOf(SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE), null);
                } catch (Throwable unused) {
                }
                if (objNewInstance == null) {
                    C24750yX.A0K(objNewInstance, "null cannot be cast to non-null type com.facebook.imagepipeline.animated.factory.AnimatedFactory");
                    throw C0RU.createAndThrow();
                }
                C54B.A00 = (C46K) objNewInstance;
                if (C54B.A00 != null) {
                    C54B.A01 = true;
                }
            }
            c46k = C54B.A00;
            this.A00 = c46k;
            if (c46k == null) {
                return null;
            }
        }
        return c46k.AZ6();
    }
}
