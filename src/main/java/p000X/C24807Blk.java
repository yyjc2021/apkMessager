package p000X;

import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.channels.pause.model.PauseDuration;
import com.facebook.messaging.communitymessaging.pausechat.fragment.PauseDurationController;
import com.facebook.messaging.communitymessaging.pausechat.fragment.PauseReasonController;
import com.facebook.messaging.communitymessaging.pausechat.fragment.PausedReasonData;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.google.common.collect.ImmutableList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;

/* renamed from: X.Blk, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24807Blk extends C1H4 {
    public long A00;
    public C0X0 A01;
    public FbUserSession A02;
    public PauseDuration A03;
    public PauseDurationController A04;
    public PauseReasonController A05;
    public PausedReasonData A06;
    public MigColorScheme A07;
    public String A08;
    public Function0 A09;
    public Function3 A0A;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) throws Resources.NotFoundException {
        String quantityString;
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, C22592AoB.A00(this, 31));
        Object objA00 = c2jgA00.A00();
        C2JG c2jgA002 = C2JB.A00(c479229a, C22592AoB.A00(this, 32));
        Object objA002 = c2jgA002.A00();
        PauseDurationController pauseDurationController = this.A04;
        PauseReasonController pauseReasonController = this.A05;
        C2JI.A00(c479229a, new C22368AkU(27, c2jgA00, pauseDurationController, this, c2jgA002), new Object[]{objA00, objA002});
        C2JI.A00(c479229a, new C22368AkU(28, c2jgA00, pauseReasonController, this, c2jgA002), new Object[]{objA002, objA00});
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C29Y c29y = C29X.A02;
        EnumC45451zD enumC45451zD = EnumC45451zD.A06;
        C29X c29xA0I = AbstractC22363AkO.A0I(AbstractC22363AkO.A0J(null, enumC45451zD, 0), enumC45451zD, 0);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C41681s6 c41681s63 = c2h4A0V2.A00;
        C2HE c2heA05 = C2H9.A05(c41681s63, 0);
        AbstractC165607oQ.A1S(c2heA05, c2h4A0V2, 2132030104);
        c2heA05.A2a();
        c2heA05.A2U();
        MigColorScheme migColorScheme = this.A07;
        c2heA05.A2p(migColorScheme);
        AbstractC165617oR.A1G(c2heA05, EnumC45451zD.A05);
        c2heA05.A2Q();
        C2HE c2heA0e = AbstractC22360AkL.A0e(c41681s63, c2h4A0V2, c2heA05, 0);
        c2heA0e.A2q(AbstractC480029j.A09(c2h4A0V2, this.A08, 2132030103));
        c2heA0e.A2Z();
        C29V c29v = C29V.A0B;
        c2heA0e.A2n(c29v);
        c2heA0e.A2p(migColorScheme);
        c2heA0e.A2Q();
        AbstractC22361AkM.A1E(c41681s62, c2h4A0V2, c2h4A0V, c29xA0I, c2heA0e);
        if (c2jgA00.A00() == PauseDuration.A06) {
            quantityString = AbstractC480029j.A08(c2h4A0V, 2132030107);
        } else {
            quantityString = AbstractC165607oQ.A09(c41681s62).getQuantityString(R.plurals._name_removed__res_0x7f1200e4, ((PauseDuration) c2jgA00.A00()).durationHr, AnonymousClass001.A1Z(((PauseDuration) c2jgA00.A00()).durationHr));
            C24750yX.A0F(quantityString);
        }
        C27464CvY c27464CvYA0k = AbstractC22358AkJ.A0k();
        MigColorScheme migColorScheme2 = this.A07;
        DBB dbbA00 = c27464CvYA0k.A00(c41681s62, migColorScheme2);
        C2SW c2sw = new C2SW();
        c2sw.A01 = 1;
        c2sw.A07 = new C2SY(new C44241wy(null, null, null, EnumC44251wz.A04, null, null, 2.0f, 0, 0, 0, false, false, false, false, true), null, null, false, false);
        dbbA00.A00 = c2sw.ACS();
        C1083656w c1083656wA0W = AbstractC22355AkG.A0W(migColorScheme2);
        c1083656wA0W.A01();
        AbstractC22354AkF.A1U(c1083656wA0W, c2h4A0V, 2132030106);
        c1083656wA0W.A07(quantityString);
        c1083656wA0W.A04 = new C22959AuW(11, pauseDurationController, c2jgA00, this);
        InterfaceC163557ke interfaceC163557keA0W = AbstractC22353AkE.A0W(c1083656wA0W);
        ImmutableList.Builder builder = dbbA00.A03;
        builder.add((Object) interfaceC163557keA0W);
        C1083656w c1083656wA0W2 = AbstractC22355AkG.A0W(migColorScheme2);
        c1083656wA0W2.A01();
        AbstractC22354AkF.A1U(c1083656wA0W2, c2h4A0V, 2132030117);
        String strA08 = ((PausedReasonData) c2jgA002.A00()).A01;
        if (AbstractC18130li.A0Q(strA08)) {
            strA08 = AbstractC480029j.A08(c2h4A0V, 2132030115);
        }
        c1083656wA0W2.A07(strA08);
        c1083656wA0W2.A04 = new C22959AuW(12, c2jgA002, pauseReasonController, this);
        AbstractC22358AkJ.A1N(c1083656wA0W2, builder);
        c2h4A0V.A00(dbbA00.A0A());
        String strA082 = AbstractC480029j.A08(c2h4A0V, 2132030105);
        return AbstractC165617oR.A0H(new C25098BqR(null, c29v, DSI.A01(this, 46), EnumC94054aj.A02, this.A07, strA082, "", null, null, true), c41681s6, c2h4A0V);
    }
}
