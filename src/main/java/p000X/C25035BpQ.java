package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.pausechat.fragment.PauseReasonController;
import com.facebook.messaging.communitymessaging.pausechat.fragment.PausedReasonData;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.BpQ */
/* loaded from: classes6.dex */
public final class C25035BpQ extends C1H4 {
    public static final List A06 = AbstractC16250gj.A1H(2132030114, 2132030116, 2132030113, 2132030118, 2132030112);
    public FbUserSession A00;
    public PauseReasonController A01;
    public PausedReasonData A02;
    public MigColorScheme A03;
    public Function0 A04;
    public Function1 A05;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, C22592AoB.A00(this, 36));
        Map map = (Map) C2J4.A00(c479229a, C22408Al8.A08(c479229a, this, 38), new Object[]{A06});
        Function1 function1A01 = AbstractC76923hg.A01(c479229a, new C22732Aqe(23, map, this, c2jgA00));
        C29Y c29y = C29X.A02;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(C0RG.A0Y, 40.0f, 0));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        FbUserSession fbUserSession = this.A00;
        C41681s6 c41681s62 = c2h4A0V.A00;
        C93934aX c93934aXA05 = C93914aV.A05(c41681s62);
        c93934aXA05.A2T(this.A03);
        AbstractC22354AkF.A1W(c93934aXA05, c2h4A0V, 2132030111);
        c93934aXA05.A2P();
        c93934aXA05.A2V(new DSZ(this, c2jgA00, 5));
        c93934aXA05.A2a(false);
        c93934aXA05.A2Z(false);
        AbstractC22355AkG.A1L(c2h4A0V, c93934aXA05);
        EnumC45451zD enumC45451zD = EnumC45451zD.A06;
        long jA05 = C18O.A05(enumC45451zD);
        Integer num = C0RG.A06;
        C29X c29xA0I = AbstractC22363AkO.A0I(C61682qx.A00(null, num, 0, jA05), EnumC45451zD.A03, 0);
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C2HE c2heA0p = AbstractC165607oQ.A0p(c2h4A0V2, 0);
        AbstractC22358AkJ.A1P(c2heA0p, AbstractC480029j.A08(c2h4A0V2, 2132030110));
        c2heA0p.A2p(this.A03);
        AbstractC22361AkM.A1E(c41681s62, c2h4A0V2, c2h4A0V, c29xA0I, c2heA0p);
        String str = ((PausedReasonData) c2jgA00.A00()).A00.value;
        C29X c29xA0c = AbstractC22362AkN.A0c(null, enumC45451zD, num, 0);
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s62);
        MigColorScheme migColorScheme = this.A03;
        Set setA13 = C18N.A13(str);
        AbstractC93764aE.A0j(1, fbUserSession, migColorScheme, map);
        C24750yX.A0G(function1A01, 5);
        C24700Bk1 c24700Bk1 = new C24700Bk1();
        c24700Bk1.A00 = fbUserSession;
        c24700Bk1.A01 = migColorScheme;
        c24700Bk1.A02 = map;
        c24700Bk1.A03 = setA13;
        c24700Bk1.A04 = function1A01;
        c24700Bk1.A06 = true;
        c24700Bk1.A05 = false;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC165627oS.A1I(c24700Bk1, c41681s62, c2h4A0V3, c2h4A0V, c29xA0c);
        return C2H5.A0F(c41681s6, c2h4A0V, c29xA0d);
    }
}
