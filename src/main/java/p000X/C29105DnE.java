package p000X;

import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.communitymessaging.block.plugins.core.graphqlthreadmemberdata.CommunityBlockThreadMemberGraphQLDataSource;
import com.facebook.messaging.communitymessaging.plugins.channellist.threaditemcta.CommunityChannelThreadItemCTA;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import kotlin.jvm.functions.Function0;

/* renamed from: X.DnE */
/* loaded from: classes6.dex */
public final class C29105DnE extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f1487$t;
    public final long A00;
    public final Object A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29105DnE(Object obj, long j, int i) {
        super(0);
        this.f1487$t = i;
        this.A01 = obj;
        this.A00 = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        InterfaceC12540aG interfaceC12540aGA00;
        long j;
        String str;
        String str2;
        boolean z;
        InterfaceExecutorC879147r interfaceExecutorC879147rARm;
        MailboxFutureImpl mailboxFutureImplA04;
        MailboxCallback c22570Anp;
        switch (this.f1487$t) {
            case 0:
                S7F s7fA0j = ((C56444S6t) this.A01).A06.A04.A0a.A09.A0j();
                C24750yX.A0F(s7fA0j);
                s7fA0j.Bju(this.A00);
                return C0Es.A00;
            case 1:
                return Integer.valueOf(C49502Gb.A01(this.A00) - AbstractC22356AkH.A02((C479229a) this.A01, AbstractC165627oS.A0D()));
            case 2:
                long j2 = this.A00;
                return Integer.valueOf(((double) (((float) C49502Gb.A00(j2)) / ((float) C49502Gb.A01(j2)))) >= 1.5d ? 3 : 2);
            case 3:
                interfaceC12540aGA00 = C183598kV.A00((C183598kV) this.A01);
                j = this.A00;
                str = "not_applicable";
                str2 = "catalog_home_entry_point_thread_nav_bar_button";
                AbstractC202279ig.A00(interfaceC12540aGA00, str, "impression", str2, j);
                return C0Es.A00;
            case 4:
                interfaceC12540aGA00 = C183598kV.A00((C183598kV) this.A01);
                j = this.A00;
                str = "not_applicable";
                str2 = "pn_cart_action_pill";
                AbstractC202279ig.A00(interfaceC12540aGA00, str, "impression", str2, j);
                return C0Es.A00;
            case 5:
                interfaceC12540aGA00 = C183598kV.A00((C183598kV) this.A01);
                j = this.A00;
                str = "not_applicable";
                str2 = "pn_catalog_action_pill";
                AbstractC202279ig.A00(interfaceC12540aGA00, str, "impression", str2, j);
                return C0Es.A00;
            case 6:
                C26079CQw c26079CQw = (C26079CQw) this.A01;
                MailboxFeature mailboxFeatureA0Z = AbstractC22357AkI.A0Z(c26079CQw.A00);
                long j3 = this.A00;
                InterfaceExecutorC879147r interfaceExecutorC879147rARm2 = mailboxFeatureA0Z.mMailboxApiHandleMetaProvider.ARm(0);
                MailboxFutureImpl mailboxFutureImplA042 = AbstractC62092re.A04(interfaceExecutorC879147rARm2);
                C18P.A1A(mailboxFutureImplA042, interfaceExecutorC879147rARm2, new C28276DSw(3, j3, mailboxFeatureA0Z, mailboxFutureImplA042), false);
                C52742Wq c52742Wq = (C52742Wq) C273418w.A0D(c26079CQw.A00);
                z = false;
                interfaceExecutorC879147rARm = c52742Wq.mMailboxApiHandleMetaProvider.ARm(0);
                mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
                c22570Anp = new C22570Anp(14, c52742Wq, new CBX(c52742Wq, interfaceExecutorC879147rARm), mailboxFutureImplA04);
                C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm, c22570Anp, z);
                return mailboxFutureImplA04;
            case 7:
                GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                graphQlQueryParamSetA0U.A06("threadFbid", C18O.A0g(((CommunityBlockThreadMemberGraphQLDataSource) this.A01).A09));
                C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C23487BAe.class, null, "CMBlockThreadParticipantsQuery", null, "fbandroid", null, -1437017536, 0, 3008032375L, 3008032375L, false, true));
                c84793wtA0F.A0B(this.A00 * 60);
                c84793wtA0F.A0C(14400L);
                c84793wtA0F.A0N.A0F = true;
                return c84793wtA0F;
            case 8:
                CommunityChannelThreadItemCTA communityChannelThreadItemCTA = (CommunityChannelThreadItemCTA) this.A01;
                ((C27838D8y) C273418w.A0D(communityChannelThreadItemCTA.A04)).A03(communityChannelThreadItemCTA.A07, communityChannelThreadItemCTA.A08, EnumC28021Bz.A0d, null, this.A00);
                return C0Es.A00;
            case 9:
                CB8 cb8 = (CB8) this.A01;
                long j4 = this.A00;
                z = false;
                interfaceExecutorC879147rARm = cb8.mMailboxApiHandleMetaProvider.ARm(0);
                mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
                c22570Anp = new DT2(8, j4, new C25748CBm(interfaceExecutorC879147rARm, cb8), cb8, mailboxFutureImplA04);
                C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm, c22570Anp, z);
                return mailboxFutureImplA04;
            case 10:
                CAi cAi = (CAi) this.A01;
                long j5 = this.A00;
                z = false;
                interfaceExecutorC879147rARm = cAi.mMailboxApiHandleMetaProvider.ARm(0);
                mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
                c22570Anp = new DT2(0, j5, new CBT(cAi, interfaceExecutorC879147rARm), cAi, mailboxFutureImplA04);
                C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm, c22570Anp, z);
                return mailboxFutureImplA04;
            case 11:
                C52742Wq c52742Wq2 = (C52742Wq) C273418w.A0D(((CT1) this.A01).A01);
                Long lValueOf = Long.valueOf(this.A00);
                z = false;
                interfaceExecutorC879147rARm = c52742Wq2.mMailboxApiHandleMetaProvider.ARm(0);
                mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
                c22570Anp = new DT4(1, lValueOf, mailboxFutureImplA04, c52742Wq2, new CBY(c52742Wq2, interfaceExecutorC879147rARm));
                C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm, c22570Anp, z);
                return mailboxFutureImplA04;
            case 12:
                return Float.valueOf(AbstractC480329m.A01((C479229a) this.A01).A00(C49502Gb.A00(this.A00)));
            case 13:
                C479229a c479229a = (C479229a) this.A01;
                return Integer.valueOf(((C18O.A08(AbstractC480329m.A00(c479229a)).widthPixels / 4) - AbstractC165617oR.A02(c479229a, this.A00)) - AbstractC165637oT.A05(c479229a, 24.0d));
            case 14:
                C479229a c479229a2 = (C479229a) this.A01;
                int iA03 = AbstractC42038JuL.A03(c479229a2, EnumC40033Iyx.A2E, null);
                Integer numValueOf = Integer.valueOf(iA03);
                long jDoubleToRawLongBits = Double.doubleToRawLongBits(1.5d);
                long j6 = this.A00;
                C1287564u c1287564uA0K = AbstractC22356AkH.A0K(c479229a2.A06, 0);
                AnonymousClass277 anonymousClass277 = AnonymousClass277.ALL;
                AbstractC22355AkG.A1B(c1287564uA0K, AbstractC22359AkK.A0o(c1287564uA0K, c479229a2, anonymousClass277, numValueOf, iA03), anonymousClass277, jDoubleToRawLongBits);
                c1287564uA0K.A04(AbstractC165617oR.A02(c479229a2, j6));
                return c1287564uA0K.A01();
            default:
                return Float.valueOf(AbstractC22358AkJ.A01((C479229a) this.A01, this.A00));
        }
    }
}
