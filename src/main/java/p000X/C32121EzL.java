package p000X;

import android.text.TextUtils;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.analytics.ttrc.surface.sharing.event.OnRecentSectionDataRendered;
import com.facebook.messaging.analytics.ttrc.surface.sharing.event.OnSuggestedSectionDataRendered;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.sharing.broadcastflow.logging.BroadcastFlowMnetItem;
import com.facebook.messaging.sharing.broadcastflow.model.BroadcastFlowRealTimeFetchParam;
import com.facebook.messaging.sharing.broadcastflow.model.ContactShareModel;
import com.facebook.messaging.sharing.broadcastflow.model.LoadMoreState;
import com.facebook.messaging.sharing.broadcastflow.model.SendButtonStates;
import com.facebook.messaging.sharing.broadcastflow.model.SendState;
import com.facebook.messaging.wellbeing.harmfulcontent.forward.ratelimit.common.data.ForwardRateLimitInfo;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.BitSet;
import java.util.HashSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.EzL, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32121EzL extends AbstractC874845h {

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public View A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A03;
    public C89744Gn A04;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public ThreadKey A05;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C33916Fy5 A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C33923FyC A07;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public GIZ A08;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public GQT A09;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C33932FyL A0A;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public EnumC32454FKw A0B;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public SendButtonStates A0C;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C35465Gsm A0D;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public HPR A0E;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C32942Ffc A0F;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C34429GRe A0G;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A0H;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Boolean A0I;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A0J;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A0K;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A0L;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0M;
    public static final C273418w A0P = ECG.A0L();
    public static final C273418w A0O = C273518x.A00(99348);
    public static final C273418w A0N = C273518x.A00(99835);

    public C32121EzL() {
        super("BroadcastFlowSuggestedSectionComponent");
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x026d  */
    @Override // p000X.AbstractC90174Ip
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A0Q(C89744Gn c89744Gn, Object obj) throws NumberFormatException {
        boolean zA00;
        String strA00;
        String str;
        String str2;
        String str3;
        String str4;
        C31863Eug c31863EugA05;
        Long lA01;
        BroadcastFlowMnetItem broadcastFlowMnetItem;
        Long lA012;
        C1GB c1gbA2N;
        C1GB c1gb;
        Long lA013;
        Long lA014;
        int iA04;
        int i = c89744Gn.A01;
        if (i == -680621655) {
            C82803sj c82803sj = (C82803sj) obj;
            C34223GDg c34223GDg = (C34223GDg) c82803sj.A01;
            C34223GDg c34223GDg2 = (C34223GDg) c82803sj.A00;
            C18P.A1I(c34223GDg, c34223GDg2);
            zA00 = c34223GDg.A00(c34223GDg2);
        } else {
            if (i == 239257522) {
                C1GF c1gf = c89744Gn.A00;
                C4AQ c4aq = c1gf.A01;
                C44101wk c44101wk = (C44101wk) c1gf.A00;
                C34223GDg c34223GDg3 = (C34223GDg) ((C2QO) obj).A01;
                int iA01 = AnonymousClass001.A01(c89744Gn.A03[0]);
                C32121EzL c32121EzL = (C32121EzL) c4aq;
                C35465Gsm c35465Gsm = c32121EzL.A0D;
                GQT gqt = c32121EzL.A09;
                String str5 = c32121EzL.A0K;
                View view = c32121EzL.A02;
                C34429GRe c34429GRe = c32121EzL.A0G;
                FbUserSession fbUserSession = c32121EzL.A03;
                EnumC32454FKw enumC32454FKw = c32121EzL.A0B;
                String str6 = c32121EzL.A0J;
                String str7 = c32121EzL.A0L;
                ThreadKey threadKey = c32121EzL.A05;
                HPR hpr = c32121EzL.A0E;
                C33923FyC c33923FyC = c32121EzL.A07;
                Boolean bool = c32121EzL.A0I;
                boolean zA1a = AbstractC22361AkM.A1a(c44101wk, c35465Gsm, gqt);
                AbstractC22363AkO.A0u(3, str5, view, c34429GRe, fbUserSession);
                C24750yX.A0G(c33923FyC, 12);
                C24750yX.A0G(c34223GDg3, 14);
                String str8 = ((FbUserSessionImpl) fbUserSession).A00;
                C32941FfZ c32941FfZ = (C32941FfZ) AbstractC22356AkH.A0m(c44101wk, 99967);
                AbstractC272018e.A05(66957);
                Long lA015 = null;
                C36571hz c36571hz = (C36571hz) C1C7.A02(null, fbUserSession, 16670);
                AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c44101wk, null);
                FO6 fo6 = (enumC32454FKw == EnumC32454FKw.SEARCH_LOADING || enumC32454FKw == EnumC32454FKw.SEARCH_LOADED) ? FO6.SEARCH_QUERY_STATE : enumC32454FKw == EnumC32454FKw.NULL_STATE ? FO6.SEARCH_NULL_STATE : FO6.LANDING_STATE;
                AbstractC272018e.A05(99305);
                HPQ hpq = c34223GDg3.A01;
                C24750yX.A0G(hpq, 0);
                boolean z = hpq instanceof GsP;
                if (z) {
                    User user = ((GsP) hpq).A06;
                    C24750yX.A0C(user);
                    strA00 = ECF.A0t(user).loggingName;
                } else if (hpq instanceof GsO) {
                    ThreadSummary threadSummary = ((GsO) hpq).A02;
                    C24750yX.A0C(threadSummary);
                    strA00 = C34272GFv.A00(fbUserSession, threadSummary);
                } else {
                    strA00 = hpq instanceof C35455GsZ ? "share_room_to_facebook" : hpq instanceof C35456Gsa ? "story" : hpq instanceof C35445GsN ? "header" : hpq instanceof C35443GsL ? "section_spacer" : XplatRemoteAsset.UNKNOWN;
                }
                G6C g6c = gqt.A00;
                boolean z2 = g6c.A0u;
                BroadcastFlowRealTimeFetchParam broadcastFlowRealTimeFetchParam = g6c.A0A;
                if (broadcastFlowRealTimeFetchParam != null) {
                    str = broadcastFlowRealTimeFetchParam.A05;
                    str2 = broadcastFlowRealTimeFetchParam.A04;
                    str3 = broadcastFlowRealTimeFetchParam.A01;
                    str4 = broadcastFlowRealTimeFetchParam.A00;
                } else {
                    str = null;
                    str2 = null;
                    str3 = null;
                    str4 = null;
                }
                String str9 = g6c.A0X;
                boolean z3 = false;
                if (z) {
                    GsP gsP = (GsP) hpq;
                    User user2 = gsP.A06;
                    C24750yX.A0C(user2);
                    InterfaceC78183kB interfaceC78183kBA0R = c36571hz.A0R(user2, C18N.A08(C1CO.A08(), 36594878004136457L), zA1a, zA1a);
                    C24750yX.A0C(interfaceC78183kBA0R);
                    HashSet hashSetA0x = AnonymousClass001.A0x();
                    int i2 = c34223GDg3.A00;
                    int i3 = i2 + iA01;
                    String str10 = c32941FfZ.A05;
                    String str11 = c35465Gsm.A0J.A05;
                    long jA0w = gsP.A02.A0w();
                    boolean zA0C = user2.A0C();
                    ImmutableMap.Builder builderA15 = ECF.A15();
                    builderA15.put(Long.valueOf(jA0w), zA0C ? EnumC1079154t.INSTAGRAM : EnumC1079154t.FACEBOOK);
                    ImmutableMap immutableMapA0R = AbstractC93744aC.A0R(builderA15);
                    String str12 = gsP.A07;
                    String str13 = c32941FfZ.A04.analyticsName;
                    C2N6.A07(str13, "shareSource");
                    String str14 = user2.A17;
                    String strA04 = C24750yX.A04(interfaceC78183kBA0R.BJY().name());
                    FOT fot = gsP.A01;
                    HashSet hashSetA0m = ECJ.A0m(fot, "rankSection", hashSetA0x, hashSetA0x);
                    String str15 = c34223GDg3.A05;
                    if (C34416GQh.A01(c35465Gsm)) {
                        String str16 = c35465Gsm.B0k().A0G.A08;
                        if (str16 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        lA013 = C2L7.A01(str16);
                    } else {
                        lA013 = null;
                    }
                    if (c35465Gsm.B0k().A0C != null) {
                        ContactShareModel contactShareModel = c35465Gsm.B0k().A0C;
                        C24750yX.A0F(contactShareModel);
                        lA014 = C2L7.A01(contactShareModel.A06);
                    } else {
                        lA014 = null;
                    }
                    if (hpq instanceof GsO) {
                        ThreadSummary threadSummary2 = ((GsO) hpq).A02;
                        C24750yX.A0C(threadSummary2);
                        iA04 = ECI.A04(AbstractC22352AkD.A0b(threadSummary2));
                    } else {
                        iA04 = 3;
                    }
                    broadcastFlowMnetItem = new BroadcastFlowMnetItem(fot, fo6, immutableMapA0R, Boolean.valueOf(z2), null, lA014, lA013, str, str5, str10, str6, str2, str11, str12, str3, str4, str15, str9, str13, str7, str14, strA00, strA04, hashSetA0m, i3, c32941FfZ.A00, i2, iA04, jA0w);
                    C32030Exq c32030Exq = new C32030Exq();
                    C31860Eud c31860Eud = new C31860Eud(c32030Exq, c44101wk, 0, 0);
                    c31860Eud.A03 = new String[]{"broadcastFlowEnvironment", "fbUserSession", "forwardLimitChecker", "mnetLoggingItem", "searchEnvironment", "sectionTag", "sendButtonState", "sendButtonStateEnvironment", "threadTileViewData", "userItem", "viewForMessageDisplay"};
                    BitSet bitSetA1D = AbstractC93734aB.A1D(11);
                    c31860Eud.A02 = bitSetA1D;
                    c31860Eud.A01 = c32030Exq;
                    c31860Eud.A00 = c44101wk;
                    bitSetA1D.clear();
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c32030Exq.A09 = c35465Gsm;
                    bitSetA1D.set(7);
                    c32030Exq.A08 = c35465Gsm;
                    bitSetA1D.set(4);
                    c32030Exq.A03 = gsP;
                    bitSetA1D.set(9);
                    c32030Exq.A05 = c34223GDg3.A03;
                    bitSetA1D.set(6);
                    C24750yX.A0F(str15);
                    C32030Exq c32030Exq2 = c31860Eud.A01;
                    c32030Exq2.A0D = str15;
                    BitSet bitSet = c31860Eud.A02;
                    bitSet.set(5);
                    c32030Exq2.A0B = c34223GDg3.A04;
                    c32030Exq2.A04 = enumC32454FKw;
                    c32030Exq2.A02 = broadcastFlowMnetItem;
                    bitSet.set(3);
                    c32030Exq2.A0C = interfaceC78183kBA0R;
                    bitSet.set(8);
                    c32030Exq2.A00 = view;
                    bitSet.set(10);
                    c32030Exq2.A0A = c34429GRe;
                    bitSet.set(2);
                    c31860Eud.A01.A0H = C34416GQh.A01(c35465Gsm);
                    if (c35465Gsm.B0k().A0p) {
                        boolean z4 = C24750yX.areEqual(str15, "hoisted_threads");
                        C32030Exq c32030Exq3 = c31860Eud.A01;
                        c32030Exq3.A0I = z4;
                        c32030Exq3.A0G = c34223GDg3.A06;
                        boolean z5 = c35465Gsm.B0k().A0i;
                        C32030Exq c32030Exq4 = c31860Eud.A01;
                        c32030Exq4.A0F = z5;
                        c32030Exq4.A06 = c35465Gsm;
                        BitSet bitSet2 = c31860Eud.A02;
                        bitSet2.set(0);
                        c32030Exq4.A07 = hpr;
                        c32030Exq4.A0E = str7;
                        c32030Exq4.A01 = fbUserSession;
                        bitSet2.set(zA1a ? 1 : 0);
                        AbstractC88894Cm.A05(bitSet2, c31860Eud.A03, 11);
                        c31860Eud.A0D();
                        c1gb = c31860Eud.A01;
                    }
                    return AbstractC22354AkF.A0d(anonymousClass273A01.A00, new C2Q5());
                }
                if (!(hpq instanceof GsO)) {
                    if (hpq instanceof C35445GsN) {
                        C32012ExY c32012ExY = new C32012ExY();
                        C31858Eub c31858Eub = new C31858Eub(c32012ExY, c44101wk, 0, 0);
                        String[] strArr = {"fbUserSession", "groupsEnvironment", "headerItem", "seeMoreListener"};
                        c31858Eub.A03 = strArr;
                        BitSet bitSetA1D2 = AbstractC93734aB.A1D(4);
                        c31858Eub.A02 = bitSetA1D2;
                        c31858Eub.A01 = c32012ExY;
                        c31858Eub.A00 = c44101wk;
                        bitSetA1D2.clear();
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c32012ExY.A00 = fbUserSession;
                        bitSetA1D2.set(0);
                        c32012ExY.A03 = c35465Gsm;
                        bitSetA1D2.set(zA1a ? 1 : 0);
                        c32012ExY.A02 = (C35445GsN) hpq;
                        bitSetA1D2.set(2);
                        c32012ExY.A04 = c34223GDg3.A04;
                        c32012ExY.A01 = c33923FyC;
                        AbstractC93744aC.A1G(c31858Eub, bitSetA1D2, strArr, 3, 4);
                        c1gbA2N = c31858Eub.A01;
                    } else {
                        if (hpq instanceof C35456Gsa) {
                            c31863EugA05 = C32045Ey5.A05(c44101wk);
                            C32045Ey5 c32045Ey5 = c31863EugA05.A01;
                            c32045Ey5.A00 = fbUserSession;
                            BitSet bitSet3 = c31863EugA05.A02;
                            bitSet3.set(2);
                            c32045Ey5.A04 = c35465Gsm;
                            bitSet3.set(0);
                            c32045Ey5.A03 = (InterfaceC36426HSg) hpq;
                            bitSet3.set(3);
                            c32045Ey5.A02 = c34223GDg3.A02;
                            bitSet3.set(zA1a ? 1 : 0);
                            c32045Ey5.A05 = c34223GDg3.A04;
                            if (C18N.A1X(ECG.A0d(68201), 36315932763367891L)) {
                                HashSet hashSetA0x2 = AnonymousClass001.A0x();
                                int i4 = c34223GDg3.A00;
                                int i5 = i4 + iA01;
                                String str17 = c32941FfZ.A05;
                                String str18 = c35465Gsm.A0J.A05;
                                ImmutableMap immutableMapA16 = ECF.A16(ECF.A15(), C18O.A0c(str8), EnumC1079154t.FACEBOOK);
                                String str19 = c32941FfZ.A04.analyticsName;
                                C2N6.A07(str19, "shareSource");
                                long j = Long.parseLong(str8);
                                FOT fot2 = FOT.A0N;
                                HashSet hashSetA0e = AbstractC93764aE.A0e("rankSection", hashSetA0x2, hashSetA0x2);
                                String str20 = c34223GDg3.A05;
                                if (C34416GQh.A01(c35465Gsm)) {
                                    String str21 = c35465Gsm.B0k().A0G.A08;
                                    if (str21 == null) {
                                        throw AnonymousClass001.A0P("Required value was null.");
                                    }
                                    lA01 = C2L7.A01(str21);
                                } else {
                                    lA01 = null;
                                }
                                if (c35465Gsm.B0k().A0C != null) {
                                    ContactShareModel contactShareModel2 = c35465Gsm.B0k().A0C;
                                    C24750yX.A0F(contactShareModel2);
                                    lA015 = C2L7.A01(contactShareModel2.A06);
                                }
                                broadcastFlowMnetItem = new BroadcastFlowMnetItem(fot2, fo6, immutableMapA16, Boolean.valueOf(z2), null, lA015, lA01, str, str5, str17, str6, str2, str18, null, str3, str4, str20, null, str19, str7, str8, strA00, null, hashSetA0e, i5, c32941FfZ.A00, i4, 3, j);
                                c31863EugA05.A01.A01 = broadcastFlowMnetItem;
                                AbstractC88894Cm.A02(c31863EugA05.A02, c31863EugA05.A03);
                                c31863EugA05.A0D();
                                c1gb = c31863EugA05.A01;
                            }
                        } else if (hpq instanceof C35455GsZ) {
                            c31863EugA05 = C32045Ey5.A05(c44101wk);
                            C32045Ey5 c32045Ey52 = c31863EugA05.A01;
                            c32045Ey52.A00 = fbUserSession;
                            BitSet bitSet4 = c31863EugA05.A02;
                            bitSet4.set(2);
                            c32045Ey52.A04 = c35465Gsm;
                            bitSet4.set(0);
                            c32045Ey52.A03 = (InterfaceC36426HSg) hpq;
                            bitSet4.set(3);
                            c32045Ey52.A02 = c34223GDg3.A02;
                            bitSet4.set(zA1a ? 1 : 0);
                            c32045Ey52.A05 = c34223GDg3.A04;
                        } else {
                            if (!(hpq instanceof C35443GsL)) {
                                if (hpq instanceof C35444GsM) {
                                    MigColorScheme migColorScheme = c34223GDg3.A04;
                                    boolean z6 = ((C35444GsM) hpq).A00;
                                    C33939FyU c33939FyU = new C33939FyU(c44101wk);
                                    C24750yX.A0G(migColorScheme, zA1a ? 1 : 0);
                                    C31938Ew4 c31938Ew4 = new C31938Ew4();
                                    c31938Ew4.A04 = migColorScheme;
                                    c31938Ew4.A02 = c35465Gsm;
                                    c31938Ew4.A00 = fbUserSession;
                                    c31938Ew4.A06 = z6;
                                    c31938Ew4.A05 = bool;
                                    c31938Ew4.A01 = threadKey;
                                    c31938Ew4.A03 = c33939FyU;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    c1gbA2N = c31938Ew4;
                                }
                                return AbstractC22354AkF.A0d(anonymousClass273A01.A00, new C2Q5());
                            }
                            EGQ egqA05 = EGP.A05(c44101wk);
                            egqA05.A2P(15.0f);
                            c1gbA2N = egqA05.A2N();
                        }
                        AbstractC88894Cm.A02(c31863EugA05.A02, c31863EugA05.A03);
                        c31863EugA05.A0D();
                        c1gbA2N = c31863EugA05.A01;
                    }
                    anonymousClass273A01.A2P(c1gbA2N);
                    return AbstractC22354AkF.A0d(anonymousClass273A01.A00, new C2Q5());
                }
                GsO gsO = (GsO) hpq;
                ThreadSummary threadSummary3 = gsO.A02;
                C24750yX.A0C(threadSummary3);
                int iA042 = ECI.A04(AbstractC22352AkD.A0b(threadSummary3));
                ThreadSummary threadSummary4 = gsO.A02;
                C24750yX.A0C(threadSummary4);
                if (ECF.A1b(threadSummary4)) {
                    C273418w.A0G(A0P);
                }
                C51332Ox c51332OxA0H = c36571hz.A0H(threadSummary4, null, "broadcast_flow", C18N.A08(C1CO.A08(), 36594878004136457L), zA1a, zA1a, false);
                HashSet hashSetA0x3 = AnonymousClass001.A0x();
                int i6 = c34223GDg3.A00;
                int i7 = i6 + iA01;
                String str22 = c32941FfZ.A05;
                String str23 = c35465Gsm.A0J.A05;
                ImmutableList immutableListA0c = threadSummary4.A1B;
                C24750yX.A0C(immutableListA0c);
                if (C0DB.A00(immutableListA0c)) {
                    ImmutableList immutableListA0d = C18N.A0d(AbstractC1072852c.A00(new C28511Dc1(str8, zA1a ? 1 : 0), immutableListA0c));
                    if (!immutableListA0d.isEmpty()) {
                        immutableListA0c = immutableListA0d;
                    }
                } else {
                    immutableListA0c = C18N.A0c();
                }
                ImmutableMap immutableMapA00 = AbstractC33348Fo3.A00(immutableListA0c);
                String str24 = gsO.A06;
                String str25 = c32941FfZ.A04.analyticsName;
                C2N6.A07(str25, "shareSource");
                ThreadKey threadKey2 = gsO.A02.A0i;
                String strValueOf = String.valueOf(iA042 == zA1a ? threadKey2.A0x() : threadKey2.A0w());
                long jA0x = iA042 == zA1a ? threadKey2.A0x() : threadKey2.A0w();
                String strA042 = C24750yX.A04(c51332OxA0H.BJY().name());
                FOT fot3 = gsO.A01;
                HashSet hashSetA0m2 = ECJ.A0m(fot3, "rankSection", hashSetA0x3, hashSetA0x3);
                String str26 = c34223GDg3.A05;
                if (C34416GQh.A01(c35465Gsm)) {
                    String str27 = c35465Gsm.B0k().A0G.A08;
                    if (str27 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    lA012 = C2L7.A01(str27);
                } else {
                    lA012 = null;
                }
                if (c35465Gsm.B0k().A0C != null) {
                    ContactShareModel contactShareModel3 = c35465Gsm.B0k().A0C;
                    C24750yX.A0F(contactShareModel3);
                    lA015 = C2L7.A01(contactShareModel3.A06);
                }
                broadcastFlowMnetItem = new BroadcastFlowMnetItem(fot3, fo6, immutableMapA00, Boolean.valueOf(z2), threadSummary4.A1Y, lA015, lA012, str, str5, str22, str6, str2, str23, str24, str3, str4, str26, str9, str25, str7, strValueOf, strA00, strA042, hashSetA0m2, i7, c32941FfZ.A00, i6, iA042, jA0x);
                SendState sendState = c34223GDg3.A03;
                C24750yX.A0F(str26);
                MigColorScheme migColorScheme2 = c34223GDg3.A04;
                boolean zA01 = C34416GQh.A01(c35465Gsm);
                if (c35465Gsm.B0k().A0p && C24750yX.areEqual(str26, "hoisted_threads")) {
                    z3 = true;
                }
                boolean z7 = c35465Gsm.B0k().A0i;
                AbstractC22357AkI.A1Q(str26, 6, migColorScheme2);
                C31951EwH c31951EwH = new C31951EwH();
                c31951EwH.A08 = c35465Gsm;
                c31951EwH.A07 = c35465Gsm;
                c31951EwH.A05 = c35465Gsm;
                c31951EwH.A03 = gsO;
                c31951EwH.A04 = sendState;
                c31951EwH.A0C = str26;
                c31951EwH.A02 = broadcastFlowMnetItem;
                c31951EwH.A0B = c51332OxA0H;
                c31951EwH.A00 = view;
                c31951EwH.A09 = c34429GRe;
                c31951EwH.A01 = fbUserSession;
                c31951EwH.A0A = migColorScheme2;
                c31951EwH.A0E = zA01;
                c31951EwH.A0D = z7;
                c31951EwH.A0F = z3;
                c31951EwH.A06 = hpr;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c1gb = c31951EwH;
                anonymousClass273A01.A2P(c1gb);
                FDI fdi = new FDI();
                fdi.A00 = broadcastFlowMnetItem;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C31879Euw c31879EuwA05 = C32035Exv.A05(c44101wk);
                c31879EuwA05.A2P(fdi);
                c31879EuwA05.A0R();
                c31879EuwA05.A0Q();
                c1gbA2N = c31879EuwA05.A2N();
                anonymousClass273A01.A2P(c1gbA2N);
                return AbstractC22354AkF.A0d(anonymousClass273A01.A00, new C2Q5());
            }
            if (i != 1171108835) {
                return null;
            }
            C2QD c2qd = (C2QD) obj;
            C34223GDg c34223GDg4 = (C34223GDg) c2qd.A01;
            C34223GDg c34223GDg5 = (C34223GDg) c2qd.A00;
            C18P.A1I(c34223GDg4, c34223GDg5);
            zA00 = C24750yX.areEqual(c34223GDg4.A01.getId(), c34223GDg5.A01.getId());
        }
        return Boolean.valueOf(zA00);
    }

    @Override // p000X.AbstractC90174Ip
    public void A0X(C45201yg c45201yg, C44101wk c44101wk, int i, int i2, int i3, long j, boolean z, boolean z2) {
        String str;
        FbUserSession fbUserSession = this.A03;
        GIZ giz = this.A08;
        AbstractC165637oT.A1O(fbUserSession, giz);
        if (z) {
            String str2 = giz.A02;
            if ("recents".equals(str2)) {
                C1ON.A00().Cjl(new OnRecentSectionDataRendered());
            }
            if ("suggested_top".equals(str2)) {
                C1ON.A00().Cjl(new OnSuggestedSectionDataRendered());
            }
            AbstractC63092tJ abstractC63092tJ = (AbstractC63092tJ) C273418w.A0D(A0O);
            String str3 = giz.A02;
            if (str3 != null) {
                int iHashCode = str3.hashCode();
                if (iHashCode != -1373744583) {
                    if (iHashCode != 1082295672 || !str3.equals("recents")) {
                        return;
                    } else {
                        str = "recent_section";
                    }
                } else if (!str3.equals("suggested_top")) {
                    return;
                } else {
                    str = "suggested_section";
                }
                abstractC63092tJ.A0K(str);
            }
        }
    }

    @Override // p000X.AbstractC90174Ip
    public void A0f(C44101wk c44101wk, int i, int i2, int i3, int i4, int i5) {
        String str;
        FbUserSession fbUserSession = this.A03;
        GQT gqt = this.A09;
        GIZ giz = this.A08;
        C33916Fy5 c33916Fy5 = this.A06;
        C24750yX.A0G(fbUserSession, 6);
        C0M4 c0m4A0I = AbstractC165607oQ.A0I(A0N);
        if (!C34267GFq.A00(fbUserSession) || giz == null || c33916Fy5 == null || gqt == null || (str = giz.A02) == null || !str.equals("suggested_top")) {
            return;
        }
        int size = giz.A01.size();
        G6C g6c = gqt.A00;
        if (i2 < (size - 1) - C18N.A08(C1CO.A09(c0m4A0I), 36604618989903107L) || g6c.A0D != LoadMoreState.HAS_MORE_TO_LOAD) {
            return;
        }
        C32830Fcx c32830Fcx = c33916Fy5.A00.A0H.A0D.A08;
        ECH.A0p(c32830Fcx.A02).submit(new HB4(c32830Fcx));
    }

    /* JADX WARN: Removed duplicated region for block: B:136:0x037b  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x03b1  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x03cd  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0437  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x02ba  */
    @Override // p000X.AbstractC90174Ip
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C45141yZ A0i(C44101wk c44101wk) {
        C51502Pv c51502PvA00;
        boolean z;
        boolean z2;
        User user;
        boolean zA0F;
        boolean zContainsKey;
        boolean zA0A;
        SendState sendState;
        ThreadSummary threadSummary;
        C34223GDg c34223GDg;
        FbUserSession fbUserSession = this.A03;
        C35465Gsm c35465Gsm = this.A0D;
        GQT gqt = this.A09;
        GIZ giz = this.A08;
        C33932FyL c33932FyL = this.A0A;
        SendButtonStates sendButtonStatesA00 = this.A0C;
        int i = this.A01;
        MigColorScheme migColorScheme = this.A0H;
        int i2 = this.A00;
        C34429GRe c34429GRe = this.A0G;
        C32942Ffc c32942Ffc = this.A0F;
        boolean z3 = this.A0M;
        C33923FyC c33923FyC = this.A07;
        C24750yX.A0I(c44101wk, fbUserSession);
        AbstractC22363AkO.A1V(c35465Gsm, gqt, giz, c33932FyL, sendButtonStatesA00);
        AbstractC93744aC.A1L(migColorScheme, 8, c34429GRe);
        AbstractC22357AkI.A1Q(c32942Ffc, 11, c33923FyC);
        C272118f.A01(66086);
        C40611px c40611px = (C40611px) C1C7.A02(null, fbUserSession, 66479);
        C4FH c4fh = (C4FH) C1C7.A02(null, fbUserSession, 65714);
        AbstractC272018e.A05(68344);
        C8V5 c8v5 = new C8V5(fbUserSession, c44101wk.A0C);
        C45131yY c45131yYA0W = AbstractC22352AkD.A0W();
        if (C24750yX.areEqual(giz.A02, "recents")) {
            ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
            C0K4 c0k4 = ((C33942FyZ) C272118f.A01(99243)).A00;
            FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) ECJ.A0d(c0k4);
            C28051Cd c28051Cd = AbstractC33610FsU.A00;
            if (fbSharedPreferences.Ac7(C18O.A0K(c28051Cd, "sharing_force_bcf_ns_rtr"), false)) {
                builderA0x.add((Object) "Forced Realtime Ranking");
            }
            if (((FbSharedPreferences) ECJ.A0d(c0k4)).Ac7(C18O.A0K(c28051Cd, "sharing_disable_bcf_ns_deduping"), false)) {
                builderA0x.add((Object) "Deduping Disabled");
            }
            ImmutableList immutableListA01 = C1C4.A01(builderA0x);
            if (immutableListA01.isEmpty()) {
                c51502PvA00 = null;
            } else {
                c51502PvA00 = C2Pu.A00(c44101wk);
                C2HE c2heA05 = C2H9.A05(c44101wk, 0);
                c2heA05.A2q(AbstractC10760Rg.A0Z("DEBUG: ", TextUtils.join(", ", immutableListA01)));
                c2heA05.A2W();
                c2heA05.A15(-7829368);
                c2heA05.A2p(migColorScheme);
                c2heA05.A2U();
                c2heA05.A1t(AnonymousClass277.LEFT, 4.0f);
                c2heA05.A1t(AnonymousClass277.RIGHT, 4.0f);
                c51502PvA00.A05(c2heA05.A2N());
            }
        }
        c45131yYA0W.A00(c51502PvA00);
        String str = giz.A02;
        if (str != null && str.equals("suggested_top")) {
            C33931FyK c33931FyK = (C33931FyK) C272118f.A01(99316);
            ImmutableList immutableList = giz.A01;
            C273418w.A0C(c33931FyK.A00).markerAnnotate(276892616, "num_suggested_results_to_render", immutableList.size());
            ((AbstractC63092tJ) C273418w.A0D(A0O)).A0P("num_suggested_results_to_render", immutableList.size());
            if (immutableList.size() < 8) {
                C273418w.A0C(c33931FyK.A00).markerEnd(276892616, (short) 2);
            }
        }
        C2Q0 c2q0 = new C2Q0();
        ImmutableList immutableList2 = giz.A01;
        C24750yX.A0B(immutableList2);
        C35445GsN c35445GsN = giz.A00;
        ImmutableList.Builder builder = ImmutableList.builder();
        if (c35445GsN != null) {
            if (!immutableList2.isEmpty() && i != 0) {
                C35443GsL c35443GsL = new C35443GsL();
                c35443GsL.A00 = str;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                builder.add((Object) new C34223GDg(c35443GsL, null, migColorScheme));
            }
            builder.add((Object) new C34223GDg(c35445GsN, null, migColorScheme));
        }
        C4GG c4ggA0e = C18N.A0e(immutableList2);
        boolean z4 = false;
        boolean z5 = false;
        while (c4ggA0e.hasNext()) {
            HPQ hpq = (HPQ) c4ggA0e.next();
            if (hpq instanceof GsP) {
                if (((GsP) hpq).A06.A0C()) {
                    z4 = true;
                    if (z5) {
                        z = true;
                        break;
                    }
                } else {
                    z5 = true;
                    if (z4) {
                        z = true;
                        break;
                    }
                }
            }
        }
        z = false;
        C34416GQh c34416GQh = c35465Gsm.B0k().A0G;
        ImmutableMap immutableMap = c34416GQh.A05;
        C24750yX.A0C(immutableMap);
        boolean z6 = c34416GQh.A0C;
        C271818c c271818cA00 = C271818c.A00(67762);
        C4GG c4ggA0e2 = C18N.A0e(immutableList2);
        int i3 = 0;
        while (c4ggA0e2.hasNext()) {
            HPQ hpq2 = (HPQ) c4ggA0e2.next();
            C1q6 c1q6A00 = C1q6.UNKNOWN;
            if (hpq2 instanceof InterfaceC36425HSf) {
                boolean z7 = hpq2 instanceof GsP;
                ThreadKey threadKey = z7 ? ((GsP) hpq2).A02 : hpq2 instanceof GsO ? ((GsO) hpq2).A02.A0i : null;
                if (threadKey == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                if (gqt.A00.A0g) {
                    boolean z8 = ((C34781ei) c271818cA00.get()).A1T(AbstractC93744aC.A0n(threadKey));
                    ThreadKey threadKey2 = gqt.A00.A05;
                    if (threadKey2 == null || !((C34781ei) c271818cA00.get()).A1T(AbstractC93744aC.A0n(threadKey2))) {
                        z2 = false;
                        if (!z8 && !z2) {
                            if (z7) {
                                user = ((GsP) hpq2).A06;
                                if (z6) {
                                    zA0F = c40611px.A0F();
                                    String strA1H = ECF.A1H(user);
                                    C8MC c8mcB4a = c4fh.B4a(strA1H);
                                    if (c8mcB4a != null) {
                                        c1q6A00 = c8mcB4a.A03.A00();
                                    }
                                    zA0A = user.A0A();
                                    zContainsKey = immutableMap.containsKey(strA1H);
                                } else {
                                    zContainsKey = false;
                                    zA0F = false;
                                    zA0A = false;
                                }
                                if (user.A0C() && !user.A25) {
                                    sendButtonStatesA00 = SendButtonStates.A00(threadKey, sendButtonStatesA00, SendState.DISABLED);
                                }
                            } else {
                                user = null;
                                zA0F = false;
                                zContainsKey = false;
                                zA0A = false;
                            }
                            if (!z6 || zContainsKey || zA0F || zA0A) {
                                SendState sendStateA05 = sendButtonStatesA00.A05(threadKey);
                                C24750yX.A0C(sendStateA05);
                                Object orDefault = immutableMap.getOrDefault(C18O.A0g(threadKey), 0);
                                if (orDefault == null) {
                                    throw AnonymousClass001.A0P("Required value was null.");
                                }
                                if (AnonymousClass001.A01(orDefault) == 1 && sendStateA05 == SendState.SEND) {
                                    SendState sendState2 = SendState.CALL;
                                    if (str == null) {
                                        throw AnonymousClass001.A0P("Required value was null.");
                                    }
                                    c35465Gsm.Cu0(null, null, threadKey, null, null, sendState2, null, str, false);
                                }
                                if (zA0A) {
                                    boolean z9 = c35465Gsm.B0k().A0G.A0C;
                                    ForwardRateLimitInfo forwardRateLimitInfo = c35465Gsm.B0k().A0K;
                                    C34429GRe c34429GRe2 = c34429GRe;
                                    if (C34416GQh.A01(c35465Gsm)) {
                                        c34429GRe2 = null;
                                    }
                                    C32942Ffc c32942Ffc2 = c32942Ffc;
                                    if (C34416GQh.A01(c35465Gsm)) {
                                        c32942Ffc2 = null;
                                    }
                                    C8V5 c8v52 = c8v5;
                                    if (C34416GQh.A01(c35465Gsm)) {
                                        c8v52 = null;
                                    }
                                    EnumC32463FLf enumC32463FLf = c35465Gsm.B0k().A0J;
                                    if ((hpq2 instanceof GsO) && (threadSummary = ((GsO) hpq2).A02) != null) {
                                        C2P5.A02(threadSummary);
                                    }
                                    if (c1q6A00 == C1q6.CONNECTED) {
                                        sendState = SendState.JOINED;
                                    } else if (c1q6A00 == C1q6.CONTACTING || c1q6A00 == C1q6.RINGING) {
                                        sendState = SendState.CALLED;
                                    } else {
                                        sendButtonStatesA00.A00.get();
                                        if ((user != null ? user.A0g : null) == C2LD.A0H && C18N.A1X(C1CO.A03(), 72339781980392331L)) {
                                            sendState = SendState.MR_LIMITED;
                                        } else {
                                            ImmutableMap immutableMap2 = sendButtonStatesA00.A01;
                                            if ((!immutableMap2.containsKey(threadKey) || immutableMap2.get(threadKey).equals(SendState.SEND)) && c32942Ffc2 != null && SendButtonStates.A01(enumC32463FLf, c32942Ffc2, immutableMap2) && c8v52 != null && c8v52.A00()) {
                                                sendState = SendState.LIMIT;
                                            } else if ((!immutableMap2.containsKey(threadKey) || immutableMap2.get(threadKey).equals(SendState.SEND)) && c34429GRe2 != null) {
                                                if (forwardRateLimitInfo == null && !SendButtonStates.A03(enumC32463FLf, c34429GRe2, immutableMap2)) {
                                                    if ((threadKey.A1C() || threadKey.A17()) && SendButtonStates.A04(enumC32463FLf, c34429GRe2, immutableMap2)) {
                                                        sendState = SendState.GROUP_LIMIT;
                                                    } else if (immutableMap2.containsKey(threadKey)) {
                                                        sendState = (SendState) immutableMap2.get(threadKey);
                                                    } else if (zContainsKey) {
                                                        sendState = !z9 ? SendState.NONE : SendState.CALL;
                                                    } else if (!z9) {
                                                        sendState = SendState.SEND;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    C24750yX.A0G(hpq2, 1);
                                    C34223GDg c34223GDg2 = new C34223GDg();
                                    c34223GDg2.A01 = hpq2;
                                    c34223GDg2.A02 = null;
                                    c34223GDg2.A03 = sendState;
                                    c34223GDg2.A00 = i3;
                                    c34223GDg2.A06 = z;
                                    String strBLd = hpq2.BLd();
                                    if (strBLd == null || strBLd.length() == 0) {
                                        strBLd = "";
                                    }
                                    c34223GDg2.A05 = strBLd;
                                    c34223GDg2.A04 = migColorScheme;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    builder.add((Object) c34223GDg2);
                                    i3++;
                                }
                            }
                        }
                    } else {
                        z2 = true;
                        if (!((C34781ei) c271818cA00.get()).A1T(AbstractC93744aC.A0n(threadKey))) {
                        }
                        if (!z8) {
                            continue;
                        }
                    }
                }
            } else {
                if (hpq2 instanceof InterfaceC36426HSg) {
                    String id = hpq2.getId();
                    ImmutableMap immutableMap3 = c33932FyL.A00;
                    c34223GDg = new C34223GDg(hpq2, immutableMap3.containsKey(id) ? (FKH) immutableMap3.get(id) : FKH.INCOMPLETE, migColorScheme);
                } else if (hpq2 instanceof C35444GsM) {
                    C35444GsM c35444GsM = new C35444GsM();
                    c35444GsM.A00 = z3;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c34223GDg = new C34223GDg(c35444GsM, null, migColorScheme);
                }
                builder.add((Object) c34223GDg);
            }
        }
        c2q0.A05 = C1C4.A01(builder);
        c2q0.A07 = String.valueOf(i);
        c2q0.A02 = AbstractC90174Ip.A05(C1GE.A02, c44101wk, C32121EzL.class, "BroadcastFlowSuggestedSectionComponent", AnonymousClass001.A1Z(i2), 239257522);
        c2q0.A01 = AbstractC90174Ip.A08(c44101wk, C32121EzL.class, "BroadcastFlowSuggestedSectionComponent");
        c2q0.A00 = AbstractC90174Ip.A09(c44101wk, C32121EzL.class, "BroadcastFlowSuggestedSectionComponent");
        return AbstractC22356AkH.A0O(c45131yYA0W, c2q0);
    }

    @Override // p000X.AbstractC874845h
    public boolean A0m(AbstractC874845h abstractC874845h, boolean z) {
        if (this != abstractC874845h) {
            if (abstractC874845h != null && getClass() == abstractC874845h.getClass()) {
                C32121EzL c32121EzL = (C32121EzL) abstractC874845h;
                HPR hpr = this.A0E;
                HPR hpr2 = c32121EzL.A0E;
                if (hpr != null) {
                    if (hpr.equals(hpr2)) {
                    }
                } else if (hpr2 != null) {
                    return false;
                }
                C35465Gsm c35465Gsm = this.A0D;
                C35465Gsm c35465Gsm2 = c32121EzL.A0D;
                if (c35465Gsm != null) {
                    if (!c35465Gsm.equals(c35465Gsm2)) {
                        return false;
                    }
                } else if (c35465Gsm2 != null) {
                    return false;
                }
                GQT gqt = this.A09;
                GQT gqt2 = c32121EzL.A09;
                if (gqt != null) {
                    if (!gqt.equals(gqt2)) {
                        return false;
                    }
                } else if (gqt2 != null) {
                    return false;
                }
                MigColorScheme migColorScheme = this.A0H;
                MigColorScheme migColorScheme2 = c32121EzL.A0H;
                if (migColorScheme != null) {
                    if (!migColorScheme.equals(migColorScheme2)) {
                        return false;
                    }
                } else if (migColorScheme2 != null) {
                    return false;
                }
                C32942Ffc c32942Ffc = this.A0F;
                C32942Ffc c32942Ffc2 = c32121EzL.A0F;
                if (c32942Ffc != null) {
                    if (!c32942Ffc.equals(c32942Ffc2)) {
                        return false;
                    }
                } else if (c32942Ffc2 != null) {
                    return false;
                }
                FbUserSession fbUserSession = this.A03;
                FbUserSession fbUserSession2 = c32121EzL.A03;
                if (fbUserSession != null) {
                    if (!fbUserSession.equals(fbUserSession2)) {
                        return false;
                    }
                } else if (fbUserSession2 != null) {
                    return false;
                }
                C34429GRe c34429GRe = this.A0G;
                C34429GRe c34429GRe2 = c32121EzL.A0G;
                if (c34429GRe != null) {
                    if (!c34429GRe.equals(c34429GRe2)) {
                        return false;
                    }
                } else if (c34429GRe2 != null) {
                    return false;
                }
                if (this.A0M == c32121EzL.A0M) {
                    C33916Fy5 c33916Fy5 = this.A06;
                    C33916Fy5 c33916Fy52 = c32121EzL.A06;
                    if (c33916Fy5 != null) {
                        if (!c33916Fy5.equals(c33916Fy52)) {
                            return false;
                        }
                    } else if (c33916Fy52 != null) {
                        return false;
                    }
                    String str = this.A0J;
                    String str2 = c32121EzL.A0J;
                    if (str != null) {
                        if (!str.equals(str2)) {
                            return false;
                        }
                    } else if (str2 != null) {
                        return false;
                    }
                    C33932FyL c33932FyL = this.A0A;
                    C33932FyL c33932FyL2 = c32121EzL.A0A;
                    if (c33932FyL != null) {
                        if (!c33932FyL.equals(c33932FyL2)) {
                            return false;
                        }
                    } else if (c33932FyL2 != null) {
                        return false;
                    }
                    if (this.A00 == c32121EzL.A00) {
                        EnumC32454FKw enumC32454FKw = this.A0B;
                        EnumC32454FKw enumC32454FKw2 = c32121EzL.A0B;
                        if (enumC32454FKw != null) {
                            if (!enumC32454FKw.equals(enumC32454FKw2)) {
                                return false;
                            }
                        } else if (enumC32454FKw2 != null) {
                            return false;
                        }
                        GIZ giz = this.A08;
                        GIZ giz2 = c32121EzL.A08;
                        if (giz != null) {
                            if (!giz.equals(giz2)) {
                                return false;
                            }
                        } else if (giz2 != null) {
                            return false;
                        }
                        if (this.A01 == c32121EzL.A01) {
                            C33923FyC c33923FyC = this.A07;
                            C33923FyC c33923FyC2 = c32121EzL.A07;
                            if (c33923FyC != null) {
                                if (!c33923FyC.equals(c33923FyC2)) {
                                    return false;
                                }
                            } else if (c33923FyC2 != null) {
                                return false;
                            }
                            SendButtonStates sendButtonStates = this.A0C;
                            SendButtonStates sendButtonStates2 = c32121EzL.A0C;
                            if (sendButtonStates != null) {
                                if (!sendButtonStates.equals(sendButtonStates2)) {
                                    return false;
                                }
                            } else if (sendButtonStates2 != null) {
                                return false;
                            }
                            String str3 = this.A0K;
                            String str4 = c32121EzL.A0K;
                            if (str3 != null) {
                                if (!str3.equals(str4)) {
                                    return false;
                                }
                            } else if (str4 != null) {
                                return false;
                            }
                            Boolean bool = this.A0I;
                            Boolean bool2 = c32121EzL.A0I;
                            if (bool != null) {
                                if (!bool.equals(bool2)) {
                                    return false;
                                }
                            } else if (bool2 != null) {
                                return false;
                            }
                            String str5 = this.A0L;
                            String str6 = c32121EzL.A0L;
                            if (str5 != null) {
                                if (!str5.equals(str6)) {
                                    return false;
                                }
                            } else if (str6 != null) {
                                return false;
                            }
                            ThreadKey threadKey = this.A05;
                            ThreadKey threadKey2 = c32121EzL.A05;
                            if (threadKey != null) {
                                if (!threadKey.equals(threadKey2)) {
                                    return false;
                                }
                            } else if (threadKey2 != null) {
                                return false;
                            }
                            View view = this.A02;
                            View view2 = c32121EzL.A02;
                            if (view != null) {
                                if (!view.equals(view2)) {
                                    return false;
                                }
                            } else if (view2 != null) {
                                return false;
                            }
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }
}
