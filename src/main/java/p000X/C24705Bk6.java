package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bk6 */
/* loaded from: classes6.dex */
public final class C24705Bk6 extends C1H4 {
    public FbUserSession A00;
    public MigColorScheme A01;
    public BSc A02;
    public EBA A03;
    public User A04;
    public List A05;
    public boolean A06;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        List list = this.A05;
        C1GB c1gb = (C1GB) C2J4.A00(c479229a, new C22688Apo(1, c479229a, this), new Object[]{list});
        C066307b c066307bA1J = AbstractC16250gj.A1J(list);
        ArrayList arrayListA1S = AnonymousClass177.A1S(c066307bA1J);
        Iterator it = c066307bA1J.iterator();
        while (it.hasNext()) {
            C51932Rw c51932RwA02 = AbstractC51872Rq.A02(AbstractC10760Rg.A0V("mood_emoji_animation_key_", AbstractC22352AkD.A03(it)));
            c51932RwA02.A03(C2IU.A03);
            c51932RwA02.A01(0.0f);
            c51932RwA02.A02 = new C51912Ru(150.0d, 12.0d);
            arrayListA1S.add(c51932RwA02);
        }
        C51932Rw[] c51932RwArr = (C51932Rw[]) arrayListA1S.toArray(new C51932Rw[0]);
        C2S1.A00(c479229a, new C123295rH((AbstractC51872Rq[]) Arrays.copyOf(c51932RwArr, c51932RwArr.length)));
        C28u c28u = C28u.FLEX_START;
        EnumC49622Gn enumC49622Gn = EnumC49622Gn.CENTER;
        C29Y c29y = C29X.A02;
        C28u c28u2 = C28u.CENTER;
        Integer num = C0RG.A00;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(num, c28u2, 1));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        if (!list.isEmpty() && !this.A06) {
            C29X c29xA0O = AbstractC165637oT.A0O(C61682qx.A00(AbstractC22361AkM.A0L(null, 1), C0RG.A0N, 1, Double.doubleToRawLongBits(210.0d)), num, 128.0d, 0);
            C41681s6 c41681s62 = c2h4A0V.A00;
            C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
            C79063lu c79063luA05 = C79053lt.A05(c2h4A0V2.A00);
            c79063luA05.A2R(this.A00);
            c79063luA05.A2S(EnumC34141dR.A3h);
            c79063luA05.A2P();
            c79063luA05.A2Y(this.A01);
            c79063luA05.A1o(c28u2);
            AbstractC22356AkH.A1L(c79063luA05, C29976E3r.A01(this, 1));
            c79063luA05.A2A("clear_mood_emoji_button");
            AbstractC22353AkE.A1P(c79063luA05, c2h4A0V2, 2132020066);
            AbstractC22359AkK.A1K(c79063luA05.A2O(), c41681s62, c2h4A0V2, c2h4A0V, c29xA0O);
        }
        FbUserSession fbUserSession = this.A00;
        C41681s6 c41681s63 = c2h4A0V.A00;
        C53402Zq c53402ZqA0g = AbstractC22354AkF.A0g(fbUserSession, c41681s63);
        c53402ZqA0g.A2S(this.A04.A0n);
        c53402ZqA0g.A2R(this.A01);
        c53402ZqA0g.A2Q(AbstractC53282Ze.A00);
        c53402ZqA0g.A1o(c28u2);
        C53382Zo c53382ZoA2N = c53402ZqA0g.A2N();
        C29X c29xA01 = C61692qy.A01(null, num, c28u2, 1);
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
        C2GD c2gd = C2GD.ABSOLUTE;
        C29X c29xA0P = AbstractC165637oT.A0P(AbstractC165637oT.A0J(C61682qx.A00(C61692qy.A01(null, C0RG.A0Y, c2gd, 1), C0RG.A0N, 1, Double.doubleToRawLongBits(-120.0d)), 380.0d, 0), num, 0);
        C41681s6 c41681s64 = c2h4A0V3.A00;
        C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s64);
        List list2 = this.A05;
        ArrayList arrayListA1S2 = AnonymousClass177.A1S(list2);
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            AnonymousClass001.A1J(arrayListA1S2, C79943nU.A00.A02(AnonymousClass001.A0h(it2), 0.0f));
        }
        C24892Bn7 c24892Bn7 = new C24892Bn7();
        c24892Bn7.A01 = arrayListA1S2;
        c24892Bn7.A00 = 300.0f;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC22358AkJ.A1D(c24892Bn7, c41681s64, c2h4A0V4, c2h4A0V3, c29xA0P);
        AbstractC22358AkJ.A1D(c53382ZoA2N, c41681s63, c2h4A0V3, c2h4A0V, c29xA01);
        C29X c29xA0I = AbstractC165637oT.A0I(null, C27843D9i.A00(AbstractC480329m.A00(c2h4A0V)), 1);
        C2H4 c2h4A0O = AbstractC22360AkL.A0O(c1gb, c41681s63);
        C79063lu c79063luA052 = C79053lt.A05(c2h4A0O.A00);
        c79063luA052.A2R(this.A00);
        AbstractC22356AkH.A1K(c79063luA052);
        c79063luA052.A0p(22.0f);
        c79063luA052.A0a(22.0f);
        c79063luA052.A2Y(this.A01);
        c79063luA052.A2V(EnumC41021qm.A0H);
        c79063luA052.A2W(EnumC50162Iu.A0C);
        c79063luA052.A25(c2gd);
        c79063luA052.A1v(AnonymousClass277.END, -6.0f);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.TOP;
        c79063luA052.A1v(anonymousClass277, -22.0f);
        AbstractC22356AkH.A1L(c79063luA052, C22663ApP.A01(this, 49));
        c79063luA052.A1s(anonymousClass277, 16.0f);
        AbstractC22353AkE.A1P(c79063luA052, c2h4A0O, 2132020066);
        AbstractC165627oS.A1I(c79063luA052.A2O(), c41681s63, c2h4A0O, c2h4A0V, c29xA0I);
        return C2H5.A0H(c41681s6, c2h4A0V, c29xA0d, null, null, c28u, enumC49622Gn, null, true);
    }
}
