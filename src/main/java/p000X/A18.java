package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class A18 {
    public int A00;
    public LithoView A01;
    public C208599vg A02;
    public InterfaceC187048r6 A03;
    public C9YV A04;
    public boolean A05;

    public static final void A00(FbUserSession fbUserSession, A18 a18) {
        C9YV c9yv = a18.A04;
        if (c9yv != null) {
            MigColorScheme migColorSchemeA0m = AbstractC93734aB.A0m(a18.A03);
            int i = a18.A00;
            A7l a7l = new A7l(a18, c9yv, 3);
            C9LT c9lt = new C9LT();
            c9lt.A02 = fbUserSession;
            c9lt.A04 = c9yv;
            c9lt.A03 = migColorSchemeA0m;
            c9lt.A00 = i;
            c9lt.A01 = a7l;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            a18.A01.A11(c9lt);
        }
    }

    public static final void A01(A18 a18, boolean z) {
        Integer num;
        C209499xf c209499xf;
        if (a18.A05 != z) {
            a18.A05 = z;
            A5f a5f = a18.A02.A00;
            a5f.A05.setAlpha(z ? 0.6f : 1.0f);
            C206819rQ c206819rQ = a5f.A00;
            if (c206819rQ != null) {
                C137916d8 c137916d8 = c206819rQ.A01;
                if (!z) {
                    if (c137916d8.A0D == C0RG.A0C) {
                        num = C0RG.A00;
                    }
                    C137916d8.A03(c206819rQ.A00, c137916d8);
                    if (c137916d8.A0J || (c209499xf = c137916d8.A06) == null) {
                    }
                    c209499xf.A02(z);
                    return;
                }
                num = C0RG.A0C;
                c137916d8.A0D = num;
                C137916d8.A03(c206819rQ.A00, c137916d8);
                if (c137916d8.A0J) {
                }
            }
        }
    }
}
