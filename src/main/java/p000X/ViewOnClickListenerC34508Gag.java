package p000X;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.messaging.aibot.plugins.core.threadsettings.creatorinforow.ThreadSettingsAiBotCreatorInfoRow;
import com.facebook.messaging.aibot.plugins.core.threadsettings.sharecontactbutton.ThreadSettingsShareAiBotButton;
import com.facebook.messaging.business.ads.leadgen.plugins.messenger.threadsettingsrow.pagectas.MessengerThreadSettingsPageCtaRows;
import com.facebook.messaging.business.bizrtc.pagertcsettings.PageAudioAndVideoCallsSettingActivity;
import com.facebook.messaging.business.common.calltoaction.CallToActionContextParams;
import com.facebook.messaging.business.common.calltoaction.model.CallToAction;
import com.facebook.messaging.business.plugins.threadcreation.banner.ThreadCreationBanner;
import com.facebook.messaging.communitymessaging.communitynotificationsettings.fragment.MuteCommunityNotificationDialogFragment;
import com.facebook.messaging.communitymessaging.model.Community;
import com.facebook.messaging.communitymessaging.model.Member;
import com.facebook.messaging.communitymessaging.plugins.communityinfo.admodreview.memberreportsrow.MemberReportsRowImplementation;
import com.facebook.messaging.communitymessaging.plugins.communityinfo.mutecommunitybutton.MuteCommunityButtonImplementation;
import com.facebook.messaging.communitymessaging.plugins.reporting.reportcommunitysettingsrow.ReportCommunitySettingsRowImplementation;
import com.facebook.messaging.communitymessaging.plugins.suggestedchatrequest.suggestedchatrequestsettingsrow.SuggestedChatRequestSettingsRowImplementation;
import com.facebook.messaging.customthreads.name.dialog.ThreadNameSettingDialogFragment;
import com.facebook.messaging.customthreads.plugins.core.nicknames.threadsettingsactionbutton.ThreadSettingsNicknamesActionButton;
import com.facebook.messaging.customthreads.plugins.core.nicknames.threadsettingsrow.ThreadSettingsNicknamesRow;
import com.facebook.messaging.friending.plugins.threadsettings.addfriend.ThreadSettingsAddFriendButton;
import com.facebook.messaging.groups.plugins.core.threadsettingsrow.groupinvitelink.ThreadSettingsGroupInviteLinkRow;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.montage.model.MontageBucket;
import com.facebook.messaging.montage.model.MontageCard;
import com.facebook.messaging.montage.model.MontageUser;
import com.facebook.messaging.montage.model.montagemetadata.MontageActorInfo;
import com.facebook.messaging.montage.model.montagemetadata.MontageStoryLocationData;
import com.facebook.messaging.montage.viewer.MontageViewerFragment;
import com.facebook.messaging.montage.viewer.bottomsheet.MontageLocationBottomSheetFragment;
import com.facebook.messaging.montage.viewer.replystatus.MontageViewerReplyStatusView;
import com.facebook.messaging.montage.viewer.seensheet.MontageSeenByListItemView;
import com.facebook.messaging.nativepagereply.savedreplies.mtv.event.ChangeSavedRepliesModeEvent;
import com.facebook.messaging.neue.nux.NuxFragment;
import com.facebook.messaging.notify.plugins.mute.activitybanner.ThreadMutedActivityBanner;
import com.facebook.messaging.publicchats.plugins.threaddetails.admininfothreadsettingsrow.AdminInfoThreadSettingsRowImplementation;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.messaging.wellbeing.safetyecosystem.authenticinteractions.ondevicesafetydetection.activity.SafetyDetectionSettingsActivity;
import com.facebook.messaging.wellbeing.safetyecosystem.authenticinteractions.ondevicesafetydetection.userconsent.view.ScamDetectionUpsellNuxFragment;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.p116ui.dialogs.NonDismissingAlertDialogFragment;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.smartcapture.logging.C0251MC;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.profile.logging.ContextualProfileLoggingData;
import com.google.common.base.Objects;
import com.google.common.base.Platform;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.RegularImmutableMap;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* renamed from: X.Gag */
/* loaded from: classes7.dex */
public final class ViewOnClickListenerC34508Gag implements View.OnClickListener {

    /* renamed from: $t */
    public final int f1794$t;
    public final Object A00;
    public final Object A01;

    public ViewOnClickListenerC34508Gag(HMQ hmq, I04 i04, int i) {
        this.f1794$t = i;
        if (i != 0) {
            this.A01 = i04;
            this.A00 = hmq;
        } else {
            this.A00 = hmq;
            this.A01 = i04;
        }
    }

    @NeverInline
    public static void A00(View view, Object obj, Object obj2, int i) {
        view.setOnClickListener(new ViewOnClickListenerC34508Gag(obj, obj2, i));
    }

    /* JADX WARN: Removed duplicated region for block: B:694:0x08c2  */
    /* JADX WARN: Removed duplicated region for block: B:697:0x08c9  */
    /* JADX WARN: Removed duplicated region for block: B:700:0x08d0  */
    /* JADX WARN: Removed duplicated region for block: B:702:0x08d8  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) throws Resources.NotFoundException, NumberFormatException {
        int iA05;
        int i;
        String str;
        ThreadKey threadKey;
        String str2;
        String strA0o;
        String str3;
        String str4;
        String str5;
        Capabilities capabilities;
        String str6;
        ThreadKey threadKey2;
        String str7;
        DialogInterface.OnClickListener onClickListener;
        DialogInterface.OnClickListener onClickListener2;
        DialogInterface.OnClickListener onClickListener3;
        Context context;
        String str8;
        UserKey userKey;
        switch (this.f1794$t) {
            case 0:
                iA05 = C0DX.A05(1543266891);
                HMQ hmq = (HMQ) this.A00;
                I04 i04 = (I04) this.A01;
                i04.A07();
                hmq.CaN(i04);
                i = -567317877;
                C0DX.A0B(i, iA05);
                return;
            case 1:
                iA05 = C0DX.A05(-101921690);
                C24750yX.A0F(view);
                AbstractC44921yC.A00(view).DA5(new EW0(), EW0.__redex_internal_original_name);
                FbUserSession fbUserSession = (FbUserSession) this.A01;
                AbstractC29061Hl.A04(AbstractC22354AkF.A03(this.A00), fbUserSession, 99908);
                GRX.A03(fbUserSession, 63);
                i = 721052106;
                C0DX.A0B(i, iA05);
                return;
            case 2:
                iA05 = C0DX.A05(1479321655);
                FbUserSession fbUserSession2 = (FbUserSession) this.A01;
                C24750yX.A0F(view);
                AbstractC44921yC.A00(view).DA5(new EW1(), EW1.__redex_internal_original_name);
                C24750yX.A0C(((C41681s6) this.A00).A0C);
                AbstractC29061Hl.A06(fbUserSession2, 99908);
                GRX.A03(fbUserSession2, 64);
                i = 891760004;
                C0DX.A0B(i, iA05);
                return;
            case 3:
                iA05 = C0DX.A05(1643002911);
                C0X0 c0x0 = (C0X0) this.A01;
                if (c0x0 != null) {
                    Context context2 = (Context) this.A00;
                    C22367AkT c22367AkTA0G = C18O.A0G();
                    if (c22367AkTA0G != null) {
                        c22367AkTA0G.A0F(context2, c0x0, EnumC28021Bz.A1X.toString());
                    }
                }
                i = 1856112331;
                C0DX.A0B(i, iA05);
                return;
            case 4:
                iA05 = C0DX.A05(1275094445);
                ThreadSettingsAiBotCreatorInfoRow threadSettingsAiBotCreatorInfoRow = (ThreadSettingsAiBotCreatorInfoRow) this.A01;
                FbUserSession fbUserSession3 = threadSettingsAiBotCreatorInfoRow.A02;
                C5TO c5to = (C5TO) this.A00;
                ((D9J) C273418w.A0D(threadSettingsAiBotCreatorInfoRow.A03)).A06(C2ON.A0u);
                if (c5to != null) {
                    if (c5to.A03 != null) {
                        String str9 = c5to.A05;
                        if (str9 != null) {
                            ((C34120G7w) C272118f.A01(99675)).A00(threadSettingsAiBotCreatorInfoRow.A00, fbUserSession3, str9);
                        }
                    } else {
                        Long l = c5to.A02;
                        if (l != null) {
                            Context context3 = threadSettingsAiBotCreatorInfoRow.A00;
                            C8VI c8vi = (C8VI) C273318u.A05(context3, 65790);
                            C1CP c1cpA0g = AbstractC22352AkD.A0g();
                            c1cpA0g.A04(String.valueOf(l));
                            c1cpA0g.A0v = c5to.A05;
                            c1cpA0g.A20 = false;
                            c1cpA0g.A1U = c5to.A06;
                            c8vi.A03(context3, threadSettingsAiBotCreatorInfoRow.A01, fbUserSession3, threadSettingsAiBotCreatorInfoRow.A05, ECF.A11(c1cpA0g), new ContextualProfileLoggingData(null, RegularImmutableMap.A03, AbstractC93724aA.A00(103), "button", true));
                        }
                    }
                }
                i = 694514255;
                C0DX.A0B(i, iA05);
                return;
            case 5:
                iA05 = C0DX.A05(-246741512);
                ThreadSettingsShareAiBotButton threadSettingsShareAiBotButton = (ThreadSettingsShareAiBotButton) this.A01;
                User user = threadSettingsShareAiBotButton.A04;
                if (user != null) {
                    C5TO c5to2 = (C5TO) this.A00;
                    C34202GCf c34202GCf = (C34202GCf) C273418w.A0D(threadSettingsShareAiBotButton.A02);
                    FbUserSession fbUserSession4 = threadSettingsShareAiBotButton.A01;
                    c34202GCf.A00(threadSettingsShareAiBotButton.A00, C2ON.A0u, fbUserSession4, user, c5to2, C18O.A0g(threadSettingsShareAiBotButton.A03));
                    C34202GCf c34202GCf2 = (C34202GCf) C273418w.A0D(threadSettingsShareAiBotButton.A02);
                    C24750yX.A0G(fbUserSession4, 0);
                    DA3 da3 = (DA3) C273418w.A0D(c34202GCf2.A03);
                    String strValueOf = String.valueOf(c5to2 != null ? c5to2.A04 : null);
                    C56332fO c56332fOA02 = C56332fO.A02(DA3.A00(da3));
                    if (C0JZ.A00(c56332fOA02)) {
                        c56332fOA02.A0C("event", "thread_details_share_button_clicked");
                        c56332fOA02.A0B(AbstractC76793hO.A00(206), strValueOf != null ? AbstractC18180ln.A0g(strValueOf) : null);
                        c56332fOA02.Beo();
                    }
                }
                i = 243954078;
                C0DX.A0B(i, iA05);
                return;
            case 6:
                iA05 = C0DX.A05(806530659);
                MessengerThreadSettingsPageCtaRows messengerThreadSettingsPageCtaRows = (MessengerThreadSettingsPageCtaRows) this.A01;
                CallToAction callToAction = (CallToAction) this.A00;
                C24750yX.A0F(callToAction);
                C34411GQb c34411GQb = (C34411GQb) AbstractC165627oS.A12(messengerThreadSettingsPageCtaRows.A00, 101205);
                FbUserSession fbUserSession5 = messengerThreadSettingsPageCtaRows.A02;
                GJL gjl = new GJL();
                gjl.A01 = messengerThreadSettingsPageCtaRows.A01;
                gjl.A06 = messengerThreadSettingsPageCtaRows.A03;
                gjl.A03 = EnumC32459FLb.A0T;
                gjl.A04 = new C35011Gj3(messengerThreadSettingsPageCtaRows);
                c34411GQb.A03(fbUserSession5, new CallToActionContextParams(gjl), callToAction);
                i = -1665910522;
                C0DX.A0B(i, iA05);
                return;
            case 7:
                iA05 = C0DX.A05(-171281331);
                C44827L7j c44827L7jA06 = AbstractC76803hP.A06();
                N3I n3iA0D = AbstractC165607oQ.A0D("com.bloks.www.bloks.bmc.ccg.page_photos_viewer");
                n3iA0D.A02("page_id", AbstractC93734aB.A15((ThreadKey) this.A01));
                c44827L7jA06.A0B((Context) this.A00, n3iA0D.A00());
                i = 900989762;
                C0DX.A0B(i, iA05);
                return;
            case 8:
                iA05 = C0DX.A05(1930812620);
                C35028GjL c35028GjL = (C35028GjL) this.A00;
                Integer num = C0RG.A0j;
                C35028GjL.A00(c35028GjL, num);
                ((GQH) c35028GjL.A08.get()).A02(num, c35028GjL.A0C.A08);
                i = 741193928;
                C0DX.A0B(i, iA05);
                return;
            case 9:
                iA05 = C0DX.A05(-950823620);
                C35028GjL c35028GjL2 = (C35028GjL) this.A00;
                Integer num2 = C0RG.A0Y;
                C35028GjL.A00(c35028GjL2, num2);
                ((GQH) c35028GjL2.A08.get()).A02(num2, c35028GjL2.A0C.A08);
                i = 501184802;
                C0DX.A0B(i, iA05);
                return;
            case 10:
                iA05 = C0DX.A05(1924874943);
                C35028GjL c35028GjL3 = (C35028GjL) this.A00;
                FhG fhG = c35028GjL3.A0D;
                if (fhG != null) {
                    ((GQH) c35028GjL3.A08.get()).A02(C0RG.A15, c35028GjL3.A0C.A08);
                    fhG.A05((C62082rd) this.A01);
                }
                i = 1250186;
                C0DX.A0B(i, iA05);
                return;
            case 11:
                iA05 = C0DX.A05(1115877619);
                C33717FuR c33717FuR = (C33717FuR) ((C0M4) this.A01).get();
                C35024GjH c35024GjH = (C35024GjH) this.A00;
                c33717FuR.A00.add(c35024GjH.A08.A0A);
                c35024GjH.A01.setVisibility(8);
                C35030GjN c35030GjN = c35024GjH.A06;
                if (c35030GjN != null) {
                    c35030GjN.A06();
                }
                GQH gqh = (GQH) c35024GjH.A05.get();
                String str10 = c35024GjH.A08.A08;
                C62112rg c62112rgA0A = C18O.A0A(GQH.A00(gqh), "mn_story_ads_long_video_opt_in_click");
                if (c62112rgA0A.isSampled()) {
                    ECF.A1N(c62112rgA0A, str10);
                    c62112rgA0A.Beo();
                }
                i = -1489889406;
                C0DX.A0B(i, iA05);
                return;
            case 12:
                iA05 = C0DX.A05(2022485969);
                ThreadCreationBanner threadCreationBanner = (ThreadCreationBanner) this.A01;
                FbUserSession fbUserSession6 = threadCreationBanner.A02;
                Context context4 = threadCreationBanner.A00;
                C8VI c8vi2 = (C8VI) ECG.A0s(threadCreationBanner.A03);
                User user2 = (User) this.A00;
                ThreadKey threadKey3 = threadCreationBanner.A06;
                c8vi2.A03(context4, null, fbUserSession6, threadKey3, user2, ECG.A0g(threadKey3, RegularImmutableMap.A03, "thread_creation_banner_view_profile", "button"));
                i = -882810369;
                C0DX.A0B(i, iA05);
                return;
            case 13:
                iA05 = C0DX.A05(1454373767);
                int i2 = C30604EVu.A0e;
                C30604EVu c30604EVu = (C30604EVu) this.A01;
                if (c30604EVu.A00 == null) {
                    str = "fbUserSession";
                } else {
                    C34558GbV c34558GbV = c30604EVu.A05;
                    str = "viewDataModel";
                    if (c34558GbV != null) {
                        String strA07 = c34558GbV.A07();
                        InterfaceC875145m interfaceC875145mA00 = AbstractC44921yC.A00(view);
                        C34558GbV c34558GbV2 = c30604EVu.A05;
                        if (c34558GbV2 != null) {
                            ThreadKey threadKey4 = c34558GbV2.A0O;
                            String str11 = c34558GbV2.A0b;
                            CLR clrA05 = c34558GbV2.A05();
                            Member member = (Member) ((BTS) this.A00).A00;
                            String str12 = member.A0B;
                            C24750yX.A0C(str12);
                            C0M4 c0m4 = c30604EVu.A0M.A00;
                            String strA1B = AbstractC93734aB.A1B(AbstractC165637oT.A0y(c0m4), str12);
                            Locale localeA0y = AbstractC165637oT.A0y(c0m4);
                            if (strA1B.length() > 0) {
                                char cCharAt = strA1B.charAt(0);
                                if (Character.isLowerCase(cCharAt)) {
                                    StringBuilder sbA0k = AnonymousClass001.A0k();
                                    char titleCase = Character.toTitleCase(cCharAt);
                                    if (titleCase != Character.toUpperCase(cCharAt)) {
                                        sbA0k.append(titleCase);
                                    } else {
                                        String upperCase = C24750yX.A05(strA1B, 0, 1).toUpperCase(localeA0y);
                                        C24750yX.A0C(upperCase);
                                        sbA0k.append(upperCase);
                                    }
                                    strA1B = AnonymousClass001.A0e(AbstractC93734aB.A18(strA1B, 1), sbA0k);
                                }
                            }
                            Integer numValueOf = Integer.valueOf(member.A00);
                            C34558GbV c34558GbV3 = c30604EVu.A05;
                            if (c34558GbV3 != null) {
                                String str13 = c34558GbV3.A0f;
                                String str14 = c34558GbV3.A0g;
                                String str15 = c30604EVu.A0C;
                                C18O.A1O(interfaceC875145mA00, 2, strA1B);
                                C24750yX.A0G(str13, 8);
                                interfaceC875145mA00.DA5(GJP.A00(Pj8.A0u, clrA05, threadKey4, numValueOf, C0RG.A0C, null, null, strA07, str11, strA1B, str13, str14, null, str15, null, null, false), "OmnipickerInviteToChannelFragment_see_more_bulk_invite");
                                i = 1060099598;
                                C0DX.A0B(i, iA05);
                                return;
                            }
                        }
                    }
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 14:
                iA05 = C0DX.A05(2119722283);
                MemberReportsRowImplementation memberReportsRowImplementation = (MemberReportsRowImplementation) this.A01;
                String str16 = ((Community) this.A00).A0U;
                C24750yX.A0C(str16);
                C44827L7j c44827L7jA062 = AbstractC76803hP.A06();
                Context context5 = memberReportsRowImplementation.A00;
                N3I n3iA0D2 = AbstractC165607oQ.A0D(AbstractC22351AkC.A00(474));
                n3iA0D2.A02("community_id", str16);
                AbstractC165607oQ.A1F(context5, c44827L7jA062, n3iA0D2);
                i = -1253902542;
                C0DX.A0B(i, iA05);
                return;
            case 15:
                iA05 = C0DX.A05(-1952754027);
                GBh gBh = MuteCommunityNotificationDialogFragment.A0A;
                MuteCommunityButtonImplementation muteCommunityButtonImplementation = (MuteCommunityButtonImplementation) this.A01;
                ThreadKey threadKey5 = muteCommunityButtonImplementation.A02;
                Community community = (Community) this.A00;
                String str17 = community.A0T;
                C24750yX.A0C(str17);
                gBh.A01(muteCommunityButtonImplementation.A01, threadKey5, str17, AbstractC22357AkI.A0B(community));
                i = 1177441704;
                C0DX.A0B(i, iA05);
                return;
            case 16:
                iA05 = C0DX.A05(-608723712);
                ReportCommunitySettingsRowImplementation reportCommunitySettingsRowImplementation = (ReportCommunitySettingsRowImplementation) this.A01;
                ViewerContext viewerContext = (ViewerContext) C273318u.A05(reportCommunitySettingsRowImplementation.A00, 66264);
                ThreadSummary threadSummary = reportCommunitySettingsRowImplementation.A04;
                if (threadSummary != null) {
                    Community community2 = (Community) this.A00;
                    HRJ hrjA0J = ECH.A0J(reportCommunitySettingsRowImplementation.A03);
                    C0X0 c0x02 = reportCommunitySettingsRowImplementation.A01;
                    String str18 = community2.A0U;
                    String str19 = viewerContext.mUserId;
                    C24750yX.A0C(str19);
                    hrjA0J.D9r(c0x02, EnumC113335Tj.A08, threadSummary, UserKey.A00(C18O.A0c(str19)), EnumC113315Th.A0M, str18);
                }
                i = 785578965;
                C0DX.A0B(i, iA05);
                return;
            case 17:
                iA05 = C0DX.A05(127218273);
                InterfaceC875145m interfaceC875145mA002 = AbstractC44921yC.A00(view);
                ThreadSummary threadSummary2 = ((SuggestedChatRequestSettingsRowImplementation) this.A01).A02;
                if (threadSummary2 != null && (threadKey = threadSummary2.A0i) != null) {
                    long jA0w = threadKey.A0w();
                    Community community3 = (Community) this.A00;
                    AbstractC26349Cc1.A00(interfaceC875145mA002, EnumC28011By.A0F, "messenger_admin_home", jA0w, (community3 == null || (str2 = community3.A0T) == null) ? 0L : Long.parseLong(str2), false);
                }
                i = 1517218899;
                C0DX.A0B(i, iA05);
                return;
            case 18:
                iA05 = C0DX.A05(583033478);
                MailboxFeature mailboxFeature = (MailboxFeature) AbstractC29061Hl.A06((AnonymousClass473) this.A00, 99768);
                long jA0w2 = ((ThreadKey) this.A01).A0w();
                InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
                MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
                C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm, C35681Gye.A00(mailboxFeature, mailboxFutureImplA04, 33, jA0w2), false);
                i = 1609780163;
                C0DX.A0B(i, iA05);
                return;
            case 19:
                iA05 = C0DX.A05(1806234979);
                ThreadNameSettingDialogFragment threadNameSettingDialogFragment = (ThreadNameSettingDialogFragment) this.A01;
                FbUserSession fbUserSession7 = (FbUserSession) this.A00;
                EditText editText = threadNameSettingDialogFragment.A01;
                if (editText != null) {
                    InputMethodManager inputMethodManager = threadNameSettingDialogFragment.A00;
                    if (inputMethodManager != null) {
                        AbstractC22359AkK.A1A(editText, inputMethodManager);
                        EditText editText2 = threadNameSettingDialogFragment.A01;
                        C24750yX.A0F(editText2);
                        String strA0p = AbstractC22356AkH.A0p(editText2);
                        int iA01 = ECH.A01(strA0p);
                        int i3 = 0;
                        boolean z = false;
                        while (i3 <= iA01) {
                            int i4 = iA01;
                            if (!z) {
                                i4 = i3;
                            }
                            boolean zA1K = AbstractC93764aE.A1K(strA0p, i4);
                            if (z) {
                                if (zA1K) {
                                    iA01--;
                                } else {
                                    strA0o = AbstractC93754aD.A0o(iA01, i3, strA0p);
                                    str3 = threadNameSettingDialogFragment.A04;
                                    str4 = strA0o;
                                    if (Platform.stringIsNullOrEmpty(strA0o)) {
                                        str4 = null;
                                    }
                                    if (Platform.stringIsNullOrEmpty(str3)) {
                                        str3 = null;
                                    }
                                    if (Objects.equal(str4, str3)) {
                                        ThreadNameSettingDialogFragment.A06(fbUserSession7, threadNameSettingDialogFragment, strA0o);
                                    } else {
                                        threadNameSettingDialogFragment.A0z();
                                    }
                                }
                            } else if (zA1K) {
                                i3++;
                            } else {
                                z = true;
                            }
                        }
                        strA0o = AbstractC93754aD.A0o(iA01, i3, strA0p);
                        str3 = threadNameSettingDialogFragment.A04;
                        str4 = strA0o;
                        if (Platform.stringIsNullOrEmpty(strA0o)) {
                        }
                        if (Platform.stringIsNullOrEmpty(str3)) {
                        }
                        if (Objects.equal(str4, str3)) {
                        }
                    }
                    str = "inputMethodManager";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                i = -409376678;
                C0DX.A0B(i, iA05);
                return;
            case 20:
                iA05 = C0DX.A05(-822570100);
                ThreadNameSettingDialogFragment threadNameSettingDialogFragment2 = (ThreadNameSettingDialogFragment) this.A01;
                FbUserSession fbUserSession8 = (FbUserSession) this.A00;
                EditText editText3 = threadNameSettingDialogFragment2.A01;
                if (editText3 != null) {
                    InputMethodManager inputMethodManager2 = threadNameSettingDialogFragment2.A00;
                    if (inputMethodManager2 != null) {
                        AbstractC22359AkK.A1A(editText3, inputMethodManager2);
                    }
                    str = "inputMethodManager";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                String str20 = threadNameSettingDialogFragment2.A04;
                if (str20 != null && str20.length() != 0) {
                    ThreadNameSettingDialogFragment.A06(fbUserSession8, threadNameSettingDialogFragment2, "");
                }
                i = 129296702;
                C0DX.A0B(i, iA05);
                return;
            case 21:
                iA05 = C0DX.A05(-1475296796);
                InterfaceC875145m interfaceC875145mA003 = AbstractC44921yC.A00(view);
                if (interfaceC875145mA003.Baj()) {
                    GSY gsy = (GSY) AbstractC165617oR.A0o(this.A00);
                    ThreadKey threadKey6 = ((ThreadSettingsNicknamesActionButton) this.A01).A01.A0i;
                    gsy.A05(threadKey6);
                    C24750yX.A0C(threadKey6);
                    EVc eVc = new EVc();
                    eVc.setArguments(AbstractC22359AkK.A0A(threadKey6));
                    interfaceC875145mA003.DA5(eVc, "nicknames_fragment_content_tag");
                }
                i = 988669790;
                C0DX.A0B(i, iA05);
                return;
            case 22:
                iA05 = C0DX.A05(-1286632915);
                InterfaceC875145m interfaceC875145mA004 = AbstractC44921yC.A00(view);
                if (interfaceC875145mA004.Baj()) {
                    GSY gsy2 = (GSY) AbstractC165617oR.A0o(this.A00);
                    ThreadKey threadKey7 = ((ThreadSettingsNicknamesRow) this.A01).A02.A0i;
                    gsy2.A05(threadKey7);
                    C24750yX.A0C(threadKey7);
                    EVc eVc2 = new EVc();
                    eVc2.setArguments(AbstractC22359AkK.A0A(threadKey7));
                    interfaceC875145mA004.DA5(eVc2, "nicknames_fragment_content_tag");
                }
                i = -717521465;
                C0DX.A0B(i, iA05);
                return;
            case 23:
                iA05 = C0DX.A05(-443519773);
                ThreadSettingsAddFriendButton threadSettingsAddFriendButton = (ThreadSettingsAddFriendButton) this.A01;
                Context context6 = threadSettingsAddFriendButton.A00;
                C1CQ c1cq = (C1CQ) this.A00;
                C5TV c5tv = threadSettingsAddFriendButton.A07;
                if (c5tv.A0P()) {
                    C273418w.A0G(threadSettingsAddFriendButton.A06);
                    if (C18N.A1X(C1CO.A05(threadSettingsAddFriendButton.A02), 72343308147631946L)) {
                        c5tv.A03();
                    }
                }
                if (c1cq != C1CQ.UNKNOWN) {
                    ((C26971CmZ) C273418w.A0D(threadSettingsAddFriendButton.A05)).A00 = c1cq;
                }
                User user3 = threadSettingsAddFriendButton.A09;
                if (user3 != null && (str5 = user3.A17) != null) {
                    long j = Long.parseLong(str5);
                    DAU dau = (DAU) AbstractC272018e.A05(82533);
                    ThreadSummary threadSummary3 = threadSettingsAddFriendButton.A08;
                    boolean zA00 = (threadSummary3 == null || (capabilities = threadSummary3.A13) == null) ? false : capabilities.A00(21);
                    int iOrdinal = c1cq.ordinal();
                    if (iOrdinal == 3) {
                        dau.A08(threadSettingsAddFriendButton.A01, Pj5.A04, C2KN.A0X, C2KO.A1E, threadSettingsAddFriendButton.A02, null, new C35251Gok(context6, view, 0), user3, null, zA00);
                    } else if (iOrdinal == 2) {
                        dau.A09(threadSettingsAddFriendButton.A01, C2KN.A0X, C2KO.A1E, threadSettingsAddFriendButton.A02, null, j, zA00);
                    } else if (iOrdinal == 4) {
                        C35251Gok c35251Gok = new C35251Gok(context6, view, 1);
                        C273418w.A0G(threadSettingsAddFriendButton.A03);
                        FbUserSession fbUserSession9 = threadSettingsAddFriendButton.A02;
                        boolean zA1X = C18N.A1X(C1CO.A0A(fbUserSession9), 36321408848381483L);
                        C2KN c2kn = C2KN.A0X;
                        C2KO c2ko = C2KO.A1E;
                        if (zA1X) {
                            dau.A04(context6, c2kn, c2ko, fbUserSession9, null, null, c35251Gok, user3, "MESSENGER_THREADVIEW_DETAILS", zA00);
                        } else {
                            dau.A06(context6, c2kn, c2ko, fbUserSession9, null, c35251Gok, user3, "MESSENGER_THREADVIEW_DETAILS", zA00);
                        }
                    } else if (iOrdinal == 5) {
                        C35251Gok c35251Gok2 = new C35251Gok(context6, view, 2);
                        C273418w.A0G(threadSettingsAddFriendButton.A03);
                        FbUserSession fbUserSession10 = threadSettingsAddFriendButton.A02;
                        boolean zA1X2 = C18N.A1X(C1CO.A0A(fbUserSession10), 36321408848381483L);
                        C2KN c2kn2 = C2KN.A0X;
                        C2KO c2ko2 = C2KO.A1E;
                        if (zA1X2) {
                            dau.A05(context6, c2kn2, c2ko2, fbUserSession10, null, null, c35251Gok2, user3, "MESSENGER_THREADVIEW_DETAILS", zA00);
                        } else {
                            dau.A07(context6, c2kn2, c2ko2, fbUserSession10, null, c35251Gok2, user3, "MESSENGER_THREADVIEW_DETAILS", zA00);
                        }
                    }
                }
                i = -655330105;
                C0DX.A0B(i, iA05);
                return;
            case 24:
                iA05 = C0DX.A05(1743575863);
                C33762FvI c33762FvI = ((C30464EOo) this.A00).A01;
                if (c33762FvI != null && (str6 = ((G2B) this.A01).A01) != null) {
                    EVq eVq = c33762FvI.A00;
                    Iterator it = eVq.A0W.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            User userA0Z = C18N.A0Z(it);
                            if (userA0Z.A17.equals(str6)) {
                                EVq.A07(eVq, userA0Z);
                            }
                        }
                    }
                }
                i = -1174444755;
                C0DX.A0B(i, iA05);
                return;
            case 25:
                iA05 = C0DX.A05(-914964507);
                ThreadSettingsGroupInviteLinkRow threadSettingsGroupInviteLinkRow = (ThreadSettingsGroupInviteLinkRow) this.A01;
                C27791Ba.A02(threadSettingsGroupInviteLinkRow.A00, 83093);
                ThreadSummary threadSummary4 = threadSettingsGroupInviteLinkRow.A01;
                Long lA12 = (threadSummary4 == null || (threadKey2 = threadSummary4.A0i) == null) ? null : AbstractC165607oQ.A12(threadKey2);
                C62112rg c62112rgA0A2 = C18O.A0A(AbstractC187008qz.A00(), C18M.A00(1460));
                if (c62112rgA0A2.isSampled()) {
                    ECI.A1H(c62112rgA0A2, lA12);
                    c62112rgA0A2.Beo();
                }
                threadSettingsGroupInviteLinkRow.A02.Cfy(1012);
                i = -1452460742;
                C0DX.A0B(i, iA05);
                return;
            case 26:
                iA05 = C0DX.A05(414892786);
                String str21 = (String) view.getTag();
                if (str21 != null && str21.length() != 0) {
                    C140926iV c140926iV = ((C32241F6y) this.A01).A00;
                    FbUserSession fbUserSession11 = (FbUserSession) this.A00;
                    Context contextA0B = AbstractC93734aB.A0B(view);
                    try {
                        Uri uriA04 = C0C4.A04(str21);
                        if (uriA04 != null) {
                            c140926iV.A0M(contextA0B, uriA04, fbUserSession11, "JoinableGroupStyleRenderer.onClick");
                        }
                    } catch (SecurityException | UnsupportedOperationException unused) {
                    }
                    IllegalStateException illegalStateExceptionA0O = AnonymousClass001.A0O();
                    C0DX.A0B(-845018424, iA05);
                    throw illegalStateExceptionA0O;
                }
                i = 455408419;
                C0DX.A0B(i, iA05);
                return;
            case 27:
                iA05 = C0DX.A05(-325531888);
                C0X0 c0x03 = (C0X0) this.A01;
                if (!C0A8.A01(c0x03)) {
                    i = 1837906519;
                } else if (c0x03.A1T()) {
                    i = 1234920324;
                } else {
                    ((FbFragmentActivity) this.A00).finish();
                    i = 384991098;
                }
                C0DX.A0B(i, iA05);
                return;
            case 28:
                iA05 = C0DX.A05(712207801);
                C30469EOt c30469EOt = (C30469EOt) this.A01;
                List list = c30469EOt.A09;
                if (((FUx) list.get(0)).A00 == 0) {
                    C57772iK c57772iK = (C57772iK) this.A00;
                    C18N.A1I(C273418w.A0A(c57772iK.A04), C57782iL.A0X, false);
                    ((C476427v) C273418w.A0D(c57772iK.A03)).A03(new C56Q());
                    list.remove(0);
                    c30469EOt.A09(0);
                }
                i = -583637588;
                C0DX.A0B(i, iA05);
                return;
            case 29:
                iA05 = C0DX.A05(8033580);
                C30469EOt c30469EOt2 = (C30469EOt) this.A01;
                FG4 fg4 = (FG4) ((EPC) this.A00);
                EYC eyc = fg4.A00.A09;
                C24750yX.A0F(eyc);
                User user4 = eyc.A06;
                C24750yX.A0C(user4);
                int iA03 = fg4.A03();
                C33816FwC c33816FwC = c30469EOt2.A06;
                if (c33816FwC != null) {
                    C32818Fcf c32818Fcf = c33816FwC.A00;
                    C273418w c273418wA00 = AbstractC29061Hl.A00(c32818Fcf.A00, c32818Fcf.A01, 99682);
                    C62082rd c62082rd = c32818Fcf.A02;
                    Context context7 = c62082rd.getContext();
                    if (context7 != null) {
                        C23061AwO c23061AwOA0Q = ECJ.A0Q(context7, c32818Fcf.A04);
                        c23061AwOA0Q.A0J(AbstractC22356AkH.A0q(c62082rd, user4.A0a.displayName, 2132033149));
                        c23061AwOA0Q.A0D(new GTS(c273418wA00, c32818Fcf, user4, iA03), 2132021633);
                        c23061AwOA0Q.A07(null);
                        c23061AwOA0Q.A03();
                    }
                }
                i = 1201292331;
                C0DX.A0B(i, iA05);
                return;
            case 30:
                iA05 = C0DX.A05(147000271);
                I04 i042 = (I04) this.A01;
                i042.A07();
                ((HMQ) this.A00).CaN(i042);
                i = 1250201451;
                C0DX.A0B(i, iA05);
                return;
            case 31:
                iA05 = C0DX.A05(-74249722);
                I04 i043 = (I04) this.A01;
                i043.A07();
                ((HMQ) this.A00).CaN(i043);
                i = -717919304;
                C0DX.A0B(i, iA05);
                return;
            case 32:
                iA05 = C0DX.A05(-727257111);
                F4I f4i = (F4I) this.A01;
                EnumC32498FMq enumC32498FMq = (EnumC32498FMq) this.A00;
                GRg gRg = (GRg) C273418w.A0D(f4i.A0T);
                str = "fbUserSession";
                if (f4i.A02 != null) {
                    gRg.A05(enumC32498FMq, "STORY_PRIVACY", "");
                    if (enumC32498FMq == EnumC32498FMq.TEEN_VIEW_ONLY_PENDING_REQUEST && (str7 = f4i.A07) != null && str7.length() != 0) {
                        C34134G8l c34134G8l = (C34134G8l) C273418w.A0D(f4i.A0I);
                        FbUserSession fbUserSession12 = f4i.A02;
                        if (fbUserSession12 != null) {
                            Context contextRequireContext = f4i.requireContext();
                            String str22 = f4i.A07;
                            if (str22 == null) {
                                throw AnonymousClass001.A0O();
                            }
                            c34134G8l.A00(contextRequireContext, fbUserSession12, new GvL(f4i), str22);
                        }
                    } else if (enumC32498FMq == EnumC32498FMq.TEEN_VIEW_ONLY_IN_COOLDOWN) {
                        C44827L7j c44827L7j = f4i.A0H;
                        Context contextRequireContext2 = f4i.requireContext();
                        C0X0 c0x04 = f4i.mFragmentManager;
                        C24750yX.A0C(c0x04);
                        C44827L7j.A02(contextRequireContext2, c0x04, f4i.A0X, c44827L7j, AbstractC165607oQ.A0D("com.bloks.www.fb-and-messenger.family_center.supervision_cooldown_teen_view").A00(), 100, 32);
                    }
                    i = -988796082;
                    C0DX.A0B(i, iA05);
                    return;
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                MontageViewerFragment.A0X((MontageViewerFragment) this.A00, (UserKey) this.A01);
                return;
            case 34:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
            case 36:
                EGJ egj = (EGJ) this.A00;
                MontageStoryLocationData montageStoryLocationData = (MontageStoryLocationData) this.A01;
                MontageBucket montageBucket = egj.A0S;
                MontageActorInfo montageActorInfoA05 = EGJ.A05(egj);
                if (montageBucket == null || montageActorInfoA05 == null || (userKey = montageBucket.A02) == null) {
                    return;
                }
                EGJ.A0Z(egj);
                egj.A1b();
                MontageLocationBottomSheetFragment montageLocationBottomSheetFragment = new MontageLocationBottomSheetFragment();
                Bundle bundleA0G = C18N.A0G();
                bundleA0G.putParcelable("montage_location_attribution", montageStoryLocationData);
                bundleA0G.putParcelable("montage_actor_info", montageActorInfoA05);
                bundleA0G.putParcelable("montage_user_key", userKey);
                montageLocationBottomSheetFragment.setArguments(bundleA0G);
                montageLocationBottomSheetFragment.A00 = new GUU(egj, 3);
                montageLocationBottomSheetFragment.A0t(egj.getChildFragmentManager(), "MontageLocationBottomSheetFragment");
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                iA05 = C0DX.A05(1660405759);
                EGJ egj2 = (EGJ) this.A00;
                EGJ.A0Y(C6HV.A0e, egj2);
                AbstractC22352AkD.A1Q(this.A01);
                egj2.A0z = false;
                EGJ.A0n(egj2);
                i = -710044347;
                C0DX.A0B(i, iA05);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                iA05 = C0DX.A05(-770225530);
                ((MontageViewerReplyStatusView) this.A01).A09.A07(0.0d);
                i = -512250512;
                C0DX.A0B(i, iA05);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                iA05 = C0DX.A05(-723253522);
                EOu eOu = (EOu) this.A00;
                if (eOu.A06 != null) {
                    C24750yX.A0K(view, "null cannot be cast to non-null type com.facebook.messaging.montage.viewer.seensheet.MontageSeenByListItemView");
                    MontageUser montageUser = ((MontageSeenByListItemView) view).A04;
                    if (montageUser != null) {
                        GCB gcb = eOu.A06;
                        if (gcb != null) {
                            UserKey userKey2 = montageUser.A01;
                            C24750yX.A0C(userKey2);
                            gcb.A01(userKey2);
                        }
                        eOu.A03.get();
                        ((C44C) this.A01).A03();
                    }
                }
                i = 643846716;
                C0DX.A0B(i, iA05);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                iA05 = C0DX.A05(962587146);
                ((EI1) this.A01).A03();
                i = -1000856703;
                C0DX.A0B(i, iA05);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                iA05 = C0DX.A05(1206315307);
                EHL ehl = (EHL) this.A01;
                if (ehl != null) {
                    EGJ egj3 = ehl.A00;
                    egj3.A0W.A05(false);
                    egj3.A0t = false;
                    egj3.A0s = false;
                    if (!egj3.A1j()) {
                        EGJ.A0h(egj3);
                    }
                    MontageCard montageCard = egj3.A0T;
                    if (montageCard != null) {
                        egj3.A0d.A06(montageCard.A04);
                        EGJ.A0A(egj3).A03(egj3.A0T);
                    }
                    if (egj3.A0j != null && (C18N.A1X(egj3.A23, 72340868605941811L) || (egj3.A0e != null && egj3.A28))) {
                        C30313EHt c30313EHt = egj3.A0j;
                        FbUserSession fbUserSession13 = egj3.A0E;
                        Preconditions.checkNotNull(fbUserSession13);
                        c30313EHt.A02(fbUserSession13, egj3.A0S, egj3.A0T);
                    }
                }
                AbstractC93754aD.A17((View) this.A00);
                i = -465316433;
                C0DX.A0B(i, iA05);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                iA05 = C0DX.A05(698426989);
                EGJ egj4 = ((EHQ) this.A01).A00;
                if (egj4.A1j()) {
                    ECG.A0V(egj4).A00("seenheads_clicked");
                    egj4.A1d();
                }
                i = -1671529556;
                C0DX.A0B(i, iA05);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                iA05 = C0DX.A05(1351670596);
                EGJ egj5 = ((EHP) this.A01).A00;
                if (egj5.A1j()) {
                    ECG.A0V(egj5).A00("seenheads_clicked");
                    egj5.A1d();
                }
                i = -1750135485;
                C0DX.A0B(i, iA05);
                return;
            case 44:
                iA05 = C0DX.A05(-1534341387);
                C34419GQl c34419GQl = (C34419GQl) this.A00;
                C31969EwZ c31969EwZ = (C31969EwZ) this.A01;
                c34419GQl.A04(c31969EwZ.A01);
                c31969EwZ.A04.ARf(new ChangeSavedRepliesModeEvent(null, C0RG.A01));
                i = -253463445;
                C0DX.A0B(i, iA05);
                return;
            case 45:
                iA05 = C0DX.A05(1274099141);
                C34419GQl c34419GQl2 = (C34419GQl) this.A00;
                C31969EwZ c31969EwZ2 = (C31969EwZ) this.A01;
                c34419GQl2.A02(c31969EwZ2.A01);
                c31969EwZ2.A04.ARf(new ChangeSavedRepliesModeEvent(null, C0RG.A01));
                i = 1429449735;
                C0DX.A0B(i, iA05);
                return;
            case 46:
                iA05 = C0DX.A05(1795620827);
                Context context8 = view.getContext();
                Intent intentA0E = C18N.A0E(context8, PageAudioAndVideoCallsSettingActivity.class);
                intentA0E.putExtra("rtc_settings_entrypoint", EnumC32456FKy.A04);
                AbstractC10200Or.A09(context8, intentA0E);
                NuxFragment nuxFragment = (NuxFragment) this.A01;
                A2P a2p = (A2P) AbstractC165617oR.A0l(nuxFragment, 69059);
                AbstractC272018e.A05(67833);
                String str23 = C18P.A0Y().A17;
                boolean zA01 = C120015lE.A01();
                if (A2P.A00(a2p)) {
                    HashMap mapA0w = AnonymousClass001.A0w();
                    ECJ.A1F(ECJ.A07(a2p, "has_call_hours_enabled", mapA0w, zA01), C18M.A00(1973), str23, mapA0w);
                }
                nuxFragment.A1e(null, null);
                i = -1176015300;
                C0DX.A0B(i, iA05);
                return;
            case 47:
                iA05 = C0DX.A05(591383275);
                ((LC1) this.A00).A00();
                ((ThreadMutedActivityBanner) this.A01).A02 = true;
                i = -1046196187;
                C0DX.A0B(i, iA05);
                return;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                iA05 = C0DX.A05(-1349935178);
                C34179GBa c34179GBa = (C34179GBa) this.A01;
                FbUserSession fbUserSession14 = (FbUserSession) this.A00;
                User user5 = c34179GBa.A0B;
                if (user5 == null || !user5.A0D()) {
                    c34179GBa.A0A.Cfy(1009);
                } else {
                    boolean zA0B = ECH.A0Q(c34179GBa.A06).A0B(fbUserSession14, c34179GBa.A08);
                    C4HN c4hn = (C4HN) C273418w.A0D(c34179GBa.A05);
                    if (zA0B) {
                        c4hn.AM0(c34179GBa.A08, FL9.A07, EnumC32452FKu.A05).A0x(c34179GBa.A01, "mute_dialog");
                    } else {
                        ThreadKey threadKey8 = c34179GBa.A08;
                        FL9 fl9 = FL9.A07;
                        ThreadSummary threadSummary5 = c34179GBa.A09;
                        c4hn.DGi(fbUserSession14, threadSummary5 != null ? threadSummary5.A0c : null, threadKey8, fl9, null, null);
                    }
                }
                i = 328789880;
                C0DX.A0B(i, iA05);
                return;
            case 49:
                iA05 = C0DX.A05(488804904);
                User user6 = (User) this.A00;
                AdminInfoThreadSettingsRowImplementation adminInfoThreadSettingsRowImplementation = (AdminInfoThreadSettingsRowImplementation) this.A01;
                ImmutableMap immutableMap = RegularImmutableMap.A03;
                ThreadKey threadKey9 = adminInfoThreadSettingsRowImplementation.A04.A0i;
                ((C8VI) C273418w.A0D(adminInfoThreadSettingsRowImplementation.A02)).A03(adminInfoThreadSettingsRowImplementation.A00, null, adminInfoThreadSettingsRowImplementation.A01, threadKey9, user6, ECG.A0g(threadKey9, immutableMap, "thread_setting_view_profile", "user_list_item"));
                i = 1542417102;
                C0DX.A0B(i, iA05);
                return;
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                C35347GqU c35347GqU = (C35347GqU) this.A00;
                if (this.A01 != C0RG.A01) {
                    HRI hri = c35347GqU.A0C;
                    if (hri != null) {
                        hri.DAd();
                        return;
                    }
                    return;
                }
                FN5 fn5 = c35347GqU.A09;
                if (fn5 == FN5.A04) {
                    C34436GRv c34436GRv = c35347GqU.A00;
                    FbUserSession fbUserSession15 = c35347GqU.A03;
                    C0M4 c0m42 = c34436GRv.A01.A00;
                    FbSharedPreferences fbSharedPreferencesA0R = C18N.A0R(c0m42);
                    C28061Ce c28061Ce = C1DM.A5d;
                    int iAtr = fbSharedPreferencesA0R.Atr(c28061Ce, 0);
                    if (C34436GRv.A01(c34436GRv) && iAtr <= C18N.A08(C41321rL.A01(ECH.A0R(c34436GRv.A00)), 36602127910508670L)) {
                        C18O.A1H(C18P.A0U(c0m42), c28061Ce, iAtr);
                    }
                    c35347GqU.A04.get();
                    context = c35347GqU.A02;
                    C18O.A1K(fbUserSession15, 0, context);
                    str8 = "fb-messenger-secure://encrypted_backup/restore?source=SEARCH_UNIVERSAL_SEARCH_MAIN_BANNER";
                } else {
                    if (fn5 != FN5.A0O) {
                        return;
                    }
                    c35347GqU.A04.get();
                    FbUserSession fbUserSession16 = c35347GqU.A03;
                    context = c35347GqU.A02;
                    C24750yX.A0I(fbUserSession16, context);
                    str8 = "fb-messenger-secure://encrypted_backup/restore?source=SEARCH_UNIVERSAL_SEARCH_MSG_BANNER";
                }
                D0U.A00(context, str8);
                return;
            case 51:
                iA05 = C0DX.A05(-1363209263);
                InterfaceC36305HNg interfaceC36305HNg = ((C31924Evq) this.A01).A02;
                if (interfaceC36305HNg != null) {
                    interfaceC36305HNg.Cbq();
                }
                i = -1893065526;
                C0DX.A0B(i, iA05);
                return;
            case 52:
                iA05 = C0DX.A05(1358006611);
                View.OnClickListener onClickListener4 = (View.OnClickListener) this.A01;
                if (onClickListener4 == null) {
                    ((C6Y4) this.A00).A00();
                } else {
                    onClickListener4.onClick(view);
                }
                i = 2084756916;
                C0DX.A0B(i, iA05);
                return;
            case 53:
                iA05 = C0DX.A05(-1904722679);
                G4o g4o = ((C34396GPh) this.A01).A00;
                if (g4o == null) {
                    str = "safetyInterventionInteractionLogger";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                HashMap mapA0w2 = AnonymousClass001.A0w();
                mapA0w2.put("secondary_button_clicked", "true");
                G4o.A00(g4o, mapA0w2, C36191HIn.A00);
                ((View.OnClickListener) this.A00).onClick(view);
                i = -949660782;
                C0DX.A0B(i, iA05);
                return;
            case 54:
                iA05 = C0DX.A05(-1689794339);
                ScamDetectionUpsellNuxFragment scamDetectionUpsellNuxFragment = (ScamDetectionUpsellNuxFragment) this.A01;
                scamDetectionUpsellNuxFragment.A04 = true;
                C34417GQj c34417GQj = scamDetectionUpsellNuxFragment.A02;
                if (c34417GQj == null) {
                    str = "scamDetectionLogger";
                } else {
                    FOB fob = FOB.SCAM_DETECTION_ON_PAGE;
                    ThreadKey threadKey10 = scamDetectionUpsellNuxFragment.A01;
                    if (threadKey10 != null) {
                        c34417GQj.A05(fob, threadKey10);
                        AbstractC272018e.A05(148068);
                        Context contextA03 = AbstractC22354AkF.A03(this.A00);
                        AbstractC22359AkK.A16(contextA03, C18N.A0E(contextA03, SafetyDetectionSettingsActivity.class));
                        i = -1625833192;
                        C0DX.A0B(i, iA05);
                        return;
                    }
                    str = "threadKey";
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 55:
                iA05 = C0DX.A05(-340669041);
                NonDismissingAlertDialogFragment nonDismissingAlertDialogFragment = (NonDismissingAlertDialogFragment) this.A00;
                Dialog dialog = nonDismissingAlertDialogFragment.mDialog;
                if (dialog != null) {
                    dialog.hide();
                }
                C37893Hzj c37893Hzj = nonDismissingAlertDialogFragment.A00;
                if (c37893Hzj != null && (onClickListener = c37893Hzj.A02) != null) {
                    onClickListener.onClick((DialogC37024HhJ) this.A01, -1);
                }
                i = -20200292;
                C0DX.A0B(i, iA05);
                return;
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                iA05 = C0DX.A05(-52873507);
                NonDismissingAlertDialogFragment nonDismissingAlertDialogFragment2 = (NonDismissingAlertDialogFragment) this.A00;
                Dialog dialog2 = nonDismissingAlertDialogFragment2.mDialog;
                if (dialog2 != null) {
                    dialog2.hide();
                }
                C37893Hzj c37893Hzj2 = nonDismissingAlertDialogFragment2.A00;
                if (c37893Hzj2 != null && (onClickListener2 = c37893Hzj2.A01) != null) {
                    onClickListener2.onClick((DialogC37024HhJ) this.A01, -3);
                }
                i = 192183941;
                C0DX.A0B(i, iA05);
                return;
            case 57:
                iA05 = C0DX.A05(-714766625);
                NonDismissingAlertDialogFragment nonDismissingAlertDialogFragment3 = (NonDismissingAlertDialogFragment) this.A00;
                Dialog dialog3 = nonDismissingAlertDialogFragment3.mDialog;
                if (dialog3 != null) {
                    dialog3.hide();
                }
                C37893Hzj c37893Hzj3 = nonDismissingAlertDialogFragment3.A00;
                if (c37893Hzj3 != null && (onClickListener3 = c37893Hzj3.A00) != null) {
                    onClickListener3.onClick((DialogC37024HhJ) this.A01, -2);
                }
                i = 479952188;
                C0DX.A0B(i, iA05);
                return;
            default:
                return;
        }
    }

    @NeverInline
    public ViewOnClickListenerC34508Gag(Object obj, Object obj2, int i) {
        this.f1794$t = i;
        this.A01 = obj2;
        this.A00 = obj;
    }
}
