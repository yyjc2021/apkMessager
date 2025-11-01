package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$drawable.C01892;

/* renamed from: X.9Jv */
/* loaded from: classes5.dex */
public final class C195489Jv extends C1H4 {
    public FbUserSession A00;
    public boolean A01;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean z;
        long jDoubleToRawLongBits = 0;
        C24750yX.A0G(c479229a, 0);
        C29X c29xA00 = C29X.A02;
        long jDoubleToRawLongBits2 = Double.doubleToRawLongBits(-6.0d);
        boolean z2 = this.A01;
        if (z2) {
            jDoubleToRawLongBits = Double.doubleToRawLongBits(-4.0d);
            z = true;
        } else {
            z = false;
            c29xA00 = C61682qx.A00(null, C0RG.A0C, 1, Double.doubleToRawLongBits(-4.0d));
        }
        C61682qx c61682qxA0s = AbstractC165607oQ.A0s(C0RG.A0N, 1, jDoubleToRawLongBits2);
        if (c29xA00 == c29xA00) {
            c29xA00 = null;
        }
        C29X c29xA0d = AbstractC165607oQ.A0d(c29xA00, c61682qxA0s);
        if (z) {
            c29xA0d = C61682qx.A00(c29xA0d, C0RG.A0Y, 1, jDoubleToRawLongBits);
        }
        C29X c29xA01 = C61692qy.A01(c29xA0d, C0RG.A0Y, C2GD.ABSOLUTE, 1);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C49312Fh c49312FhA05 = C49302Fg.A05(c2h4A0V.A00, 0);
        AbstractC272018e.A05(68109);
        boolean zA1X = C18N.A1X(AbstractC93734aB.A0o(this.A00, 0), 72341903693193117L);
        int i = C01892.in_product_creative_assets_messenger_pinned_messages_alpha;
        if (zA1X) {
            i = C01892.in_product_creative_assets_msgr_pushpin;
        }
        c49312FhA05.A2R(i);
        c49312FhA05.A1X(new C45441zC(Float.valueOf(z2 ? -1.0f : 1.0f)));
        c49312FhA05.A0p(16.0f);
        c49312FhA05.A0a(16.0f);
        AbstractC165607oQ.A1Q(c2h4A0V, c49312FhA05);
        return C2H5.A0F(c41681s6, c2h4A0V, c29xA01);
    }
}
