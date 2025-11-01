package p000X;

import android.content.Context;
import android.content.res.Resources;
import java.lang.reflect.InvocationTargetException;
import redex.C$StoreFenceHelper;

/* renamed from: X.JjR, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41549JjR {
    public static C42350K4e A00;
    public static volatile boolean A01;

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0073 A[Catch: all -> 0x0077, TRY_LEAVE, TryCatch #3 {all -> 0x0077, blocks: (B:16:0x003a, B:17:0x0056, B:21:0x006d, B:23:0x0073, B:18:0x005c, B:19:0x0062, B:20:0x0068), top: B:35:0x003a, inners: #5, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:38:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A00(Context context) {
        C17730ku c17730ku;
        if (C2B6.A04()) {
            C2B6.A03("Fresco#initialize");
        }
        if (A01) {
            InterfaceC17310kC interfaceC17310kC = AbstractC17300kB.A00;
            if (interfaceC17310kC.BYv(5)) {
                interfaceC17310kC.mo4w(C41549JjR.class.getSimpleName(), "Fresco has already been initialized! `Fresco.initialize(...)` should only be called 1 single time to avoid memory leaks!");
            }
        } else {
            A01 = true;
        }
        if (!C17950lL.A01()) {
            if (C2B6.A04()) {
                C2B6.A03("Fresco.initialize->SoLoader.init");
            }
            try {
                try {
                    try {
                        Class.forName("com.facebook.imagepipeline.nativecode.NativeCodeInitializer").getMethod("init", Context.class).invoke(null, context);
                    } catch (ClassNotFoundException unused) {
                        c17730ku = new C17730ku();
                        if (!C17950lL.A01()) {
                        }
                        C2B6.A01();
                        Context applicationContext = context.getApplicationContext();
                        C2CI.A02(applicationContext);
                        if (C2B6.A04()) {
                        }
                        C2CI c2ciA00 = C2CI.A00();
                        C42350K4e c42350K4e = new C42350K4e();
                        c42350K4e.A00 = applicationContext;
                        C2DT c2dtA0A = c2ciA00.A0A();
                        c42350K4e.A02 = c2dtA0A;
                        JTF jtf = new JTF();
                        c42350K4e.A01 = jtf;
                        Resources resources = applicationContext.getResources();
                        C111595Lc c111595LcA00 = C111595Lc.A00();
                        InterfaceC163537kc interfaceC163537kcA0B = c2ciA00.A0B();
                        c2ciA00.A0D.AnL();
                        C54I c54iA00 = C54I.A00();
                        InterfaceC88864Cj interfaceC88864Cj = c2dtA0A.A03;
                        jtf.A00 = resources;
                        jtf.A01 = c111595LcA00;
                        jtf.A03 = interfaceC163537kcA0B;
                        jtf.A04 = c54iA00;
                        jtf.A02 = interfaceC88864Cj;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        A00 = c42350K4e;
                        AbstractC37875HzP.A00 = c42350K4e;
                        C2B6.A01();
                        if (C2B6.A04()) {
                        }
                    } catch (IllegalAccessException unused2) {
                        c17730ku = new C17730ku();
                        if (!C17950lL.A01()) {
                        }
                        C2B6.A01();
                        Context applicationContext2 = context.getApplicationContext();
                        C2CI.A02(applicationContext2);
                        if (C2B6.A04()) {
                        }
                        C2CI c2ciA002 = C2CI.A00();
                        C42350K4e c42350K4e2 = new C42350K4e();
                        c42350K4e2.A00 = applicationContext2;
                        C2DT c2dtA0A2 = c2ciA002.A0A();
                        c42350K4e2.A02 = c2dtA0A2;
                        JTF jtf2 = new JTF();
                        c42350K4e2.A01 = jtf2;
                        Resources resources2 = applicationContext2.getResources();
                        C111595Lc c111595LcA002 = C111595Lc.A00();
                        InterfaceC163537kc interfaceC163537kcA0B2 = c2ciA002.A0B();
                        c2ciA002.A0D.AnL();
                        C54I c54iA002 = C54I.A00();
                        InterfaceC88864Cj interfaceC88864Cj2 = c2dtA0A2.A03;
                        jtf2.A00 = resources2;
                        jtf2.A01 = c111595LcA002;
                        jtf2.A03 = interfaceC163537kcA0B2;
                        jtf2.A04 = c54iA002;
                        jtf2.A02 = interfaceC88864Cj2;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        A00 = c42350K4e2;
                        AbstractC37875HzP.A00 = c42350K4e2;
                        C2B6.A01();
                        if (C2B6.A04()) {
                        }
                    }
                } catch (NoSuchMethodException unused3) {
                    c17730ku = new C17730ku();
                    if (!C17950lL.A01()) {
                        C17950lL.A00(c17730ku);
                    }
                    C2B6.A01();
                    Context applicationContext22 = context.getApplicationContext();
                    C2CI.A02(applicationContext22);
                    if (C2B6.A04()) {
                    }
                    C2CI c2ciA0022 = C2CI.A00();
                    C42350K4e c42350K4e22 = new C42350K4e();
                    c42350K4e22.A00 = applicationContext22;
                    C2DT c2dtA0A22 = c2ciA0022.A0A();
                    c42350K4e22.A02 = c2dtA0A22;
                    JTF jtf22 = new JTF();
                    c42350K4e22.A01 = jtf22;
                    Resources resources22 = applicationContext22.getResources();
                    C111595Lc c111595LcA0022 = C111595Lc.A00();
                    InterfaceC163537kc interfaceC163537kcA0B22 = c2ciA0022.A0B();
                    c2ciA0022.A0D.AnL();
                    C54I c54iA0022 = C54I.A00();
                    InterfaceC88864Cj interfaceC88864Cj22 = c2dtA0A22.A03;
                    jtf22.A00 = resources22;
                    jtf22.A01 = c111595LcA0022;
                    jtf22.A03 = interfaceC163537kcA0B22;
                    jtf22.A04 = c54iA0022;
                    jtf22.A02 = interfaceC88864Cj22;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    A00 = c42350K4e22;
                    AbstractC37875HzP.A00 = c42350K4e22;
                    C2B6.A01();
                    if (C2B6.A04()) {
                    }
                } catch (InvocationTargetException unused4) {
                    c17730ku = new C17730ku();
                    if (!C17950lL.A01()) {
                    }
                    C2B6.A01();
                    Context applicationContext222 = context.getApplicationContext();
                    C2CI.A02(applicationContext222);
                    if (C2B6.A04()) {
                    }
                    C2CI c2ciA00222 = C2CI.A00();
                    C42350K4e c42350K4e222 = new C42350K4e();
                    c42350K4e222.A00 = applicationContext222;
                    C2DT c2dtA0A222 = c2ciA00222.A0A();
                    c42350K4e222.A02 = c2dtA0A222;
                    JTF jtf222 = new JTF();
                    c42350K4e222.A01 = jtf222;
                    Resources resources222 = applicationContext222.getResources();
                    C111595Lc c111595LcA00222 = C111595Lc.A00();
                    InterfaceC163537kc interfaceC163537kcA0B222 = c2ciA00222.A0B();
                    c2ciA00222.A0D.AnL();
                    C54I c54iA00222 = C54I.A00();
                    InterfaceC88864Cj interfaceC88864Cj222 = c2dtA0A222.A03;
                    jtf222.A00 = resources222;
                    jtf222.A01 = c111595LcA00222;
                    jtf222.A03 = interfaceC163537kcA0B222;
                    jtf222.A04 = c54iA00222;
                    jtf222.A02 = interfaceC88864Cj222;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    A00 = c42350K4e222;
                    AbstractC37875HzP.A00 = c42350K4e222;
                    C2B6.A01();
                    if (C2B6.A04()) {
                    }
                }
                C2B6.A01();
            } catch (Throwable th) {
                C2B6.A01();
                throw th;
            }
        }
        Context applicationContext2222 = context.getApplicationContext();
        C2CI.A02(applicationContext2222);
        if (C2B6.A04()) {
            C2B6.A03("Fresco.initializeDrawee");
        }
        C2CI c2ciA002222 = C2CI.A00();
        C42350K4e c42350K4e2222 = new C42350K4e();
        c42350K4e2222.A00 = applicationContext2222;
        C2DT c2dtA0A2222 = c2ciA002222.A0A();
        c42350K4e2222.A02 = c2dtA0A2222;
        JTF jtf2222 = new JTF();
        c42350K4e2222.A01 = jtf2222;
        Resources resources2222 = applicationContext2222.getResources();
        C111595Lc c111595LcA002222 = C111595Lc.A00();
        InterfaceC163537kc interfaceC163537kcA0B2222 = c2ciA002222.A0B();
        c2ciA002222.A0D.AnL();
        C54I c54iA002222 = C54I.A00();
        InterfaceC88864Cj interfaceC88864Cj2222 = c2dtA0A2222.A03;
        jtf2222.A00 = resources2222;
        jtf2222.A01 = c111595LcA002222;
        jtf2222.A03 = interfaceC163537kcA0B2222;
        jtf2222.A04 = c54iA002222;
        jtf2222.A02 = interfaceC88864Cj2222;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A00 = c42350K4e2222;
        AbstractC37875HzP.A00 = c42350K4e2222;
        C2B6.A01();
        if (C2B6.A04()) {
            C2B6.A02();
        }
    }
}
