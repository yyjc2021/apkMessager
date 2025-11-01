package p000X;

import android.R;
import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.integrity.frx.model.FRXEvidencePrompt;
import com.facebook.messaging.integrity.frx.model.FRXPage;
import com.facebook.messaging.integrity.frx.model.FRXParams;
import com.facebook.messaging.integrity.frx.model.FRXReportConfirmationPrompt;
import com.facebook.messaging.integrity.frx.model.FeedbackPage;
import com.facebook.messaging.integrity.frx.model.FeedbackSubmissionResult;
import com.facebook.messaging.integrity.frx.model.FeedbackTag;
import com.facebook.messaging.integrity.frx.model.MarketplaceFeedbackPage;
import com.facebook.messaging.integrity.frx.model.ProactiveWarningParams;
import com.facebook.messaging.integrity.frx.p050ui.fragment.FeedbackReportFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class GSA {
    public C273418w A00;
    public C135286Vy A01;
    public EnumC113335Tj A02;
    public FRXParams A03;
    public C33781Fvc A04;
    public C32986Fgj A05;
    public C34697Gdp A06;
    public G9W A07;
    public GE3 A08;
    public FeedbackReportFragment A09;
    public C32741Fad A0A;
    public C32883Fdx A0B;
    public C113345Tk A0C;
    public C39531nt A0D;
    public ThreadKey A0E;
    public HT1 A0F;
    public String A0G;
    public String A0H;

    public static final String A00(GSA gsa) {
        HT1 ht1;
        int i;
        FRXParams fRXParams = gsa.A03;
        int iIntValue = fRXParams.A00().intValue();
        if (iIntValue != 1 && iIntValue != 4 && iIntValue != 2) {
            if (iIntValue == 0 && EnumC113335Tj.A04 == fRXParams.A00) {
                return gsa.A0F.getString(2132026221);
            }
            return null;
        }
        EnumC113335Tj enumC113335Tj = fRXParams.A00;
        C24750yX.A0C(enumC113335Tj);
        switch (enumC113335Tj.ordinal()) {
            case 24:
            case 26:
            case 28:
                ht1 = gsa.A0F;
                i = 2132026234;
                break;
            case 25:
            case 27:
            case 29:
                ht1 = gsa.A0F;
                i = 2132026235;
                break;
            case 30:
            case 31:
                ht1 = gsa.A0F;
                i = 2132026245;
                break;
            default:
                return null;
        }
        return ht1.getString(i);
    }

    public static final void A01(FbUserSession fbUserSession, GSA gsa, ImmutableList immutableList, boolean z) {
        FeedbackTag feedbackTag;
        String str = gsa.A0H;
        if (str == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        FeedbackReportFragment feedbackReportFragment = gsa.A09;
        if (feedbackReportFragment == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        gsa.A0A.A01.A02();
        feedbackReportFragment.A1h(true);
        GDJ gdj = new GDJ(immutableList);
        boolean zA04 = A04(gsa);
        GE3 ge3 = gsa.A08;
        if (zA04) {
            ge3.A03("report_started");
            gsa.A07.A00(fbUserSession);
        } else {
            ge3.A03("feedback_started");
        }
        gsa.A05.A01(fbUserSession, new C30357EJp(5, fbUserSession, gsa, gdj, immutableList), str, gdj.A01(), gsa.A0E.A04, gsa.A03.A0K);
        if (z || (feedbackTag = gdj.A00) == null) {
            return;
        }
        String str2 = feedbackTag.A02;
        C24750yX.A0C(str2);
        gsa.A02(fbUserSession, gdj.A01 == null ? null : gdj.A00(), str2);
    }

    private final void A02(FbUserSession fbUserSession, ImmutableList immutableList, String str) {
        C135286Vy c135286Vy = this.A01;
        ThreadKey threadKey = this.A0E;
        FRXParams fRXParams = this.A03;
        EnumC113335Tj enumC113335Tj = fRXParams.A00;
        C24750yX.A0C(enumC113335Tj);
        String str2 = this.A0G;
        EnumC113315Th enumC113315Th = fRXParams.A09;
        C24750yX.A0C(enumC113315Th);
        C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), C18M.A00(1336));
        if (!c62112rgA0A.isSampled() || threadKey == null) {
            return;
        }
        c62112rgA0A.A7u("feedback_tags", C24750yX.A07(str));
        AbstractC34432GRn.A03(c62112rgA0A, fbUserSession, enumC113335Tj, threadKey);
        C135286Vy.A01(c62112rgA0A, fbUserSession, c135286Vy);
        AbstractC93734aB.A1M(c62112rgA0A, enumC113315Th.serverEntryPoint);
        AbstractC34432GRn.A04(c62112rgA0A, fbUserSession, threadKey, str2);
        if (immutableList != null) {
            c62112rgA0A.A7u("feedback_secondary_tags", immutableList);
        }
        c62112rgA0A.Beo();
    }

    /* JADX WARN: Removed duplicated region for block: B:123:0x00d5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A03(GSA gsa, FeedbackSubmissionResult feedbackSubmissionResult, ImmutableList immutableList, String str) throws Resources.NotFoundException {
        String strA00;
        boolean z;
        FLV flvA00;
        FeedbackSubmissionResult feedbackSubmissionResult2 = feedbackSubmissionResult;
        FeedbackReportFragment feedbackReportFragment = gsa.A09;
        if (feedbackReportFragment != null) {
            ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
            if (str != null) {
                builderA0x.add((Object) str);
            }
            if (immutableList != null) {
                builderA0x.addAll(immutableList);
            }
            feedbackReportFragment.A0S = C1C4.A01(builderA0x);
            feedbackReportFragment.A0G = feedbackSubmissionResult2;
            feedbackReportFragment.A0U = feedbackSubmissionResult2.A06;
            FRXParams fRXParams = gsa.A03;
            int iIntValue = fRXParams.A00().intValue();
            if (iIntValue != 1 && iIntValue != 4) {
                if (iIntValue != 2) {
                    EnumC113315Th enumC113315Th = EnumC113315Th.A0L;
                    EnumC113315Th enumC113315Th2 = fRXParams.A09;
                    if (enumC113315Th == enumC113315Th2 || EnumC113315Th.A0B == enumC113315Th2) {
                        strA00 = "";
                    } else {
                        FRXEvidencePrompt fRXEvidencePrompt = feedbackSubmissionResult2.A00;
                        if (fRXEvidencePrompt != null) {
                            ThreadKey threadKey = gsa.A0E;
                            if (!threadKey.A1L() && !threadKey.A18() && ((flvA00 = fRXEvidencePrompt.A00()) == FLV.A06 || flvA00 == FLV.A02 || flvA00 == FLV.A04)) {
                                gsa.A08.A03("impersonation_flow_started");
                                FeedbackReportFragment.A09(fRXEvidencePrompt, feedbackReportFragment, null, true);
                                return;
                            }
                        }
                        if (gsa.A03.A02 != null) {
                            strA00 = feedbackSubmissionResult2.A08;
                            if (strA00 == null) {
                                strA00 = "";
                            }
                        } else {
                            FeedbackReportFragment feedbackReportFragment2 = gsa.A09;
                            User user = feedbackReportFragment2 != null ? feedbackReportFragment2.A0Q : null;
                            C32883Fdx c32883Fdx = gsa.A0B;
                            ThreadKey threadKey2 = gsa.A0E;
                            if (threadKey2.A1L() || threadKey2.A1P()) {
                                z = true;
                                strA00 = c32883Fdx.A00(user, z);
                            } else {
                                z = false;
                                if (threadKey2.A18()) {
                                }
                                strA00 = c32883Fdx.A00(user, z);
                            }
                        }
                        if (!C24750yX.areEqual(fRXParams.A00.serverLocation, EnumC113335Tj.A0R.serverLocation)) {
                            ImmutableList immutableList2 = feedbackSubmissionResult2.A02;
                            FRXEvidencePrompt fRXEvidencePrompt2 = feedbackSubmissionResult2.A00;
                            FRXReportConfirmationPrompt fRXReportConfirmationPrompt = feedbackSubmissionResult2.A01;
                            String str2 = feedbackSubmissionResult2.A05;
                            ImmutableList immutableList3 = feedbackSubmissionResult2.A04;
                            String str3 = feedbackSubmissionResult2.A06;
                            String str4 = feedbackSubmissionResult2.A07;
                            String str5 = feedbackSubmissionResult2.A08;
                            String str6 = feedbackSubmissionResult2.A09;
                            String str7 = feedbackSubmissionResult2.A0A;
                            ImmutableList immutableListM410of = ImmutableList.m410of();
                            C2N6.A07(immutableListM410of, "customButtons");
                            feedbackSubmissionResult2 = new FeedbackSubmissionResult(fRXEvidencePrompt2, fRXReportConfirmationPrompt, immutableList2, immutableListM410of, immutableList3, str2, str3, str4, str5, str6, str7);
                        }
                    }
                    feedbackReportFragment.A1a(feedbackSubmissionResult2, strA00);
                    return;
                }
                if ((str != null && str.equals("marketplace_transaction_survey_yes_sold_to_this_buyer")) || (immutableList != null && immutableList.contains("marketplace_transaction_survey_yes_sold_to_this_buyer"))) {
                    feedbackReportFragment.A1T();
                    return;
                }
            }
            feedbackReportFragment.A1S();
            ((C32882Fdw) AbstractC165617oR.A0l(feedbackReportFragment, 100134)).A00(feedbackReportFragment.requireContext(), C18N.A0t(feedbackReportFragment.requireContext(), 2132026207));
        }
    }

    public static final boolean A04(GSA gsa) {
        return EnumC113335Tj.A04 == gsa.A02 && C18N.A1X(C1CO.A08(), 36316224820358082L);
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x023a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A05(FbUserSession fbUserSession, boolean z, boolean z2) {
        C34330GIm c34330GIm;
        ListenableFuture listenableFutureA0A;
        int i;
        FbUserSession fbUserSessionA06;
        FRXParams fRXParams = this.A03;
        ProactiveWarningParams proactiveWarningParams = fRXParams.A02;
        if (!z2 && proactiveWarningParams != null) {
            String str = proactiveWarningParams.A01;
            C24750yX.A0C(str);
            String str2 = this.A0H;
            if (str2 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            FeedbackReportFragment feedbackReportFragment = this.A09;
            if (feedbackReportFragment == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            C35961H8z c35961H8z = new C35961H8z(fbUserSession, feedbackReportFragment, this, str, 0);
            FRXParams fRXParams2 = this.A03;
            ThreadKey threadKey = fRXParams2.A04;
            if (threadKey == null || !threadKey.A15()) {
                if (C18N.A1V(C1DO.A0A, C1CO.A08(), 36315060884678055L)) {
                    UserKey userKey = fRXParams2.A08;
                    if (threadKey != null && userKey != null) {
                        String strA0g = C18O.A0g(threadKey);
                        if (strA0g == null) {
                            strA0g = "";
                        }
                        C32986Fgj c32986Fgj = this.A05;
                        String str3 = userKey.f3830id;
                        C24750yX.A0C(str3);
                        String str4 = fRXParams2.A00.serverLocation;
                        String str5 = fRXParams2.A09.serverEntryPoint;
                        C18O.A1N(str4, 4, str5);
                        GRW grwA00 = ((C34153G9q) C273418w.A0D(c32986Fgj.A05)).A00(Long.parseLong(strA0g));
                        C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, str5, "entry_point");
                        C06T.A00(c06tA0Q, str, "proactive_warning_category");
                        C06T.A00(c06tA0Q, str4, AbstractC165597oP.A00(28));
                        C06T.A00(c06tA0Q, str3, "suspect_id");
                        GraphQlQueryParamSet graphQlQueryParamSetA0E = AbstractC93744aC.A0E(c06tA0Q, strA0g, "thread_id");
                        GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0E, "input");
                        C99824lL c99824lLA02 = C99824lL.A02(graphQlQueryParamSetA0E, new C84803wu(C31038Eg3.class, "MessengerRapidReportingStartAndSubmitMutation", null, "input", "fbandroid", 326872741, 384, 1676891508L, 1676891508L, false, true));
                        C1CL.A00(fbUserSession);
                        if (grwA00 != null) {
                            synchronized (grwA00) {
                                if (GRW.A02(grwA00)) {
                                    GRW.A00(grwA00, C0RG.A0C);
                                }
                            }
                        }
                        C5LB c5lbA0d = ECH.A0d(c32986Fgj.A06);
                        EnumC32437FKe enumC32437FKe = EnumC32437FKe.A03;
                        C273418w.A0G(c32986Fgj.A03);
                        c5lbA0d.A04(new EWo(0, fbUserSession, c32986Fgj, grwA00, c35961H8z), AbstractC22359AkK.A0t(fbUserSession, c99824lLA02), enumC32437FKe);
                    }
                } else {
                    this.A05.A01(fbUserSession, c35961H8z, str2, AbstractC93734aB.A0y(str), this.A0E.A04, false);
                }
            }
            A02(fbUserSession, null, str);
            return;
        }
        if (z) {
            C34697Gdp c34697Gdp = this.A06;
            c34697Gdp.A01 = new EGY(this, fbUserSession, 1);
            String str6 = fRXParams.A0D;
            C24750yX.A0C(str6);
            String str7 = fRXParams.A00.serverLocation;
            String str8 = fRXParams.A09.serverEntryPoint;
            String str9 = fRXParams.A0C;
            boolean z3 = fRXParams.A0K;
            AbstractC22360AkL.A1O(str7, str8);
            C32779Fba c32779Fba = new C32779Fba();
            c32779Fba.A00 = fbUserSession;
            c32779Fba.A04 = str6;
            c32779Fba.A03 = str7;
            c32779Fba.A02 = str8;
            c32779Fba.A01 = str9;
            c32779Fba.A05 = z3;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C273418w.A0C(c34697Gdp.A03).markerStart(R.attr.handwritingBoundsOffsetTop);
            String str10 = c32779Fba.A03;
            if (AbstractC18140lj.A0c(EnumC113335Tj.A09.serverLocation, str10, true) || AbstractC18140lj.A0c(EnumC113335Tj.A0A.serverLocation, str10, true)) {
                c34330GIm = c34697Gdp.A05;
                GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                C24750yX.A0G(str10, 0);
                graphQlQueryParamSetA0U.A06(AbstractC165597oP.A00(28), str10);
                String str11 = c32779Fba.A02;
                C24750yX.A0G(str11, 0);
                graphQlQueryParamSetA0U.A06("entry_point", str11);
                C84783ws c84783ws = new C84783ws(C31545EoW.class, null, "EncryptedReportingThreadQuery", null, "fbandroid", null, 1431162245, 0, 146660880L, 146660880L, false, true);
                c84783ws.A00 = graphQlQueryParamSetA0U;
                C1F6 c1f6A17 = ECF.A17();
                ECG.A1R(c1f6A17, 1735518709);
                ECG.A1R(c1f6A17, -338181066);
                ECG.A1R(c1f6A17, 109250890);
                c1f6A17.build();
                C84793wt c84793wtA07 = AbstractC22354AkF.A07(c84783ws);
                FbUserSession fbUserSessionA062 = c32779Fba.A00;
                ViewerContext viewerContextA00 = C1CL.A00(fbUserSessionA062);
                if (c32779Fba.A05 && viewerContextA00 != ViewerContext.A01) {
                    c84793wtA07.A00 = viewerContextA00;
                    C24750yX.A0G(fbUserSessionA062, 0);
                    fbUserSessionA062 = AbstractC165627oS.A0L().A06(C1CL.A00(fbUserSessionA062));
                }
                C273418w.A0C(c34330GIm.A03).markerPoint(R.attr.handwritingBoundsOffsetTop, "fetch_start");
                C273418w.A0G(c34330GIm.A01);
                listenableFutureA0A = ECG.A0A(fbUserSessionA062, c84793wtA07);
                i = 17;
            } else {
                boolean z4 = (AbstractC18140lj.A0c(EnumC113335Tj.A0q.serverLocation, str10, true) || AbstractC18140lj.A0c(EnumC113335Tj.A0r.serverLocation, str10, true)) && C2L7.A01(c32779Fba.A04) == null;
                c34330GIm = c34697Gdp.A05;
                if (z4) {
                    GraphQlQueryParamSet graphQlQueryParamSetA0U2 = AbstractC93734aB.A0U();
                    String str12 = c32779Fba.A04;
                    C24750yX.A0G(str12, 0);
                    graphQlQueryParamSetA0U2.A06("url", str12);
                    graphQlQueryParamSetA0U2.A06("frx_entry_point", c32779Fba.A02);
                    graphQlQueryParamSetA0U2.A06("location", c32779Fba.A03);
                    C84783ws c84783ws2 = new C84783ws(C31549Eoa.class, null, "ResolveRoomsReportingTags", null, "fbandroid", null, 2002662835, 0, 1847125693L, 1847125693L, false, true);
                    c84783ws2.A00 = graphQlQueryParamSetA0U2;
                    C1F6 c1f6A172 = ECF.A17();
                    ECG.A1R(c1f6A172, 1735518709);
                    ECG.A1R(c1f6A172, 109250890);
                    ECG.A1R(c1f6A172, -338181066);
                    c1f6A172.build();
                    C84793wt c84793wtA072 = AbstractC22354AkF.A07(c84783ws2);
                    if (c32779Fba.A05) {
                        FbUserSession fbUserSession2 = c32779Fba.A00;
                        if (((FbUserSessionImpl) fbUserSession2).A04) {
                            fbUserSessionA06 = c32779Fba.A00;
                        } else {
                            c84793wtA072.A00 = C1CL.A00(fbUserSession2);
                            C24750yX.A0G(fbUserSession2, 0);
                            fbUserSessionA06 = AbstractC165627oS.A0L().A06(C1CL.A00(fbUserSession2));
                        }
                        C273418w.A0C(c34330GIm.A03).markerPoint(R.attr.handwritingBoundsOffsetTop, "fetch_start");
                        listenableFutureA0A = ((C1OB) AbstractC165617oR.A0m(c34330GIm.A00, fbUserSessionA06, 16586)).A06(c84793wtA072);
                        i = 19;
                    }
                } else {
                    String str13 = c32779Fba.A04;
                    String str14 = c32779Fba.A03;
                    String str15 = c32779Fba.A02;
                    String str16 = c32779Fba.A01;
                    C64352vo c64352voA00 = C64352vo.A00(115);
                    c64352voA00.A0A(str13, "object_id");
                    c64352voA00.A08("location", str14);
                    c64352voA00.A08("frx_entry_point", str15);
                    if (str16 != null) {
                        c64352voA00.A08(C18M.A00(8), str16);
                    }
                    C84793wt c84793wtA00 = C84793wt.A00(c64352voA00);
                    long j = C34330GIm.A04;
                    c84793wtA00.A0C(j);
                    c84793wtA00.A0B(j);
                    FbUserSession fbUserSessionA063 = c32779Fba.A00;
                    ViewerContext viewerContextA002 = C1CL.A00(fbUserSessionA063);
                    if (c32779Fba.A05 && viewerContextA002 != ViewerContext.A01) {
                        c84793wtA00.A00 = viewerContextA002;
                        C24750yX.A0G(fbUserSessionA063, 0);
                        fbUserSessionA063 = AbstractC165627oS.A0L().A06(C1CL.A00(fbUserSessionA063));
                    }
                    C273418w.A0C(c34330GIm.A03).markerPoint(R.attr.handwritingBoundsOffsetTop, "fetch_start");
                    C273418w.A0G(c34330GIm.A01);
                    listenableFutureA0A = ECG.A0A(fbUserSessionA063, c84793wtA00);
                    i = 18;
                }
            }
            C2AH c2ahA0Z = ECJ.A0Z(c34330GIm.A02, ECW.A00(c34330GIm, i), listenableFutureA0A);
            C4G2 c4g2 = c34697Gdp.A01;
            if (c4g2 != null) {
                c4g2.CD3(c2ahA0Z, c32779Fba);
            }
            C30616EWi c30616EWi = new C30616EWi(c34697Gdp, c32779Fba, 10);
            c34697Gdp.A00 = new C475727j(c30616EWi, c2ahA0Z);
            C273418w.A0J(c34697Gdp.A04, c30616EWi, c2ahA0Z);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0015  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0048  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A06(FeedbackTag feedbackTag, ImmutableList immutableList) {
        boolean z;
        FeedbackPage feedbackPage;
        FRXPage fRXPage;
        MarketplaceFeedbackPage marketplaceFeedbackPage;
        boolean z2;
        FeedbackReportFragment feedbackReportFragment = this.A09;
        if (feedbackReportFragment == null) {
            throw AnonymousClass001.A0O();
        }
        Integer numA00 = this.A03.A00();
        if (numA00 != C0RG.A01) {
            z = false;
            if (numA00 == C0RG.A0Y) {
                z = true;
                this.A04.A00 = true;
            }
        }
        C33781Fvc c33781Fvc = this.A04;
        boolean z3 = feedbackTag.A05;
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        C4GG c4ggA0e = C18N.A0e(immutableList);
        while (c4ggA0e.hasNext()) {
            FeedbackTag feedbackTag2 = (FeedbackTag) c4ggA0e.next();
            C24750yX.A0F(feedbackTag2);
            boolean z4 = feedbackTag.A04;
            boolean zAreEqual = C24750yX.areEqual(feedbackTag.A02, feedbackTag2.A02);
            if (z4) {
                z2 = feedbackTag2.A05;
            } else if (!z3) {
                z2 = true;
                if (!zAreEqual) {
                    z2 = false;
                }
            }
            ImmutableList.Builder builderA0x2 = AbstractC93734aB.A0x();
            C4GG c4ggA0e2 = C18N.A0e(feedbackTag2.A00);
            while (c4ggA0e2.hasNext()) {
                FeedbackTag feedbackTag3 = (FeedbackTag) c4ggA0e2.next();
                C24750yX.A0F(feedbackTag3);
                boolean z5 = feedbackTag.A04;
                boolean zAreEqual2 = C24750yX.areEqual(feedbackTag.A02, feedbackTag3.A02);
                boolean z6 = false;
                if (z5) {
                    if (c33781Fvc.A00) {
                        if ((!z3 && zAreEqual2) || (feedbackTag3.A05 && (!z3 || !zAreEqual2))) {
                            z6 = true;
                        }
                    } else if (z3 || !zAreEqual2) {
                    }
                }
                builderA0x2.add((Object) new FeedbackTag(feedbackTag3.A00, feedbackTag3.A01, feedbackTag3.A02, feedbackTag3.A03, feedbackTag3.A04, z6, feedbackTag3.A06));
            }
            boolean z7 = feedbackTag2.A04;
            boolean z8 = feedbackTag2.A06;
            String str = feedbackTag2.A01;
            String str2 = feedbackTag2.A02;
            String str3 = feedbackTag2.A03;
            ImmutableList immutableListBuild = builderA0x2.build();
            C2N6.A07(immutableListBuild, "children");
            builderA0x.add((Object) new FeedbackTag(immutableListBuild, str, str2, str3, z7, z2, z8));
        }
        ImmutableList immutableListA01 = C1C4.A01(builderA0x);
        FRXPage fRXPageA06 = FeedbackReportFragment.A06(feedbackReportFragment);
        if (z) {
            if (fRXPageA06 == null || (marketplaceFeedbackPage = fRXPageA06.A07) == null) {
                return;
            }
            if (feedbackReportFragment.A0E == null) {
                throw AnonymousClass001.A0O();
            }
            MarketplaceFeedbackPage marketplaceFeedbackPage2 = new MarketplaceFeedbackPage(immutableListA01, marketplaceFeedbackPage.A01, marketplaceFeedbackPage.A02, marketplaceFeedbackPage.A03, marketplaceFeedbackPage.A04, marketplaceFeedbackPage.A05, marketplaceFeedbackPage.A06, marketplaceFeedbackPage.A07, C18N.A0y(marketplaceFeedbackPage.A08), marketplaceFeedbackPage.A09, marketplaceFeedbackPage.A0A, marketplaceFeedbackPage.A0B);
            fRXPage = new FRXPage(marketplaceFeedbackPage2.A00(), marketplaceFeedbackPage2.A03);
            fRXPage.A07 = marketplaceFeedbackPage2;
        } else {
            if (fRXPageA06 == null || (feedbackPage = fRXPageA06.A05) == null) {
                return;
            }
            if (feedbackReportFragment.A0E == null) {
                throw AnonymousClass001.A0O();
            }
            FeedbackPage feedbackPage2 = new FeedbackPage(immutableListA01, feedbackPage.A01, feedbackPage.A02, feedbackPage.A03, feedbackPage.A04, feedbackPage.A05, feedbackPage.A06, feedbackPage.A07, C18N.A0y(feedbackPage.A08), feedbackPage.A09, feedbackPage.A0A);
            fRXPage = new FRXPage(feedbackPage2.A00(), feedbackPage2.A03);
            fRXPage.A05 = feedbackPage2;
        }
        FeedbackReportFragment.A0B(fRXPage, feedbackReportFragment);
    }
}
