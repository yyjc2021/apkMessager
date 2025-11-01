package p000X;

import android.graphics.drawable.GradientDrawable;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.9L1, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9L1 extends C1H4 {
    public int A00;
    public FbUserSession A01;
    public C29X A02;
    public InterfaceC187048r6 A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C62O c62o = new C62O(GradientDrawable.Orientation.TOP_BOTTOM, null);
        InterfaceC187048r6 interfaceC187048r6 = this.A03;
        c62o.setColor(interfaceC187048r6.AfW());
        c62o.setShape(0);
        c62o.setCornerRadius(AbstractC165637oT.A05(c479229a, 8.0d));
        C29Y c29y = C29X.A02;
        C29X c29xA00 = AbstractC165637oT.A0T(C61682qx.A00(null, C0RG.A06, 0, AbstractC165627oS.A0F()), C0RG.A00, c62o).A00(this.A02);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C2HE c2heA0p = AbstractC165607oQ.A0p(c2h4A0V, 0);
        InterfaceC187048r6.A00(interfaceC187048r6, c2heA0p);
        c2heA0p.A2w(AnonymousClass001.A1Z(this.A00), 2132029782);
        c2heA0p.A2V();
        c2heA0p.A2o(C29T.A0A);
        AbstractC93744aC.A1H(c2h4A0V, c2heA0p);
        return C2H5.A0B(c41681s6, c2h4A0V, c29xA00);
    }
}
