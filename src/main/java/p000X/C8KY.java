package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.scaledtextureview.ScaledTextureView;
import com.google.common.base.Preconditions;

/* renamed from: X.8KY */
/* loaded from: classes5.dex */
public final class C8KY extends AbstractC191338zW {
    public int A00;
    public Context A01;
    public FbUserSession A02;
    public AbstractC1919993c A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public C273418w A08;
    public C273418w A09;
    public C273418w A0A;
    public C273418w A0B;
    public C273418w A0C;
    public C273418w A0D;
    public C273418w A0E;
    public C273418w A0F;
    public C273418w A0G;
    public C273418w A0H;
    public C273418w A0I;
    public C273418w A0J;
    public C273418w A0K;
    public AbstractC190188xX A0L;
    public AbstractC200789fr A0M;
    public AbstractC200799fs A0N;
    public AbstractC190198xY A0O;
    public AbstractC200829fv A0P;
    public C206119q6 A0Q;
    public AbstractC191298zS A0R;
    public Runnable A0S;
    public C0K4 A0T;
    public C0K4 A0U;

    public static final C207999u3 A00(C8KY c8ky) {
        if (!C8r3.A0T(c8ky)) {
            return new C207999u3();
        }
        C21230ADl c21230ADl = (C21230ADl) C8r3.A0O(c8ky);
        C207999u3 c207999u3 = new C207999u3();
        C2N6.A06(c21230ADl);
        c207999u3.A02 = c21230ADl.A02;
        c207999u3.A03 = c21230ADl.A03;
        c207999u3.A04 = c21230ADl.A04;
        c207999u3.A00 = c21230ADl.A00;
        c207999u3.A05 = c21230ADl.A05;
        c207999u3.A01 = c21230ADl.A01;
        return c207999u3;
    }

    /* JADX WARN: Code restructure failed: missing block: B:66:0x0036, code lost:
    
        if ((r0 != null ? r0.A00 : null) == p000X.C93O.A03) goto L67;
     */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x00d9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A01(C8KY c8ky) {
        Integer num;
        if (C18P.A1Z(c8ky.A0U) ? C8CO.A00(((AbstractC191338zW) c8ky).A00).A01 : ((C8HR) C273418w.A0D(c8ky.A0I)).A01) {
            if (!AbstractC165637oT.A1Y(c8ky.A08) || AbstractC165637oT.A0m(c8ky.A08).A0P) {
                C189528wK c189528wK = (C189528wK) C8r3.A0M(c8ky).A00(C189528wK.class);
            }
            if (C8r3.A0S(c8ky)) {
                if (C8r3.A0S(c8ky)) {
                    C201209gf c201209gf = ((C9RP) ((InterfaceC22313Aja) C8r3.A0N(c8ky))).A02;
                    C273418w c273418wA00 = AbstractC29061Hl.A00(c8ky.A01, c8ky.A02, 68443);
                    int i = c8ky.A00;
                    if (i == 1) {
                        ScaledTextureView scaledTextureView = c201209gf.A07;
                        Preconditions.checkNotNull(scaledTextureView);
                        C273418w.A0G(((C174138Be) C273418w.A0D(c273418wA00)).A01);
                        num = (scaledTextureView == null || C123995sc.A00()) ? C0RG.A0j : C0RG.A01;
                    } else if (i == 4 || i == 5 || i == 2) {
                        C273418w.A0G(((C174138Be) C273418w.A0D(c273418wA00)).A01);
                        if (C123995sc.A00()) {
                        }
                    }
                    ScaledTextureView scaledTextureView2 = c201209gf.A07;
                    Preconditions.checkNotNull(scaledTextureView2);
                    if (num != scaledTextureView2.A05) {
                        scaledTextureView2.A05 = num;
                        scaledTextureView2.requestLayout();
                    }
                }
                C201209gf c201209gf2 = ((C9RP) ((InterfaceC22313Aja) C8r3.A0N(c8ky))).A02;
                if (!((C177158Rg) c201209gf2.A03.get()).A08()) {
                    ScaledTextureView scaledTextureView3 = c201209gf2.A07;
                    Preconditions.checkNotNull(scaledTextureView3);
                    if (!scaledTextureView3.isAvailable()) {
                        return;
                    }
                }
                c201209gf2.A05 = c8ky.A0Q;
                C8QT c8qt = (C8QT) C273418w.A0D(c8ky.A09);
                c8qt.A02 = c201209gf2;
                InterfaceC22250AiV interfaceC22250AiV = c8qt.A01;
                if (interfaceC22250AiV != null) {
                    interfaceC22250AiV.D3U(c201209gf2);
                    return;
                }
                return;
            }
            return;
        }
        A02(c8ky);
    }

    public static final void A02(C8KY c8ky) {
        if (C8r3.A0S(c8ky)) {
            C201209gf c201209gf = ((C9RP) ((InterfaceC22313Aja) C8r3.A0N(c8ky))).A02;
            c201209gf.A05 = null;
            C8QT c8qt = (C8QT) C273418w.A0D(c8ky.A09);
            if (c8qt.A02 == c201209gf) {
                InterfaceC22250AiV interfaceC22250AiV = c8qt.A01;
                if (interfaceC22250AiV != null) {
                    interfaceC22250AiV.D3U(null);
                }
                c8qt.A02 = null;
            }
        }
    }

    public static final void A03(C8KY c8ky) {
        int i = c8ky.A00;
        InterfaceC22287Aj7 interfaceC22287Aj7A0k = AbstractC165627oS.A0k(c8ky.A0G);
        C24750yX.A0G(interfaceC22287Aj7A0k, 1);
        int i2 = 1;
        if (i == 1) {
            i2 = 0;
            if (((C8HQ) interfaceC22287Aj7A0k).A07 >= 2) {
                i2 = 2;
            }
        }
        C207999u3 c207999u3A00 = A00(c8ky);
        c207999u3A00.A00 = i2;
        c8ky.A0a(new C21230ADl(c207999u3A00));
    }

    public final void A0d(String str) {
        AbstractC93754aD.A0I(this.A0K).post(new ASF(this, str));
    }
}
