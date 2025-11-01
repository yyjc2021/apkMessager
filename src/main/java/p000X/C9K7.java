package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$drawable.C01892;

/* renamed from: X.9K7, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9K7 extends C1H4 {
    public FbUserSession A00;
    public boolean A01;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean z;
        long jDoubleToRawLongBits = 0;
        C4A5 c4a5A0o = AbstractC93734aB.A0o(c479229a, 0);
        C29Y c29y = C29X.A02;
        C2GD c2gd = C2GD.ABSOLUTE;
        Integer num = C0RG.A0Y;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(num, c2gd, 1));
        long jA0G = AbstractC165627oS.A0G();
        boolean z2 = this.A01;
        if (z2) {
            jDoubleToRawLongBits = Double.doubleToRawLongBits(-4.0d);
            z = true;
        } else {
            z = false;
            c29xA0d = AbstractC165637oT.A0J(c29xA0d, -4.0d, 1);
        }
        C29X c29xA00 = C61682qx.A00(c29xA0d, C0RG.A0N, 1, jA0G);
        if (z) {
            c29xA00 = C61682qx.A00(c29xA00, num, 1, jDoubleToRawLongBits);
        }
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C29X c29xA0P = AbstractC165647oU.A0P(AbstractC165607oQ.A0d(null, new C120675mV(new C45441zC(Float.valueOf(z2 ? -1.0f : 1.0f)), C0RG.A1G)), C0RG.A00, 0, AbstractC165617oR.A06());
        boolean zA1X = C18N.A1X(c4a5A0o, 72341903693193117L);
        int i = C01892.in_product_creative_assets_messenger_pinned_messages_alpha;
        if (zA1X) {
            i = C01892.in_product_creative_assets_msgr_pushpin;
        }
        C49312Fh c49312FhA0X = AbstractC165637oT.A0X(AbstractC480029j.A07(c2h4A0V, i), c2h4A0V.A00);
        AbstractC49322Fi.A00(c49312FhA0X, c29xA0P);
        AbstractC165607oQ.A1Q(c2h4A0V, c49312FhA0X);
        return C2H5.A0F(c41681s6, c2h4A0V, c29xA00);
    }
}
