package p000X;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Bundle;
import android.text.InputFilter;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.facebook.acra.anr.processmonitor.detector.ProcessErrorMonitorANRDetector;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.litho.LithoView;
import com.facebook.messaging.business.plugins.suggestedreply.bottomsheet.SuggestedReplyBadSuggestionReasonsBottomSheet;
import com.facebook.messaging.chatheads.interstitialnux.ChatHeadsInterstitialNuxFragment;
import com.facebook.messaging.communitymessaging.adminactions.removememberoptions.RemoveMemberOptionsBottomSheetFragment;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.communitymessaging.channelcreation.channelcreationmodel.ChannelCreationRequestStatus;
import com.facebook.messaging.communitymessaging.channelcreation.channelcreationmodel.ChannelCreationViewState;
import com.facebook.messaging.communitymessaging.channelimageediting.model.EmojiGradientModel;
import com.facebook.messaging.communitymessaging.communitycreation.communitycreationmodel.ChatTemplate;
import com.facebook.messaging.communitymessaging.communitycreation.communitycreationmodel.CommunityCreationState;
import com.facebook.messaging.communitymessaging.communityprofile.CommunityEditingProfileFragment;
import com.facebook.messaging.communitymessaging.model.Community;
import com.facebook.messaging.communitymessaging.model.CommunityChannelPrivacyType;
import com.facebook.messaging.communitymessaging.model.Member;
import com.facebook.messaging.communitymessaging.model.MessengerApprovalMode;
import com.facebook.messaging.communitymessaging.plugins.communitycreationaccessory.communitycreationdescriptioninputaccessory.CommunityCreationDescriptionInputImplementation;
import com.facebook.messaging.communitymessaging.plugins.communitycreationaccessory.communitycreationgroupchatupgradesfooteraccessory.CommunityCreationGroupChatUpgradesFooterAccessoryImplementation;
import com.facebook.messaging.communitymessaging.plugins.communitycreationaccessory.communitycreationimageaccessory.CommunityCreationImageImplementation;
import com.facebook.messaging.communitymessaging.plugins.communitycreationaccessory.communitycreationnameinputaccessory.CommunityCreationNameInputImplementation;
import com.facebook.messaging.communitymessaging.plugins.communitycreationaccessory.communitycreationrequesttojointoggleaccessory.CommunityCreationRequestToJoinToggleImplementation;
import com.facebook.messaging.communitymessaging.plugins.communitycreationaccessory.communitycreationtitlebaraccessory.CommunityCreationTitleBarImplementation;
import com.facebook.messaging.communitymessaging.plugins.communitycreationaccessory.communitycreationvisibilityaccessory.CommunityCreationVisibilityImplementation;
import com.facebook.messaging.data.communitymessaging.DirectInvitePresetModel;
import com.facebook.messaging.data.repository.threadsummary.interfaces.ThreadSummaryDataModel;
import com.facebook.messaging.media.viewer.communityhighlights.model.CommunityHighlightsMediaViewerArgs;
import com.facebook.messaging.media.viewer.fragment.mediaview.MediaViewFragment;
import com.facebook.messaging.model.attribution.ContentAppAttribution;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.photos.service.MediaMessageItem;
import com.facebook.messaging.profile.bottomsheet.model.ProfileSheet;
import com.facebook.messaging.sharedimage.SharedMedia;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.commmunitymessaging.category.model.CommunityCategory;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.C0424R;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import redex.C$StoreFenceHelper;

/* renamed from: X.E3m */
/* loaded from: classes6.dex */
public final class C29971E3m extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f1563$t;
    public final Object A00;
    public final Object A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29971E3m(int i, Object obj, Object obj2) {
        super(1);
        this.f1563$t = i;
        this.A00 = obj;
        this.A01 = obj2;
    }

    public static C49332Fj A00(Object obj, Object obj2, int i) {
        return new C49332Fj(new C29971E3m(i, obj, obj2));
    }

    /* JADX WARN: Code restructure failed: missing block: B:1128:0x036f, code lost:
    
        if (r0 == null) goto L1126;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:1046:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:1049:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:1051:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:1054:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:1056:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:1120:0x02f9  */
    /* JADX WARN: Removed duplicated region for block: B:1383:0x0ce6  */
    /* JADX WARN: Type inference failed for: r1v106, types: [X.1GB, X.BrB] */
    /* JADX WARN: Type inference failed for: r9v2, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r9v3, types: [java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r9v4, types: [X.0kr] */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) throws JSONException, NumberFormatException {
        ?? A1R;
        Context context;
        C0X0 c0x0;
        Integer numValueOf;
        Integer num;
        Integer num2;
        Integer numA11;
        C34558GbV c34558GbV;
        Integer num3;
        InterfaceC44436Kwe interfaceC44436Kwe;
        boolean z;
        Integer num4;
        View viewA00;
        View.OnClickListener onClickListener;
        C34076G3n c34076G3n;
        DWN dwn;
        String str;
        LithoView lithoView;
        int i;
        String str2;
        String str3;
        String str4;
        MediaResource mediaResource;
        C22827AsL c22827AsLA2N;
        ThreadKey threadKeyA05;
        Long l;
        String str5;
        Long l2;
        boolean z2;
        FbUserSession fbUserSession;
        String str6;
        String str7;
        DAT dat;
        int i2;
        List<ChatTemplate> list;
        switch (this.f1563$t) {
            case 0:
                AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
                C24750yX.A0G(abstractC1519679d, 0);
                ContentAppAttribution contentAppAttribution = (ContentAppAttribution) this.A00;
                C58462jc c58462jc = (C58462jc) abstractC1519679d.A03;
                GBV gbv = new GBV();
                gbv.A00(contentAppAttribution);
                GQ9.A01(c58462jc, gbv);
                return new ContentAppAttribution(gbv);
            case 1:
                InterfaceC22212Ahp interfaceC22212Ahp = ((C144476ot) this.A01).A00;
                C174088Ay c174088Ay = (C174088Ay) this.A00;
                int i3 = c174088Ay.A00;
                HeterogeneousMap heterogeneousMapA00 = c174088Ay.A00();
                C24750yX.A0C(heterogeneousMapA00);
                interfaceC22212Ahp.BQb(heterogeneousMapA00, i3);
                return C0Es.A00;
            case 2:
                InterfaceC161587hM interfaceC161587hM = (InterfaceC161587hM) obj;
                C5O6 c5o6 = (C5O6) this.A01;
                AnonymousClass289 anonymousClass289 = C5O6.A09;
                c5o6.A09(interfaceC161587hM);
                if (interfaceC161587hM != null) {
                    FbUserSession fbUserSession2 = c5o6.A00;
                    if (!C18N.A1X(C1CO.A08(), 36319136812186612L) && !c5o6.A05.getAndSet(true) && (interfaceC161587hM instanceof C143786nl) && (dwn = (DWN) interfaceC161587hM) != null) {
                        A21 a21 = (A21) C273418w.A0D(c5o6.A02);
                        Long lA12 = AbstractC165607oQ.A12(c5o6.A03);
                        C174088Ay c174088Ay2 = dwn.A02;
                        a21.A01(fbUserSession2, lA12, c174088Ay2.A0G);
                        ((A21) C273418w.A0D(c5o6.A02)).A01(fbUserSession2, lA12, c174088Ay2.A0H);
                    }
                }
                return C0Es.A00;
            case 3:
                InterfaceC162937jd interfaceC162937jd = ((C24330Be3) this.A01).A03.A08;
                if (interfaceC162937jd != null) {
                    interfaceC162937jd.Ca2();
                }
                return C0Es.A00;
            case 4:
                C4b5 c4b5A0F = AbstractC165617oR.A0F(obj);
                C25205BsH c25205BsH = (C25205BsH) this.A01;
                viewA00 = c4b5A0F.A00();
                onClickListener = c25205BsH.A04;
                if (onClickListener != null) {
                    onClickListener.onClick(viewA00);
                }
                return C0Es.A00;
            case 5:
                C4b5 c4b5A0F2 = AbstractC165617oR.A0F(obj);
                C25205BsH c25205BsH2 = (C25205BsH) this.A01;
                viewA00 = c4b5A0F2.A00();
                onClickListener = c25205BsH2.A05;
                onClickListener.onClick(viewA00);
                return C0Es.A00;
            case 6:
                ((C24475BgO) this.A01).A03.C13("click_on_empty");
                return C0Es.A00;
            case 7:
                C35254Gon c35254Gon = ((C24756Bkv) this.A01).A03;
                if (c35254Gon != null && (c34076G3n = ((C30603EVs) c35254Gon.A00).A03) != null) {
                    c34076G3n.A02.A01(null, C0RG.A0C, C0RG.A01, ECE.A00(152));
                }
                return C0Es.A00;
            case 8:
                C4b5 c4b5A0F3 = AbstractC165617oR.A0F(obj);
                C24477BgQ c24477BgQ = (C24477BgQ) this.A01;
                c4b5A0F3.A00();
                int i4 = c24477BgQ.A01;
                C27268Crg c27268Crg = c24477BgQ.A04;
                C25496BxY.A07(c27268Crg.A01, c27268Crg.A02, c27268Crg.A03, i4, AnonymousClass001.A1P(i4, c27268Crg.A00));
                return C0Es.A00;
            case 9:
                C27484Cvt c27484CvtA0P = AbstractC22355AkG.A0P(obj);
                C24332Be5 c24332Be5 = (C24332Be5) this.A01;
                String strA00 = c27484CvtA0P.A00();
                C2JG c2jg = (C2JG) this.A00;
                c24332Be5.A01.CZH(strA00);
                c2jg.A04(Integer.valueOf(strA00.length()));
                return C0Es.A00;
            case 10:
                C4b5 c4b5 = (C4b5) obj;
                C24750yX.A0G(c4b5, 0);
                C24719BkK c24719BkK = (C24719BkK) this.A01;
                viewA00 = c4b5.A00();
                onClickListener = c24719BkK.A00;
                String str8 = c24719BkK.A05;
                String str9 = c24719BkK.A04;
                AbstractC272018e.A05(82571);
                C27689Czy.A00(str8, str9, false);
                onClickListener.onClick(viewA00);
                return C0Es.A00;
            case 11:
                viewA00 = AbstractC165617oR.A0F(obj).A00();
                onClickListener = ((C24719BkK) this.A01).A01;
                onClickListener.onClick(viewA00);
                return C0Es.A00;
            case 12:
                C27223Cqs c27223Cqs = ((C24939Bns) this.A01).A01;
                SuggestedReplyBadSuggestionReasonsBottomSheet suggestedReplyBadSuggestionReasonsBottomSheet = c27223Cqs.A02;
                suggestedReplyBadSuggestionReasonsBottomSheet.A0z();
                JXV jxv = suggestedReplyBadSuggestionReasonsBottomSheet.A00;
                if (jxv != null) {
                    FbUserSession fbUserSession3 = c27223Cqs.A00;
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append("bad_suggestion:");
                    jxv.A02(fbUserSession3, AnonymousClass001.A0b(suggestedReplyBadSuggestionReasonsBottomSheet.A02, sbA0k));
                }
                interfaceC44436Kwe = suggestedReplyBadSuggestionReasonsBottomSheet.A01;
                if (interfaceC44436Kwe != null) {
                    z = true;
                    num4 = C0RG.A0C;
                    interfaceC44436Kwe.ByN(z, num4);
                }
                return C0Es.A00;
            case 13:
                SuggestedReplyBadSuggestionReasonsBottomSheet suggestedReplyBadSuggestionReasonsBottomSheet2 = ((C24939Bns) this.A01).A01.A02;
                suggestedReplyBadSuggestionReasonsBottomSheet2.A0z();
                interfaceC44436Kwe = suggestedReplyBadSuggestionReasonsBottomSheet2.A01;
                if (interfaceC44436Kwe != null) {
                    z = true;
                    num4 = C0RG.A0N;
                    interfaceC44436Kwe.ByN(z, num4);
                }
                return C0Es.A00;
            case 14:
                IntentFilter intentFilter = new IntentFilter(AbstractC44809L6o.A00(109));
                Context context2 = (Context) this.A00;
                if (context2 != null) {
                    C03Z.A01((BroadcastReceiver) this.A01, context2, intentFilter, null, "com.google.android.gms.auth.api.phone.permission.SEND", true);
                }
                return C0Es.A00;
            case 15:
                AbstractC22358AkJ.A12(((C92134Sl) this.A01).A00, (Function1) this.A00, 2132023306);
                return C0Es.A00;
            case 16:
                C26776CjN c26776CjN = ((C24183Bbg) this.A01).A01.A00.A02;
                if (c26776CjN != null) {
                    ChatHeadsInterstitialNuxFragment chatHeadsInterstitialNuxFragment = c26776CjN.A00;
                    try {
                        ((C06I) C273418w.A0D(chatHeadsInterstitialNuxFragment.A04)).A01().A0D(((L77) C273418w.A0D(chatHeadsInterstitialNuxFragment.A03)).A01(false), chatHeadsInterstitialNuxFragment, 82);
                    } catch (ActivityNotFoundException e) {
                        C18960nH.A0J("ChatHeadsInterstitialNuxFragment", "Unable to find activity for ACTION_MANAGE_OVERLAY_PERMISSION", e);
                    }
                }
                return C0Es.A00;
            case 17:
                C26776CjN c26776CjN2 = ((C24183Bbg) this.A01).A01.A00.A02;
                if (c26776CjN2 != null) {
                    ChatHeadsInterstitialNuxFragment.A06(c26776CjN2.A00);
                }
                return C0Es.A00;
            case 18:
                C154707Kh c154707Kh = (C154707Kh) this.A01;
                InterfaceC881248q interfaceC881248q = (InterfaceC881248q) this.A00;
                AbstractC272018e.A05(83068);
                D00.A00(c154707Kh.A00, AbstractC480329m.A00(interfaceC881248q));
                return C0Es.A00;
            case 19:
                if (AnonymousClass001.A1U(obj)) {
                }
                return C0Es.A00;
            case 20:
                RemoveMemberOptionsBottomSheetFragment removeMemberOptionsBottomSheetFragment = (RemoveMemberOptionsBottomSheetFragment) this.A01;
                BSk bSk = (BSk) this.A00;
                C26303CbC c26303CbC = RemoveMemberOptionsBottomSheetFragment.A07;
                if (removeMemberOptionsBottomSheetFragment.A1J() != null) {
                    D8d d8d = removeMemberOptionsBottomSheetFragment.A03;
                    if (d8d == null) {
                        str5 = "adminActionsUiHelper";
                    } else {
                        Activity activityA1J = removeMemberOptionsBottomSheetFragment.A1J();
                        C24750yX.A0C(activityA1J);
                        MigColorScheme migColorScheme = removeMemberOptionsBottomSheetFragment.A04;
                        if (migColorScheme == null) {
                            str5 = "colorScheme";
                        } else {
                            boolean zA1N = AnonymousClass001.A1N((removeMemberOptionsBottomSheetFragment.A02 > 0L ? 1 : (removeMemberOptionsBottomSheetFragment.A02 == 0L ? 0 : -1)));
                            boolean zA03 = C1289065j.A00.A03(removeMemberOptionsBottomSheetFragment.A01);
                            User user = removeMemberOptionsBottomSheetFragment.A05;
                            if (user == null) {
                                str5 = "user";
                            } else {
                                C24750yX.A0G(bSk, 3);
                                boolean z3 = bSk.A00;
                                boolean z4 = bSk.A02;
                                if (z3) {
                                    if (z4) {
                                        i2 = 2132019237;
                                        if (zA03) {
                                            i2 = 2132019238;
                                        }
                                    } else {
                                        i2 = 2132031614;
                                        if (zA03) {
                                            i2 = 2132031576;
                                        }
                                    }
                                } else if (z4) {
                                    i2 = 2132031546;
                                    if (zA03) {
                                        i2 = 2132031547;
                                    }
                                } else {
                                    i2 = 2132031559;
                                    if (zA03) {
                                        i2 = 2132031571;
                                    }
                                }
                                String strA0f = C18O.A0f(activityA1J, user.A0a.firstName, i2);
                                C24750yX.A0F(strA0f);
                                d8d.A02(activityA1J, migColorScheme, strA0f, zA1N);
                            }
                        }
                    }
                    C24750yX.A0O(str5);
                    throw C0RU.createAndThrow();
                }
                AbstractC22359AkK.A1D(removeMemberOptionsBottomSheetFragment, removeMemberOptionsBottomSheetFragment.getParentFragmentManager());
                return C0Es.A00;
            case 21:
                LiveData liveData = (LiveData) this.A00;
                C23116AxS c23116AxS = ((CVF) this.A01).A05;
                if (c23116AxS != null) {
                    liveData.setValue(c23116AxS.getValue());
                    return C0Es.A00;
                }
                str5 = "memberListResource";
                C24750yX.A0O(str5);
                throw C0RU.createAndThrow();
            case 22:
                C27033Cnj c27033Cnj = (C27033Cnj) obj;
                C24750yX.A0G(c27033Cnj, 0);
                C24480BgT c24480BgT = (C24480BgT) this.A01;
                Object obj2 = this.A00;
                String str10 = c27033Cnj.A00;
                if (str10 != null && str10.length() == 6) {
                    GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                    GraphQlQueryParamSet.A00(AbstractC93734aB.A0Q(GraphQlCallInput.A02, str10, "code"), graphQlQueryParamSetA0U, "input");
                    C1E6.A0E(new C28533DcN(obj2, c24480BgT, 3), AbstractC22353AkE.A0M(c24480BgT.A00).A06(C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(C23493BAk.class, "CheckSchoolEmailVerificationCode", null, null, "fbandroid", -1414046653, 0, 1003555594L, 1003555594L, false, true))), new ExecutorC28915Diq(AbstractC93734aB.A0W(), 2));
                }
                return C0Es.A00;
            case 23:
                C24480BgT c24480BgT2 = (C24480BgT) this.A01;
                GraphQlQueryParamSet graphQlQueryParamSetA0U2 = AbstractC93734aB.A0U();
                AnonymousClass067 anonymousClass067 = GraphQlCallInput.A02;
                String str11 = c24480BgT2.A04;
                C24750yX.A0G(str11, 0);
                GraphQlQueryParamSet.A00(AbstractC93734aB.A0Q(anonymousClass067, str11, "school_email"), graphQlQueryParamSetA0U2, "input");
                AbstractC22353AkE.A0M(c24480BgT2.A00).A06(C99824lL.A02(graphQlQueryParamSetA0U2, new C84803wu(C23491BAi.class, "MatchEmailToSchool", null, null, "fbandroid", -692874217, 0, 548159541L, 548159541L, false, true)));
                return C0Es.A00;
            case 24:
                ChannelCreationViewState channelCreationViewState = (ChannelCreationViewState) obj;
                int iOrdinal = channelCreationViewState.A00.ordinal();
                if (iOrdinal == 2) {
                    ((C34820Gfu) this.A00).DDQ();
                    CommunityChannelPrivacyType communityChannelPrivacyType = channelCreationViewState.A01;
                    CommunityChannelPrivacyType communityChannelPrivacyType2 = CommunityChannelPrivacyType.ANNOUNCEMENT;
                    long jLongValue = 0;
                    C23336B4g c23336B4g = (C23336B4g) this.A01;
                    ChannelCreationViewState channelCreationViewStateA00 = C27807D5h.A00(c23336B4g);
                    if (communityChannelPrivacyType == communityChannelPrivacyType2) {
                        if (channelCreationViewStateA00 != null && (l2 = channelCreationViewStateA00.A06) != null) {
                            jLongValue = l2.longValue();
                        }
                        threadKeyA05 = ThreadKey.A04(jLongValue);
                    } else {
                        if (channelCreationViewStateA00 != null && (l = channelCreationViewStateA00.A06) != null) {
                            jLongValue = l.longValue();
                        }
                        threadKeyA05 = ThreadKey.A05(jLongValue);
                    }
                    C24750yX.A0F(threadKeyA05);
                    ChannelCreationViewState channelCreationViewStateA002 = C27807D5h.A00(c23336B4g);
                    String str12 = channelCreationViewStateA002 != null ? channelCreationViewStateA002.A0A : null;
                    ChannelCreationViewState channelCreationViewStateA003 = C27807D5h.A00(c23336B4g);
                    CWy cWy = (CWy) C273418w.A0D(c23336B4g.A09);
                    FbUserSession fbUserSession4 = c23336B4g.A00;
                    if (fbUserSession4 == null) {
                        str5 = "fbUserSession";
                    } else {
                        Context contextRequireContext = c23336B4g.requireContext();
                        InterfaceC875145m interfaceC875145m = c23336B4g.A01;
                        if (interfaceC875145m == null) {
                            str5 = "contentViewManager";
                        } else {
                            cWy.A00(contextRequireContext, c23336B4g.mView, fbUserSession4, interfaceC875145m, channelCreationViewStateA003.A01, threadKeyA05, channelCreationViewStateA003.A04, C23336B4g.__redex_internal_original_name, channelCreationViewStateA003.A09, C23336B4g.A09(c23336B4g) ? "first_chat_creation_sheet" : channelCreationViewStateA003.A0C, str12);
                        }
                    }
                    C24750yX.A0O(str5);
                    throw C0RU.createAndThrow();
                }
                if (iOrdinal == 1) {
                    ((C34820Gfu) this.A00).ABM();
                } else if (iOrdinal != 3) {
                    ((C34820Gfu) this.A00).DDQ();
                } else {
                    C18960nH.A0E(C23337B4h.__redex_internal_original_name, "Failed to create channel.");
                    ((C34820Gfu) this.A00).DDQ();
                    C27807D5h c27807D5hA01 = C23336B4g.A01((C23336B4g) this.A01);
                    C27807D5h.A01(ChannelCreationViewState.A01(ChannelCreationRequestStatus.A04, c27807D5hA01.A02(), null, null, null, null, null, null, null, null, null, null, null, null, null, 245759, false, false), c27807D5hA01);
                }
                C23336B4g c23336B4g2 = (C23336B4g) this.A01;
                int i5 = C23336B4g.A0E;
                C27566Cxk c27566Cxk = (C27566Cxk) AbstractC272018e.A05(82396);
                c23336B4g2.requireArguments();
                FbUserSession fbUserSession5 = c23336B4g2.A00;
                str = "fbUserSession";
                if (fbUserSession5 != null) {
                    LithoView lithoView2 = c23336B4g2.A02;
                    str5 = "lithoView";
                    if (lithoView2 != null) {
                        C41681s6 c41681s6A0O = AbstractC22352AkD.A0O(lithoView2);
                        MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(c23336B4g2.A0A);
                        EnumC34121dP enumC34121dP = C23336B4g.A09(c23336B4g2) ? EnumC34121dP.A03 : EnumC34121dP.A02;
                        String str13 = channelCreationViewState.A0B;
                        CommunityChannelPrivacyType communityChannelPrivacyType3 = channelCreationViewState.A01;
                        if (c23336B4g2.A00 != null) {
                            boolean zA01 = c27566Cxk.A01(str13);
                            boolean z5 = communityChannelPrivacyType3 == CommunityChannelPrivacyType.ANNOUNCEMENT;
                            C28261DSh c28261DShA00 = C28261DSh.A00(c23336B4g2, 51);
                            C26784CjV c26784CjV = c23336B4g2.A0B;
                            C27807D5h c27807D5hA012 = C23336B4g.A01(c23336B4g2);
                            if (c27807D5hA012.A02().A0F) {
                                z2 = true;
                                if (c27807D5hA012.A02().A01 != CommunityChannelPrivacyType.PUBLIC) {
                                }
                                boolean zA1W = C18O.A1W(C27807D5h.A00(c23336B4g2).A02, MessengerApprovalMode.A03);
                                boolean zA09 = C23336B4g.A09(c23336B4g2);
                                String str14 = channelCreationViewState.A09;
                                Long l3 = channelCreationViewState.A04;
                                boolean zA0A = C23336B4g.A0A(str14, l3);
                                CommunityCategory communityCategory = c23336B4g2.A06;
                                Cu6 cu6 = AbstractC26636Ch1.A00;
                                fbUserSession = c23336B4g2.A00;
                                if (fbUserSession != null) {
                                    c23336B4g2.requireContext();
                                    boolean zA00 = cu6.A00(fbUserSession, str14 != null ? C18O.A0c(str14) : null, l3);
                                    String str15 = channelCreationViewState.A08;
                                    ImmutableList immutableListA00 = C27816D5r.A00(channelCreationViewState.A0D);
                                    E6N e6n = c23336B4g2.A04;
                                    if (e6n != null) {
                                        boolean z6 = channelCreationViewState.A0E;
                                        Boolean boolValueOf = Boolean.valueOf(zA09);
                                        C18O.A1N(migColorSchemeA0o, 3, str13);
                                        C24750yX.A0G(c26784CjV, 11);
                                        C24750yX.A0G(immutableListA00, 21);
                                        ?? c25144BrB = new C25144BrB();
                                        c25144BrB.A00 = fbUserSession5;
                                        c25144BrB.A01 = c41681s6A0O;
                                        c25144BrB.A04 = migColorSchemeA0o;
                                        c25144BrB.A05 = enumC34121dP;
                                        c25144BrB.A0D = str13;
                                        c25144BrB.A0J = z5;
                                        c25144BrB.A0I = zA01;
                                        c25144BrB.A06 = c28261DShA00;
                                        c25144BrB.A02 = c26784CjV;
                                        c25144BrB.A0H = z2;
                                        c25144BrB.A0K = zA1W;
                                        c25144BrB.A09 = boolValueOf;
                                        c25144BrB.A0F = zA0A;
                                        c25144BrB.A0E = zA00;
                                        c25144BrB.A07 = communityCategory;
                                        c25144BrB.A0C = str14;
                                        c25144BrB.A0A = l3;
                                        c25144BrB.A0B = str15;
                                        c25144BrB.A08 = immutableListA00;
                                        c25144BrB.A03 = e6n;
                                        c25144BrB.A0G = z6;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        LithoView lithoView3 = c23336B4g2.A02;
                                        lithoView = lithoView3;
                                        c22827AsLA2N = c25144BrB;
                                        break;
                                    } else {
                                        str5 = "defaultCreationChannelImage";
                                    }
                                }
                            }
                            z2 = false;
                            boolean zA1W2 = C18O.A1W(C27807D5h.A00(c23336B4g2).A02, MessengerApprovalMode.A03);
                            boolean zA092 = C23336B4g.A09(c23336B4g2);
                            String str142 = channelCreationViewState.A09;
                            Long l32 = channelCreationViewState.A04;
                            boolean zA0A2 = C23336B4g.A0A(str142, l32);
                            CommunityCategory communityCategory2 = c23336B4g2.A06;
                            Cu6 cu62 = AbstractC26636Ch1.A00;
                            fbUserSession = c23336B4g2.A00;
                            if (fbUserSession != null) {
                            }
                        }
                    }
                    C24750yX.A0O(str5);
                    throw C0RU.createAndThrow();
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 25:
                ThreadSummaryDataModel threadSummaryDataModel = (ThreadSummaryDataModel) obj;
                C24750yX.A0G(threadSummaryDataModel, 0);
                C23337B4h c23337B4h = (C23337B4h) this.A01;
                c23337B4h.A06 = threadSummaryDataModel.A00;
                C23337B4h.A06(c23337B4h);
                C23337B4h.A05(c23337B4h);
                Bundle bundle = (Bundle) this.A00;
                C23337B4h.A03(bundle, c23337B4h);
                C23337B4h.A07(c23337B4h);
                C23337B4h.A02(bundle, c23337B4h);
                C23337B4h.A08(c23337B4h);
                return C0Es.A00;
            case 26:
                ThreadSummaryDataModel threadSummaryDataModel2 = (ThreadSummaryDataModel) obj;
                C24750yX.A0G(threadSummaryDataModel2, 0);
                C23335B4f c23335B4f = (C23335B4f) this.A01;
                ThreadSummary threadSummary = threadSummaryDataModel2.A00;
                if (threadSummary != null) {
                    c23335B4f.A08 = threadSummary;
                    C23335B4f.A01((Bundle) this.A00, c23335B4f);
                    C23335B4f.A03(c23335B4f);
                }
                return C0Es.A00;
            case 27:
                InterfaceC30160EAu interfaceC30160EAu = ((C24857BmY) this.A01).A03;
                ImmutableList immutableList = (ImmutableList) this.A00;
                C24750yX.A0F(immutableList);
                interfaceC30160EAu.C88(immutableList);
                return C0Es.A00;
            case 28:
                ((C24857BmY) this.A01).A03.C2h((EmojiGradientModel) this.A00);
                return C0Es.A00;
            case 29:
                ThreadSummary threadSummaryA0j = AbstractC22358AkJ.A0j(obj);
                if (threadSummaryA0j != null) {
                    C34558GbV c34558GbV2 = (C34558GbV) this.A01;
                    c34558GbV2.A0e = GSl.A00.A05(c34558GbV2.A07, c34558GbV2.A0J, threadSummaryA0j);
                    C34558GbV.A04(c34558GbV2, null);
                    C30604EVu.A0C(((C33724FuZ) this.A00).A00);
                }
                return C0Es.A00;
            case 30:
                Community community = (Community) obj;
                if (community != null) {
                    C34558GbV c34558GbV3 = (C34558GbV) this.A01;
                    FbUserSession fbUserSession6 = c34558GbV3.A07;
                    C24750yX.A0G(fbUserSession6, 0);
                    c34558GbV3.A0e = !((C52712Wn) C1C7.A05(fbUserSession6, 67855)).A00(21, AbstractC22357AkI.A0B(community)) ? null : community.A0V;
                    c34558GbV3.A0J = community.A0L;
                    c34558GbV3.A0a = community.A0R;
                    C34558GbV.A04(c34558GbV3, community);
                    C30604EVu.A0C(((C33724FuZ) this.A00).A00);
                }
                return C0Es.A00;
            case 31:
                C34558GbV c34558GbV4 = (C34558GbV) this.A01;
                c34558GbV4.A0R = (ImmutableList) obj;
                Map map = c34558GbV4.A0j;
                map.put("SUGGESTED_GROUP", AbstractC22353AkE.A0q(C18O.A1Y(map.get("SUGGESTED_GROUP"), false)));
                C30604EVu.A0C(((C33724FuZ) this.A00).A00);
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                ImmutableList immutableList2 = c34558GbV4.A0R;
                if (immutableList2 != null) {
                    Iterator it = immutableList2.iterator();
                    while (it.hasNext()) {
                        arrayListA0t.add(((DirectInvitePresetModel) it.next()).A06);
                    }
                }
                C27743D2e c27743D2e = (C27743D2e) C273418w.A0D(c34558GbV4.A09);
                String strA0j = C18O.A0j(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, arrayListA0t, null);
                C24750yX.A0G(strA0j, 0);
                C273418w.A0C(c27743D2e.A00).markerAnnotate(833037423, "preset_list", strA0j);
                C273418w.A0C(c27743D2e.A00).markerEnd(833037423, (short) 2);
                return C0Es.A00;
            case 32:
                LinkedHashMap linkedHashMapA10 = C18N.A10();
                C4GG c4ggA0e = C18N.A0e((ImmutableCollection) obj);
                while (c4ggA0e.hasNext()) {
                    C31739Ere c31739Ere = (C31739Ere) c4ggA0e.next();
                    C2MQ c2mq = new C2MQ();
                    long j = c31739Ere.A00;
                    c2mq.A02(ThreadKey.A0A(j));
                    c2mq.A0c = EnumC28011By.A0M;
                    c2mq.A1s = c31739Ere.A09;
                    c2mq.A1k = c31739Ere.A08;
                    ImmutableList.Builder builder = ImmutableList.builder();
                    try {
                        Uri uriA04 = C0C4.A04(c31739Ere.A05);
                        if (uriA04 != null) {
                            builder.add((Object) uriA04);
                        }
                    } catch (SecurityException | UnsupportedOperationException unused) {
                    }
                    String str16 = c31739Ere.A06;
                    if (str16 != null) {
                        try {
                            Uri uriA042 = C0C4.A04(str16);
                            if (uriA042 != null) {
                                builder.add((Object) uriA042);
                            }
                        } catch (SecurityException | UnsupportedOperationException unused2) {
                        }
                    }
                    c2mq.A1A = builder.build();
                    linkedHashMapA10.put(Long.valueOf(j), new ThreadSummary(c2mq));
                    if (linkedHashMapA10.size() >= 3 && (num3 = ((C34558GbV) this.A01).A0V) != C0RG.A0u && num3 != C0RG.A0j) {
                        c34558GbV = (C34558GbV) this.A01;
                        c34558GbV.A0S = ImmutableList.copyOf(linkedHashMapA10.values());
                        if (c34558GbV.A0V == C0RG.A0u) {
                            c34558GbV.A0s = true;
                        }
                        C30604EVu.A0C(((C33724FuZ) this.A00).A00);
                        return C0Es.A00;
                    }
                }
                c34558GbV = (C34558GbV) this.A01;
                c34558GbV.A0S = ImmutableList.copyOf(linkedHashMapA10.values());
                if (c34558GbV.A0V == C0RG.A0u) {
                }
                C30604EVu.A0C(((C33724FuZ) this.A00).A00);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                ThreadSummaryDataModel threadSummaryDataModel3 = (ThreadSummaryDataModel) obj;
                C24750yX.A0G(threadSummaryDataModel3, 0);
                C34558GbV c34558GbV5 = (C34558GbV) this.A01;
                ThreadSummary threadSummary2 = threadSummaryDataModel3.A00;
                c34558GbV5.A0P = threadSummary2;
                if (threadSummary2 != null) {
                    AbstractC22352AkD.A1V(this.A00, threadSummary2);
                }
                return C0Es.A00;
            case 34:
                C24584Bi9 c24584Bi9 = (C24584Bi9) this.A01;
                C479229a c479229a = (C479229a) this.A00;
                MigColorScheme migColorScheme2 = c24584Bi9.A05;
                C0X0 c0x02 = c24584Bi9.A01;
                long j2 = c24584Bi9.A00;
                C4P c4p = c24584Bi9.A04;
                AbstractC272018e.A05(68401);
                C273418w c273418wA01 = C273318u.A01(AbstractC22353AkE.A08(c479229a.A06.A0C), 65696);
                C273418w c273418wA0S = AbstractC22354AkF.A0S();
                Context contextA00 = AbstractC480329m.A00(c479229a);
                C24750yX.A0I(contextA00, migColorScheme2);
                C23061AwO c23061AwO = new C23061AwO(contextA00, migColorScheme2);
                c23061AwO.A0P(c4p.A01);
                c23061AwO.A0N(new DBZ(c0x02, c273418wA01, c273418wA0S, c4p, c24584Bi9, j2), new String[]{AbstractC480029j.A08(c479229a, 2132019815)});
                AbstractC22355AkG.A17(c23061AwO);
                return true;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                C24481BgU c24481BgU = (C24481BgU) this.A01;
                C26788CjZ c26788CjZ = c24481BgU.A02;
                BVI bvi = c24481BgU.A03;
                C24750yX.A0G(bvi, 0);
                B4M b4m = c26788CjZ.A00;
                InterfaceC875145m interfaceC875145m2 = b4m.A00;
                if (interfaceC875145m2 != null) {
                    HashSet hashSetA0x = AnonymousClass001.A0x();
                    String str17 = bvi.A01;
                    ThreadKey threadKey = b4m.A02;
                    if (threadKey != null) {
                        C34491e2.A07(interfaceC875145m2, new C70203Jt(EnumC28011By.A0D, threadKey, b4m.A03, Long.valueOf(bvi.A00), str17, AbstractC93764aE.A0e("folderName", hashSetA0x, hashSetA0x), true, false));
                        return C0Es.A00;
                    }
                    str = "threadKey";
                } else {
                    str = "contentViewManager";
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 36:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                C26789Cja c26789Cja = ((C24585BiA) this.A01).A02;
                long j3 = ((ThreadSummary) this.A00).A0i.A04;
                B4D b4d = c26789Cja.A00;
                b4d.A00 = j3;
                C26805Cjq c26805Cjq = b4d.A02;
                if (c26805Cjq != null) {
                    String strValueOf = j3 == -1 ? null : String.valueOf(j3);
                    C25663C0v c25663C0v = c26805Cjq.A00;
                    c25663C0v.A03 = strValueOf;
                    C25663C0v.A03(c25663C0v);
                }
                B4D.A01(b4d);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                AbstractC22357AkI.A0G(((CTE) this.A01).A01).A00((MutableLiveData) this.A00, Integer.valueOf(AbstractC22359AkK.A05(((CSP) obj).A00) - 1));
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                C23339B4j c23339B4j = (C23339B4j) this.A01;
                C24750yX.A0F(obj);
                Object obj3 = this.A00;
                LithoView lithoView4 = c23339B4j.A02;
                if (lithoView4 != null) {
                    C41681s6 c41681s6A0O2 = AbstractC22352AkD.A0O(lithoView4);
                    Context contextRequireContext2 = c23339B4j.requireContext();
                    DAT dat2 = c23339B4j.A03;
                    if (dat2 != null) {
                        InterfaceC875145m interfaceC875145m3 = c23339B4j.A01;
                        if (interfaceC875145m3 != null) {
                            C26712CiL c26712CiL = (C26712CiL) C1Y5.A00("com_facebook_messaging_communitymessaging_plugins_interfaces_communitycreationaccessory_CommunityCreationInterfaceSpec", "Core", new Object[]{obj3, contextRequireContext2, c41681s6A0O2, dat2, interfaceC875145m3, c23339B4j.getViewLifecycleOwner(), c23339B4j.getChildFragmentManager(), C23339B4j.A01(c23339B4j), c23339B4j.A04, c23339B4j.A05, c23339B4j.A0A});
                            C26u c26uA01 = C26D.A01(c41681s6A0O2, null, 0);
                            DB3 db3 = c26712CiL.A00;
                            AtomicInteger atomicIntegerA15 = C18N.A15();
                            C1YE c1ye = db3.A0I;
                            c1ye.A05("messaging.communitymessaging.communitycreationaccessory.CommunityCreationInterfaceSpec", "getCommunityCreationRow");
                            try {
                                ArrayList arrayListA0u = AnonymousClass001.A0u(DB3.A00(db3));
                                try {
                                    if (DB3.A06(db3)) {
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye.A04("messaging.communitymessaging.communitycreationaccessory.communitycreationtitlebaraccessory.CommunityCreationTitleBarImplementation", "getCommunityCreationRow");
                                        try {
                                            CommunityCreationTitleBarImplementation communityCreationTitleBarImplementation = db3.A0F;
                                            FbUserSession fbUserSession7 = communityCreationTitleBarImplementation.A02;
                                            MigColorScheme migColorSchemeA0o2 = AbstractC165627oS.A0o(communityCreationTitleBarImplementation.A04);
                                            InterfaceC875145m interfaceC875145m4 = communityCreationTitleBarImplementation.A03;
                                            DAT dat3 = communityCreationTitleBarImplementation.A05;
                                            LifecycleOwner lifecycleOwner = communityCreationTitleBarImplementation.A01;
                                            String str18 = communityCreationTitleBarImplementation.A08;
                                            C4CP c4cp = communityCreationTitleBarImplementation.A06;
                                            Long l4 = communityCreationTitleBarImplementation.A07;
                                            C24750yX.A0G(fbUserSession7, 1);
                                            AbstractC22363AkO.A1V(migColorSchemeA0o2, interfaceC875145m4, dat3, lifecycleOwner, str18);
                                            C24722BkN c24722BkN = new C24722BkN();
                                            c24722BkN.A01 = fbUserSession7;
                                            c24722BkN.A05 = migColorSchemeA0o2;
                                            c24722BkN.A02 = interfaceC875145m4;
                                            c24722BkN.A03 = dat3;
                                            c24722BkN.A00 = lifecycleOwner;
                                            c24722BkN.A07 = str18;
                                            c24722BkN.A04 = c4cp;
                                            c24722BkN.A06 = l4;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            arrayListA0u.add(c24722BkN);
                                            C18P.A18(c1ye);
                                        } catch (Exception e2) {
                                            throw e2;
                                        }
                                    }
                                    if (DB3.A03(db3)) {
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye.A04("messaging.communitymessaging.communitycreationaccessory.communitycreationimageaccessory.CommunityCreationImageImplementation", "getCommunityCreationRow");
                                        CommunityCreationImageImplementation communityCreationImageImplementation = db3.A0C;
                                        MutableLiveData mutableLiveData = communityCreationImageImplementation.A05.A00;
                                        CommunityCreationState communityCreationState = (CommunityCreationState) mutableLiveData.getValue();
                                        Uri uri = (communityCreationState == null || (mediaResource = communityCreationState.A02) == null) ? null : mediaResource.A0G;
                                        CommunityCreationState communityCreationState2 = (CommunityCreationState) mutableLiveData.getValue();
                                        if (communityCreationState2 == null || (str4 = communityCreationState2.A0C) == null) {
                                            str4 = "";
                                        }
                                        Uri uriA0F = AbstractC93734aB.A0F(str4);
                                        if (uri == null) {
                                            uri = uriA0F;
                                        }
                                        FbUserSession fbUserSession8 = communityCreationImageImplementation.A02;
                                        C0X0 c0x03 = communityCreationImageImplementation.A01;
                                        MigColorScheme migColorSchemeA0o3 = AbstractC165627oS.A0o(communityCreationImageImplementation.A03);
                                        C26791Cjc c26791Cjc = communityCreationImageImplementation.A04;
                                        C18Q.A0W(fbUserSession8, c0x03, migColorSchemeA0o3);
                                        C24591BiG c24591BiG = new C24591BiG();
                                        c24591BiG.A03 = fbUserSession8;
                                        c24591BiG.A02 = c0x03;
                                        c24591BiG.A05 = migColorSchemeA0o3;
                                        c24591BiG.A01 = uri;
                                        c24591BiG.A00 = 2132024947;
                                        c24591BiG.A04 = c26791Cjc;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        arrayListA0u.add(c24591BiG);
                                        C18P.A18(c1ye);
                                    }
                                    if (DB3.A04(db3)) {
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye.A04("messaging.communitymessaging.communitycreationaccessory.communitycreationnameinputaccessory.CommunityCreationNameInputImplementation", "getCommunityCreationRow");
                                        CommunityCreationNameInputImplementation communityCreationNameInputImplementation = db3.A0D;
                                        FbUserSession fbUserSession9 = communityCreationNameInputImplementation.A01;
                                        C41681s6 c41681s6 = communityCreationNameInputImplementation.A03;
                                        MigColorScheme migColorSchemeA0o4 = AbstractC165627oS.A0o(communityCreationNameInputImplementation.A02);
                                        C49332Fj c49332FjA0b = AbstractC165607oQ.A0b(C29964E3f.A00(communityCreationNameInputImplementation, 25));
                                        CommunityCreationState communityCreationStateA00 = DAT.A00(communityCreationNameInputImplementation.A04);
                                        if (communityCreationStateA00 == null || (str3 = communityCreationStateA00.A09) == null) {
                                            str3 = "";
                                        }
                                        C18Q.A0W(fbUserSession9, c41681s6, migColorSchemeA0o4);
                                        C24592BiH c24592BiH = new C24592BiH();
                                        c24592BiH.A01 = fbUserSession9;
                                        c24592BiH.A02 = c41681s6;
                                        c24592BiH.A04 = migColorSchemeA0o4;
                                        c24592BiH.A03 = c49332FjA0b;
                                        c24592BiH.A00 = 2132024952;
                                        c24592BiH.A05 = str3;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        arrayListA0u.add(c24592BiH);
                                        C18P.A18(c1ye);
                                    }
                                    if (DB3.A01(db3)) {
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye.A04("messaging.communitymessaging.communitycreationaccessory.communitycreationdescriptioninputaccessory.CommunityCreationDescriptionInputImplementation", "getCommunityCreationRow");
                                        CommunityCreationDescriptionInputImplementation communityCreationDescriptionInputImplementation = db3.A0A;
                                        C24073BZu c24073BZuA05 = C25502Bxe.A05(communityCreationDescriptionInputImplementation.A03);
                                        c24073BZuA05.A2U(communityCreationDescriptionInputImplementation.A01);
                                        c24073BZuA05.A2W(EnumC25925CJx.A02);
                                        c24073BZuA05.A2X(AbstractC165627oS.A0o(communityCreationDescriptionInputImplementation.A02));
                                        c24073BZuA05.A01.A02 = 16385;
                                        c24073BZuA05.A2S(new InputFilter.LengthFilter(MapboxConstants.ANIMATION_DURATION_SHORT));
                                        c24073BZuA05.A2P(MapboxConstants.ANIMATION_DURATION_SHORT);
                                        c24073BZuA05.A2R(4);
                                        c24073BZuA05.A2Q(4);
                                        c24073BZuA05.A2M(true);
                                        c24073BZuA05.A1L(C01882._name_removed__res_0x7f19000e);
                                        c24073BZuA05.A1z(AnonymousClass277.VERTICAL, C01882._name_removed__res_0x7f19000e);
                                        c24073BZuA05.A2b(true);
                                        C25502Bxe c25502Bxe = c24073BZuA05.A01;
                                        C41731sB c41731sB = ((AbstractC88894Cm) c24073BZuA05).A02;
                                        c25502Bxe.A0M = c41731sB.A0C(2132024950);
                                        c24073BZuA05.A02.set(2);
                                        CommunityCreationState communityCreationStateA002 = DAT.A00(communityCreationDescriptionInputImplementation.A04);
                                        if (communityCreationStateA002 == null || (str2 = communityCreationStateA002.A08) == null) {
                                            str2 = "";
                                        }
                                        c24073BZuA05.A2Y(str2);
                                        C24073BZu.A0B(c24073BZuA05, C29964E3f.A00(communityCreationDescriptionInputImplementation, 23));
                                        c24073BZuA05.A01.A0K = c41731sB.A0C(2132024949);
                                        C25502Bxe c25502BxeA2N = c24073BZuA05.A2N();
                                        C24750yX.A0C(c25502BxeA2N);
                                        arrayListA0u.add(c25502BxeA2N);
                                        C18P.A18(c1ye);
                                    }
                                    if (DB3.A05(db3)) {
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye.A04("messaging.communitymessaging.communitycreationaccessory.communitycreationrequesttojointoggleaccessory.CommunityCreationRequestToJoinToggleImplementation", "getCommunityCreationRow");
                                        CommunityCreationRequestToJoinToggleImplementation communityCreationRequestToJoinToggleImplementation = db3.A0E;
                                        Object value = communityCreationRequestToJoinToggleImplementation.A05.A00.getValue();
                                        if (value == null) {
                                            throw AnonymousClass001.A0O();
                                        }
                                        boolean z7 = ((CommunityCreationState) value).A0F;
                                        MigColorScheme migColorSchemeA0o5 = AbstractC165627oS.A0o(communityCreationRequestToJoinToggleImplementation.A02);
                                        boolean zAreEqual = C24750yX.areEqual(communityCreationRequestToJoinToggleImplementation.A06, "group_chat_upgrades");
                                        C41681s6 c41681s62 = communityCreationRequestToJoinToggleImplementation.A04;
                                        if (z7) {
                                            i = 2132024944;
                                            if (zAreEqual) {
                                                i = 2132024955;
                                            }
                                        } else {
                                            i = 2132024943;
                                            if (zAreEqual) {
                                                i = 2132024954;
                                            }
                                        }
                                        String strA0w = AbstractC22353AkE.A0w(c41681s62, i);
                                        C22409Al9 c22409Al9 = new C22409Al9(3, communityCreationRequestToJoinToggleImplementation, z7);
                                        C29285DqA c29285DqA = C29285DqA.A00;
                                        C18O.A1O(migColorSchemeA0o5, 1, c29285DqA);
                                        C24590BiF c24590BiF = new C24590BiF();
                                        c24590BiF.A00 = migColorSchemeA0o5;
                                        c24590BiF.A01 = strA0w;
                                        c24590BiF.A05 = z7;
                                        c24590BiF.A04 = true;
                                        c24590BiF.A03 = c22409Al9;
                                        c24590BiF.A02 = c29285DqA;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        arrayListA0u.add(c24590BiF);
                                        C18P.A18(c1ye);
                                    }
                                    if (DB3.A07(db3)) {
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye.A04("messaging.communitymessaging.communitycreationaccessory.communitycreationvisibilityaccessory.CommunityCreationVisibilityImplementation", "getCommunityCreationRow");
                                        CommunityCreationVisibilityImplementation communityCreationVisibilityImplementation = db3.A0G;
                                        C2HE c2heA05 = C2H9.A05(communityCreationVisibilityImplementation.A05, 0);
                                        c2heA05.A2h(2132024967);
                                        AbstractC165617oR.A1F(c2heA05, EnumC45451zD.A03);
                                        c2heA05.A2Q();
                                        c2heA05.A2p(AbstractC165627oS.A0o(communityCreationVisibilityImplementation.A04));
                                        AbstractC22352AkD.A1N(c2heA05);
                                        c2heA05.A2b();
                                        AbstractC165617oR.A1S(c2heA05, C29964E3f.A00(communityCreationVisibilityImplementation, 28));
                                        arrayListA0u.add(c2heA05.A2N());
                                        C18P.A18(c1ye);
                                    }
                                    if (DB3.A02(db3)) {
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye.A04("messaging.communitymessaging.communitycreationaccessory.communitycreationgroupchatupgradesfooteraccessory.CommunityCreationGroupChatUpgradesFooterAccessoryImplementation", "getCommunityCreationRow");
                                        CommunityCreationGroupChatUpgradesFooterAccessoryImplementation communityCreationGroupChatUpgradesFooterAccessoryImplementation = db3.A0B;
                                        C41681s6 c41681s63 = communityCreationGroupChatUpgradesFooterAccessoryImplementation.A04;
                                        C26u c26uA012 = C26D.A01(c41681s63, null, 0);
                                        c26uA012.A2P(new C22721AqR(null, AbstractC165627oS.A0o(communityCreationGroupChatUpgradesFooterAccessoryImplementation.A03), 0));
                                        C2HE c2heA052 = C2H9.A05(c41681s63, 0);
                                        c2heA052.A2p(AbstractC165627oS.A0o(communityCreationGroupChatUpgradesFooterAccessoryImplementation.A03));
                                        c2heA052.A1N(C01882._name_removed__res_0x7f19000d);
                                        c2heA052.A2h(2132023289);
                                        c2heA052.A2V();
                                        C29T c29t = C29T.A05;
                                        c2heA052.A2o(c29t);
                                        c2heA052.A2S();
                                        AbstractC165607oQ.A1L(c26uA012, c2heA052);
                                        C2HE c2heA053 = C2H9.A05(c41681s63, 0);
                                        c2heA053.A2p(AbstractC165627oS.A0o(communityCreationGroupChatUpgradesFooterAccessoryImplementation.A03));
                                        c2heA053.A2h(2132023288);
                                        c2heA053.A2V();
                                        c2heA053.A2W();
                                        c2heA053.A2S();
                                        AbstractC165607oQ.A1L(c26uA012, c2heA053);
                                        C2HE c2heA054 = C2H9.A05(c41681s63, 0);
                                        c2heA054.A2p(AbstractC165627oS.A0o(communityCreationGroupChatUpgradesFooterAccessoryImplementation.A03));
                                        c2heA054.A21(AnonymousClass277.BOTTOM, C01882._name_removed__res_0x7f19000d);
                                        c2heA054.A2h(2132020365);
                                        AbstractC22352AkD.A1N(c2heA054);
                                        c2heA054.A2o(c29t);
                                        c2heA054.A2S();
                                        AbstractC165617oR.A1S(c2heA054, C29964E3f.A00(communityCreationGroupChatUpgradesFooterAccessoryImplementation, 24));
                                        AbstractC165607oQ.A1L(c26uA012, c2heA054);
                                        c26uA012.A0T();
                                        c26uA012.A0K();
                                        c26uA012.A2S(EnumC49622Gn.FLEX_END);
                                        c26uA012.A21(AnonymousClass277.HORIZONTAL, C01882._name_removed__res_0x7f19000e);
                                        c26uA012.A1O(2132344837);
                                        c26uA012.A2U();
                                        arrayListA0u.add(c26uA012.A00);
                                    }
                                    while (arrayListA0u.size() < DB3.A00(db3)) {
                                        arrayListA0u.add(null);
                                    }
                                    c1ye.A00();
                                    Iterator it2 = arrayListA0u.iterator();
                                    while (it2.hasNext()) {
                                        c26uA01.A2P((C1GB) it2.next());
                                        AbstractC165617oR.A1A(c26uA01);
                                    }
                                    C22826AsK c22826AsKA05 = C22827AsL.A05(c41681s6A0O2);
                                    c22826AsKA05.A2S(true);
                                    c22826AsKA05.A2R(c26uA01.A00);
                                    lithoView = lithoView4;
                                    c22827AsLA2N = c22826AsKA05.A2N();
                                    lithoView.A10(c22827AsLA2N);
                                    return C0Es.A00;
                                } finally {
                                    C18P.A18(c1ye);
                                }
                            } catch (Throwable th) {
                                c1ye.A00();
                                throw th;
                            }
                        }
                        str = "contentViewManager";
                        C24750yX.A0O(str);
                        throw C0RU.createAndThrow();
                    }
                    str = "communityCreationViewData";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                str = "lithoView";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                Community community2 = (Community) obj;
                if (community2 != null) {
                    String str19 = community2.A0W;
                    str5 = "communityCreationViewData";
                    if (str19 == null) {
                        str6 = community2.A0R;
                        if (str6 == null) {
                            str7 = community2.A0X;
                            if (str7 == null) {
                                dat = ((C23339B4j) this.A01).A03;
                                if (dat != null) {
                                    Long l5 = (Long) this.A00;
                                    CommunityCreationState communityCreationStateA01 = DAT.A01(dat);
                                    if (communityCreationStateA01 != null) {
                                        DAT.A02(CommunityCreationState.A00(null, communityCreationStateA01, null, null, null, null, null, null, null, l5, null, null, null, null, null, null, null, 114687, false), dat);
                                    }
                                }
                                C24750yX.A0O(str5);
                            } else {
                                DAT dat4 = ((C23339B4j) this.A01).A03;
                                if (dat4 != null) {
                                    dat4.A07(str7);
                                    dat = ((C23339B4j) this.A01).A03;
                                    if (dat != null) {
                                    }
                                }
                                C24750yX.A0O(str5);
                            }
                        } else {
                            DAT dat5 = ((C23339B4j) this.A01).A03;
                            if (dat5 != null) {
                                dat5.A05(str6);
                                str7 = community2.A0X;
                                if (str7 == null) {
                                }
                            }
                            C24750yX.A0O(str5);
                        }
                    } else {
                        DAT dat6 = ((C23339B4j) this.A01).A03;
                        if (dat6 != null) {
                            dat6.A06(str19);
                            str6 = community2.A0R;
                            if (str6 == null) {
                            }
                        }
                        C24750yX.A0O(str5);
                    }
                    throw C0RU.createAndThrow();
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                C24750yX.A0G(obj, 0);
                ((C24940Bnt) this.A01).A01.A00.A0z();
                ((C22724AqU) this.A00).A03(new CommunityMessagingLoggerModel(null, null, null, null, null, null, "got_it", "who_can_see_this_community_sheet", null, "community_creation_sheet_guided", null, null));
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                ((C27491Cw0) AbstractC272018e.A05(82250)).A00(AbstractC22353AkE.A0B(this.A00), ((C24940Bnt) this.A01).A00, "https://transparency.meta.com/policies/community-standards/");
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
            case 44:
            default:
                C24340BeD c24340BeD = (C24340BeD) this.A01;
                C2JG c2jg2 = (C2JG) this.A00;
                C26793Cje c26793Cje = c24340BeD.A02;
                ChatTemplate chatTemplate = c24340BeD.A01;
                C24750yX.A0G(chatTemplate, 0);
                DAT dat7 = c26793Cje.A00.A04;
                if (dat7 != null) {
                    CommunityCreationState communityCreationStateA003 = DAT.A00(dat7);
                    if (communityCreationStateA003 == null || (list = communityCreationStateA003.A0D) == null) {
                        list = C17700kr.A00;
                    }
                    ArrayList arrayListA1R = AnonymousClass177.A1R(list);
                    for (ChatTemplate chatTemplate2 : list) {
                        long j4 = chatTemplate2.A00;
                        long j5 = chatTemplate.A00;
                        if (j4 == j5) {
                            boolean z8 = !chatTemplate2.A05;
                            String str20 = chatTemplate.A02;
                            String str21 = chatTemplate.A01;
                            String str22 = chatTemplate.A03;
                            boolean z9 = chatTemplate.A04;
                            C18Q.A0W(str20, str21, str22);
                            chatTemplate2 = new ChatTemplate();
                            chatTemplate2.A00 = j5;
                            chatTemplate2.A02 = str20;
                            chatTemplate2.A01 = str21;
                            chatTemplate2.A03 = str22;
                            chatTemplate2.A04 = z9;
                            chatTemplate2.A05 = z8;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        }
                        arrayListA1R.add(chatTemplate2);
                    }
                    DAT.A03(dat7, arrayListA1R);
                    c2jg2.A05(C29800Dyh.A00);
                    return C0Es.A00;
                }
                str = "communityCreationViewData";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 45:
                CommunityCreationState communityCreationState3 = (CommunityCreationState) obj;
                int iOrdinal2 = communityCreationState3.A01.ordinal();
                str5 = "dialogBasedProgressIndicator";
                if (iOrdinal2 == 0) {
                    C34820Gfu c34820Gfu = ((C23369B5p) this.A01).A03;
                    if (c34820Gfu != null) {
                        c34820Gfu.ABM();
                        return C0Es.A00;
                    }
                    C24750yX.A0O(str5);
                } else {
                    if (iOrdinal2 != 1) {
                        if (iOrdinal2 == 2) {
                            C23369B5p c23369B5p = (C23369B5p) this.A01;
                            C34820Gfu c34820Gfu2 = c23369B5p.A03;
                            if (c34820Gfu2 != null) {
                                c34820Gfu2.DDQ();
                                C23061AwO c23061AwOA0U = AbstractC22361AkM.A0U(AbstractC22358AkJ.A0D(c23369B5p), c23369B5p.A09);
                                c23061AwOA0U.A0M(2132024937);
                                c23061AwOA0U.A05(2132024935);
                                DDF.A04(c23061AwOA0U, c23369B5p, 24, 2132024936);
                                c23061AwOA0U.A03();
                            }
                            C24750yX.A0O(str5);
                        }
                        return C0Es.A00;
                    }
                    C23369B5p c23369B5p2 = (C23369B5p) this.A01;
                    C34820Gfu c34820Gfu3 = c23369B5p2.A03;
                    if (c34820Gfu3 != null) {
                        c34820Gfu3.DDQ();
                        Long l6 = communityCreationState3.A04;
                        if (l6 != null) {
                            AnonymousClass473 anonymousClass473 = (AnonymousClass473) this.A00;
                            long jLongValue2 = l6.longValue();
                            C30392ELa c30392ELa = (C30392ELa) AbstractC29061Hl.A06(anonymousClass473, 100309);
                            DAT dat8 = c23369B5p2.A04;
                            if (dat8 == null) {
                                str5 = "communityCreationViewData";
                            } else {
                                CommunityCreationState communityCreationStateA004 = DAT.A00(dat8);
                                MediaResource mediaResource2 = communityCreationStateA004 != null ? communityCreationStateA004.A02 : null;
                                c30392ELa.A02(c23369B5p2.getViewLifecycleOwner(), jLongValue2).A01(new C28096DLq(communityCreationState3, c23369B5p2));
                                if (mediaResource2 != null) {
                                    ((C27390CuD) C273418w.A0D(c23369B5p2.A0B)).A00(c23369B5p2.requireContext(), C18P.A0L(c23369B5p2), mediaResource2, jLongValue2, false);
                                }
                            }
                        }
                        return C0Es.A00;
                    }
                    C24750yX.A0O(str5);
                }
                throw C0RU.createAndThrow();
            case 46:
                C24831Bm8 c24831Bm8 = (C24831Bm8) this.A01;
                InterfaceC881248q interfaceC881248q2 = (InterfaceC881248q) this.A00;
                AbstractC272018e.A05(82445);
                if (c24831Bm8.A07 == null || !C1289065j.A02(AbstractC93754aD.A0s(c24831Bm8.A08))) {
                    context = interfaceC881248q2.AgU().A0C;
                    c0x0 = c24831Bm8.A01;
                    numValueOf = Integer.valueOf(ProcessErrorMonitorANRDetector.START_DELAY_MS);
                    num = 1500;
                    num2 = 8;
                    numA11 = AbstractC165607oQ.A11();
                } else {
                    context = interfaceC881248q2.AgU().A0C;
                    c0x0 = c24831Bm8.A01;
                    numValueOf = null;
                    num = null;
                    num2 = null;
                    numA11 = null;
                }
                CXX cxxA00 = D04.A00(context, c0x0, numValueOf, num, num2, numA11);
                C24750yX.A0F(cxxA00);
                cxxA00.A00(c24831Bm8.A02, new DL0(c24831Bm8), c24831Bm8.A04, "community_edit_sheet").show();
                return C0Es.A00;
            case 47:
                C196009Lv c196009Lv = (C196009Lv) this.A01;
                C479229a c479229a2 = (C479229a) this.A00;
                Integer num5 = c196009Lv.A04.A04;
                AbstractC29061Hl.A06(c196009Lv.A03, 82848);
                BRP brp = c196009Lv.A04;
                int i6 = c196009Lv.A00;
                C24750yX.A0G(brp, 0);
                CO8 co8 = CO8.A0R;
                String str23 = brp.A0A;
                if (str23 == null) {
                    str23 = "";
                }
                Map mapA0z = AbstractC165637oT.A0z("highlight_index", String.valueOf(i6), C18N.A17("fb_content_id", str23), C18N.A17("fb_content_type", AbstractC26315CbO.A00(brp.A04)));
                C56332fO c56332fO = new C56332fO(C18O.A0A(AbstractC93754aD.A0K(), "c4g_engagement"), 19);
                if (C0JZ.A00(c56332fO)) {
                    c56332fO.A0C("action", "tap");
                    AbstractC22352AkD.A1B(c56332fO, "highlights_click");
                    c56332fO.A0C(Property.SYMBOL_Z_ORDER_SOURCE, "fb_content");
                    c56332fO.A0C("surface", "channels_list");
                    c56332fO.A08(co8, "parent_surface");
                    c56332fO.A00.A6Z("client_extras", mapA0z);
                    c56332fO.Beo();
                }
                BRP brp2 = c196009Lv.A04;
                String str24 = brp2.A0B;
                if (str24 != null) {
                    if (num5 == C0RG.A0N || num5 == C0RG.A01) {
                        C272118f.A01(82564);
                        C28231Dh.A01(C41681s6.A00(c479229a2.A06), 65901);
                        List<C46116Lqj> list2 = brp2.A0C;
                        if (list2 == null) {
                            A1R = C17700kr.A00;
                        } else {
                            A1R = AnonymousClass177.A1R(list2);
                            for (C46116Lqj c46116Lqj : list2) {
                                C5VS c5vsA00 = C5VS.A00();
                                c5vsA00.A02();
                                Uri uriA043 = null;
                                try {
                                    uriA043 = C0C4.A04(c46116Lqj.A02);
                                } catch (SecurityException | UnsupportedOperationException unused3) {
                                }
                                if (uriA043 == null) {
                                    throw AnonymousClass001.A0O();
                                }
                                c5vsA00.A0G = uriA043;
                                c5vsA00.A00 = c46116Lqj.A00;
                                c5vsA00.A04 = c46116Lqj.A01;
                                MediaResource mediaResourceA0p = AbstractC93734aB.A0p(c5vsA00);
                                String str25 = brp2.A06;
                                if (str25 == null) {
                                    str25 = "";
                                }
                                String str26 = brp2.A08;
                                if (str26 == null) {
                                    str26 = "";
                                }
                                A1R.add(new SharedMedia(mediaResourceA0p, str25, str26, ""));
                            }
                        }
                        String str27 = brp2.A08;
                        long jA0A = AbstractC22360AkL.A0A(str27);
                        C7ZS c7zs = MediaViewFragment.A1Z;
                        MediaMessageItem mediaMessageItem = (MediaMessageItem) A1R.get(0);
                        ArrayList arrayListA0v = AnonymousClass001.A0v(A1R);
                        Integer num6 = C0RG.A0j;
                        ThreadKey threadKeyA052 = ThreadKey.A05(jA0A);
                        String str28 = brp2.A09;
                        String str29 = brp2.A06;
                        String str30 = brp2.A07;
                        String str31 = c196009Lv.A06;
                        CommunityHighlightsMediaViewerArgs communityHighlightsMediaViewerArgs = new CommunityHighlightsMediaViewerArgs();
                        communityHighlightsMediaViewerArgs.A04 = str28;
                        communityHighlightsMediaViewerArgs.A05 = str24;
                        communityHighlightsMediaViewerArgs.A01 = str29;
                        communityHighlightsMediaViewerArgs.A02 = str30;
                        communityHighlightsMediaViewerArgs.A00 = str27;
                        communityHighlightsMediaViewerArgs.A03 = str31;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        MediaViewFragment mediaViewFragmentA00 = c7zs.A00(communityHighlightsMediaViewerArgs, null, null, threadKeyA052, mediaMessageItem, num6, str24, arrayListA0v, 0, true, true, false, false);
                        mediaViewFragmentA00.A0u = true;
                        mediaViewFragmentA00.A0x(c196009Lv.A02, AbstractC93724aA.A00(1317));
                    } else {
                        C140926iV c140926iVA0d = AbstractC22359AkK.A0d();
                        try {
                            Uri uriA044 = C0C4.A04(str24);
                            if (uriA044 != null) {
                                c140926iVA0d.A0L(AbstractC480329m.A00(c479229a2), uriA044, c196009Lv.A03, EnumC93794aH.A09);
                            }
                        } catch (SecurityException | UnsupportedOperationException unused4) {
                        }
                    }
                }
                return C0Es.A00;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                ProfileSheet profileSheet = (ProfileSheet) obj;
                CommunityEditingProfileFragment communityEditingProfileFragment = (CommunityEditingProfileFragment) this.A01;
                communityEditingProfileFragment.A05 = profileSheet;
                C27580Cxy c27580Cxy = communityEditingProfileFragment.A01;
                str = "profileCache";
                if (c27580Cxy != null) {
                    c27580Cxy.A01.A02 = profileSheet.A02;
                    String str32 = profileSheet.A06;
                    C24750yX.A0C(str32);
                    c27580Cxy.A01.A05 = str32;
                    C27580Cxy c27580Cxy2 = communityEditingProfileFragment.A01;
                    if (c27580Cxy2 != null) {
                        c27580Cxy2.A01(null, profileSheet.A04);
                        C27580Cxy c27580Cxy3 = communityEditingProfileFragment.A01;
                        if (c27580Cxy3 != null) {
                            c27580Cxy3.A00(null, profileSheet.A03);
                            LithoView lithoView5 = communityEditingProfileFragment.A00;
                            if (lithoView5 != null) {
                                lithoView5.A11(CommunityEditingProfileFragment.A06((FbUserSession) this.A00, communityEditingProfileFragment));
                                return C0Es.A00;
                            }
                            str = "lithoView";
                        }
                    }
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 49:
                Member member = (Member) obj;
                CommunityEditingProfileFragment communityEditingProfileFragment2 = (CommunityEditingProfileFragment) this.A01;
                communityEditingProfileFragment2.A04 = member;
                C27580Cxy c27580Cxy4 = communityEditingProfileFragment2.A01;
                if (c27580Cxy4 == null) {
                    str = "profileCache";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                c27580Cxy4.A01.A06 = member.A0C;
                LithoView lithoView6 = communityEditingProfileFragment2.A00;
                if (lithoView6 != null) {
                    lithoView6.A11(CommunityEditingProfileFragment.A06((FbUserSession) this.A00, communityEditingProfileFragment2));
                    return C0Es.A00;
                }
                str = "lithoView";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
        }
    }
}
