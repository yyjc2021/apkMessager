package p000X;

import com.facebook.auth.login.p006ui.AuthFragmentLogoViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;

/* renamed from: X.BdF, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24280BdF extends C1H4 {
    public FbUserSession A00;
    public MigColorScheme A01;
    public List A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(C0RG.A0Y, C2GD.ABSOLUTE, 1));
        long jA0G = AbstractC165627oS.A0G();
        long jA0B = AbstractC165627oS.A0B();
        C29X c29xA0d2 = AbstractC165607oQ.A0d(AbstractC22361AkM.A0I(AbstractC22362AkN.A0W(C61682qx.A00(c29xA0d, C0RG.A1G, 1, jA0G), AbstractC165607oQ.A0s(C0RG.A0j, 1, jA0B), zA1b ? 1 : 0, jA0B)), AbstractC22362AkN.A0m(this.A01));
        EnumC49622Gn enumC49622Gn = EnumC49622Gn.SPACE_EVENLY;
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        for (C26156CUm c26156CUm : this.A02) {
            C29X c29xA0I = AbstractC22362AkN.A0I(null, 4.0d, zA1b ? 1 : 0);
            C41681s6 c41681s62 = c2h4A0V.A00;
            C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
            C24068BZp c24068BZpA06 = C24068BZp.A06(this.A00, c2h4A0V2.A00);
            c24068BZpA06.A0f(c26156CUm.A00);
            c24068BZpA06.A2T(c26156CUm.A01);
            c24068BZpA06.A2R(this.A01);
            c24068BZpA06.A27(c26156CUm.A02);
            c24068BZpA06.A2A("shared_album_viewer_add_to_album_button");
            c24068BZpA06.A01.A03 = DFH.A01(c26156CUm, AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS);
            c24068BZpA06.A2M(c26156CUm.A04);
            C25458Bww c25458BwwA2N = c24068BZpA06.A2N();
            C24750yX.A0C(c25458BwwA2N);
            AbstractC165627oS.A1H(c25458BwwA2N, c41681s62, c2h4A0V2, c2h4A0V, c29xA0I);
        }
        return C2H5.A0o(c41681s6, c2h4A0V, c29xA0d2, enumC49622Gn);
    }
}
