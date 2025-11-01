package p000X;

import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.widget.ViewPager2;
import com.facebook.acra.util.minidump.MinidumpReader;
import com.facebook.auth.login.p006ui.AuthFragmentLogoViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.interstitial.triggers.InterstitialTriggerContext;
import com.facebook.litho.LithoView;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.messaging.encryptedbackups.restoreflow.fragment.EncryptedBackupsHsmPinTryAgainFragment;
import com.facebook.messaging.encryptedbackups.restoreflow.fragment.EndOfTheRoadNoBackupsFragment;
import com.facebook.messaging.encryptedbackups.restoreflow.fragment.EndOfTheRoadResetBackupUsingPinFragment;
import com.facebook.messaging.encryptedbackups.web2mobile.p047ui.bottomsheet.Web2MobileResetSuccessBottomSheetFragment;
import com.facebook.messaging.encryptedbackups.web2mobile.p047ui.fragment.Web2MobileOnboardingFragment;
import com.facebook.messaging.encryptedbackups.web2mobile.p047ui.fragment.Web2MobileOnboardingPinSetupFragment;
import com.facebook.messaging.encryptedbackups.web2mobile.p047ui.fragment.Web2MobileResetFragment;
import com.facebook.messaging.friending.bottomsheet.SuggestedConnectionsExplainerBottomSheetFragment;
import com.facebook.messaging.friending.plugins.pymkinboxviewbinders.headerviewbinder.PeopleYouMayKnowHeaderViewBinderImplementation;
import com.facebook.messaging.friending.seemore.bottomsheet.FriendRequestOptionsBottomSheetFragment;
import com.facebook.messaging.friending.story.MontagePYMKContextMenuFragment;
import com.facebook.messaging.graph.usercontrols.hidecontact.confirmationview.nux.HideContactNuxFragment;
import com.facebook.messaging.hdmediasends.nux.HdVideosNuxFragment;
import com.facebook.messaging.history.HistoryActivity;
import com.facebook.messaging.integrity.frx.proactivewarning.model.ProactiveWarningInfo;
import com.facebook.messaging.memories.appsettingsui.MemoriesAppSettingsActivity;
import com.facebook.messaging.memories.nux.MemoriesNuxFragment;
import com.facebook.messaging.messengerprefs.OrcaNotificationPreferenceActivity;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.GroupThreadData;
import com.facebook.messaging.model.threads.JoinableInfo;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.montage.logging.storyevent.MessengerStoryViewerLoggerData;
import com.facebook.messaging.montage.p055ui.music.fragment.MusicStickerViewerPopupBottomSheetFragment;
import com.facebook.messaging.nativepagereply.plugins.autoreply.nux.AutoReplyNuxFragment;
import com.facebook.messaging.nativepagereply.plugins.core.composertopsheetcontainer.BusinessInboxComposerTopSheetContainerImplementation;
import com.facebook.messaging.neue.nux.NeueNuxLearnMoreFragment;
import com.facebook.messaging.neue.nux.messenger.NeueNuxDeactivationsFragment;
import com.facebook.messaging.neue.nux.profilepic.PartialNuxConfirmPictureFragment;
import com.facebook.messaging.neue.nux.profilepic.PartialNuxProfilePicFragment;
import com.facebook.messaging.neue.nux.webview.NeueNuxWebViewActivity;
import com.facebook.messaging.notify.permissions.plugins.postprompt.inboxnux.AndroidTNotificationPermissionPostPromptNuxFragment;
import com.facebook.messaging.professionalmode.adscreation.optinflow.ProModeAdsCreationOptInActivity;
import com.facebook.messaging.publicchats.broadcastchats.plugins.creation.navigation.implementation.DiscoverablePublicBroadcastChatCreationNavigation;
import com.facebook.messaging.publicchats.plugins.creation.navigation.implementation.DiscoverablePublicChatCreationNavigation;
import com.facebook.messaging.publicchats.plugins.threaddetails.bestpractices.bestpracticessettingsrow.BestPracticesSettingsRow;
import com.facebook.messaging.publicchats.plugins.threaddetails.showchannelinpersonalinboxthreadsettingsrow.ShowChannelInPersonalInboxThreadSettingsRowImplementation;
import com.facebook.messaging.publicchats.plugins.threadview.copylinkcontextbanneraccessory.CopyLinkContextBannerAccessoryImplementation;
import com.facebook.messaging.publicchats.plugins.threadview.directinvitecontextbanneraccessory.DirectInviteContextBannerAccessoryImplementation;
import com.facebook.messaging.publicchats.plugins.threadview.editcontextbanneraccessory.EditContextBannerAccessoryImplementation;
import com.facebook.messaging.publicchats.plugins.threadview.invitecontextbanneraccessory.InviteContextBannerAccessoryImplementation;
import com.facebook.messaging.quicksnap.consumption.nux.QuicksnapConsumptionOnboardingNuxBottomSheetFragment;
import com.facebook.messaging.quicksnap.creation.composer.MsgrQuicksnapComposerFragment;
import com.facebook.messaging.quicksnap.data.model.MsgrQuicksnapAudienceList;
import com.facebook.messaging.reactions.customreactions.views.CustomReactionEditorDialogFragment;
import com.facebook.messaging.rtc.marketplace.fragment.MarketplaceCallingRequestBottomSheetFragment;
import com.facebook.messaging.search.messages.plugins.core.threadsettingsactionbutton.ThreadSettingsSearchInConversationActionButton;
import com.facebook.messaging.sharedalbum.nux.SharedAlbumNuxFragment;
import com.facebook.messaging.sharedcontent.plugins.advancedcryptomedia.tabcontent.AdvancedCryptoSharedMediaTabContentImplementation;
import com.facebook.messaging.stickers.cutouts.nux.CutoutStickerNuxFragment;
import com.facebook.messaging.storagemanagement.mediamanager.activity.MediaManagerActivity;
import com.facebook.messaging.storagemanagement.threadmanager.activity.ThreadManagerActivity;
import com.facebook.messaging.threadview.environment.hintcard.proactivewarning.ProactiveWarningBottomSheetFragment;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.messaging.typingindicatorcontrol.plugins.core.threadsettingsrow.ThreadSettingsTypingIndicatorRow;
import com.facebook.messaging.viewonce.nux.ViewOncePermanentNuxFragment;
import com.facebook.messaging.wellbeing.ondevicenudity.banners.bottomsheet.ODNCBottomSheetFragment;
import com.facebook.messaging.wellbeing.ondevicenudity.forwarding.view.NudityProtectionForwardFrictionNux;
import com.facebook.messaging.wellbeing.ondevicenudity.userconsent.view.NudityProtectionDefaultOnNuxFragment;
import com.facebook.messaging.wellbeing.ondevicenudity.userconsent.view.NudityProtectionUpsellNuxFragment;
import com.facebook.messaging.wellbeing.selfremediation.restrict.bottomsheet.RestrictUserBottomSheetFragment;
import com.facebook.messaging.wellbeing.selfremediation.restrict.nux.RestrictNuxFragment;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.oxygen.preloads.integration.install.fb4a.barcelonasocialproofscreen.PreloadsSocialProofInstallActivity;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.payments.p2m.nux.P2mPurchaseProtectionBuyerNuxActivity;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.presence.api.model.Note;
import com.facebook.privacy.e2ee.EncryptedBlob;
import com.facebook.quicklog.reliability.UserFlowLogger;
import com.facebook.smartcapture.logging.C0251MC;
import com.facebook.tigon.tigonhuc.HucClient;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.composer.collapse.event.DeactivatePluginsAndSoftInputEvent;
import com.facebook.xapp.messaging.composer.emojipong.event.ShowGamesListEvent;
import com.facebook.xapp.messaging.composer.softinput.event.RequestHideSoftInput;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.google.common.collect.RegularImmutableMap;
import com.mapbox.mapboxsdk.C0424R;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class DFH implements View.OnClickListener {

    /* renamed from: $t */
    public final int f1188$t;
    public final Object A00;

    public DFH(Object obj, int i) {
        this.f1188$t = i;
        this.A00 = obj;
    }

    public static int A00(DFH dfh, int i) {
        int iA05 = C0DX.A05(i);
        ((C09Z) dfh.A00).A0z();
        return iA05;
    }

    public static DFH A01(Object obj, int i) {
        return new DFH(obj, i);
    }

    public static void A02(View view, Object obj, int i) {
        view.setOnClickListener(new DFH(obj, i));
    }

    /* JADX WARN: Removed duplicated region for block: B:1149:0x0e21  */
    /* JADX WARN: Removed duplicated region for block: B:918:0x0546  */
    /* JADX WARN: Removed duplicated region for block: B:923:0x056c A[PHI: r2
      0x056c: PHI (r2v215 java.lang.Long) = (r2v214 java.lang.Long), (r2v220 java.lang.Long) binds: [B:921:0x0569, B:914:0x053a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:924:0x056e  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) throws NumberFormatException {
        int iA05;
        int i;
        String str;
        String str2;
        GroupThreadData groupThreadDataAqk;
        JoinableInfo joinableInfo;
        Uri uri;
        ThreadKey threadKey;
        Long lA0k;
        boolean zA15;
        ThreadKey threadKey2;
        String str3;
        C09Z c09z;
        CHM chm;
        C09Z c09z2;
        CHM chm2;
        switch (this.f1188$t) {
            case 0:
                iA05 = C0DX.A05(1818516486);
                EndOfTheRoadNoBackupsFragment endOfTheRoadNoBackupsFragment = ((C24365Bec) this.A00).A01.A00;
                C26167CVp c26167CVp = endOfTheRoadNoBackupsFragment.A00;
                if (c26167CVp != null) {
                    AbstractC22356AkH.A0T(c26167CVp.A07).A08("RESTORE_END_OF_ROAD_NO_BACKUPS_RESET_CHAT_HISTORY_CLICK");
                    AbstractC22352AkD.A1M(EnumC26000CMu.A0s, endOfTheRoadNoBackupsFragment);
                    i = 1642672444;
                    C0DX.A0B(i, iA05);
                    return;
                }
                str = "viewData";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 1:
                iA05 = C0DX.A05(777450010);
                EndOfTheRoadResetBackupUsingPinFragment endOfTheRoadResetBackupUsingPinFragment = ((C24366Bed) this.A00).A01.A00;
                AbstractC22353AkE.A0a(endOfTheRoadResetBackupUsingPinFragment).A08("RESTORE_AND_CREATE_BACKUP_UPSELL_CREATE_BACKUP_CONFIRMATION_ALERT_IMPRESSION");
                endOfTheRoadResetBackupUsingPinFragment.A1m(C29690Dwj.A01(endOfTheRoadResetBackupUsingPinFragment, 28), C29690Dwj.A01(endOfTheRoadResetBackupUsingPinFragment, 29), 2132022277, 2132022276, 2132022275, 2132022274);
                i = -456111773;
                C0DX.A0B(i, iA05);
                return;
            case 2:
                iA05 = C0DX.A05(1820906104);
                EndOfTheRoadResetBackupUsingPinFragment endOfTheRoadResetBackupUsingPinFragment2 = ((C24366Bed) this.A00).A01.A00;
                AbstractC22353AkE.A0a(endOfTheRoadResetBackupUsingPinFragment2).A08("RESTORE_AND_CREATE_BACKUP_UPSELL_NUX_TRY_PIN_AGAIN_CLICKED");
                endOfTheRoadResetBackupUsingPinFragment2.A1t(endOfTheRoadResetBackupUsingPinFragment2.A1a(), EnumC26000CMu.A0r);
                i = 1769104107;
                C0DX.A0B(i, iA05);
                return;
            case 3:
                iA05 = C0DX.A05(-2042413962);
                Cw5 cw5 = ((EncryptedBackupsHsmPinTryAgainFragment) this.A00).A01;
                if (cw5 == null) {
                    str = "componentListener";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                cw5.A00();
                i = -555778473;
                C0DX.A0B(i, iA05);
                return;
            case 4:
                iA05 = C0DX.A05(1278340515);
                Web2MobileResetSuccessBottomSheetFragment web2MobileResetSuccessBottomSheetFragment = (Web2MobileResetSuccessBottomSheetFragment) this.A00;
                CHG chg = MigBottomSheetDialogFragment.A00;
                C23091Awx c23091Awx = web2MobileResetSuccessBottomSheetFragment.A00;
                if (c23091Awx == null) {
                    str = "viewModel";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                ((C27582Cy0) C273418w.A0D(c23091Awx.A00)).A00("WEB_EOTR_PIN_CREATED_BOTTOMSHEET_PRIMARY_CTA");
                web2MobileResetSuccessBottomSheetFragment.A0z();
                i = -1050780849;
                C0DX.A0B(i, iA05);
                return;
            case 5:
                iA05 = C0DX.A05(450302979);
                Web2MobileOnboardingFragment web2MobileOnboardingFragment = ((C24227BcO) this.A00).A01.A00;
                web2MobileOnboardingFragment.A1d().AV3("WEB_TO_MOBILE_ONBOARDING_FLOW_INTRO_SCREEN_TAP_PRIMARY_BUTTON");
                Bundle bundleA0G = C18N.A0G();
                bundleA0G.putString("ENTRY_POINT_KEY", EnumC25999CMt.A0h.toString());
                Web2MobileOnboardingPinSetupFragment web2MobileOnboardingPinSetupFragment = new Web2MobileOnboardingPinSetupFragment();
                web2MobileOnboardingPinSetupFragment.setArguments(bundleA0G);
                web2MobileOnboardingFragment.A1k(web2MobileOnboardingPinSetupFragment, "pin setup fragment");
                i = -571444735;
                C0DX.A0B(i, iA05);
                return;
            case 6:
                iA05 = C0DX.A05(-1553874368);
                Web2MobileResetFragment web2MobileResetFragment = ((C24229BcQ) this.A00).A01.A00;
                C26167CVp c26167CVp2 = web2MobileResetFragment.A00;
                if (c26167CVp2 != null) {
                    ((C27582Cy0) C273418w.A0D(c26167CVp2.A06)).A01("WEB_EOTR_RESET_CH_MOBILE_PRIMARY_CTA");
                    web2MobileResetFragment.A1m(new C22832AsQ(web2MobileResetFragment, 7), new C22832AsQ(web2MobileResetFragment, 8), 2132022232, 2132022231, 2132022230, 2132022229);
                    i = 118248462;
                    C0DX.A0B(i, iA05);
                    return;
                }
                str = "viewData";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 7:
                iA05 = C0DX.A05(-596771568);
                C09Z c09z3 = (C09Z) this.A00;
                c09z3.A10();
                AbstractC22359AkK.A1C(c09z3);
                i = 712302322;
                C0DX.A0B(i, iA05);
                return;
            case 8:
                iA05 = C0DX.A05(804441611);
                ((C24608BiX) this.A00).A01.A00.A0z();
                i = -702253200;
                C0DX.A0B(i, iA05);
                return;
            case 9:
                iA05 = C0DX.A05(876231);
                C26891ClF c26891ClF = ((C24232BcT) this.A00).A01;
                C140926iV c140926iVA0d = AbstractC22359AkK.A0d();
                SuggestedConnectionsExplainerBottomSheetFragment suggestedConnectionsExplainerBottomSheetFragment = c26891ClF.A00;
                CHG chg2 = MigBottomSheetDialogFragment.A00;
                c140926iVA0d.A0M(suggestedConnectionsExplainerBottomSheetFragment.requireContext(), AbstractC93734aB.A0G("https://m.facebook.com/help/163810437015615/?ref=share"), suggestedConnectionsExplainerBottomSheetFragment.fbUserSession, "SuggestedConnectionsExplainerBottomSheetFragment.onLearnMoreClicked");
                i = 1051007374;
                C0DX.A0B(i, iA05);
                return;
            case 10:
                iA05 = C0DX.A05(1677574124);
                PeopleYouMayKnowHeaderViewBinderImplementation peopleYouMayKnowHeaderViewBinderImplementation = (PeopleYouMayKnowHeaderViewBinderImplementation) this.A00;
                C37611jp c37611jp = (C37611jp) C273418w.A0D(peopleYouMayKnowHeaderViewBinderImplementation.A05);
                C48c c48cEdit = C37611jp.A00(c37611jp).edit();
                c48cEdit.CkB(C37611jp.A03, 0L);
                c48cEdit.commit();
                C48c c48cEdit2 = C37611jp.A00(c37611jp).edit();
                c48cEdit2.Ck8(C37611jp.A07, C18N.A05(C37611jp.A00(c37611jp), r2) - 1);
                c48cEdit2.commit();
                C21D c21d = (C21D) C273418w.A0D(peopleYouMayKnowHeaderViewBinderImplementation.A04);
                c21d.A07 = true;
                c21d.A02();
                i = -70507738;
                C0DX.A0B(i, iA05);
                return;
            case 11:
                iA05 = C0DX.A05(-509323213);
                FriendRequestOptionsBottomSheetFragment friendRequestOptionsBottomSheetFragment = (FriendRequestOptionsBottomSheetFragment) this.A00;
                CHG chg3 = MigBottomSheetDialogFragment.A00;
                C477828k c477828k = friendRequestOptionsBottomSheetFragment.A02;
                c477828k.A04 = false;
                Iterator it = c477828k.A08.iterator();
                while (it.hasNext()) {
                    ((InterfaceC30065E7c) it.next()).CAG();
                }
                C37371jP c37371jP = (C37371jP) C273418w.A0D(friendRequestOptionsBottomSheetFragment.A00);
                C48c c48cEdit3 = C37371jP.A00(c37371jP).edit();
                c48cEdit3.CkB(C37371jP.A02, 0L);
                c48cEdit3.commit();
                C48c c48cEdit4 = C37371jP.A00(c37371jP).edit();
                c48cEdit4.Ck8(C37371jP.A04, C37371jP.A00(c37371jP).Atr(r2, 0) - 1);
                c48cEdit4.commit();
                i = -153487006;
                C0DX.A0B(i, iA05);
                return;
            case 12:
                iA05 = C0DX.A05(-941707851);
                C25692C4n c25692C4n = (C25692C4n) this.A00;
                c25692C4n.A1e();
                String str4 = c25692C4n.A0A;
                long j = c25692C4n.A00;
                EnumC131656Hr enumC131656Hr = c25692C4n.A02;
                String str5 = enumC131656Hr != null ? enumC131656Hr.mValue : null;
                MontagePYMKContextMenuFragment montagePYMKContextMenuFragment = new MontagePYMKContextMenuFragment();
                Bundle bundleA0G2 = C18N.A0G();
                bundleA0G2.putString("param_origin", str4);
                bundleA0G2.putLong("abs_position", j);
                if (str5 != null) {
                    bundleA0G2.putString("entry_point", str5);
                }
                montagePYMKContextMenuFragment.setArguments(bundleA0G2);
                montagePYMKContextMenuFragment.A0x(c25692C4n.getChildFragmentManager(), "MontagePYMKContextMenuFragment");
                i = -1587280768;
                C0DX.A0B(i, iA05);
                return;
            case 13:
                iA05 = C0DX.A05(-1839142117);
                C667330b c667330b = (C667330b) this.A00;
                C3L1 c3l1 = (C3L1) C273418w.A0D(c667330b.A0p);
                FbUserSession fbUserSession = c667330b.A06;
                str = "fbUserSession";
                if (fbUserSession != null) {
                    AbstractC22356AkH.A1A(EnumC26010CNk.SEE_ALL_GAMES, CNZ.CLICK, fbUserSession, c3l1);
                    if (c667330b.A0Z != null) {
                        if (c667330b.A06 != null) {
                            if (C18N.A1X(C1CO.A08(), 36320429594919252L)) {
                                C4H5 c4h5 = c667330b.A0Z;
                                if (c4h5 != null) {
                                    c4h5.ARf(new ShowGamesListEvent());
                                }
                            }
                            i = -469954374;
                            C0DX.A0B(i, iA05);
                            return;
                        }
                    }
                    FbUserSession fbUserSession2 = c667330b.A06;
                    if (fbUserSession2 != null) {
                        if (c667330b.A0K != null && c667330b.A0L != null) {
                            C169447vx c169447vx = C169447vx.A03;
                            if (C18N.A1X(C1CO.A08(), 36320429594853715L)) {
                                MigColorScheme migColorScheme = c667330b.A0O;
                                if (migColorScheme == null) {
                                    str = "colorSchemeSelected";
                                } else {
                                    c169447vx.A07(fbUserSession2, c667330b.A0K, c667330b.A0L, migColorScheme);
                                }
                            }
                        }
                        i = -469954374;
                        C0DX.A0B(i, iA05);
                        return;
                    }
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 14:
                iA05 = C0DX.A05(1592100504);
                InterfaceC875145m interfaceC875145m = ((C667330b) this.A00).A07;
                if (interfaceC875145m != null) {
                    interfaceC875145m.Coh(AbstractC93724aA.A00(332));
                }
                i = 1908845379;
                C0DX.A0B(i, iA05);
                return;
            case 15:
                iA05 = C0DX.A05(-1758313297);
                C667330b.A06((C667330b) this.A00);
                i = -369909603;
                C0DX.A0B(i, iA05);
                return;
            case 16:
                iA05 = C0DX.A05(2113801839);
                C667330b.A06((C667330b) this.A00);
                i = 432847581;
                C0DX.A0B(i, iA05);
                return;
            case 17:
                iA05 = C0DX.A05(-1819034372);
                C24910BnP c24910BnP = (C24910BnP) this.A00;
                AbstractC22359AkK.A0c().A01(c24910BnP.A00, C0RG.A0C, C0RG.A0N);
                c24910BnP.A01.invoke();
                i = 775588260;
                C0DX.A0B(i, iA05);
                return;
            case 18:
                iA05 = C0DX.A05(1377658275);
                ((InterfaceC30091E8d) this.A00).Buc();
                i = -2007470823;
                C0DX.A0B(i, iA05);
                return;
            case 19:
                iA05 = C0DX.A05(1169661280);
                C18N.A1I(C273418w.A0A(((C27755D2q) AbstractC272018e.A05(83283)).A00), C27755D2q.A01, false);
                HideContactNuxFragment hideContactNuxFragment = (HideContactNuxFragment) this.A00;
                C27486Cvv c27486Cvv = hideContactNuxFragment.A02;
                if (c27486Cvv == null) {
                    str = "hideContactPrivacyControlLogger";
                } else if (hideContactNuxFragment.A01 != null) {
                    String str6 = ((User) hideContactNuxFragment.A09.getValue()).A17;
                    C24750yX.A0C(str6);
                    Integer num = hideContactNuxFragment.A06;
                    if (num == null) {
                        IllegalStateException illegalStateExceptionA0O = AnonymousClass001.A0O();
                        C0DX.A0B(-77277000, iA05);
                        throw illegalStateExceptionA0O;
                    }
                    int iIntValue = num.intValue();
                    C2w4 c2w4 = hideContactNuxFragment.A00;
                    if (c2w4 == null) {
                        str = "msgrPresenceType";
                    } else {
                        String str7 = hideContactNuxFragment.A07;
                        if (str7 != null) {
                            c27486Cvv.A01(c2w4, str6, str7, "confirmed", iIntValue);
                            hideContactNuxFragment.A0z();
                            N15 n15 = hideContactNuxFragment.A04;
                            if (n15 != null) {
                                n15.A00();
                            }
                            InterfaceC30068E7f interfaceC30068E7f = hideContactNuxFragment.A03;
                            if (interfaceC30068E7f != null) {
                                interfaceC30068E7f.C8P();
                            }
                            i = 1764421120;
                            C0DX.A0B(i, iA05);
                            return;
                        }
                        str = "msgrHidingEntryPoint";
                    }
                } else {
                    str = "fbUserSession";
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 20:
                iA05 = C0DX.A05(-495809666);
                GTB gtbA0W = AbstractC22359AkK.A0W();
                HideContactNuxFragment hideContactNuxFragment2 = (HideContactNuxFragment) this.A00;
                FbUserSession fbUserSession3 = hideContactNuxFragment2.A01;
                if (fbUserSession3 != null) {
                    AbstractC22355AkG.A13(hideContactNuxFragment2.requireContext(), fbUserSession3, gtbA0W, "https://www.facebook.com/help/messenger-app/900555049971532?ref=learn_more");
                    i = -1260046530;
                    C0DX.A0B(i, iA05);
                    return;
                }
                str = "fbUserSession";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 21:
                iA05 = C0DX.A05(-664020506);
                Function0 function0 = ((C23965BVe) this.A00).A04;
                if (function0 != null) {
                    function0.invoke();
                }
                i = 1464532776;
                C0DX.A0B(i, iA05);
                return;
            case 22:
                iA05 = C0DX.A05(423338564);
                HdVideosNuxFragment.A06((HdVideosNuxFragment) this.A00);
                i = 109686443;
                C0DX.A0B(i, iA05);
                return;
            case 23:
                iA05 = A00(this, 280757205);
                i = 968764654;
                C0DX.A0B(i, iA05);
                return;
            case 24:
                iA05 = C0DX.A05(313978366);
                AbstractC22353AkE.A18(AnonymousClass001.A08("android.settings.INTERNAL_STORAGE_SETTINGS"), ((C24238BcZ) this.A00).A01.A00, C09a.A00().A09());
                i = -322085391;
                C0DX.A0B(i, iA05);
                return;
            case 25:
                iA05 = C0DX.A05(15206275);
                B4Q b4q = (B4Q) this.A00;
                int i2 = B4Q.A07;
                AbstractC93744aC.A0O(b4q.A06).flowMarkPoint(b4q.A00, "nux_continue_click");
                Intent intentA0E = C18N.A0E(b4q.getContext(), HistoryActivity.class);
                intentA0E.putExtra("user_flow_id", b4q.A00);
                AbstractC22361AkM.A11(intentA0E, b4q);
                B4Q.A01(b4q);
                i = -1236384893;
                C0DX.A0B(i, iA05);
                return;
            case 26:
                iA05 = C0DX.A05(-445330616);
                B4Q b4q2 = (B4Q) this.A00;
                int i3 = B4Q.A07;
                C0M4 c0m4 = b4q2.A06.A00;
                AbstractC22355AkG.A0b(c0m4).flowMarkPoint(b4q2.A00, "nux_remind_later_click");
                C18P.A13(b4q2.A04.A00, C273418w.A0A(b4q2.A05), C1DM.A4v);
                B4Q.A01(b4q2);
                AbstractC22355AkG.A0b(c0m4).flowEndSuccess(b4q2.A00);
                i = -299371927;
                C0DX.A0B(i, iA05);
                return;
            case 27:
                iA05 = C0DX.A05(1181180628);
                C40926JYf c40926JYf = ((C25102BqV) this.A00).A02;
                if (c40926JYf != null) {
                    c40926JYf.A00();
                }
                i = 1519403260;
                C0DX.A0B(i, iA05);
                return;
            case 28:
                iA05 = C0DX.A05(116244505);
                C40926JYf c40926JYf2 = ((C25102BqV) this.A00).A02;
                if (c40926JYf2 != null) {
                    c40926JYf2.A01();
                }
                i = 210526397;
                C0DX.A0B(i, iA05);
                return;
            case 29:
                iA05 = C0DX.A05(-315806236);
                C40926JYf c40926JYf3 = ((C25102BqV) this.A00).A02;
                if (c40926JYf3 != null) {
                    c40926JYf3.A02();
                }
                i = -1938550436;
                C0DX.A0B(i, iA05);
                return;
            case 30:
                iA05 = C0DX.A05(570173690);
                B4P b4p = (B4P) this.A00;
                Context context = b4p.A00;
                if (context == null) {
                    str = "context";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                AbstractC10200Or.A04(C18N.A0E(context, MemoriesAppSettingsActivity.class), b4p, 1001);
                i = 630470465;
                C0DX.A0B(i, iA05);
                return;
            case 31:
                iA05 = C0DX.A05(679040617);
                ((C24613Bic) this.A00).A02.onClick(view);
                i = 1557110824;
                C0DX.A0B(i, iA05);
                return;
            case 32:
                iA05 = C0DX.A05(1392183278);
                MemoriesNuxFragment.A06((MemoriesNuxFragment) this.A00);
                i = -866950804;
                C0DX.A0B(i, iA05);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                iA05 = A00(this, 527163900);
                i = -343123757;
                C0DX.A0B(i, iA05);
                return;
            case 34:
                iA05 = C0DX.A05(670838461);
                C77 c77 = (C77) this.A00;
                DAO dao = (DAO) C273418w.A0D(c77.A0B);
                str = "fbUserSession";
                if (c77.A01 != null) {
                    String str8 = c77.A05;
                    ThreadKey threadKey3 = c77.A02;
                    C62112rg c62112rgA01 = DAO.A01(dao);
                    if (c62112rgA01.isSampled()) {
                        C62112rg.A07(c62112rgA01, "view_name", 80);
                        c62112rgA01.A0F("action_type");
                        DAO.A03(AbstractC22361AkM.A0A(c62112rgA01, threadKey3, "MESSAGE_PERMISSIONS_LEARN_MORE"), c62112rgA01, threadKey3, str8);
                        AbstractC22360AkL.A16(c62112rgA01, threadKey3 != null ? AbstractC165627oS.A1V(threadKey3.A15() ? 1 : 0) : false);
                    }
                    C06I c06iA0q = AbstractC22359AkK.A0q();
                    if (c77.A01 != null) {
                        c06iA0q.A02().A0B(c77.getContext(), C18Q.A07(C18N.A0v(C1CO.A08(), 36888434723915556L)));
                        i = 1755785696;
                        C0DX.A0B(i, iA05);
                        return;
                    }
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                iA05 = C0DX.A05(419569689);
                ((C24245Bcg) this.A00).A02.invoke();
                i = 324577333;
                C0DX.A0B(i, iA05);
                return;
            case 36:
                iA05 = AbstractC165627oS.A09(view, 486537402);
                MusicStickerViewerPopupBottomSheetFragment musicStickerViewerPopupBottomSheetFragment = (MusicStickerViewerPopupBottomSheetFragment) this.A00;
                C33331bj c33331bj = BaseMigBottomSheetDialogFragment.A00;
                MessengerStoryViewerLoggerData messengerStoryViewerLoggerData = (MessengerStoryViewerLoggerData) musicStickerViewerPopupBottomSheetFragment.A03.getValue();
                if (messengerStoryViewerLoggerData != null) {
                    ((C34351GJl) C273418w.A0D(((FwR) C273418w.A0D(musicStickerViewerPopupBottomSheetFragment.A00)).A00)).A01(EnumC81693qi.A1z, C2KN.A05, C2KO.A04, C2KS.A0V, messengerStoryViewerLoggerData);
                }
                AbstractC42681u7.A02(null, null, new C22589Ao8(musicStickerViewerPopupBottomSheetFragment, null, 3), AbstractC22355AkG.A0D(musicStickerViewerPopupBottomSheetFragment), 3);
                i = 1046749670;
                C0DX.A0B(i, iA05);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                iA05 = C0DX.A05(1610467462);
                C25693C4o c25693C4o = (C25693C4o) this.A00;
                c25693C4o.A1e();
                CHG chg4 = MigBottomSheetDialogFragment.A00;
                BS3 bs3 = c25693C4o.A0C;
                str = "consumptionViewDataModel";
                if (bs3 != null) {
                    ThreadKey threadKey4 = bs3.A05;
                    if (threadKey4 == null) {
                        throw AnonymousClass001.A0P("threadKey required");
                    }
                    Note note = c25693C4o.A0A;
                    if (note != null) {
                        AbstractC22359AkK.A1B(AbstractC26553Cfb.A00(bs3.A02, bs3.A03, threadKey4, bs3.A01(), note, c25693C4o.A0c, bs3.A07, bs3.A00, bs3.A0A, bs3.A09), AbstractC22352AkD.A09(c25693C4o), "NotesViewerActionSheetFragment");
                        i = -634894499;
                        C0DX.A0B(i, iA05);
                        return;
                    }
                    str = "note";
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                iA05 = C0DX.A05(-282468667);
                C25693C4o c25693C4o2 = (C25693C4o) this.A00;
                FhG fhG = ((EW8) c25693C4o2).A03;
                if (fhG != null) {
                    User user = c25693C4o2.A0G;
                    if (user != null) {
                        UserKey userKey = user.A0n;
                        C24750yX.A0C(userKey);
                        fhG.A0B(userKey);
                    }
                    str = "paramUser";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                C273418w.A0G(c25693C4o2.A0Z);
                C81433qH c81433qH = c25693C4o2.A0B;
                if (c81433qH != null) {
                    BS3 bs32 = c25693C4o2.A0C;
                    if (bs32 != null) {
                        C25693C4o.A05(c25693C4o2, c81433qH, bs32);
                        i = 936579280;
                        C0DX.A0B(i, iA05);
                        return;
                    }
                    str = "consumptionViewDataModel";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                str = "notesLogger";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                iA05 = C0DX.A05(1828632925);
                C25693C4o c25693C4o3 = (C25693C4o) this.A00;
                FhG fhG2 = ((EW8) c25693C4o3).A03;
                if (fhG2 != null) {
                    User user2 = c25693C4o3.A0G;
                    if (user2 != null) {
                        UserKey userKey2 = user2.A0n;
                        C24750yX.A0C(userKey2);
                        fhG2.A0B(userKey2);
                    }
                    str = "paramUser";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                C273418w.A0G(c25693C4o3.A0Z);
                C81433qH c81433qH2 = c25693C4o3.A0B;
                if (c81433qH2 != null) {
                    BS3 bs33 = c25693C4o3.A0C;
                    if (bs33 != null) {
                        C25693C4o.A05(c25693C4o3, c81433qH2, bs33);
                        i = 250343643;
                        C0DX.A0B(i, iA05);
                        return;
                    }
                    str = "consumptionViewDataModel";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                str = "notesLogger";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                iA05 = C0DX.A05(1476931203);
                C25693C4o c25693C4o4 = (C25693C4o) this.A00;
                FhG fhG3 = ((EW8) c25693C4o4).A03;
                if (fhG3 != null) {
                    User user3 = c25693C4o4.A0G;
                    if (user3 != null) {
                        UserKey userKey3 = user3.A0n;
                        C24750yX.A0C(userKey3);
                        fhG3.A0B(userKey3);
                    }
                    str = "paramUser";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                i = 1208250151;
                C0DX.A0B(i, iA05);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                iA05 = C0DX.A05(-2063531679);
                ((C24391Bf2) this.A00).A03.invoke();
                i = 2089017651;
                C0DX.A0B(i, iA05);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                iA05 = C0DX.A05(-1127112953);
                ((C24736Bkb) this.A00).A07.invoke();
                i = -172172149;
                C0DX.A0B(i, iA05);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                iA05 = C0DX.A05(-532350088);
                C23064AwU c23064AwU = (C23064AwU) this.A00;
                float f = NestedScrollView.A0T;
                C26945Cm9 c26945Cm9 = c23064AwU.A07;
                if (c26945Cm9 != null) {
                    ((AbstractC142366lK) c26945Cm9.A00).A06.ARc(DeactivatePluginsAndSoftInputEvent.A03);
                }
                i = -1587615142;
                C0DX.A0B(i, iA05);
                return;
            case 44:
                iA05 = C0DX.A05(-1703401440);
                C23065AwW c23065AwW = (C23065AwW) this.A00;
                float f2 = NestedScrollView.A0T;
                C26945Cm9 c26945Cm92 = c23065AwW.A0F;
                if (c26945Cm92 != null) {
                    ((AbstractC142366lK) c26945Cm92.A00).A06.ARc(DeactivatePluginsAndSoftInputEvent.A03);
                }
                i = 571682931;
                C0DX.A0B(i, iA05);
                return;
            case 45:
                iA05 = C0DX.A05(-720541886);
                ((BtA) this.A00).A03.invoke();
                i = 154527273;
                C0DX.A0B(i, iA05);
                return;
            case 46:
                iA05 = A00(this, -1669612354);
                i = 403684340;
                C0DX.A0B(i, iA05);
                return;
            case 47:
                iA05 = C0DX.A05(-434166060);
                AutoReplyNuxFragment autoReplyNuxFragment = (AutoReplyNuxFragment) this.A00;
                FbUserSession fbUserSession4 = autoReplyNuxFragment.A00;
                if (fbUserSession4 != null) {
                    C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "messenger_business_biim_instant_reply_nux_click");
                    if (c62112rgA0A.isSampled()) {
                        C62112rg.A06(c62112rgA0A, "biim_instant_reply_nux");
                        C62112rg.A03(new B0R(), c62112rgA0A, fbUserSession4);
                    }
                    HXU.A00(autoReplyNuxFragment.requireContext());
                    FbUserSession fbUserSession5 = autoReplyNuxFragment.A00;
                    if (fbUserSession5 != null) {
                        Map mapA0D = C05A.A0D(C18N.A17("entry_point", "nux"), C18N.A17("page_id", ((FbUserSessionImpl) fbUserSession5).A00));
                        LinkedHashMap linkedHashMapA10 = C18N.A10();
                        if (AbstractC165637oT.A09(linkedHashMapA10, mapA0D) < 0) {
                            throw AbstractC165607oQ.A0z();
                        }
                        LinkedHashMap linkedHashMapA102 = C18N.A10();
                        Iterator itA10 = AnonymousClass001.A10(linkedHashMapA10);
                        while (itA10.hasNext()) {
                            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                            AbstractC165637oT.A1R(entryA13.getKey(), linkedHashMapA102, entryA13, DHG.A00);
                        }
                        new C48944Ndo(true, "com.bloks.www.screen_query.BloksBusinessMessagingAutomationInstantReplyScreenQuery", null, C05A.A0A(linkedHashMapA10), linkedHashMapA102, 719983200, 0L, true).A01(autoReplyNuxFragment.requireContext(), new LFO(new BTE((BT6) null, (String) null, (String) null, (List) null, true), null, null, null, null, false), AbstractC40364JBh.A00(autoReplyNuxFragment.requireContext(), null, true));
                        i = -497909672;
                        C0DX.A0B(i, iA05);
                        return;
                    }
                }
                str = "fbUserSession";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                iA05 = C0DX.A05(-154113571);
                AutoReplyNuxFragment autoReplyNuxFragment2 = (AutoReplyNuxFragment) this.A00;
                FbUserSession fbUserSession6 = autoReplyNuxFragment2.A00;
                if (fbUserSession6 != null) {
                    C62112rg c62112rgA0A2 = C18O.A0A(AbstractC93754aD.A0K(), "messenger_business_biim_instant_reply_nux_cancel");
                    if (c62112rgA0A2.isSampled()) {
                        C62112rg.A06(c62112rgA0A2, "biim_instant_reply_nux");
                        C62112rg.A03(new B0Q(), c62112rgA0A2, fbUserSession6);
                    }
                    Function0 function02 = autoReplyNuxFragment2.A01;
                    if (function02 != null) {
                        function02.invoke();
                    }
                    autoReplyNuxFragment2.A0z();
                    i = 269210752;
                    C0DX.A0B(i, iA05);
                    return;
                }
                str = "fbUserSession";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 49:
                iA05 = C0DX.A05(1806114201);
                AutoReplyNuxFragment autoReplyNuxFragment3 = (AutoReplyNuxFragment) this.A00;
                FbUserSession fbUserSession7 = autoReplyNuxFragment3.A00;
                if (fbUserSession7 != null) {
                    C62112rg c62112rgA0A3 = C18O.A0A(AbstractC93754aD.A0K(), "messenger_business_biim_instant_reply_nux_cancel");
                    if (c62112rgA0A3.isSampled()) {
                        C62112rg.A06(c62112rgA0A3, "biim_instant_reply_nux");
                        C62112rg.A03(new B0Q(), c62112rgA0A3, fbUserSession7);
                    }
                    Function0 function03 = autoReplyNuxFragment3.A01;
                    if (function03 != null) {
                        function03.invoke();
                    }
                    autoReplyNuxFragment3.A0z();
                    i = 1219670844;
                    C0DX.A0B(i, iA05);
                    return;
                }
                str = "fbUserSession";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                iA05 = C0DX.A05(172754659);
                BusinessInboxComposerTopSheetContainerImplementation businessInboxComposerTopSheetContainerImplementation = (BusinessInboxComposerTopSheetContainerImplementation) this.A00;
                LithoView lithoView = businessInboxComposerTopSheetContainerImplementation.A01;
                if (lithoView != null) {
                    lithoView.setVisibility(8);
                    businessInboxComposerTopSheetContainerImplementation.A02.BSc(AbstractC93724aA.A00(66));
                }
                i = -611308378;
                C0DX.A0B(i, iA05);
                return;
            case 51:
                iA05 = C0DX.A05(-1785820944);
                ((C24815Bls) this.A00).A06.invoke();
                i = 1327304911;
                C0DX.A0B(i, iA05);
                return;
            case 52:
                iA05 = C0DX.A05(949910353);
                ((C24815Bls) this.A00).A08.invoke();
                i = 875064815;
                C0DX.A0B(i, iA05);
                return;
            case 53:
                iA05 = C0DX.A05(-781594086);
                ((C24815Bls) this.A00).A04.invoke();
                i = -1657222216;
                C0DX.A0B(i, iA05);
                return;
            case 54:
                iA05 = C0DX.A05(1529874384);
                ((C24815Bls) this.A00).A03.ARf(RequestHideSoftInput.A03);
                i = 1249673154;
                C0DX.A0B(i, iA05);
                return;
            case 55:
                iA05 = C0DX.A05(-1703097331);
                NeueNuxLearnMoreFragment neueNuxLearnMoreFragment = (NeueNuxLearnMoreFragment) this.A00;
                if (neueNuxLearnMoreFragment.A04.A04) {
                    N3U n3u = neueNuxLearnMoreFragment.A03;
                    AnonymousClass066.A00(neueNuxLearnMoreFragment.A00);
                    N3U.A00(n3u, "nux_learn_more_webview", null);
                    neueNuxLearnMoreFragment.A05.A04("learn_more", "learn_more_web_view_click");
                    MXD mxd = neueNuxLearnMoreFragment.A02;
                    AnonymousClass066.A00(neueNuxLearnMoreFragment.A00);
                    Context context2 = mxd.A00;
                    String strA0t = C18N.A0t(context2, 2132020780);
                    Intent intentA0E2 = C18N.A0E(mxd.A00, NeueNuxWebViewActivity.class);
                    intentA0E2.putExtra("title_arg", strA0t);
                    intentA0E2.putExtra("uri_arg", mxd.A02.get().toString());
                    AbstractC10200Or.A09(context2, intentA0E2);
                }
                i = -2129516573;
                C0DX.A0B(i, iA05);
                return;
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                iA05 = C0DX.A05(991991051);
                NeueNuxDeactivationsFragment neueNuxDeactivationsFragment = (NeueNuxDeactivationsFragment) this.A00;
                FbSharedPreferences fbSharedPreferences = neueNuxDeactivationsFragment.A05;
                if (fbSharedPreferences != null) {
                    AbstractC22359AkK.A1Q(fbSharedPreferences.edit(), C1DM.A7J);
                }
                N3U n3u2 = neueNuxDeactivationsFragment.A04;
                if (n3u2 != null) {
                    N3U.A00(n3u2, "deactivations_info_continue", RegularImmutableMap.A03);
                }
                neueNuxDeactivationsFragment.A1e(null, null);
                i = -1594416495;
                C0DX.A0B(i, iA05);
                return;
            case 57:
                iA05 = C0DX.A05(-986041121);
                NeueNuxDeactivationsFragment neueNuxDeactivationsFragment2 = (NeueNuxDeactivationsFragment) this.A00;
                N3U n3u3 = neueNuxDeactivationsFragment2.A04;
                if (n3u3 != null) {
                    N3U.A00(n3u3, "deactivations_info_learn_more", RegularImmutableMap.A03);
                }
                if (neueNuxDeactivationsFragment2.getContext() != null) {
                    Intent intentA0E3 = C18N.A0E(neueNuxDeactivationsFragment2.getContext(), NeueNuxWebViewActivity.class);
                    intentA0E3.putExtra("title_arg", neueNuxDeactivationsFragment2.getString(R.string._name_removed__res_0x7f140089));
                    intentA0E3.putExtra("uri_arg", "http://m.facebook.com/help/messenger-app/1526848634305688");
                    ((C06I) neueNuxDeactivationsFragment2.A06.get()).A06().A0B(neueNuxDeactivationsFragment2.getContext(), intentA0E3);
                }
                i = -362329647;
                C0DX.A0B(i, iA05);
                return;
            case 58:
                iA05 = C0DX.A05(1221527544);
                PartialNuxConfirmPictureFragment partialNuxConfirmPictureFragment = (PartialNuxConfirmPictureFragment) this.A00;
                partialNuxConfirmPictureFragment.A07.A04("confirm_profile_picture", "partial_confirm_picture_use_photo_click");
                if (partialNuxConfirmPictureFragment.A00 != null) {
                    C5VS c5vsA00 = C5VS.A00();
                    c5vsA00.A03(partialNuxConfirmPictureFragment.A00);
                    c5vsA00.A06(C5VT.A0B);
                    c5vsA00.A07(C5VO.A08);
                    MediaResource mediaResourceA0p = AbstractC93734aB.A0p(c5vsA00);
                    C0M4 c0m42 = partialNuxConfirmPictureFragment.A02;
                    C06D.A02(c0m42);
                    ((NOx) c0m42.get()).A06(mediaResourceA0p, C0RG.A01);
                }
                partialNuxConfirmPictureFragment.A1e(null, "nux_profile_pic_use_photo");
                i = 846747305;
                C0DX.A0B(i, iA05);
                return;
            case 59:
                iA05 = C0DX.A05(923691822);
                PartialNuxConfirmPictureFragment partialNuxConfirmPictureFragment2 = (PartialNuxConfirmPictureFragment) this.A00;
                NMC nmc = partialNuxConfirmPictureFragment2.A07;
                nmc.A04("confirm_profile_picture", "partial_confirm_picture_rechoose_click");
                CIY ciy = partialNuxConfirmPictureFragment2.A04;
                if (ciy != null) {
                    int iOrdinal = ciy.ordinal();
                    if (iOrdinal == 0) {
                        Intent intentA08 = AnonymousClass001.A08(ECE.A00(10));
                        intentA08.setType("image/*");
                        if (partialNuxConfirmPictureFragment2.getContext() == null || partialNuxConfirmPictureFragment2.getContext().getPackageManager() == null || intentA08.resolveActivity(partialNuxConfirmPictureFragment2.getContext().getPackageManager()) == null) {
                            N3U n3u4 = partialNuxConfirmPictureFragment2.A03;
                            C06D.A02(n3u4);
                            C06D.A02(partialNuxConfirmPictureFragment2.A01);
                            N3U.A00(n3u4, "profile_pic_gallery_abort", null);
                            nmc.A04("confirm_profile_picture", "partial_confirm_picture_rechoose_gallery_abort");
                            C18960nH.A03(PartialNuxConfirmPictureFragment.class, "Unable to start a media-picker.");
                        } else {
                            ((C06I) partialNuxConfirmPictureFragment2.A06.get()).A03().A0D(intentA08, partialNuxConfirmPictureFragment2, 1);
                        }
                    } else if (iOrdinal == 1) {
                        partialNuxConfirmPictureFragment2.A1e(AbstractC44809L6o.A00(304), "nux_profile_pic_take_again");
                    }
                }
                i = 1592217703;
                C0DX.A0B(i, iA05);
                return;
            case 60:
                iA05 = C0DX.A05(511439093);
                PartialNuxProfilePicFragment partialNuxProfilePicFragment = (PartialNuxProfilePicFragment) this.A00;
                N3U n3u5 = partialNuxProfilePicFragment.A02;
                AnonymousClass066.A00(n3u5);
                AnonymousClass066.A00(partialNuxProfilePicFragment.A01);
                N3U.A00(n3u5, "profile_pic_camera_click", null);
                partialNuxProfilePicFragment.A07.A04("profile_pic_choice", "partial_profile_pic_take_photo_click");
                C51p c51p = partialNuxProfilePicFragment.A03;
                AnonymousClass066.A00(c51p);
                c51p.A01(partialNuxProfilePicFragment).AHd(new M0l(partialNuxProfilePicFragment, 5), "android.permission.CAMERA");
                i = 58464630;
                C0DX.A0B(i, iA05);
                return;
            case 61:
                iA05 = C0DX.A05(-195898210);
                PartialNuxProfilePicFragment partialNuxProfilePicFragment2 = (PartialNuxProfilePicFragment) this.A00;
                N3U n3u6 = partialNuxProfilePicFragment2.A02;
                AnonymousClass066.A00(n3u6);
                AnonymousClass066.A00(partialNuxProfilePicFragment2.A01);
                N3U.A00(n3u6, "profile_pic_skip_click", null);
                partialNuxProfilePicFragment2.A07.A04("profile_pic_choice", "partial_profile_pic_not_now_click");
                partialNuxProfilePicFragment2.A1e(null, "nux_profile_pic_skip");
                i = 1623213213;
                C0DX.A0B(i, iA05);
                return;
            case 62:
                iA05 = C0DX.A05(-1993853364);
                InterfaceC875145m interfaceC875145mA00 = AbstractC44921yC.A00(view);
                if (interfaceC875145mA00.Baj()) {
                    ThreadKey threadKeyA0b = AbstractC22352AkD.A0b((ThreadSummary) this.A00);
                    B40 b40 = new B40();
                    b40.setArguments(AbstractC22359AkK.A0A(threadKeyA0b));
                    interfaceC875145mA00.DA5(b40, "notification_sound_fragment_content_tag");
                }
                i = 1185321293;
                C0DX.A0B(i, iA05);
                return;
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                iA05 = C0DX.A05(-1894803335);
                AndroidTNotificationPermissionPostPromptNuxFragment androidTNotificationPermissionPostPromptNuxFragment = (AndroidTNotificationPermissionPostPromptNuxFragment) this.A00;
                N3U n3u7 = (N3U) C273418w.A0D(androidTNotificationPermissionPostPromptNuxFragment.A06);
                if (androidTNotificationPermissionPostPromptNuxFragment.A00 != null) {
                    N3U.A00(n3u7, "notifications_permission_not_now_click", null);
                    ((InterfaceC879447u) C273418w.A0D(androidTNotificationPermissionPostPromptNuxFragment.A05)).CI4();
                    AbstractC22359AkK.A1C(androidTNotificationPermissionPostPromptNuxFragment);
                    i = -1416609396;
                    C0DX.A0B(i, iA05);
                    return;
                }
                str = "fbUserSession";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 64:
                iA05 = C0DX.A05(1167835099);
                AndroidTNotificationPermissionPostPromptNuxFragment androidTNotificationPermissionPostPromptNuxFragment2 = (AndroidTNotificationPermissionPostPromptNuxFragment) this.A00;
                N3U n3u8 = (N3U) C273418w.A0D(androidTNotificationPermissionPostPromptNuxFragment2.A06);
                if (androidTNotificationPermissionPostPromptNuxFragment2.A00 != null) {
                    N3U.A00(n3u8, "notifications_permission_turn_on_notifications_click", null);
                    C40331pT c40331pT = (C40331pT) C273418w.A0D(androidTNotificationPermissionPostPromptNuxFragment2.A08);
                    NotificationManager notificationManager = c40331pT.A00;
                    if (notificationManager != null && !notificationManager.areNotificationsEnabled()) {
                        AbstractC10200Or.A05(AbstractC33232Fm8.A00(c40331pT.A01), androidTNotificationPermissionPostPromptNuxFragment2, 1);
                    }
                    i = -1577998378;
                    C0DX.A0B(i, iA05);
                    return;
                }
                str = "fbUserSession";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 65:
                iA05 = C0DX.A05(1448314433);
                Function0 function04 = ((C24257Bcs) this.A00).A02;
                if (function04 != null) {
                    function04.invoke();
                }
                i = -1077590128;
                C0DX.A0B(i, iA05);
                return;
            case 66:
                iA05 = C0DX.A05(-1972731603);
                C25708C6f c25708C6f = (C25708C6f) this.A00;
                Context context3 = c25708C6f.getContext();
                C273418w.A0G(((C26969CmX) C273418w.A0D(c25708C6f.A07)).A00);
                if (context3 != null) {
                    Uri uriA0G = AbstractC93734aB.A0G("https://www.facebook.com/help/messenger-app/321774648351848?ref=learn_more");
                    C140926iV c140926iVA0d2 = AbstractC22359AkK.A0d();
                    if (c140926iVA0d2 != null) {
                        FbUserSession fbUserSession8 = c25708C6f.A00;
                        if (fbUserSession8 != null) {
                            c140926iVA0d2.A0M(context3, uriA0G, fbUserSession8, "M4ActiveStatusSettingsFragment.openLink");
                        }
                        str = "fbUserSession";
                        C24750yX.A0O(str);
                        throw C0RU.createAndThrow();
                    }
                    AbstractC10200Or.A0B(context3, AbstractC93734aB.A0D(uriA0G));
                }
                i = -908919577;
                C0DX.A0B(i, iA05);
                return;
            case 67:
                iA05 = C0DX.A05(1925622409);
                ((C25168BrZ) this.A00).A03.invoke();
                i = 1878641123;
                C0DX.A0B(i, iA05);
                return;
            case 68:
                iA05 = C0DX.A05(1890490459);
                ProModeAdsCreationOptInActivity proModeAdsCreationOptInActivity = (ProModeAdsCreationOptInActivity) this.A00;
                ((AnonymousClass251) AbstractC29061Hl.A06(proModeAdsCreationOptInActivity.A2g(), 67908)).A01(proModeAdsCreationOptInActivity, true);
                CLQ clqA1A = ProModeAdsCreationOptInActivity.A1A(proModeAdsCreationOptInActivity);
                String stringExtra = proModeAdsCreationOptInActivity.getIntent().getStringExtra("ad_action");
                EnumC25889CIj enumC25889CIjValueOf = stringExtra != null ? EnumC25889CIj.valueOf(AbstractC93754aD.A0t(stringExtra)) : null;
                if (clqA1A != null && enumC25889CIjValueOf != null) {
                    ProModeAdsCreationOptInActivity.A1B(proModeAdsCreationOptInActivity.A2g(), clqA1A, enumC25889CIjValueOf, proModeAdsCreationOptInActivity);
                }
                i = -567065774;
                C0DX.A0B(i, iA05);
                return;
            case 69:
                iA05 = C0DX.A05(421529496);
                ProModeAdsCreationOptInActivity proModeAdsCreationOptInActivity2 = (ProModeAdsCreationOptInActivity) this.A00;
                CLQ clqA1A2 = ProModeAdsCreationOptInActivity.A1A(proModeAdsCreationOptInActivity2);
                if (clqA1A2 != null) {
                    C62112rg c62112rgA0A4 = C18O.A0A(C273418w.A03(proModeAdsCreationOptInActivity2.A01.A00), "messenger_business_promode_ads_creation_optin_flow_close");
                    if (c62112rgA0A4.isSampled()) {
                        C62112rg.A06(c62112rgA0A4, "promode_enablement_flow");
                        B0X b0x = new B0X();
                        b0x.A01(C34369GKf.A00(clqA1A2), "entrypoint");
                        c62112rgA0A4.A7h(b0x, "event_data");
                        c62112rgA0A4.Beo();
                    }
                }
                ProModeAdsCreationOptInActivity.A1C(proModeAdsCreationOptInActivity2);
                proModeAdsCreationOptInActivity2.finish();
                i = -1548459538;
                C0DX.A0B(i, iA05);
                return;
            case 70:
                iA05 = C0DX.A05(150792607);
                ((C25104BqX) this.A00).A03.A01();
                i = -1845201624;
                C0DX.A0B(i, iA05);
                return;
            case 71:
                iA05 = C0DX.A05(1568566248);
                ((C25104BqX) this.A00).A03.A02();
                i = 341320835;
                C0DX.A0B(i, iA05);
                return;
            case 72:
                iA05 = C0DX.A05(-1062414079);
                ((C25104BqX) this.A00).A03.A00();
                i = -2024865725;
                C0DX.A0B(i, iA05);
                return;
            case 73:
                iA05 = C0DX.A05(-171525962);
                ((C25104BqX) this.A00).A03.A03();
                i = -147917425;
                C0DX.A0B(i, iA05);
                return;
            case 74:
                iA05 = C0DX.A05(-724927415);
                ((C25104BqX) this.A00).A03.A02();
                i = -915377955;
                C0DX.A0B(i, iA05);
                return;
            case 75:
                iA05 = C0DX.A05(-1493154207);
                ((C25104BqX) this.A00).A03.A00.A0z();
                i = -1901364939;
                C0DX.A0B(i, iA05);
                return;
            case 76:
                iA05 = C0DX.A05(-930851167);
                C24523BhA c24523BhA = (C24523BhA) this.A00;
                EAG eag = c24523BhA.A01;
                BQI bqi = c24523BhA.A02;
                eag.CNC(bqi.A01, bqi.A03, bqi.A00, bqi.A02);
                i = 856336131;
                C0DX.A0B(i, iA05);
                return;
            case 77:
                iA05 = C0DX.A05(1627912134);
                ((View.OnClickListener) this.A00).onClick(view);
                i = -574754914;
                C0DX.A0B(i, iA05);
                return;
            case 78:
                iA05 = C0DX.A05(-1369014067);
                ((View.OnClickListener) this.A00).onClick(view);
                i = -585752090;
                C0DX.A0B(i, iA05);
                return;
            case 79:
                iA05 = C0DX.A05(689311150);
                ((View.OnClickListener) this.A00).onClick(view);
                i = -1312326496;
                C0DX.A0B(i, iA05);
                return;
            case 80:
                iA05 = C0DX.A05(1534895076);
                B4C b4c = (B4C) this.A00;
                C271918d c271918dA0J = AbstractC22352AkD.A0J(b4c.requireContext(), 82535);
                FbUserSession fbUserSession9 = b4c.A00;
                if (fbUserSession9 != null) {
                    Context contextRequireContext = b4c.requireContext();
                    InterfaceC875145m interfaceC875145m2 = b4c.A01;
                    if (interfaceC875145m2 == null) {
                        str2 = "contentViewManager";
                    } else {
                        CJW cjw = b4c.A02;
                        str2 = "entryPoint";
                        if (cjw != null) {
                            C26728Cib c26728Cib = (C26728Cib) C1Y5.A00(C18M.A00(AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DELAY_MS), "All", new Object[]{fbUserSession9, contextRequireContext, interfaceC875145m2, true, cjw});
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            C272118f.A01(68126);
                            C53222Yx c53222Yx = (C53222Yx) C273418w.A0D(b4c.A05);
                            if (b4c.A00 != null) {
                                if (!C18N.A1X(C53222Yx.A00(c53222Yx), 36318990786444101L)) {
                                    CYL cyl = (CYL) c271918dA0J.get();
                                    if (b4c.A00 != null) {
                                        cyl.A00();
                                        if (b4c.A00 != null) {
                                            CJW cjw2 = b4c.A02;
                                            if (cjw2 != null) {
                                                int iOrdinal2 = cjw2.ordinal();
                                                C22369AkV.A02(iOrdinal2 != 1 ? iOrdinal2 != 2 ? CO7.A0a : CO7.A0G : CO7.A03, null, 147, 87, C118315hS.A00(cjw2));
                                                EnumC34121dP enumC34121dP = EnumC34121dP.A02;
                                                C27766D3b c27766D3b = c26728Cib.A00;
                                                AtomicInteger atomicIntegerA15 = C18N.A15();
                                                C1YE c1ye = c27766D3b.A04;
                                                c1ye.A05("messaging.publicchats.creation.navigation.DiscoverablePublicChatCreationNavigationInterfaceSpec", "navigateToCreationOptions");
                                                try {
                                                    try {
                                                        try {
                                                            if (!C27766D3b.A01(c27766D3b)) {
                                                                if (C27766D3b.A00(c27766D3b)) {
                                                                    atomicIntegerA15.getAndIncrement();
                                                                    c1ye.A04("messaging.publicchats.broadcastchats.creation.navigation.implementation.DiscoverablePublicBroadcastChatCreationNavigation", "navigateToCreationOptions");
                                                                    DiscoverablePublicBroadcastChatCreationNavigation discoverablePublicBroadcastChatCreationNavigation = c27766D3b.A05;
                                                                    int i4 = B4Y.A0O;
                                                                    AbstractC26477CeC.A00(discoverablePublicBroadcastChatCreationNavigation.A02, discoverablePublicBroadcastChatCreationNavigation.A03, enumC34121dP, true);
                                                                }
                                                                c1ye.A00();
                                                                i = -1555669951;
                                                                C0DX.A0B(i, iA05);
                                                                return;
                                                            }
                                                            atomicIntegerA15.getAndIncrement();
                                                            c1ye.A04("messaging.publicchats.creation.navigation.implementation.DiscoverablePublicChatCreationNavigation", "navigateToCreationOptions");
                                                            DiscoverablePublicChatCreationNavigation discoverablePublicChatCreationNavigation = c27766D3b.A07;
                                                            int i5 = B4Y.A0O;
                                                            AbstractC26477CeC.A00(discoverablePublicChatCreationNavigation.A02, discoverablePublicChatCreationNavigation.A03, enumC34121dP, false);
                                                            C18P.A18(c1ye);
                                                            c1ye.A00();
                                                            i = -1555669951;
                                                            C0DX.A0B(i, iA05);
                                                            return;
                                                        } catch (Throwable th) {
                                                            C18P.A18(c1ye);
                                                            throw th;
                                                        }
                                                    } catch (Exception e) {
                                                        throw e;
                                                    }
                                                } catch (Throwable th2) {
                                                    c1ye.A00();
                                                    throw th2;
                                                }
                                            }
                                        }
                                    }
                                } else if (b4c.A00 != null) {
                                }
                            }
                            C24750yX.A0O("fbUserSession");
                        }
                    }
                    C24750yX.A0O(str2);
                } else {
                    C24750yX.A0O("fbUserSession");
                }
                throw C0RU.createAndThrow();
            case 81:
                iA05 = C0DX.A05(642675210);
                ((InterfaceC30126E9m) this.A00).CZX(133);
                i = 266523136;
                C0DX.A0B(i, iA05);
                return;
            case 82:
                iA05 = C0DX.A05(980824848);
                ((InterfaceC30126E9m) this.A00).CZX(132);
                i = -630486007;
                C0DX.A0B(i, iA05);
                return;
            case 83:
                iA05 = C0DX.A05(-1612995687);
                ((InterfaceC30126E9m) this.A00).CZX(130);
                i = 180294132;
                C0DX.A0B(i, iA05);
                return;
            case 84:
                iA05 = C0DX.A05(572715047);
                ((InterfaceC30126E9m) this.A00).CZX(131);
                i = 2097442388;
                C0DX.A0B(i, iA05);
                return;
            case 85:
                iA05 = C0DX.A05(-1430946894);
                ((C24259Bcu) this.A00).A00.onClick(view);
                i = 1499180491;
                C0DX.A0B(i, iA05);
                return;
            case 86:
                iA05 = C0DX.A05(783707699);
                C09Z c09z4 = (C09Z) this.A00;
                C272118f.A01(68126);
                C22369AkV.A01(CO7.A0J, 204, 113);
                c09z4.A10();
                i = 247725143;
                C0DX.A0B(i, iA05);
                return;
            case 87:
                iA05 = C0DX.A05(-1660669984);
                C27238CrC c27238CrC = ((C24260Bcv) this.A00).A01;
                C22369AkV.A00.A0D(c27238CrC.A01, 348, 1);
                Context context4 = c27238CrC.A00;
                AbstractC10200Or.A09(context4, C18N.A0E(context4, OrcaNotificationPreferenceActivity.class));
                c27238CrC.A02.A10();
                i = 889945761;
                C0DX.A0B(i, iA05);
                return;
            case 88:
                iA05 = C0DX.A05(1966816217);
                C27238CrC c27238CrC2 = ((C24260Bcv) this.A00).A01;
                C22369AkV.A00.A0D(c27238CrC2.A01, 349, 1);
                c27238CrC2.A02.A10();
                i = -1930395495;
                C0DX.A0B(i, iA05);
                return;
            case 89:
                iA05 = C0DX.A05(1960675559);
                ((C24261Bcw) this.A00).A00.onClick(view);
                i = 409150953;
                C0DX.A0B(i, iA05);
                return;
            case Kaleidoscope.DANGEROUS_THREAT_SCORE /* 90 */:
                iA05 = C0DX.A05(1573385394);
                AbstractC22352AkD.A1S(this.A00);
                i = -491703794;
                C0DX.A0B(i, iA05);
                return;
            case 91:
                iA05 = C0DX.A05(457131549);
                BestPracticesSettingsRow bestPracticesSettingsRow = (BestPracticesSettingsRow) this.A00;
                C22369AkV.A01(CO7.A0U, 352, 176);
                bestPracticesSettingsRow.A03.Cfy(1028);
                i = -460432948;
                C0DX.A0B(i, iA05);
                return;
            case 92:
                iA05 = C0DX.A05(-1186384406);
                ShowChannelInPersonalInboxThreadSettingsRowImplementation showChannelInPersonalInboxThreadSettingsRowImplementation = (ShowChannelInPersonalInboxThreadSettingsRowImplementation) this.A00;
                C24750yX.A0F(view);
                ThreadSummary threadSummary = showChannelInPersonalInboxThreadSettingsRowImplementation.A02;
                if (threadSummary != null) {
                    InterfaceC875145m interfaceC875145mA002 = AbstractC44921yC.A00(view);
                    if (interfaceC875145mA002.Baj()) {
                        B4H b4h = new B4H();
                        b4h.A03 = threadSummary;
                        AbstractC22352AkD.A17(b4h, interfaceC875145mA002, B4H.__redex_internal_original_name);
                    }
                }
                i = 93638108;
                C0DX.A0B(i, iA05);
                return;
            case 93:
                iA05 = C0DX.A05(-1295867144);
                CopyLinkContextBannerAccessoryImplementation copyLinkContextBannerAccessoryImplementation = (CopyLinkContextBannerAccessoryImplementation) this.A00;
                FbUserSession fbUserSession10 = copyLinkContextBannerAccessoryImplementation.A01;
                C24750yX.A0F(view);
                ThreadSummary threadSummary2 = copyLinkContextBannerAccessoryImplementation.A02;
                if (C2TH.A08(threadSummary2)) {
                    C272118f.A01(100340);
                    Long lA12 = (threadSummary2 == null || (threadKey = threadSummary2.A0i) == null) ? null : AbstractC165607oQ.A12(threadKey);
                    C24750yX.A0G(fbUserSession10, 0);
                    C30185ECc.A03(fbUserSession10, lA12, 23, 16);
                } else if (C2TH.A07(threadSummary2)) {
                    C272118f.A01(68126);
                    C22369AkV.A02(CO7.A0Y, null, 10, 10, C22369AkV.A00());
                }
                if (threadSummary2 == null || (groupThreadDataAqk = threadSummary2.Aqk()) == null || (joinableInfo = groupThreadDataAqk.A06) == null || (uri = joinableInfo.A00) == null) {
                    throw AnonymousClass001.A0O();
                }
                Context context5 = copyLinkContextBannerAccessoryImplementation.A00;
                MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(C273318u.A01(context5, 66203));
                String strA03 = C24750yX.A03(uri);
                C24750yX.A0G(context5, 0);
                C18Q.A0W(view, migColorSchemeA0o, strA03);
                AbstractC18000lS.A02(context5, strA03, null);
                AbstractC22359AkK.A17(context5, view, migColorSchemeA0o, AbstractC22359AkK.A0g(context5), 2132019878);
                i = 906413871;
                C0DX.A0B(i, iA05);
                return;
            case 94:
                iA05 = C0DX.A05(1307780381);
                DirectInviteContextBannerAccessoryImplementation directInviteContextBannerAccessoryImplementation = (DirectInviteContextBannerAccessoryImplementation) this.A00;
                FbUserSession fbUserSession11 = directInviteContextBannerAccessoryImplementation.A01;
                Context context6 = directInviteContextBannerAccessoryImplementation.A00;
                C24750yX.A0F(view);
                GSl.A02(context6, view, fbUserSession11, C2TH.A07(directInviteContextBannerAccessoryImplementation.A03) ? FLX.A05 : FLX.A06, directInviteContextBannerAccessoryImplementation.A02, "thread_view", null);
                i = 806320501;
                C0DX.A0B(i, iA05);
                return;
            case 95:
                iA05 = C0DX.A05(-1210120643);
                EditContextBannerAccessoryImplementation editContextBannerAccessoryImplementation = (EditContextBannerAccessoryImplementation) this.A00;
                ThreadSummary threadSummary3 = editContextBannerAccessoryImplementation.A02;
                if (C2TH.A08(threadSummary3)) {
                    C272118f.A01(100340);
                    FbUserSession fbUserSession12 = editContextBannerAccessoryImplementation.A01;
                    Long lA0j = AbstractC165617oR.A0j(threadSummary3.A0i);
                    C24750yX.A0G(fbUserSession12, 0);
                    C30185ECc.A03(fbUserSession12, lA0j, 66, 14);
                } else if (C2TH.A07(threadSummary3)) {
                    C22369AkV.A00.A0G(true, threadSummary3.A0i.A0w());
                }
                int i6 = C23337B4h.A0i;
                InterfaceC875145m interfaceC875145mA003 = AbstractC44921yC.A00(view);
                Context context7 = editContextBannerAccessoryImplementation.A00;
                ThreadKey threadKey5 = threadSummary3.A0i;
                ThreadKey threadKey6 = threadSummary3.A0g;
                AbstractC22407Al7.A03(context7, interfaceC875145mA003, threadKey5, threadKey6 != null ? AbstractC165617oR.A0j(threadKey6) : null, null, "thread_view");
                i = 529360968;
                C0DX.A0B(i, iA05);
                return;
            case 96:
                iA05 = C0DX.A05(1906853980);
                InviteContextBannerAccessoryImplementation inviteContextBannerAccessoryImplementation = (InviteContextBannerAccessoryImplementation) this.A00;
                ThreadSummary threadSummary4 = inviteContextBannerAccessoryImplementation.A02;
                boolean zA07 = C2TH.A07(threadSummary4);
                if (zA07) {
                    C272118f.A01(68126);
                    C22369AkV.A00.A0C(CO7.A0Y, null);
                }
                GroupThreadData groupThreadDataAqk2 = threadSummary4.Aqk();
                JoinableInfo joinableInfo2 = groupThreadDataAqk2.A06;
                String strValueOf = String.valueOf(joinableInfo2 != null ? joinableInfo2.A00 : null);
                if (strValueOf == null) {
                    IllegalStateException illegalStateExceptionA0O2 = AnonymousClass001.A0O();
                    C0DX.A0B(-1927114175, iA05);
                    throw illegalStateExceptionA0O2;
                }
                boolean zA0A = C2TH.A0A(threadSummary4);
                FbUserSession fbUserSession13 = inviteContextBannerAccessoryImplementation.A01;
                if (zA0A) {
                    GSl.A04(inviteContextBannerAccessoryImplementation.A00, strValueOf);
                    i = 185758492;
                } else {
                    GSl.A01(inviteContextBannerAccessoryImplementation.A00, threadSummary4.A0S, fbUserSession13, zA07 ? FLX.A05 : FLX.A06, threadSummary4.A0i, Long.valueOf(threadSummary4.A0E), strValueOf, threadSummary4.A1s, "thread_view", "invite_context_banner_accessory", null, null, groupThreadDataAqk2.A0A, true, true);
                    i = 2115834989;
                }
                C0DX.A0B(i, iA05);
                return;
            case 97:
                iA05 = A00(this, 10100411);
                i = -481160784;
                C0DX.A0B(i, iA05);
                return;
            case 98:
                iA05 = C0DX.A05(2071448082);
                AbstractC22352AkD.A1S(this.A00);
                i = 1536045407;
                C0DX.A0B(i, iA05);
                return;
            case 99:
                iA05 = C0DX.A05(-1289078151);
                AbstractC22352AkD.A1R(this.A00);
                i = 475306963;
                C0DX.A0B(i, iA05);
                return;
            case 100:
                iA05 = C0DX.A05(-2117426784);
                ((C25164BrV) this.A00).A01.CRJ();
                i = 1311671641;
                C0DX.A0B(i, iA05);
                return;
            case 101:
                iA05 = C0DX.A05(-1004856283);
                AbstractC22352AkD.A1R(this.A00);
                i = 595792050;
                C0DX.A0B(i, iA05);
                return;
            case 102:
                iA05 = C0DX.A05(-781882961);
                ((View.OnClickListener) this.A00).onClick(view);
                i = 664542719;
                C0DX.A0B(i, iA05);
                return;
            case 103:
                iA05 = AbstractC165627oS.A09(view, 306721889);
                C27311CsR c27311CsR = ((C25008Boz) this.A00).A02;
                Ls1.A06(view, c27311CsR.A01, c27311CsR.A03, c27311CsR.A04);
                i = 336409096;
                C0DX.A0B(i, iA05);
                return;
            case EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1 /* 104 */:
                iA05 = C0DX.A05(-324809766);
                C23342B4n c23342B4n = (C23342B4n) this.A00;
                C23Q c23q = c23342B4n.A01;
                if (c23q != null) {
                    Long l = c23342B4n.A1X().A03;
                    InterstitialTrigger interstitialTrigger = c23342B4n.A00;
                    if (interstitialTrigger != null) {
                        InterstitialTriggerContext interstitialTriggerContext = interstitialTrigger.A01;
                        String strA00 = interstitialTriggerContext != null ? interstitialTriggerContext.A00("contextual_id") : null;
                        Context context8 = c23342B4n.getContext();
                        if (context8 == null) {
                            throw AnonymousClass001.A0O();
                        }
                        InterstitialTrigger interstitialTrigger2 = c23342B4n.A00;
                        if (interstitialTrigger2 != null) {
                            if (AbstractC22359AkK.A1Y(c23q.A01(context8, interstitialTrigger2.A01, l, strA00).get())) {
                                AbstractC22359AkK.A1C(c23342B4n);
                            }
                            i = -747288906;
                            C0DX.A0B(i, iA05);
                            return;
                        }
                    }
                    str = "trigger";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                str = "quickPromotionMsysManager";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 105:
                iA05 = C0DX.A05(1252808251);
                C23342B4n c23342B4n2 = (C23342B4n) this.A00;
                C23Q c23q2 = c23342B4n2.A01;
                if (c23q2 != null) {
                    Long l2 = c23342B4n2.A1X().A04;
                    InterstitialTrigger interstitialTrigger3 = c23342B4n2.A00;
                    if (interstitialTrigger3 != null) {
                        InterstitialTriggerContext interstitialTriggerContext2 = interstitialTrigger3.A01;
                        String strA002 = interstitialTriggerContext2 != null ? interstitialTriggerContext2.A00("contextual_id") : null;
                        Context context9 = c23342B4n2.getContext();
                        if (context9 == null) {
                            throw AnonymousClass001.A0O();
                        }
                        InterstitialTrigger interstitialTrigger4 = c23342B4n2.A00;
                        if (interstitialTrigger4 != null) {
                            if (AbstractC22359AkK.A1Y(c23q2.A01(context9, interstitialTrigger4.A01, l2, strA002).get())) {
                                AbstractC22359AkK.A1C(c23342B4n2);
                            }
                            i = -596623637;
                            C0DX.A0B(i, iA05);
                            return;
                        }
                    }
                    str = "trigger";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                str = "quickPromotionMsysManager";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 106:
                iA05 = C0DX.A05(1741409411);
                Fragment fragment = (Fragment) this.A00;
                CHG chg5 = MigBottomSheetDialogFragment.A00;
                C22589Ao8.A09(fragment, AbstractC22355AkG.A0D(fragment), 46);
                i = 400924161;
                C0DX.A0B(i, iA05);
                return;
            case 107:
                iA05 = C0DX.A05(-928707463);
                Fragment fragment2 = (Fragment) this.A00;
                CHG chg6 = MigBottomSheetDialogFragment.A00;
                C22589Ao8.A09(fragment2, AbstractC22355AkG.A0D(fragment2), 47);
                i = 2026986918;
                C0DX.A0B(i, iA05);
                return;
            case MinidumpReader.MODULE_FULL_SIZE /* 108 */:
                iA05 = C0DX.A05(1375171190);
                QuicksnapConsumptionOnboardingNuxBottomSheetFragment quicksnapConsumptionOnboardingNuxBottomSheetFragment = (QuicksnapConsumptionOnboardingNuxBottomSheetFragment) this.A00;
                quicksnapConsumptionOnboardingNuxBottomSheetFragment.A0z();
                CHG chg7 = MigBottomSheetDialogFragment.A00;
                if (!quicksnapConsumptionOnboardingNuxBottomSheetFragment.A02) {
                    quicksnapConsumptionOnboardingNuxBottomSheetFragment.A01.invoke();
                }
                quicksnapConsumptionOnboardingNuxBottomSheetFragment.A02 = true;
                i = 564726744;
                C0DX.A0B(i, iA05);
                return;
            case 109:
                iA05 = C0DX.A05(-806714584);
                ViewPager2 viewPager2 = (ViewPager2) this.A00;
                int i7 = viewPager2.A00 - 1;
                if (i7 >= 0 && viewPager2.A0B) {
                    viewPager2.A04(i7, true);
                }
                i = -1924765332;
                C0DX.A0B(i, iA05);
                return;
            case 110:
                iA05 = C0DX.A05(621177283);
                MsgrQuicksnapComposerFragment msgrQuicksnapComposerFragment = (MsgrQuicksnapComposerFragment) this.A00;
                C23093Awz c23093AwzA0X = AbstractC22356AkH.A0X(msgrQuicksnapComposerFragment);
                MsgrQuicksnapAudienceList msgrQuicksnapAudienceList = msgrQuicksnapComposerFragment.A06;
                C23977BVx c23977BVx = new C23977BVx();
                c23977BVx.A00 = msgrQuicksnapAudienceList;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C0VW.A00(null, c23977BVx, (C0VW) c23093AwzA0X.A00);
                i = 550924940;
                C0DX.A0B(i, iA05);
                return;
            case 111:
                iA05 = C0DX.A05(-1188452643);
                AbstractC22356AkH.A0X((MsgrQuicksnapComposerFragment) this.A00).A00.D60(C28190DPo.A00);
                i = 1547797047;
                C0DX.A0B(i, iA05);
                return;
            case 112:
                iA05 = C0DX.A05(766789199);
                MsgrQuicksnapComposerFragment msgrQuicksnapComposerFragment2 = (MsgrQuicksnapComposerFragment) this.A00;
                if (!((C23087Awt) msgrQuicksnapComposerFragment2.A0O.getValue()).A07) {
                    C23093Awz c23093AwzA0X2 = AbstractC22356AkH.A0X(msgrQuicksnapComposerFragment2);
                    C23977BVx c23977BVx2 = new C23977BVx();
                    c23977BVx2.A00 = null;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    C0VW.A00(null, c23977BVx2, (C0VW) c23093AwzA0X2.A00);
                }
                i = 1338061363;
                C0DX.A0B(i, iA05);
                return;
            case 113:
                iA05 = C0DX.A05(264156421);
                S2B s2b = (S2B) this.A00;
                C24750yX.A0F(view);
                s2b.onClick(view);
                i = -73755939;
                C0DX.A0B(i, iA05);
                return;
            case 114:
                iA05 = C0DX.A05(451138427);
                S2B s2b2 = (S2B) this.A00;
                C24750yX.A0F(view);
                s2b2.onClick(view);
                i = -140178456;
                C0DX.A0B(i, iA05);
                return;
            case 115:
                iA05 = C0DX.A05(-1944888550);
                CustomReactionEditorDialogFragment customReactionEditorDialogFragment = (CustomReactionEditorDialogFragment) this.A00;
                DHY dhy = customReactionEditorDialogFragment.A00;
                if (dhy == null) {
                    str = "customReactionsController";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                if (dhy.A0I == CJ3.A03) {
                    customReactionEditorDialogFragment.A10();
                }
                i = 861785453;
                C0DX.A0B(i, iA05);
                return;
            case 116:
                iA05 = C0DX.A05(1300651669);
                AbstractC22352AkD.A1R(((BTR) this.A00).A00);
                i = -1028433717;
                C0DX.A0B(i, iA05);
                return;
            case 117:
                iA05 = C0DX.A05(1613707210);
                C176248Ks c176248Ks = (C176248Ks) this.A00;
                C27792D4l c27792D4lA00 = C22539AnJ.A00(c176248Ks);
                c27792D4lA00.A01 = EnumC26023CNx.A09;
                c27792D4lA00.A00 = CO3.A0K;
                c27792D4lA00.A01();
                c176248Ks.A0c(null);
                i = -363230513;
                C0DX.A0B(i, iA05);
                return;
            case 118:
                iA05 = C0DX.A05(-369521474);
                MarketplaceCallingRequestBottomSheetFragment marketplaceCallingRequestBottomSheetFragment = (MarketplaceCallingRequestBottomSheetFragment) this.A00;
                CHG chg8 = MigBottomSheetDialogFragment.A00;
                marketplaceCallingRequestBottomSheetFragment.A03.invoke();
                marketplaceCallingRequestBottomSheetFragment.A0z();
                i = 1752651274;
                C0DX.A0B(i, iA05);
                return;
            case 119:
                iA05 = C0DX.A05(1171694080);
                C25049Bpe c25049Bpe = (C25049Bpe) this.A00;
                c25049Bpe.A01.A00(-1, c25049Bpe.A06);
                i = -783906566;
                C0DX.A0B(i, iA05);
                return;
            case HucClient.BODY_UPLOAD_TIMEOUT_SECONDS /* 120 */:
                iA05 = C0DX.A05(-24820201);
                ((C24638Bj1) this.A00).A03.invoke();
                i = 1455556337;
                C0DX.A0B(i, iA05);
                return;
            case 121:
                iA05 = C0DX.A05(119243655);
                InterfaceC875145m interfaceC875145mA004 = AbstractC44921yC.A00(view);
                if (interfaceC875145mA004.Baj()) {
                    ThreadSummary threadSummary5 = ((ThreadSettingsSearchInConversationActionButton) this.A00).A00;
                    C23348B4t c23348B4t = new C23348B4t();
                    Bundle bundleA0G3 = C18N.A0G();
                    bundleA0G3.putParcelable("thread_summary", threadSummary5);
                    c23348B4t.setArguments(bundleA0G3);
                    interfaceC875145mA004.DA6(c23348B4t, C0RG.A0u, "message_search_scrim_screen_fragment_content_tag");
                }
                i = -1305993231;
                C0DX.A0B(i, iA05);
                return;
            case 122:
                iA05 = C0DX.A05(-360146576);
                InterfaceC875145m interfaceC875145mA005 = AbstractC44921yC.A00(view);
                if (interfaceC875145mA005.Baj()) {
                    ThreadSummary threadSummary6 = (ThreadSummary) this.A00;
                    C23348B4t c23348B4t2 = new C23348B4t();
                    Bundle bundleA0G4 = C18N.A0G();
                    bundleA0G4.putParcelable("thread_summary", threadSummary6);
                    c23348B4t2.setArguments(bundleA0G4);
                    interfaceC875145mA005.DA6(c23348B4t2, C0RG.A0u, "message_search_scrim_screen_fragment_content_tag");
                }
                i = -693104391;
                C0DX.A0B(i, iA05);
                return;
            case 123:
                iA05 = C0DX.A05(-295408513);
                SharedAlbumNuxFragment.A06((SharedAlbumNuxFragment) this.A00);
                i = -991194389;
                C0DX.A0B(i, iA05);
                return;
            case 124:
                iA05 = C0DX.A05(-404930747);
                ((C24696Bjx) this.A00).A03.BvT();
                i = -526767111;
                C0DX.A0B(i, iA05);
                return;
            case AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS /* 125 */:
                iA05 = C0DX.A05(-1686713339);
                ((C26156CUm) this.A00).A03.invoke();
                i = 805267478;
                C0DX.A0B(i, iA05);
                return;
            case 126:
                iA05 = AbstractC165627oS.A09(view, -679905171);
                ((C24138Bax) this.A00).A01.A00.onClick(view);
                i = -1831397877;
                C0DX.A0B(i, iA05);
                return;
            case StringTreeSet.OFFSET_BASE_ENCODING /* 127 */:
                iA05 = C0DX.A05(-882757434);
                CutoutStickerNuxFragment cutoutStickerNuxFragment = (CutoutStickerNuxFragment) this.A00;
                cutoutStickerNuxFragment.A10();
                CHG chg9 = MigBottomSheetDialogFragment.A00;
                C27170Cq1 c27170Cq1 = cutoutStickerNuxFragment.A00;
                if (c27170Cq1 != null) {
                    c27170Cq1.A01.invoke();
                }
                i = 1921905731;
                C0DX.A0B(i, iA05);
                return;
            case 128:
                iA05 = C0DX.A05(286045371);
                AbstractC22352AkD.A1S(this.A00);
                i = -853969410;
                C0DX.A0B(i, iA05);
                return;
            case 129:
                iA05 = C0DX.A05(-1512793795);
                C25706C6d c25706C6d = ((C24428Bfd) this.A00).A01.A00;
                CXp cXp = c25706C6d.A03;
                if (cXp != null) {
                    Context contextRequireContext2 = c25706C6d.requireContext();
                    ((C27627Cyt) C273418w.A0D(cXp.A0E)).A00("THREAD_MANAGER_SEE_ALL_CLICK");
                    C27171Cq2 c27171Cq2 = (C27171Cq2) C273418w.A0D(cXp.A0G);
                    Integer num2 = C0RG.A00;
                    C24750yX.A0G(num2, 1);
                    C0M4 c0m43 = c27171Cq2.A01.A00;
                    long jGenerateNewFlowId = AbstractC22355AkG.A0b(c0m43).generateNewFlowId(589051140);
                    Long lValueOf = Long.valueOf(jGenerateNewFlowId);
                    c27171Cq2.A00 = lValueOf;
                    if (lValueOf != null) {
                        UserFlowLogger userFlowLoggerA0b = AbstractC22355AkG.A0b(c0m43);
                        String strA003 = AbstractC26516Cep.A00(num2);
                        AbstractC22359AkK.A1R(userFlowLoggerA0b, strA003, jGenerateNewFlowId);
                        AbstractC22360AkL.A17(c0m43, strA003, jGenerateNewFlowId);
                    }
                    AbstractC22362AkN.A15(contextRequireContext2, C18N.A0E(contextRequireContext2, ThreadManagerActivity.class), cXp.A0B);
                    i = 1559049947;
                    C0DX.A0B(i, iA05);
                    return;
                }
                str = "viewData";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 130:
                iA05 = C0DX.A05(1909552593);
                C25706C6d c25706C6d2 = ((C24428Bfd) this.A00).A01.A00;
                CXp cXp2 = c25706C6d2.A03;
                if (cXp2 != null) {
                    Context contextRequireContext3 = c25706C6d2.requireContext();
                    ((C27627Cyt) C273418w.A0D(cXp2.A0E)).A00("MEDIA_GALLERY_SEE_ALL_CLICK");
                    AbstractC22362AkN.A15(contextRequireContext3, C18N.A0E(contextRequireContext3, MediaManagerActivity.class), cXp2.A0B);
                    i = -1388792981;
                    C0DX.A0B(i, iA05);
                    return;
                }
                str = "viewData";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 131:
                iA05 = A00(this, 778849621);
                i = -23097092;
                C0DX.A0B(i, iA05);
                return;
            case 132:
                iA05 = C0DX.A05(-1093214260);
                AdvancedCryptoSharedMediaTabContentImplementation advancedCryptoSharedMediaTabContentImplementation = ((C24088Ba9) this.A00).A00.A01.A00;
                advancedCryptoSharedMediaTabContentImplementation.A0C.A0E(null, new C22538AnI(41, C29975E3q.A01(advancedCryptoSharedMediaTabContentImplementation, 14), advancedCryptoSharedMediaTabContentImplementation));
                advancedCryptoSharedMediaTabContentImplementation.A0C.A0E(null, new C22538AnI(42, AbstractC22354AkF.A09(), advancedCryptoSharedMediaTabContentImplementation));
                i = 1772563873;
                C0DX.A0B(i, iA05);
                return;
            case 133:
                iA05 = C0DX.A05(867856354);
                ProactiveWarningBottomSheetFragment proactiveWarningBottomSheetFragment = (ProactiveWarningBottomSheetFragment) this.A00;
                CHG chg10 = MigBottomSheetDialogFragment.A00;
                C135156Vl c135156Vl = proactiveWarningBottomSheetFragment.A00;
                if (c135156Vl != null) {
                    Integer num3 = C0RG.A00;
                    C141496jf c141496jf = c135156Vl.A05;
                    if (c141496jf != null) {
                        c141496jf.A05(num3);
                    }
                    C141526ji c141526ji = c135156Vl.A04;
                    if (c141526ji != null) {
                        c141526ji.A01();
                    }
                    D9C d9c = (D9C) c135156Vl.A0E.get();
                    FbUserSession fbUserSession14 = c135156Vl.A0C;
                    ThreadSummary threadSummary7 = c135156Vl.A03;
                    ProactiveWarningInfo proactiveWarningInfo = c135156Vl.A02;
                    d9c.A03(fbUserSession14, threadSummary7, EnumC113315Th.A0I, proactiveWarningInfo != null ? proactiveWarningInfo.A02 : null);
                    c135156Vl.A09 = true;
                    C135156Vl.A01(c135156Vl);
                }
                i = -1362116188;
                C0DX.A0B(i, iA05);
                return;
            case 134:
                iA05 = C0DX.A05(1290424060);
                ProactiveWarningBottomSheetFragment proactiveWarningBottomSheetFragment2 = (ProactiveWarningBottomSheetFragment) this.A00;
                CHG chg11 = MigBottomSheetDialogFragment.A00;
                C135156Vl c135156Vl2 = proactiveWarningBottomSheetFragment2.A00;
                if (c135156Vl2 != null) {
                    ThreadSummary threadSummary8 = c135156Vl2.A03;
                    EnumC113335Tj enumC113335Tj = c135156Vl2.A01;
                    ProactiveWarningInfo proactiveWarningInfo2 = c135156Vl2.A02;
                    c135156Vl2.A09 = true;
                    C135156Vl.A01(c135156Vl2);
                    if (((EDI) c135156Vl2).A00 != null && threadSummary8 != null && enumC113335Tj != null && proactiveWarningInfo2 != null) {
                        Integer num4 = C0RG.A01;
                        C141496jf c141496jf2 = c135156Vl2.A05;
                        if (c141496jf2 != null) {
                            c141496jf2.A05(num4);
                        }
                        C141526ji c141526ji2 = c135156Vl2.A04;
                        if (c141526ji2 != null) {
                            c141526ji2.A01();
                        }
                        D9C d9c2 = (D9C) c135156Vl2.A0E.get();
                        FbUserSession fbUserSession15 = c135156Vl2.A0C;
                        String str9 = proactiveWarningInfo2.A02;
                        EnumC113315Th enumC113315Th = EnumC113315Th.A0I;
                        d9c2.A04(fbUserSession15, threadSummary8, enumC113315Th, str9);
                        C135676Xs c135676Xs = (C135676Xs) c135156Vl2.A04();
                        C24750yX.A0C(str9);
                        String str10 = proactiveWarningInfo2.A05;
                        C24750yX.A0C(str10);
                        C24750yX.A0G(fbUserSession15, 0);
                        ((HRJ) C273418w.A0D(c135676Xs.A03)).D9m(c135676Xs.A02, fbUserSession15, enumC113335Tj, threadSummary8, enumC113315Th, str9, str10, null);
                    }
                }
                i = 1936286286;
                C0DX.A0B(i, iA05);
                return;
            case 135:
                iA05 = C0DX.A05(1633401454);
                InterfaceC875145m interfaceC875145mA006 = AbstractC44921yC.A00(view);
                if (interfaceC875145mA006.Baj()) {
                    ThreadSummary threadSummary9 = ((ThreadSettingsTypingIndicatorRow) this.A00).A02;
                    if (threadSummary9 == null || (threadKey2 = threadSummary9.A0i) == null) {
                        lA0k = null;
                        if (threadSummary9 == null) {
                            zA15 = false;
                            Bundle bundleA0G5 = C18N.A0G();
                            if (lA0k != null) {
                                throw AnonymousClass001.A0O();
                            }
                            bundleA0G5.putLong("thread_key", lA0k.longValue());
                            bundleA0G5.putBoolean("is_advanced_crypto", zA15);
                            C25724C6v c25724C6v = new C25724C6v();
                            c25724C6v.setArguments(bundleA0G5);
                            interfaceC875145mA006.DA6(c25724C6v, C0RG.A0u, "thread_typing_indicator_control_fragment");
                        }
                        C0DX.A0B(i, iA05);
                        return;
                    }
                    lA0k = AbstractC22356AkH.A0k(threadKey2);
                    ThreadKey threadKey7 = threadSummary9.A0i;
                    if (threadKey7 != null) {
                        zA15 = threadKey7.A15();
                    }
                    Bundle bundleA0G52 = C18N.A0G();
                    if (lA0k != null) {
                    }
                }
                i = -445866698;
                C0DX.A0B(i, iA05);
                return;
            case 136:
                iA05 = C0DX.A05(-1652540808);
                C24644Bj7 c24644Bj7 = (C24644Bj7) this.A00;
                c24644Bj7.A04.invoke(c24644Bj7.A03);
                i = 1282614769;
                C0DX.A0B(i, iA05);
                return;
            case 137:
                iA05 = A00(this, -1574084242);
                i = -1518926422;
                C0DX.A0B(i, iA05);
                return;
            case 138:
                iA05 = A00(this, -417190477);
                i = 2104727665;
                C0DX.A0B(i, iA05);
                return;
            case 139:
                iA05 = A00(this, -1673725702);
                i = -2126486052;
                C0DX.A0B(i, iA05);
                return;
            case 140:
                iA05 = A00(this, 90700125);
                i = 1566921634;
                C0DX.A0B(i, iA05);
                return;
            case 141:
                iA05 = A00(this, 967109787);
                i = 873785904;
                C0DX.A0B(i, iA05);
                return;
            case 142:
                iA05 = A00(this, -1099353583);
                i = 1300991168;
                C0DX.A0B(i, iA05);
                return;
            case 143:
                iA05 = C0DX.A05(1603203702);
                ViewOncePermanentNuxFragment viewOncePermanentNuxFragment = (ViewOncePermanentNuxFragment) this.A00;
                ViewOncePermanentNuxFragment.A06(viewOncePermanentNuxFragment.fbUserSession, viewOncePermanentNuxFragment);
                i = 1244359780;
                C0DX.A0B(i, iA05);
                return;
            case 144:
                iA05 = C0DX.A05(-1535140290);
                ODNCBottomSheetFragment oDNCBottomSheetFragment = (ODNCBottomSheetFragment) this.A00;
                CHG chg12 = MigBottomSheetDialogFragment.A00;
                InterfaceC22212Ahp interfaceC22212Ahp = oDNCBottomSheetFragment.A00;
                if (interfaceC22212Ahp == null) {
                    str3 = "bannerActionHandler";
                } else {
                    C142566lf c142566lf = oDNCBottomSheetFragment.A01;
                    str3 = "clientBannerModel";
                    if (c142566lf != null) {
                        int i8 = c142566lf.A01;
                        String str11 = c142566lf.A0J;
                        C24750yX.A0C(str11);
                        C142566lf c142566lf2 = oDNCBottomSheetFragment.A01;
                        if (c142566lf2 != null) {
                            Long l3 = c142566lf2.A0E;
                            HeterogeneousMap heterogeneousMapA00 = c142566lf2.A00();
                            C24750yX.A0C(heterogeneousMapA00);
                            interfaceC22212Ahp.AOv(heterogeneousMapA00, l3, str11, i8);
                            oDNCBottomSheetFragment.A0z();
                            i = 745595779;
                            C0DX.A0B(i, iA05);
                            return;
                        }
                    }
                }
                C24750yX.A0O(str3);
                throw C0RU.createAndThrow();
            case 145:
                iA05 = C0DX.A05(2078368053);
                ODNCBottomSheetFragment oDNCBottomSheetFragment2 = (ODNCBottomSheetFragment) this.A00;
                CHG chg13 = MigBottomSheetDialogFragment.A00;
                InterfaceC22212Ahp interfaceC22212Ahp2 = oDNCBottomSheetFragment2.A00;
                if (interfaceC22212Ahp2 == null) {
                    str = "bannerActionHandler";
                } else {
                    C142566lf c142566lf3 = oDNCBottomSheetFragment2.A01;
                    str = "clientBannerModel";
                    if (c142566lf3 != null) {
                        int i9 = c142566lf3.A01;
                        String str12 = c142566lf3.A0L;
                        C24750yX.A0C(str12);
                        C142566lf c142566lf4 = oDNCBottomSheetFragment2.A01;
                        if (c142566lf4 != null) {
                            Long l4 = c142566lf4.A0F;
                            HeterogeneousMap heterogeneousMapA002 = c142566lf4.A00();
                            C24750yX.A0C(heterogeneousMapA002);
                            interfaceC22212Ahp2.AOv(heterogeneousMapA002, l4, str12, i9);
                            oDNCBottomSheetFragment2.A0z();
                            i = 1246134800;
                            C0DX.A0B(i, iA05);
                            return;
                        }
                    }
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 146:
                iA05 = C0DX.A05(-643837483);
                NudityProtectionForwardFrictionNux nudityProtectionForwardFrictionNux = (NudityProtectionForwardFrictionNux) this.A00;
                C27025Cnb c27025Cnb = nudityProtectionForwardFrictionNux.A00;
                if (c27025Cnb != null) {
                    c27025Cnb.A00.invoke();
                }
                nudityProtectionForwardFrictionNux.A0z();
                i = 513736378;
                C0DX.A0B(i, iA05);
                return;
            case 147:
                iA05 = A00(this, 1902720594);
                i = 1034153686;
                C0DX.A0B(i, iA05);
                return;
            case 148:
                iA05 = C0DX.A05(789235940);
                InterfaceC875145m interfaceC875145mA007 = AbstractC44921yC.A00(((Fragment) this.A00).mView);
                AnonymousClass016.A01(C29494DtX.A00).getValue();
                C24750yX.A0G(interfaceC875145mA007, 0);
                if (interfaceC875145mA007.Baj()) {
                    C27026Cnc c27026Cnc = new C27026Cnc(interfaceC875145mA007);
                    B3k b3k = new B3k();
                    b3k.A01 = c27026Cnc;
                    AbstractC22352AkD.A18(b3k, interfaceC875145mA007, "safety_tips_resources_fragment");
                }
                i = -1479757003;
                C0DX.A0B(i, iA05);
                return;
            case 149:
                iA05 = C0DX.A05(113005630);
                GTB gtbA0W2 = AbstractC22359AkK.A0W();
                B3m b3m = (B3m) this.A00;
                FbUserSession fbUserSession16 = b3m.A00;
                if (fbUserSession16 != null) {
                    AbstractC22355AkG.A13(b3m.requireContext(), fbUserSession16, gtbA0W2, "https://about.meta.com/actions/safety/topics/safety-basics/tools/stay-safe");
                    i = 1205531502;
                    C0DX.A0B(i, iA05);
                    return;
                }
                str = "fbUserSession";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case MapboxConstants.ANIMATION_DURATION_SHORT /* 150 */:
                iA05 = A00(this, 1725007223);
                i = -1011547173;
                C0DX.A0B(i, iA05);
                return;
            case 151:
                iA05 = C0DX.A05(1462687691);
                NudityProtectionDefaultOnNuxFragment nudityProtectionDefaultOnNuxFragment = (NudityProtectionDefaultOnNuxFragment) this.A00;
                str = "fbUserSession";
                if (nudityProtectionDefaultOnNuxFragment.A00 != null) {
                    String strA0k = C18O.A0k(C1CO.A03(), 72905759884902903L);
                    GTB gtbA0W3 = AbstractC22359AkK.A0W();
                    FbUserSession fbUserSession17 = nudityProtectionDefaultOnNuxFragment.A00;
                    if (fbUserSession17 != null) {
                        AbstractC22355AkG.A13(nudityProtectionDefaultOnNuxFragment.requireContext(), fbUserSession17, gtbA0W3, strA0k);
                        i = -1393946499;
                        C0DX.A0B(i, iA05);
                        return;
                    }
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 152:
                iA05 = C0DX.A05(596838738);
                C25709C6g c25709C6g = (C25709C6g) this.A00;
                str = "fbUserSession";
                if (c25709C6g.A00 != null) {
                    String strA0k2 = C18O.A0k(C1CO.A03(), 72905759884902903L);
                    GTB gtbA0W4 = AbstractC22359AkK.A0W();
                    FbUserSession fbUserSession18 = c25709C6g.A00;
                    if (fbUserSession18 != null) {
                        AbstractC22355AkG.A13(c25709C6g.requireContext(), fbUserSession18, gtbA0W4, strA0k2);
                        i = 2006621696;
                        C0DX.A0B(i, iA05);
                        return;
                    }
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 153:
                iA05 = C0DX.A05(624269257);
                NudityProtectionUpsellNuxFragment nudityProtectionUpsellNuxFragment = (NudityProtectionUpsellNuxFragment) this.A00;
                nudityProtectionUpsellNuxFragment.A0z();
                if (nudityProtectionUpsellNuxFragment.A01 == null) {
                    str = "logger";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                C27024Cna.A00(CNb.MWB_ODN_CONTROL_DONT_OPT_IN, CNS.SUCCESS, EnumC26009CNj.REPORT_UPSELL);
                i = -1740918399;
                C0DX.A0B(i, iA05);
                return;
            case 154:
                iA05 = C0DX.A05(1663359348);
                NudityProtectionUpsellNuxFragment nudityProtectionUpsellNuxFragment2 = (NudityProtectionUpsellNuxFragment) this.A00;
                str = "fbUserSession";
                if (nudityProtectionUpsellNuxFragment2.A00 != null) {
                    String strA0k3 = C18O.A0k(C1CO.A03(), 72905759884902903L);
                    GTB gtbA0W5 = AbstractC22359AkK.A0W();
                    FbUserSession fbUserSession19 = nudityProtectionUpsellNuxFragment2.A00;
                    if (fbUserSession19 != null) {
                        AbstractC22355AkG.A13(nudityProtectionUpsellNuxFragment2.requireContext(), fbUserSession19, gtbA0W5, strA0k3);
                        i = 2115467560;
                        C0DX.A0B(i, iA05);
                        return;
                    }
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 155:
                iA05 = C0DX.A05(-680552568);
                NudityProtectionUpsellNuxFragment nudityProtectionUpsellNuxFragment3 = (NudityProtectionUpsellNuxFragment) this.A00;
                C165727oc c165727oc = nudityProtectionUpsellNuxFragment3.A02;
                if (c165727oc == null) {
                    str = "consentManager";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                nudityProtectionUpsellNuxFragment3.requireContext();
                c165727oc.A00(new C28228DRa(nudityProtectionUpsellNuxFragment3), true);
                i = -101037124;
                C0DX.A0B(i, iA05);
                return;
            case 156:
                iA05 = C0DX.A05(381918075);
                C27379Ctt c27379Ctt = ((C24294BdT) this.A00).A00;
                int iIntValue2 = c27379Ctt.A0D.intValue();
                if (iIntValue2 == 0) {
                    C28231DRd c28231DRd = new C28231DRd(c27379Ctt, 1);
                    RestrictUserBottomSheetFragment restrictUserBottomSheetFragment = c27379Ctt.A0A;
                    if (restrictUserBottomSheetFragment != null) {
                        restrictUserBottomSheetFragment.A0z();
                    }
                    InterfaceC875145m interfaceC875145m3 = c27379Ctt.A04;
                    C0M4 c0m44 = c27379Ctt.A05.A00;
                    if (interfaceC875145m3 != null) {
                        c0m44.get();
                        if (interfaceC875145m3.Baj()) {
                            RestrictNuxFragment restrictNuxFragmentA00 = Cf8.A00(null);
                            restrictNuxFragmentA00.A00 = c28231DRd;
                            AbstractC22352AkD.A17(restrictNuxFragmentA00, interfaceC875145m3, "restrict_nux_fragment");
                        }
                    } else {
                        c0m44.get();
                        C0X0 c0x0 = c27379Ctt.A01;
                        C24750yX.A0G(c0x0, 0);
                        RestrictNuxFragment restrictNuxFragmentA002 = Cf8.A00(null);
                        restrictNuxFragmentA002.A00 = c28231DRd;
                        restrictNuxFragmentA002.A0x(c0x0, "restrict_nux_fragment");
                    }
                } else {
                    if (iIntValue2 != 1) {
                        throw C18N.A16();
                    }
                    AbstractC165627oS.A0c().A04(c27379Ctt.A00, AbstractC93734aB.A0G("https://www.facebook.com/help/messenger-app/1021314848608781?ref=learn_more"), c27379Ctt.A02, EnumC93794aH.A1V);
                }
                i = -360211339;
                C0DX.A0B(i, iA05);
                return;
            case 157:
                iA05 = C0DX.A05(-199471543);
                C4Q c4q = ((RestrictNuxFragment) this.A00).A01;
                if (c4q != null) {
                    C4Q.A01(c4q, false);
                    RestrictNuxFragment restrictNuxFragment = (RestrictNuxFragment) c4q.A04();
                    restrictNuxFragment.A03.getValue();
                    AbstractC22352AkD.A17(new EVW(), AbstractC22356AkH.A0J(restrictNuxFragment), ECE.A00(668));
                    i = -513578435;
                    C0DX.A0B(i, iA05);
                    return;
                }
                str = "presenter";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 158:
                iA05 = C0DX.A05(675307369);
                C4Q c4q2 = ((RestrictNuxFragment) this.A00).A01;
                if (c4q2 != null) {
                    if (c4q2.A04 != null) {
                        AbstractC272018e.A05(82146);
                        FbUserSession fbUserSession20 = c4q2.A01;
                        C24750yX.A0G(fbUserSession20, 1);
                        C18N.A1I(((FbSharedPreferences) C272118f.A01(65663)).edit(), AbstractC22356AkH.A0a(C28061Ce.A01, AbstractC28041Cc.A0B.A06("restrict/").A06("restrict_nux_shown"), fbUserSession20), true);
                    }
                    C4Q.A01(c4q2, true);
                    i = -1677523557;
                    C0DX.A0B(i, iA05);
                    return;
                }
                str = "presenter";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 159:
                iA05 = A00(this, 384694256);
                i = 1774095672;
                C0DX.A0B(i, iA05);
                return;
            case 160:
                iA05 = C0DX.A05(1742062755);
                EAL eal = (EAL) this.A00;
                if (eal != null) {
                    eal.CSS(view);
                }
                i = -912589224;
                C0DX.A0B(i, iA05);
                return;
            case 161:
                iA05 = C0DX.A05(-514558185);
                EAL eal2 = (EAL) this.A00;
                if (eal2 != null) {
                    eal2.CML(view);
                }
                i = 1599266289;
                C0DX.A0B(i, iA05);
                return;
            case 162:
                iA05 = C0DX.A05(625495613);
                PreloadsSocialProofInstallActivity preloadsSocialProofInstallActivity = (PreloadsSocialProofInstallActivity) this.A00;
                preloadsSocialProofInstallActivity.finish();
                Bundle bundleA0B = AbstractC22356AkH.A0B(preloadsSocialProofInstallActivity);
                PreloadsSocialProofInstallActivity.A1A(preloadsSocialProofInstallActivity, C34415GQg.A00(bundleA0B != null ? bundleA0B.getBundle("utm") : null));
                i = 313361939;
                C0DX.A0B(i, iA05);
                return;
            case 163:
                iA05 = C0DX.A05(1307049073);
                Fragment fragment3 = ((Fragment) this.A00).mParentFragment;
                if ((fragment3 instanceof CHM) && (c09z = (C09Z) fragment3) != null) {
                    c09z.A0z();
                }
                i = 1706164828;
                C0DX.A0B(i, iA05);
                return;
            case 164:
                iA05 = C0DX.A05(-287936572);
                C23070Awb c23070Awb = (C23070Awb) this.A00;
                AbstractC22353AkE.A0k(c23070Awb.A01).A01(CDW.A00);
                Fragment fragment4 = c23070Awb.mParentFragment;
                if ((fragment4 instanceof CHM) && (chm = (CHM) fragment4) != null) {
                    InterfaceC09800Mt interfaceC09800Mt = (InterfaceC09800Mt) ((BSP) chm.A11().A03).A04;
                    C0X0 c0x0A0C = AbstractC22355AkG.A0C(chm);
                    int i10 = ((BSh) chm.A11().A01).A00;
                    if (!interfaceC09800Mt.BYW(c0x0A0C.A0X(i10))) {
                        C0A7 c0a7A0H = AbstractC22360AkL.A0H(chm);
                        c0a7A0H.A0G(null, AbstractC069308o.A00(interfaceC09800Mt), i10);
                        c0a7A0H.A0X(AbstractC069308o.A00(interfaceC09800Mt).getName());
                        c0a7A0H.A06();
                    }
                }
                i = 479427099;
                C0DX.A0B(i, iA05);
                return;
            case 165:
                iA05 = C0DX.A05(-162107761);
                new C23066AwX().A0x(((Fragment) this.A00).getChildFragmentManager(), C23066AwX.__redex_internal_original_name);
                i = -523066230;
                C0DX.A0B(i, iA05);
                return;
            case 166:
                iA05 = C0DX.A05(2120099192);
                Fragment fragment5 = ((Fragment) this.A00).mParentFragment;
                if ((fragment5 instanceof CHM) && (c09z2 = (C09Z) fragment5) != null) {
                    c09z2.A0z();
                }
                i = -1626213322;
                C0DX.A0B(i, iA05);
                return;
            case 167:
                iA05 = C0DX.A05(-1012516575);
                C23068AwZ c23068AwZ = (C23068AwZ) this.A00;
                C0K4 c0k4 = c23068AwZ.A00;
                EnumC39771Iue enumC39771Iue = (EnumC39771Iue) AbstractC22353AkE.A0k(c0k4).A05.getValue();
                if (enumC39771Iue != null) {
                    int iOrdinal3 = enumC39771Iue.ordinal();
                    if (iOrdinal3 == 2) {
                        AbstractC22353AkE.A0k(c0k4).A01(CDS.A00);
                        AbstractC22353AkE.A18(AnonymousClass001.A08("android.settings.WIFI_SETTINGS"), c23068AwZ, C09a.A00().A06());
                    } else if (iOrdinal3 == 1) {
                        AbstractC22353AkE.A0k(c0k4).A01(CDU.A00);
                        C23105AxC c23105AxCA0k = AbstractC22353AkE.A0k(c0k4);
                        C0BN c0bn = new C0BN();
                        c23105AxCA0k.A02 = true;
                        c23105AxCA0k.A06.observe(c23068AwZ, new DGE(c0bn, c23105AxCA0k, 12));
                    }
                }
                i = 788350192;
                C0DX.A0B(i, iA05);
                return;
            case 168:
                iA05 = C0DX.A05(-1204030671);
                Fragment fragment6 = ((Fragment) this.A00).mParentFragment;
                if ((fragment6 instanceof CHM) && (chm2 = (CHM) fragment6) != null) {
                    chm2.A19();
                }
                i = -138678447;
                C0DX.A0B(i, iA05);
                return;
            case 169:
                iA05 = C0DX.A05(-1728554181);
                P2mPurchaseProtectionBuyerNuxActivity p2mPurchaseProtectionBuyerNuxActivity = ((P2mPurchaseProtectionBuyerNuxActivity) this.A00).A01.A00;
                if (!p2mPurchaseProtectionBuyerNuxActivity.isFinishing()) {
                    p2mPurchaseProtectionBuyerNuxActivity.finish();
                }
                i = -1892490399;
                C0DX.A0B(i, iA05);
                return;
            default:
                return;
        }
    }
}
