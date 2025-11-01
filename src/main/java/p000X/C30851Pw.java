package p000X;

import com.facebook.prefs.shared.FbSharedPreferences;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.1Pw */
/* loaded from: classes2.dex */
public final class C30851Pw {
    public volatile C1QO A02;
    public final C273418w A01 = C273518x.A00(65663);
    public final C273418w A00 = C273518x.A00(131160);

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r6v0 X.1Pw) */
    public static final synchronized C1QO A00(C30851Pw c30851Pw) {
        C1QO c1qo;
        synchronized (c30851Pw) {
            c1qo = c30851Pw.A02;
            if (c1qo == null) {
                C0M4 c0m4 = c30851Pw.A01.A00;
                String strBGH = ((FbSharedPreferences) c0m4.get()).BGH(C1QN.A00);
                long jAxM = ((FbSharedPreferences) c0m4.get()).AxM(C1QN.A01, Long.MAX_VALUE);
                if (strBGH == null || jAxM == Long.MAX_VALUE) {
                    InterfaceC17960lN interfaceC17960lN = (InterfaceC17960lN) C273418w.A0D(c30851Pw.A00);
                    C24750yX.A0G(interfaceC17960lN, 0);
                    c1qo = new C1QO(C18P.A0i(), interfaceC17960lN.now());
                    A02(c1qo, c30851Pw);
                } else {
                    c1qo = new C1QO(strBGH, jAxM);
                }
                c30851Pw.A02 = c1qo;
            }
        }
        return c1qo;
    }

    public static String A01(Object obj) {
        return A00((C30851Pw) obj).A01;
    }

    @NeverInline
    public static final void A02(C1QO c1qo, C30851Pw c30851Pw) {
        C48c c48cA0A = C273418w.A0A(c30851Pw.A01);
        c48cA0A.CkB(C1QN.A01, c1qo.A00);
        c48cA0A.CkF(C1QN.A00, c1qo.A01);
        c48cA0A.commit();
    }

    public String A03() {
        return A00(this).A01;
    }
}
