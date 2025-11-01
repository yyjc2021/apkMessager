package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.xplat.modelmanager.versionfetcher.ARDRemoteModelVersionFetcher;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.tigon.tigonhuc.HucClient;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.BitSet;
import java.util.Calendar;
import redex.C$StoreFenceHelper;

/* renamed from: X.Exz */
/* loaded from: classes7.dex */
public final class C32039Exz extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C33802Fvx A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C34085G3y A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A06;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A07;

    public C32039Exz() {
        super("MeetingPlanComponent");
    }

    public static void A05(C41681s6 c41681s6) {
        if (c41681s6.A02 != null) {
            c41681s6.A0S(new C52122Sr(C18N.A1Z(), 3), "updateState:MeetingPlanComponent.showLoadingSpinner");
        }
    }

    @Override // p000X.AbstractC63432tz
    public void A0T(C41681s6 c41681s6) {
        String str = this.A06;
        C24750yX.A0G(str, 2);
        C34192GBv c34192GBv = (C34192GBv) AbstractC272018e.A05(100074);
        c34192GBv.A01(str, "door_exchange_time_field");
        c34192GBv.A01(str, "door_exchange_location_text_field");
        c34192GBv.A01(str, "door_exchange_notes_text_view");
        c34192GBv.A01(str, "door_exchange_submit_button");
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0a() {
        return true;
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        C41681s6 c41681s6;
        MigColorScheme migColorScheme;
        C273418w c273418wA0O;
        C41681s6 c41681s62;
        C52122Sr c52122SrA0W;
        String str;
        switch (c89744Gn.A01) {
            case -1048037474:
                C1GB.A04(c89744Gn, obj);
                break;
            case -821066400:
                c41681s62 = c89744Gn.A00.A00;
                String str2 = ((C27484Cvt) obj).A01;
                boolean zA0Q = C24750yX.A0Q(0, c41681s62, str2);
                if (c41681s62.A02 != null) {
                    c52122SrA0W = AbstractC165627oS.A0W(str2, zA0Q ? 1 : 0);
                    str = "updateState:MeetingPlanComponent.updateLocation";
                    c41681s62.A0S(c52122SrA0W, str);
                    break;
                }
                break;
            case -519914011:
                C1GF c1gf = c89744Gn.A00;
                C4AQ c4aq = c1gf.A01;
                c41681s6 = c1gf.A00;
                Object obj2 = c89744Gn.A03[0];
                C32039Exz c32039Exz = (C32039Exz) c4aq;
                C32087Eyl c32087Eyl = (C32087Eyl) AbstractC165617oR.A0K(c41681s6);
                FbUserSession fbUserSession = c32039Exz.A00;
                migColorScheme = c32039Exz.A03;
                String str3 = c32039Exz.A06;
                C34085G3y c34085G3y = c32087Eyl.A00;
                AbstractC22363AkO.A1U(fbUserSession, migColorScheme, str3, obj2);
                C24750yX.A0G(c34085G3y, 5);
                C271918d c271918dA0Q = AbstractC22358AkJ.A0Q(c41681s6, 98784);
                C34192GBv c34192GBv = (C34192GBv) AbstractC272018e.A05(100074);
                c273418wA0O = AbstractC22354AkF.A0O();
                c34192GBv.A00(str3, "door_exchange_submit_button");
                long timeInMillis = Calendar.getInstance().getTimeInMillis();
                long j = 2592000000L + timeInMillis;
                long j2 = c34085G3y.A00;
                if (j2 > timeInMillis && j2 < j) {
                    A05(c41681s6);
                    int iA07 = (int) AbstractC93734aB.A07(j2);
                    C32886Fe0 c32886Fe0 = (C32886Fe0) c271918dA0Q.get();
                    String str4 = c34085G3y.A03;
                    String str5 = c34085G3y.A04;
                    String str6 = c34085G3y.A02;
                    Gm4 gm4 = new Gm4(2, fbUserSession, c273418wA0O, c41681s6, obj2, migColorScheme);
                    C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, str4, "marketplace_meeting_plan_id");
                    C06T.A00(c06tA0Q, Integer.valueOf(iA07), "meeting_time");
                    C06T.A00(c06tA0Q, str5, "location_name");
                    GraphQlQueryParamSet graphQlQueryParamSetA0E = AbstractC93744aC.A0E(c06tA0Q, str6, "notes");
                    GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0E, "input");
                    C99824lL c99824lLA02 = C99824lL.A02(graphQlQueryParamSetA0E, new C84803wu(C31082Egl.class, "UpdateMarketplaceMeetingPlanMutation", null, "input", "fbandroid", -1319287824, 384, 2941294866L, 2941294866L, false, true));
                    C273418w.A0G(c32886Fe0.A02);
                    ListenableFuture listenableFutureA0p = ECI.A0p(C1O9.A02(fbUserSession), c99824lLA02, 4235075889840483L);
                    C1E6.A0C(c32886Fe0.A00, EDM.A00(gm4, 32), listenableFutureA0p);
                    break;
                }
                C273418w.A0G(c273418wA0O);
                C23061AwO c23061AwO = new C23061AwO(C41681s6.A00(c41681s6), migColorScheme);
                c23061AwO.A0P(c41681s6.A0P(2132025464));
                c23061AwO.A0J(c41681s6.A0P(2132025463));
                c23061AwO.A0G(null, c41681s6.A0P(2132025462));
                AbstractC22355AkG.A17(c23061AwO);
                break;
            case 22340470:
                c41681s62 = c89744Gn.A00.A00;
                long j3 = ((C33803Fvy) obj).A00;
                C24750yX.A0G(c41681s62, 0);
                if (c41681s62.A02 != null) {
                    c52122SrA0W = AbstractC165627oS.A0W(Long.valueOf(j3), 0);
                    str = "updateState:MeetingPlanComponent.updateTimeSelected";
                    c41681s62.A0S(c52122SrA0W, str);
                    break;
                }
                break;
            case 79320454:
                C1GF c1gf2 = c89744Gn.A00;
                C4AQ c4aq2 = c1gf2.A01;
                c41681s6 = c1gf2.A00;
                Object obj3 = c89744Gn.A03[0];
                C32039Exz c32039Exz2 = (C32039Exz) c4aq2;
                C32087Eyl c32087Eyl2 = (C32087Eyl) AbstractC165617oR.A0K(c41681s6);
                FbUserSession fbUserSession2 = c32039Exz2.A00;
                migColorScheme = c32039Exz2.A03;
                String str7 = c32039Exz2.A04;
                String str8 = c32039Exz2.A06;
                C34085G3y c34085G3y2 = c32087Eyl2.A00;
                C24750yX.A0G(fbUserSession2, 1);
                AbstractC22363AkO.A1V(migColorScheme, str7, str8, obj3, c34085G3y2);
                C271918d c271918dA0Q2 = AbstractC22358AkJ.A0Q(c41681s6, 98784);
                C34192GBv c34192GBv2 = (C34192GBv) AbstractC272018e.A05(100074);
                c273418wA0O = AbstractC22354AkF.A0O();
                c34192GBv2.A00(str8, "door_exchange_submit_button");
                long timeInMillis2 = Calendar.getInstance().getTimeInMillis();
                long j4 = 2592000000L + timeInMillis2;
                long j5 = c34085G3y2.A00;
                if (j5 > timeInMillis2 && j5 < j4) {
                    A05(c41681s6);
                    int iA072 = (int) AbstractC93734aB.A07(j5);
                    C32886Fe0 c32886Fe02 = (C32886Fe0) c271918dA0Q2.get();
                    String str9 = c34085G3y2.A04;
                    String str10 = c34085G3y2.A02;
                    Gm4 gm42 = new Gm4(1, fbUserSession2, c273418wA0O, c41681s6, obj3, migColorScheme);
                    C06T c06tA0Q2 = AbstractC93734aB.A0Q(GraphQlCallInput.A02, Integer.valueOf(iA072), "meeting_time");
                    C06T.A00(c06tA0Q2, str9, "location_name");
                    C06T.A00(c06tA0Q2, str10, "notes");
                    C06T.A00(c06tA0Q2, str8, "thread_id");
                    C06T.A00(c06tA0Q2, str7, "recipient_id");
                    C06T.A00(c06tA0Q2, "Meeting Plan", "title");
                    GraphQlQueryParamSet graphQlQueryParamSetA0E2 = AbstractC93744aC.A0E(c06tA0Q2, Integer.valueOf(ARDRemoteModelVersionFetcher.REQUEST_CACHE_TTL_SECONDS), "seconds_to_notify_before");
                    GraphQlQueryParamSet.A00(c06tA0Q2, graphQlQueryParamSetA0E2, "input");
                    C99824lL c99824lLA022 = C99824lL.A02(graphQlQueryParamSetA0E2, new C84803wu(C31080Egj.class, "CreateMarketplaceMeetingPlanMutation", null, "input", "fbandroid", 1584799464, 384, 1361520883L, 1361520883L, false, true));
                    C273418w.A0G(c32886Fe02.A02);
                    ListenableFuture listenableFutureA0p2 = ECI.A0p(C1O9.A02(fbUserSession2), c99824lLA022, 4235075889840483L);
                    C1E6.A0C(c32886Fe02.A00, EDM.A00(gm42, 30), listenableFutureA0p2);
                    break;
                }
                C273418w.A0G(c273418wA0O);
                C23061AwO c23061AwO2 = new C23061AwO(C41681s6.A00(c41681s6), migColorScheme);
                c23061AwO2.A0P(c41681s6.A0P(2132025464));
                c23061AwO2.A0J(c41681s6.A0P(2132025463));
                c23061AwO2.A0G(null, c41681s6.A0P(2132025462));
                AbstractC22355AkG.A17(c23061AwO2);
                break;
            case 445242564:
                c41681s62 = c89744Gn.A00.A00;
                String str11 = ((C27484Cvt) obj).A01;
                C18O.A1K(c41681s62, 0, str11);
                if (c41681s62.A02 != null) {
                    c52122SrA0W = new C52122Sr(new Object[]{str11}, 2);
                    str = "updateState:MeetingPlanComponent.updateExtraNotes";
                    c41681s62.A0S(c52122SrA0W, str);
                    break;
                }
                break;
            case 1670328522:
                C1GF c1gf3 = c89744Gn.A00;
                C4AQ c4aq3 = c1gf3.A01;
                C41681s6 c41681s63 = c1gf3.A00;
                C33802Fvx c33802Fvx = (C33802Fvx) c89744Gn.A03[0];
                C32039Exz c32039Exz3 = (C32039Exz) c4aq3;
                C32087Eyl c32087Eyl3 = (C32087Eyl) AbstractC165617oR.A0K(c41681s63);
                FbUserSession fbUserSession3 = c32039Exz3.A00;
                MigColorScheme migColorScheme2 = c32039Exz3.A03;
                String str12 = c32039Exz3.A06;
                C34085G3y c34085G3y3 = c32087Eyl3.A00;
                AbstractC22363AkO.A1U(fbUserSession3, migColorScheme2, str12, c33802Fvx);
                C24750yX.A0G(c34085G3y3, 5);
                Context contextA00 = C41681s6.A00(c41681s63);
                C273418w c273418wA01 = C273318u.A01(contextA00, 98784);
                C34192GBv c34192GBv3 = (C34192GBv) AbstractC272018e.A05(100074);
                C93784aG c93784aGA0l = AbstractC22358AkJ.A0l();
                c34192GBv3.A00(str12, "door_exchange_delete_button");
                C23061AwO c23061AwO3 = new C23061AwO(contextA00, migColorScheme2);
                c23061AwO3.A0P(c41681s63.A0P(2132025468));
                c23061AwO3.A0J(c41681s63.A0P(2132025466));
                c23061AwO3.A0D(new DialogInterfaceOnClickListenerC34453GTi(fbUserSession3, c273418wA01, c41681s63, c33802Fvx, c34085G3y3, c93784aGA0l, migColorScheme2), 2132025467);
                c23061AwO3.A0B(null, 2132025465);
                AbstractC22355AkG.A17(c23061AwO3);
                break;
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        AnonymousClass277 anonymousClass277;
        C2H9 c2h9A2N;
        C1GB c1gbA0X;
        C1GB c1gbA2N;
        C26T c26t;
        C32087Eyl c32087Eyl = (C32087Eyl) AbstractC165617oR.A0K(c41681s6);
        FbUserSession fbUserSession = this.A00;
        C33802Fvx c33802Fvx = this.A01;
        String str = this.A04;
        String str2 = this.A05;
        String str3 = this.A06;
        boolean z = this.A07;
        MigColorScheme migColorScheme = this.A03;
        C34085G3y c34085G3y = c32087Eyl.A00;
        boolean z2 = c32087Eyl.A01;
        C18Q.A0W(fbUserSession, c33802Fvx, str);
        AbstractC22361AkM.A0z(5, str3, migColorScheme, c34085G3y);
        if (z2) {
            AnonymousClass273 anonymousClass273A00 = AbstractC474926y.A00(c41681s6);
            C1071951t c1071951tA05 = C1071851s.A05(c41681s6, 0);
            c1071951tA05.A1J(100);
            c1071951tA05.A19(100);
            c1071951tA05.A1q(AnonymousClass277.LEFT);
            c1071951tA05.A1q(AnonymousClass277.RIGHT);
            c1071951tA05.A0D();
            anonymousClass273A00.A2P(c1071951tA05.A01);
            anonymousClass277 = AnonymousClass277.TOP;
            anonymousClass273A00.A1q(anonymousClass277);
            anonymousClass273A00.A1q(AnonymousClass277.BOTTOM);
            c1gbA0X = anonymousClass273A00.A00;
        } else {
            C26u c26uA01 = C26D.A01(c41681s6, null, 0);
            EnumC45451zD enumC45451zD = EnumC45451zD.A03;
            c26uA01.A0z(AbstractC165607oQ.A02(enumC45451zD));
            C2HE c2heA05 = C2H9.A05(c41681s6, 0);
            c2heA05.A2h(2132025250);
            c2heA05.A2U();
            c2heA05.A2c();
            EnumC45451zD enumC45451zD2 = EnumC45451zD.A04;
            AbstractC165617oR.A1G(c2heA05, enumC45451zD2);
            c2heA05.A2p(migColorScheme);
            AbstractC165607oQ.A1L(c26uA01, c2heA05);
            AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
            IU8 iu8 = new IU8();
            C31817Ets c31817Ets = new C31817Ets(iu8, c41681s6, 0, 0);
            c31817Ets.A03 = new String[]{"colorScheme", "fbUserSession", "selectedTimeInMillis", "threadId"};
            BitSet bitSetA1D = AbstractC93734aB.A1D(4);
            c31817Ets.A02 = bitSetA1D;
            c31817Ets.A01 = iu8;
            c31817Ets.A00 = c41681s6;
            bitSetA1D.clear();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            iu8.A01 = fbUserSession;
            bitSetA1D.set(1);
            iu8.A00 = c34085G3y.A00;
            bitSetA1D.set(2);
            C89744Gn c89744GnA0E = c41681s6.A0E(C32039Exz.class, "MeetingPlanComponent", 22340470);
            IU8 iu82 = c31817Ets.A01;
            iu82.A02 = c89744GnA0E;
            iu82.A04 = str3;
            BitSet bitSet = c31817Ets.A02;
            bitSet.set(3);
            iu82.A03 = migColorScheme;
            bitSet.set(0);
            AbstractC88894Cm.A05(bitSet, c31817Ets.A03, 4);
            c31817Ets.A0D();
            anonymousClass273A01.A2P(c31817Ets.A01);
            AbstractC165617oR.A1F(anonymousClass273A01, enumC45451zD2);
            EnumC45451zD enumC45451zD3 = EnumC45451zD.A05;
            anonymousClass273A01.A0w(AbstractC165607oQ.A02(enumC45451zD3));
            AbstractC165607oQ.A1K(c26uA01, anonymousClass273A01);
            C26u c26uA012 = C26D.A01(c41681s6, null, 0);
            C24072BZt c24072BZtA05 = C25503Bxf.A05(c41681s6);
            c24072BZtA05.A01.A0M = c34085G3y.A04;
            c24072BZtA05.A2P(2132025460);
            c24072BZtA05.A2R(c41681s6.A0E(C32039Exz.class, "MeetingPlanComponent", -821066400));
            anonymousClass277 = AnonymousClass277.TOP;
            AbstractC165617oR.A1J(c24072BZtA05, enumC45451zD2, anonymousClass277);
            c24072BZtA05.A2S(migColorScheme);
            c26uA012.A2O(c24072BZtA05);
            if (str2 == null || str2.length() == 0) {
                c2h9A2N = null;
            } else {
                C2HE c2heA052 = C2H9.A05(c41681s6, 0);
                c2heA052.A2q(AbstractC165617oR.A0u(c41681s6, str2, 2132025461));
                c2heA052.A2V();
                c2heA052.A2W();
                c2heA052.A0w(AbstractC165607oQ.A02(enumC45451zD));
                AbstractC165617oR.A1J(c2heA052, enumC45451zD3, anonymousClass277);
                c2heA052.A2p(migColorScheme);
                c2h9A2N = c2heA052.A2N();
            }
            AbstractC22355AkG.A1C(c26uA012, c26uA01, c2h9A2N);
            C24073BZu c24073BZuA05 = C25502Bxe.A05(c41681s6);
            c24073BZuA05.A2U(fbUserSession);
            c24073BZuA05.A2Y(c34085G3y.A02);
            c24073BZuA05.A01.A0M = ((AbstractC88894Cm) c24073BZuA05).A02.A0C(2132025456);
            c24073BZuA05.A02.set(2);
            c24073BZuA05.A2b(true);
            c24073BZuA05.A2P(HucClient.BODY_UPLOAD_TIMEOUT_SECONDS);
            c24073BZuA05.A2V(c41681s6.A0E(C32039Exz.class, "MeetingPlanComponent", 445242564));
            c24073BZuA05.A2X(migColorScheme);
            AbstractC165617oR.A1J(c24073BZuA05, enumC45451zD, anonymousClass277);
            c1gbA0X = AbstractC165607oQ.A0X(c26uA01, c24073BZuA05.A2N());
        }
        C26u c26uA013 = C26D.A01(c41681s6, null, 0);
        AbstractC22353AkE.A1G(c26uA013, migColorScheme);
        int i = 2132025226;
        FLM flm = c34085G3y.A01;
        if (flm == FLM.A04) {
            i = 2132025270;
        } else if (flm == FLM.A03) {
            i = 2132025229;
        }
        C93934aX c93934aXA0X = AbstractC22355AkG.A0X(c41681s6, false);
        c93934aXA0X.A2T(migColorScheme);
        c93934aXA0X.A2S(i);
        c93934aXA0X.A2a(false);
        c93934aXA0X.A2V(GwU.A00(c33802Fvx, 19));
        c93934aXA0X.A2T(migColorScheme);
        c26uA013.A2P(c93934aXA0X.A2N());
        c26uA013.A2P(c1gbA0X);
        if (z2) {
            c26t = null;
        } else {
            if (z) {
                AnonymousClass273 anonymousClass273A012 = AbstractC474926y.A01(c41681s6, null);
                C22765ArH c22765ArHA05 = C22766ArI.A05(c41681s6);
                c22765ArHA05.A2T(c41681s6.A0P(2132025469));
                c22765ArHA05.A0J();
                c22765ArHA05.A1a(c41681s6.A0G(C32039Exz.class, "MeetingPlanComponent", new Object[]{c33802Fvx}, 1670328522));
                c22765ArHA05.A2R(migColorScheme);
                anonymousClass273A012.A2P(c22765ArHA05.A2N());
                C24067BZo c24067BZoA05 = C25457Bwv.A05(c41681s6);
                c24067BZoA05.A2T(c41681s6.A0P(2132025471));
                AbstractC165617oR.A1J(c24067BZoA05, EnumC45451zD.A05, AnonymousClass277.LEFT);
                c24067BZoA05.A0J();
                c24067BZoA05.A1a(c41681s6.A0G(C32039Exz.class, "MeetingPlanComponent", new Object[]{c33802Fvx}, -519914011));
                c24067BZoA05.A2R(migColorScheme);
                anonymousClass273A012.A2P(c24067BZoA05.A2N());
                c1gbA2N = anonymousClass273A012.A00;
            } else {
                C24067BZo c24067BZoA052 = C25457Bwv.A05(c41681s6);
                c24067BZoA052.A2T(c41681s6.A0P(2132025470));
                c24067BZoA052.A1a(c41681s6.A0G(C32039Exz.class, "MeetingPlanComponent", new Object[]{c33802Fvx}, 79320454));
                c24067BZoA052.A2R(migColorScheme);
                c1gbA2N = c24067BZoA052.A2N();
                C24750yX.A0C(c1gbA2N);
            }
            C26u c26uA014 = C26D.A01(c41681s6, null, 0);
            C26u c26uA015 = C26D.A01(c41681s6, null, 0);
            c26uA015.A2P(c1gbA2N);
            AbstractC165617oR.A1H(c26uA015, EnumC45451zD.A03);
            AbstractC165617oR.A1F(c26uA015, EnumC45451zD.A05);
            c26uA014.A2P(c26uA015.A00);
            c26uA014.A1q(anonymousClass277);
            c26t = c26uA014.A00;
        }
        return AbstractC165607oQ.A0X(c26uA013, c26t);
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C32087Eyl();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        C32087Eyl c32087Eyl = (C32087Eyl) abstractC64162vT;
        C34085G3y c34085G3y = this.A02;
        C24750yX.A0G(c34085G3y, 3);
        c32087Eyl.A00 = new C34085G3y(new C34335GIr(c34085G3y));
        c32087Eyl.A01 = false;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A03, this.A00, this.A02, Boolean.valueOf(this.A07), this.A01, this.A04, this.A05, this.A06};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}
