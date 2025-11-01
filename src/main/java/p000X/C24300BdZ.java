package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$color.C01872;

/* renamed from: X.BdZ, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24300BdZ extends C1H4 {
    public FbUserSession A00;
    public C41717JmN A01;
    public EB9 A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C29Y c29y = C29X.A02;
        C29X c29xA0Q = AbstractC22361AkM.A0Q(C0RG.A0u, 0, AbstractC165617oR.A07((int) (AbstractC22356AkH.A0D().heightPixels * 0.75d)));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2IM c2imA05 = C2IK.A05(c41681s62, 0);
        c2imA05.A2r(2132024241);
        c2imA05.A2q(C01872._name_removed__res_0x7f180025);
        c2imA05.A2j(20.0f);
        c2h4A0V.A00(c2imA05.A2N());
        C2IM c2imA052 = C2IK.A05(c41681s62, 0);
        c2imA052.A2r(2132024240);
        c2imA052.A2q(C01872._name_removed__res_0x7f180025);
        c2imA052.A2W();
        c2imA052.A10(12.0f);
        c2imA052.A0y(8.0f);
        c2imA052.A0x(16.0f);
        c2imA052.A2j(15.0f);
        c2h4A0V.A00(c2imA052.A2N());
        BYA byaA05 = C25382Bvi.A05(c41681s62);
        FbUserSession fbUserSession = this.A00;
        C25382Bvi c25382Bvi = byaA05.A01;
        c25382Bvi.A00 = fbUserSession;
        byaA05.A02.set(0);
        c25382Bvi.A01 = AbstractC22352AkD.A0p(byaA05, 2132024239);
        byaA05.A02.set(1);
        AbstractC165617oR.A1L(byaA05, new C22477AmH(10, this, c2h4A0V));
        AbstractC88894Cm.A00(byaA05.A02, byaA05.A03);
        byaA05.A0D();
        return AbstractC165607oQ.A0a(byaA05.A01, c41681s6, c2h4A0V, c29xA0Q);
    }
}
