package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Bcm */
/* loaded from: classes6.dex */
public final class C24251Bcm extends C1H4 {
    public FbUserSession A00;
    public CL0 A01;
    public Function1 A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        List listA0D = AbstractC061004r.A0D(CL0.values());
        long jA05 = AbstractC22352AkD.A05((listA0D.size() * 32) + ((listA0D.size() - 1) * 12));
        double dA02 = AbstractC165617oR.A02(c479229a, jA05);
        C41681s6 c41681s6 = c479229a.A06;
        boolean z = dA02 > ((double) AbstractC22358AkJ.A0J(c41681s6).widthPixels) * 0.9d;
        C29Y c29y = C29X.A02;
        C29X c29xA00 = C61682qx.A00(null, C0RG.A0C, 0, AbstractC165627oS.A0D());
        C29X c29xA002 = z ? C61672qw.A00(c29xA00, C0RG.A00, 90.0f, 0) : C61682qx.A00(c29xA00, C0RG.A00, 0, jA05);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C29X c29xA003 = C61672qw.A00(C61672qw.A00(null, C0RG.A01, 100.0f, 0), C0RG.A0N, 100.0f, 0);
        C23198Ayq c23198AyqA00 = Ca6.A00(c2h4A0V, null, AbstractC22352AkD.A0f(AbstractC165627oS.A0G()), null, null);
        long jA04 = AbstractC165617oR.A04();
        EnumC44251wz enumC44251wz = EnumC44251wz.A04;
        C4FK c4fk = C120885mr.A0S;
        C41681s6 c41681s62 = c2h4A0V.A00;
        AnonymousClass050 anonymousClass050 = c41681s62.A03.A01;
        C77983jn c77983jn = anonymousClass050.A02;
        boolean z2 = anonymousClass050.A0Y;
        AnonymousClass655 anonymousClass655A0Y = AbstractC22352AkD.A0Y(c41681s62);
        AnonymousClass655.A02(anonymousClass655A0Y, listA0D, new C072509z() { // from class: X.E5A
            @Override // p000X.C072509z, p000X.InterfaceC09470Kx
            public Object get(Object obj) {
                return Integer.valueOf(((CL0) obj).index);
            }
        }, new C29996E4l(this, 49));
        c2h4A0V.A00(new C120995n2(c4fk, c23198AyqA00, null, null, null, c29xA003, null, AnonymousClass657.A0A(c41681s62, c77983jn, enumC44251wz, 0, AbstractC165617oR.A02(c2h4A0V, jA04), true, z2), anonymousClass655A0Y.A01, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, true, true, true, true, true, false, false));
        return C2H5.A0D(c41681s6, c2h4A0V, c29xA002);
    }
}
