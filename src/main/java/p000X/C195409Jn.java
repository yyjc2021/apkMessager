package p000X;

import android.net.Uri;

/* renamed from: X.9Jn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C195409Jn extends C1H4 {
    public String A00;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        String str = this.A00;
        if (str == null) {
            C41681s6 c41681s6 = c479229a.A06;
            return C2H5.A03(c41681s6, AbstractC165627oS.A0V(c41681s6));
        }
        Uri uriA0F = AbstractC93734aB.A0F(str);
        C53G c53gA0E = AbstractC165607oQ.A0E();
        c53gA0E.A0J = true;
        c53gA0E.A0K = true;
        C53F c53f = new C53F(c53gA0E);
        AbstractC36459HTy abstractC36459HTy = (AbstractC36459HTy) C2J4.A00(c479229a, new C191228zL(C2JB.A00(c479229a, C21715AYc.A00), 0), new Object[0]);
        C29Y c29y = C29X.A02;
        C29X c29xA00 = C61672qw.A00(C61672qw.A00(null, C0RG.A01, 100.0f, 0), C0RG.A00, 100.0f, 0);
        C41681s6 c41681s62 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s62);
        C53E c53eA06 = C53C.A06(c2h4A0V.A00);
        c53eA06.A00.A03 = C53D.A04;
        c53eA06.A2P(uriA0F);
        c53eA06.A2R(c53f);
        c53eA06.A0a(500.0f);
        c53eA06.A2Q(abstractC36459HTy);
        c53eA06.A0V(0.5625f);
        c53eA06.A0D();
        return AbstractC165607oQ.A0a(c53eA06.A00, c41681s62, c2h4A0V, c29xA00);
    }
}
