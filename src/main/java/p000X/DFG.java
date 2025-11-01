package p000X;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Bundle;
import android.text.Editable;
import android.view.View;
import android.widget.EditText;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import com.facebook.acra.util.minidump.MinidumpReader;
import com.facebook.auth.login.p006ui.AuthFragmentLogoViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.messaging.aibot.autopin.AiBotAutoPinNuxFragment;
import com.facebook.messaging.aibot.botpicker.ugcbot.creation.viewmodels.AiBotCreationViewModel;
import com.facebook.messaging.aibot.digest.p023ui.composer.MetaAiDigestComposerLayout;
import com.facebook.messaging.aibot.nux.AiBotMentionsNuxForBlockingCountryFragment;
import com.facebook.messaging.aibot.nux.AiBotMentionsNuxFragmentV2;
import com.facebook.messaging.aibot.nux.Air131InvocationNuxFragment;
import com.facebook.messaging.aibot.nux.CommunityAiBotMentionsNuxForBlockingCountryFragment;
import com.facebook.messaging.aibot.nux.MetaAIVoiceNuxFragment;
import com.facebook.messaging.aibot.nux.MetaAiMessageSharingFeatureNuxFragment;
import com.facebook.messaging.aibot.nux.WriteWithAiComposerNuxFragment;
import com.facebook.messaging.aibot.plugins.core.threadsettings.aidigest.ThreadSettingsManageAiDigestRow;
import com.facebook.messaging.aibot.plugins.core.threadsettings.aipagecustomcommand.row.ThreadSettingsAiPageCustomCommandRow;
import com.facebook.messaging.aibot.plugins.core.threadsettings.manageaimemory.ThreadSettingsManageAIMemoryRow;
import com.facebook.messaging.avatar.socialstickers.p026ui.SocialStickersDisclaimerFragment;
import com.facebook.messaging.avatar.socialstickers.p026ui.settings.AvatarUsabilitySettingActivity;
import com.facebook.messaging.business.agent.plugins.biim.takeoverbottomsheet.AiAgentTakeOverBottomSheetDialogFragment;
import com.facebook.messaging.business.agent.plugins.biim.takeoverbottomsheet.AiAgentTakeOverBottomSheetDialogModel;
import com.facebook.messaging.common.bitmaps.BitmapUtil;
import com.facebook.messaging.communitymessaging.adminassist.adminassistupsell.AdminAssistUnsendMessageUpsellBottomSheet;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.communitymessaging.chatcaptain.p036ui.ChatCaptainInviteBottomSheetFragment;
import com.facebook.messaging.communitymessaging.directadd.aboutcommunity.AboutCommunityFragment;
import com.facebook.messaging.communitymessaging.directadd.disclosurebottomsheet.DirectAddDisclosureBottomSheetFragment;
import com.facebook.messaging.communitymessaging.directadd.disclosurebottomsheet.model.DisclosureBottomSheetParentSurface;
import com.facebook.messaging.communitymessaging.model.Community;
import com.facebook.messaging.communitymessaging.model.CommunityExtraData;
import com.facebook.messaging.communitymessaging.plugins.communitycreation.navigation.impl.CommunityCreationNavigationImplementation;
import com.facebook.messaging.communitymessaging.plugins.communityinfo.communityinvitelinkrow.CommunityInviteLinkRowImplementation;
import com.facebook.messaging.communitymessaging.plugins.communityinfo.communitymembersrow.CommunityMembersRowImplementation;
import com.facebook.messaging.communitymessaging.threadedreplies.p038qp.SidechatsGenericNuxFragment;
import com.facebook.messaging.customthreads.threadsettings.picker.customtheme.fragment.GeneratedThemeCreationFragment;
import com.facebook.messaging.cutover.plugins.bottomsheet.CutoverEducationInterstitialBottomSheetFragment;
import com.facebook.messaging.cutover.plugins.bottomsheet.DualThreadCutoverInterstitialBottomSheetFragment;
import com.facebook.messaging.e2eenoticenux.bottomsheet.EducationInterstitialBottomSheetFragment;
import com.facebook.messaging.encryptedbackups.defaulteb.nux.EbDefaultUpsellFragment;
import com.facebook.messaging.encryptedbackups.hsm.p043ui.fragment.HsmPinCodeRestoreFragment;
import com.facebook.messaging.encryptedbackups.hsm.p043ui.fragment.HsmPinCodeSetupFragment;
import com.facebook.messaging.encryptedbackups.hsm.reminderv2.activity.PinReminderV2Activity;
import com.facebook.messaging.encryptedbackups.hsm.reminderv2.entrypoints.PinReminderBottomSheetFragment;
import com.facebook.messaging.encryptedbackups.hsm.reminderv2.entrypoints.PinReminderEducationFragment;
import com.facebook.messaging.encryptedbackups.hsm.reminderv2.fragment.PinReminderConfirmFragment;
import com.facebook.messaging.encryptedbackups.hsm.reminderv2.fragment.PinResetEducationFragment;
import com.facebook.messaging.encryptedbackups.infiniteretroactivebackups.setup.upsell.fragment.StorageSettingsEbUpsellFragment;
import com.facebook.messaging.encryptedbackups.networkverification.fragment.NetworkVerificationAskQRCodeFragment;
import com.facebook.messaging.encryptedbackups.networkverification.fragment.NetworkVerificationScanFriendCodeFragment;
import com.facebook.messaging.encryptedbackups.networkverification.qrcode.scanqrcode.confirmation.NetworkVerificationRestoreSuccessConfirmationFragment;
import com.facebook.messaging.encryptedbackups.networkverification.viewdata.NetworkVerificationViewData;
import com.facebook.messaging.encryptedbackups.nux.activity.EncryptedBackupsTltvFlowActivity;
import com.facebook.messaging.encryptedbackups.nux.fragment.EbNuxPinSetupFragment;
import com.facebook.messaging.encryptedbackups.nux.fragment.EbSetupOptOutFragment;
import com.facebook.messaging.encryptedbackups.nux.fragment.EncryptedBackupsBaseFragment;
import com.facebook.messaging.encryptedbackups.nux.fragment.EncryptedBackupsSetupFragment;
import com.facebook.messaging.encryptedbackups.onetimecode.restoreflow.fragment.EbOneTimeCodeRestoreFragment;
import com.facebook.messaging.encryptedbackups.onetimecode.restoreflow.fragment.EbOneTimeCodeWaitFragment;
import com.facebook.messaging.encryptedbackups.recoverycodemigration.fragment.EbConfirmRecoveryCodeFragment;
import com.facebook.messaging.encryptedbackups.restoreflow.bottomsheet.comprehension.EbRestoreComprehensionBottomSheetFragment;
import com.facebook.messaging.encryptedbackups.restoreflow.fragment.EbRestoreOptionsFragment;
import com.facebook.messaging.encryptedbackups.restoreflow.fragment.EbRestoreRecoveryCodeFragment;
import com.facebook.messaging.encryptedbackups.restoreflow.fragment.EncryptedBackupsGdriveRestoreFailureFragment;
import com.facebook.messaging.encryptedbackups.restoreflow.fragment.EncryptedBackupsHsmPinDisabledFragment;
import com.facebook.messaging.encryptedbackups.restoreflow.fragment.EncryptedBackupsHsmPinResetYourPinFragment;
import com.facebook.messaging.encryptedbackups.restoreflow.fragment.EncryptedBackupsHsmPinTryAgainFragment;
import com.facebook.messaging.encryptedbackups.restoreflow.fragment.EncryptedBackupsOtcFirstGreetingFragment;
import com.facebook.messaging.encryptedbackups.restoreflow.fragment.EncryptedBackupsOtherStepsToRestoreFragment;
import com.facebook.messaging.encryptedbackups.restoreflow.fragment.EndOfTheRoadBackupResetFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.montage.composer.crop.CanvasOverlayCropOverlayView;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.orca.R;
import com.facebook.privacy.e2ee.EncryptedBlob;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.smartcapture.logging.C0251MC;
import com.facebook.tigon.tigonhuc.HucClient;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;
import com.mapbox.mapboxsdk.C0424R;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger;
import com.meta.metaai.voicecard.nux.impl.p131fb.fragment.FbMetaAIVoiceNuxFragment;
import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function1;

/* loaded from: classes6.dex */
public final class DFG implements View.OnClickListener {

    /* renamed from: $t */
    public final int f1187$t;
    public final Object A00;

    public DFG(Function1 function1, int i) {
        this.f1187$t = i;
        switch (i) {
            case 18:
            case 19:
                this.A00 = function1;
                break;
            default:
                this.A00 = function1;
                break;
        }
    }

    public static DFG A00(Object obj, int i) {
        return new DFG(obj, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:843:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:966:0x067b  */
    /* JADX WARN: Removed duplicated region for block: B:968:0x068c  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) throws Exception {
        int iA05;
        int i;
        CanvasOverlayCropOverlayView canvasOverlayCropOverlayView;
        Rect rect;
        Bitmap bitmap;
        C2D2 c2d2A03;
        C03R c03r;
        ThreadKey threadKey;
        ThreadKey threadKey2;
        ThreadKey threadKey3;
        Editable text;
        C22G c22gA0G;
        MutableLiveData mutableLiveData;
        CKG ckg;
        C22G c22gA0G2;
        MutableLiveData mutableLiveData2;
        CKG ckg2;
        String str;
        ThreadKey threadKeyA0a;
        ThreadKey threadKeyA0a2;
        ThreadKey threadKeyA0a3;
        ThreadKey threadKeyA0a4;
        Boolean boolValueOf;
        ThreadKey threadKeyA0a5;
        CommunityExtraData communityExtraData;
        String str2;
        CommunityExtraData communityExtraData2;
        Long lValueOf;
        CO8 co8;
        String str3;
        Context contextRequireContext;
        String str4;
        switch (this.f1187$t) {
            case 0:
                iA05 = C0DX.A05(-848675700);
                C27327Csk c27327Csk = ((CAd) this.A00).A00;
                if (c27327Csk != null) {
                    D4h d4h = c27327Csk.A03;
                    D0J.A00(d4h.A03, "branded_chat_interstitial", "click", "select_themes_button", d4h.A07, null);
                    D4h.A00(d4h, c27327Csk.A04, c27327Csk.A05, c27327Csk.A01);
                    c27327Csk.A00 = true;
                    C0X0 c0x0 = d4h.A02;
                    Fragment fragmentA0a = c0x0.A0a(CAd.__redex_internal_original_name);
                    if (fragmentA0a != null) {
                        AbstractC22359AkK.A1D(fragmentA0a, c0x0);
                    }
                }
                i = -1787991456;
                C0DX.A0B(i, iA05);
                return;
            case 1:
                iA05 = C0DX.A05(-1948596779);
                C27327Csk c27327Csk2 = ((CAd) this.A00).A00;
                if (c27327Csk2 != null) {
                    D4h d4h2 = c27327Csk2.A03;
                    D0J.A00(d4h2.A03, "branded_chat_interstitial", "click", "cancel_button", d4h2.A07, null);
                    C0X0 c0x02 = d4h2.A02;
                    Fragment fragmentA0a2 = c0x02.A0a(CAd.__redex_internal_original_name);
                    if (fragmentA0a2 != null) {
                        AbstractC22359AkK.A1D(fragmentA0a2, c0x02);
                    }
                }
                i = 1406663322;
                C0DX.A0B(i, iA05);
                return;
            case 2:
                iA05 = C0DX.A05(-672018890);
                ((C25111Bqe) this.A00).A00.invoke();
                i = -873061932;
                C0DX.A0B(i, iA05);
                return;
            case 3:
                iA05 = C0DX.A05(-1908856988);
                C24933Bnm c24933Bnm = (C24933Bnm) this.A00;
                int i2 = C24933Bnm.A03;
                c24933Bnm.A02.invoke();
                i = 1366676687;
                C0DX.A0B(i, iA05);
                return;
            case 4:
                iA05 = C0DX.A05(-1867942392);
                AbstractC272018e.A05(147463);
                BaseMigBottomSheetDialogFragment baseMigBottomSheetDialogFragment = (BaseMigBottomSheetDialogFragment) this.A00;
                CHG chg = MigBottomSheetDialogFragment.A00;
                FbUserSession fbUserSession = baseMigBottomSheetDialogFragment.fbUserSession;
                Context contextRequireContext2 = baseMigBottomSheetDialogFragment.requireContext();
                C24750yX.A0G(fbUserSession, 0);
                AbstractC22355AkG.A13(contextRequireContext2, fbUserSession, AbstractC22359AkK.A0W(), "https://www.facebook.com/help/messenger-app/820841429347610?ref=learn_more");
                i = 882525972;
                C0DX.A0B(i, iA05);
                return;
            case 5:
                iA05 = C0DX.A05(-854121153);
                ((C24457Bg6) this.A00).A03.invoke();
                i = 489282183;
                C0DX.A0B(i, iA05);
                return;
            case 6:
                iA05 = C0DX.A05(-1154850934);
                AiBotAutoPinNuxFragment aiBotAutoPinNuxFragment = (AiBotAutoPinNuxFragment) this.A00;
                CHG chg2 = MigBottomSheetDialogFragment.A00;
                C2J8 c2j8A0d = AbstractC22357AkI.A0d(aiBotAutoPinNuxFragment.A01);
                AbstractC22356AkH.A1J(aiBotAutoPinNuxFragment);
                C2J8.A0N(c2j8A0d, "meta_ai_pinned_thread_nux_ok", 49);
                aiBotAutoPinNuxFragment.A0z();
                i = 1095526417;
                C0DX.A0B(i, iA05);
                return;
            case 7:
                iA05 = C0DX.A05(659722344);
                C25239Bsr c25239Bsr = (C25239Bsr) this.A00;
                int[] iArr = C25239Bsr.A0O;
                c25239Bsr.A0A.A0F(null, c25239Bsr.A09);
                i = -1241466198;
                C0DX.A0B(i, iA05);
                return;
            case 8:
                iA05 = C0DX.A05(-2097309061);
                AbstractC22352AkD.A1R(this.A00);
                i = -1421081918;
                C0DX.A0B(i, iA05);
                return;
            case 9:
                iA05 = C0DX.A05(700965672);
                AbstractC22352AkD.A1R(this.A00);
                i = -1463867591;
                C0DX.A0B(i, iA05);
                return;
            case 10:
                iA05 = C0DX.A05(-1423540655);
                ((C24460Bg9) this.A00).A02.invoke();
                i = 292435129;
                C0DX.A0B(i, iA05);
                return;
            case 11:
                iA05 = C0DX.A05(803736370);
                ((C24460Bg9) this.A00).A04.invoke();
                i = -1775138019;
                C0DX.A0B(i, iA05);
                return;
            case 12:
                iA05 = C0DX.A05(1517343347);
                B5Z b5z = (B5Z) this.A00;
                DA3 da3A0X = AbstractC22358AkJ.A0X(b5z.A0L);
                C0K4 c0k4 = b5z.A0O;
                c0k4.getValue();
                C0K4 c0k42 = b5z.A0P;
                C2ON c2onA01 = AiBotCreationViewModel.A01(c0k42);
                String strA08 = AiBotCreationViewModel.A08(c0k42);
                String strA07 = AiBotCreationViewModel.A07(c0k42);
                C24750yX.A0G(strA07, 3);
                C62112rg c62112rgA02 = DA3.A02(da3A0X);
                if (c62112rgA02.isSampled()) {
                    AbstractC22363AkO.A17(c2onA01, c62112rgA02, strA07, "image_crop_done_clicked", strA08);
                }
                Integer num = b5z.A0D;
                if (num == null) {
                    num = C0RG.A00;
                }
                B5Z.A03(b5z, num);
                if (num == C0RG.A00 && (canvasOverlayCropOverlayView = b5z.A09) != null && (rect = canvasOverlayCropOverlayView.A0I) != null && (bitmap = b5z.A00) != null) {
                    int i3 = rect.left;
                    Rect rect2 = b5z.A0J;
                    int iA01 = AbstractC22362AkN.A01(bitmap, rect2, i3);
                    int iA00 = AbstractC22362AkN.A00(bitmap, rect2, rect.top);
                    int iA012 = AbstractC22362AkN.A01(bitmap, rect2, rect.right);
                    rect2.height();
                    bitmap.getHeight();
                    int i4 = iA012 - iA01;
                    C2D2 c2d2A05 = null;
                    try {
                        c2d2A05 = ((C4KU) C273418w.A0D(b5z.A0M)).A05(bitmap, iA01, iA00, i4, i4);
                        BitmapUtil bitmapUtil = b5z.A0N;
                        c0k4.getValue();
                        c2d2A03 = bitmapUtil.A03(AbstractC22353AkE.A0D(c2d2A05));
                        c03r = b5z.A0E;
                    } catch (RuntimeException unused) {
                    } catch (Throwable th) {
                        C2D2.A04(null);
                        throw th;
                    }
                    if (AbstractC22357AkI.A00(c03r) == 0.0d || AbstractC22356AkH.A00(c03r) == 0.0d) {
                        throw AnonymousClass001.A0T("Full image dimensions are not set");
                    }
                    B5Z.A02(null, AbstractC165607oQ.A0C(c0k4), c2d2A03, b5z, C0RG.A01, c03r, 0, i4, 0, i4);
                    C2D2.A04(c2d2A05);
                }
                C27097Coo c27097Coo = b5z.A08;
                if (c27097Coo != null) {
                    c27097Coo.A01.invoke();
                }
                AbstractC27651CzM abstractC27651CzM = b5z.A07;
                if (abstractC27651CzM != null) {
                    Uri uri = b5z.A01;
                    String string = uri != null ? uri.toString() : null;
                    Uri uri2 = b5z.A02;
                    String string2 = uri2 != null ? uri2.toString() : null;
                    AiBotCreationViewModel aiBotCreationViewModel = ((C0C) abstractC27651CzM).A0A;
                    if (aiBotCreationViewModel != null) {
                        AbstractC42681u7.A02(null, null, new C29022Dlk(aiBotCreationViewModel, string, string2, (InterfaceC09350Kg) null, 2), ViewModelKt.getViewModelScope(aiBotCreationViewModel), 3);
                    }
                }
                AbstractC27651CzM abstractC27651CzM2 = b5z.A07;
                if (abstractC27651CzM2 != null) {
                    abstractC27651CzM2.A0A();
                }
                i = 1101320381;
                C0DX.A0B(i, iA05);
                return;
            case 13:
                iA05 = C0DX.A05(1348958920);
                B5Z b5z2 = (B5Z) this.A00;
                DA3 da3A0X2 = AbstractC22358AkJ.A0X(b5z2.A0L);
                b5z2.A0O.getValue();
                C0K4 c0k43 = b5z2.A0P;
                C2ON c2onA012 = AiBotCreationViewModel.A01(c0k43);
                String strA082 = AiBotCreationViewModel.A08(c0k43);
                String strA072 = AiBotCreationViewModel.A07(c0k43);
                C24750yX.A0G(strA072, 3);
                C62112rg c62112rgA022 = DA3.A02(da3A0X2);
                if (c62112rgA022.isSampled()) {
                    AbstractC22363AkO.A17(c2onA012, c62112rgA022, strA072, "image_crop_cancel_clicked", strA082);
                }
                C27097Coo c27097Coo2 = b5z2.A08;
                if (c27097Coo2 != null) {
                    c27097Coo2.A00.invoke();
                }
                AbstractC27651CzM abstractC27651CzM3 = b5z2.A07;
                if (abstractC27651CzM3 != null) {
                    abstractC27651CzM3.A0A();
                }
                i = 2025493817;
                C0DX.A0B(i, iA05);
                return;
            case 14:
                iA05 = C0DX.A05(1649621879);
                ((C24577Bi2) this.A00).A05.invoke();
                i = 457085766;
                C0DX.A0B(i, iA05);
                return;
            case 15:
                iA05 = C0DX.A05(1924896581);
                MetaAiDigestComposerLayout metaAiDigestComposerLayout = (MetaAiDigestComposerLayout) this.A00;
                MetaAiDigestComposerLayout.A01(new C23932BRj(MetaAiDigestComposerLayout.A00(metaAiDigestComposerLayout).A01, 0.0f, true, false, false, false, true), metaAiDigestComposerLayout);
                i = -707800843;
                C0DX.A0B(i, iA05);
                return;
            case 16:
                iA05 = C0DX.A05(755626405);
                AiBotMentionsNuxForBlockingCountryFragment aiBotMentionsNuxForBlockingCountryFragment = (AiBotMentionsNuxForBlockingCountryFragment) this.A00;
                CHG chg3 = MigBottomSheetDialogFragment.A00;
                C143036mS c143036mS = aiBotMentionsNuxForBlockingCountryFragment.A00;
                if (c143036mS != null) {
                    FbUserSession fbUserSession2 = aiBotMentionsNuxForBlockingCountryFragment.fbUserSession;
                    C24750yX.A0G(fbUserSession2, 0);
                    C143036mS.A03(c143036mS);
                    boolean z = C34781ei.A04(fbUserSession2) instanceof C113505Ud;
                    str = "logger";
                    C2J8 c2j8 = aiBotMentionsNuxForBlockingCountryFragment.A02;
                    if (z) {
                        if (c2j8 != null) {
                            FbUserSession fbUserSession3 = aiBotMentionsNuxForBlockingCountryFragment.fbUserSession;
                            C2ON c2onA06 = AiBotMentionsNuxForBlockingCountryFragment.A06(aiBotMentionsNuxForBlockingCountryFragment);
                            Bundle bundle = aiBotMentionsNuxForBlockingCountryFragment.mArguments;
                            if (bundle == null || (threadKeyA0a2 = AbstractC22352AkD.A0a(bundle, "AiBotMentionsNuxForBlockingCountryFragment.thread_key")) == null) {
                                threadKeyA0a2 = null;
                            }
                            C24750yX.A0G(fbUserSession3, 0);
                            C2J8.A08(c2onA06, C2J9.A00(threadKeyA0a2), c2j8, AbstractC165647oU.A0W(threadKeyA0a2), "ok", 65);
                            C0X0 parentFragmentManager = aiBotMentionsNuxForBlockingCountryFragment.getParentFragmentManager();
                            Bundle bundleA0G = C18N.A0G();
                            bundleA0G.putBoolean("ai_bot_mentions_nux_accepted_key", true);
                            parentFragmentManager.A1P("ai_bot_mentions_nux_request_key", bundleA0G);
                            aiBotMentionsNuxForBlockingCountryFragment.A0z();
                            i = 418614435;
                        }
                    } else if (c2j8 != null) {
                        FbUserSession fbUserSession4 = aiBotMentionsNuxForBlockingCountryFragment.fbUserSession;
                        C2ON c2onA062 = AiBotMentionsNuxForBlockingCountryFragment.A06(aiBotMentionsNuxForBlockingCountryFragment);
                        Bundle bundle2 = aiBotMentionsNuxForBlockingCountryFragment.mArguments;
                        if (bundle2 == null || (threadKeyA0a = AbstractC22352AkD.A0a(bundle2, "AiBotMentionsNuxForBlockingCountryFragment.thread_key")) == null) {
                            threadKeyA0a = null;
                        }
                        c2j8.A0Y(c2onA062, fbUserSession4, threadKeyA0a, false);
                        C0X0 parentFragmentManager2 = aiBotMentionsNuxForBlockingCountryFragment.getParentFragmentManager();
                        Bundle bundleA0G2 = C18N.A0G();
                        bundleA0G2.putBoolean("ai_bot_mentions_nux_accepted_key", true);
                        parentFragmentManager2.A1P("ai_bot_mentions_nux_request_key", bundleA0G2);
                        aiBotMentionsNuxForBlockingCountryFragment.A0z();
                        i = 418614435;
                    }
                    C0DX.A0B(i, iA05);
                    return;
                }
                str = "aiBotNuxUtils";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 17:
                iA05 = C0DX.A05(605787929);
                AiBotMentionsNuxFragmentV2 aiBotMentionsNuxFragmentV2 = (AiBotMentionsNuxFragmentV2) this.A00;
                CHG chg4 = MigBottomSheetDialogFragment.A00;
                C2J8 c2j82 = aiBotMentionsNuxFragmentV2.A02;
                if (c2j82 != null) {
                    c2j82.A0Y(AiBotMentionsNuxFragmentV2.A06(aiBotMentionsNuxFragmentV2), aiBotMentionsNuxFragmentV2.fbUserSession, AiBotMentionsNuxFragmentV2.A0B(aiBotMentionsNuxFragmentV2), true);
                    aiBotMentionsNuxFragmentV2.A0z();
                    i = 68200199;
                    C0DX.A0B(i, iA05);
                    return;
                }
                str = "logger";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 18:
                iA05 = C0DX.A05(-155365377);
                Function1 function1 = (Function1) this.A00;
                C24750yX.A0F(view);
                function1.invoke(view);
                i = -1944768420;
                C0DX.A0B(i, iA05);
                return;
            case 19:
                iA05 = C0DX.A05(1819558501);
                Function1 function12 = (Function1) this.A00;
                C24750yX.A0F(view);
                function12.invoke(view);
                i = 225385446;
                C0DX.A0B(i, iA05);
                return;
            case 20:
                iA05 = C0DX.A05(476357381);
                Air131InvocationNuxFragment air131InvocationNuxFragment = (Air131InvocationNuxFragment) this.A00;
                CHG chg5 = MigBottomSheetDialogFragment.A00;
                C2J8 c2j83 = air131InvocationNuxFragment.A03;
                if (c2j83 != null) {
                    C2ON c2onA063 = Air131InvocationNuxFragment.A06(air131InvocationNuxFragment);
                    Bundle bundle3 = air131InvocationNuxFragment.mArguments;
                    if (bundle3 == null || (threadKeyA0a3 = AbstractC22352AkD.A0a(bundle3, "Air131InvocationNuxFragment.thread_key")) == null) {
                        threadKeyA0a3 = null;
                    }
                    C2J8.A07(c2onA063, C2J9.A00(threadKeyA0a3), c2j83, AbstractC165647oU.A0W(threadKeyA0a3), "ok");
                }
                if (air131InvocationNuxFragment.A00 != null) {
                    air131InvocationNuxFragment.A0z();
                    i = -1553581852;
                    C0DX.A0B(i, iA05);
                    return;
                }
                str = "listener";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 21:
                iA05 = C0DX.A05(1464069618);
                CommunityAiBotMentionsNuxForBlockingCountryFragment communityAiBotMentionsNuxForBlockingCountryFragment = (CommunityAiBotMentionsNuxForBlockingCountryFragment) this.A00;
                CHG chg6 = MigBottomSheetDialogFragment.A00;
                C2J8 c2j84 = communityAiBotMentionsNuxForBlockingCountryFragment.A02;
                if (c2j84 != null) {
                    FbUserSession fbUserSession5 = communityAiBotMentionsNuxForBlockingCountryFragment.fbUserSession;
                    Bundle bundle4 = communityAiBotMentionsNuxForBlockingCountryFragment.mArguments;
                    C2ON c2onA0H = AbstractC22356AkH.A0H(bundle4 != null ? bundle4.getSerializable("arg_entry_point") : null);
                    Bundle bundle5 = communityAiBotMentionsNuxForBlockingCountryFragment.mArguments;
                    if (bundle5 == null || (threadKeyA0a4 = AbstractC22352AkD.A0a(bundle5, "arg_thread_key")) == null) {
                        threadKeyA0a4 = null;
                    }
                    c2j84.A0Y(c2onA0H, fbUserSession5, threadKeyA0a4, false);
                    AbstractC22363AkO.A12(communityAiBotMentionsNuxForBlockingCountryFragment);
                    communityAiBotMentionsNuxForBlockingCountryFragment.A0z();
                    i = 1292226895;
                    C0DX.A0B(i, iA05);
                    return;
                }
                str = "logger";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 22:
                iA05 = C0DX.A05(-1434644908);
                MetaAIVoiceNuxFragment metaAIVoiceNuxFragment = (MetaAIVoiceNuxFragment) this.A00;
                C27344Ct3 c27344Ct3 = metaAIVoiceNuxFragment.A00;
                if (c27344Ct3 != null) {
                    c27344Ct3.A06.markerPointConsentFlowSuccess();
                    C2J8 c2j8A0d2 = AbstractC22357AkI.A0d(c27344Ct3.A04);
                    C2ON c2on = c27344Ct3.A02;
                    C2J8.A0H(c2on, c2j8A0d2, "continue");
                    if (C18N.A1X(C1CO.A08(), 36323964355367992L)) {
                        boolean zA00 = AbstractC31971Xk.A00(c27344Ct3.A00);
                        CKE cke = CKE.A06;
                        C29962E3d c29962E3dA00 = C29962E3d.A00(c27344Ct3.A07, 47);
                        FbMetaAIVoiceNuxFragment fbMetaAIVoiceNuxFragment = new FbMetaAIVoiceNuxFragment();
                        AbstractC22362AkN.A1B(fbMetaAIVoiceNuxFragment, "AI_AGENT_ENTRY_POINT", c2on, AbstractC22357AkI.A13("SKIP_PERMISSION_REQUEST", zA00), C18N.A17("VOICE_NUX_TYPE", cke));
                        fbMetaAIVoiceNuxFragment.A00 = new C27080CoX(c29962E3dA00);
                        fbMetaAIVoiceNuxFragment.A0x(c27344Ct3.A01, "MetaAIVoiceNuxFragment");
                    } else {
                        c27344Ct3.A07.invoke(null);
                    }
                }
                metaAIVoiceNuxFragment.A10();
                i = 406774423;
                C0DX.A0B(i, iA05);
                return;
            case 23:
                iA05 = C0DX.A05(-350466154);
                MetaAIVoiceNuxFragment metaAIVoiceNuxFragment2 = (MetaAIVoiceNuxFragment) this.A00;
                C27344Ct3 c27344Ct32 = metaAIVoiceNuxFragment2.A00;
                if (c27344Ct32 != null) {
                    FOAMessagingAiVoiceLogger fOAMessagingAiVoiceLogger = c27344Ct32.A06;
                    fOAMessagingAiVoiceLogger.markerPointConsentFlowCancel();
                    fOAMessagingAiVoiceLogger.onEndFlowCancel("consent_flow_cancel");
                    C2J8.A0H(c27344Ct32.A02, AbstractC22357AkI.A0d(c27344Ct32.A04), "cancel");
                }
                metaAIVoiceNuxFragment2.A10();
                i = 2001409377;
                C0DX.A0B(i, iA05);
                return;
            case 24:
                iA05 = C0DX.A05(1859422921);
                MetaAiMessageSharingFeatureNuxFragment metaAiMessageSharingFeatureNuxFragment = (MetaAiMessageSharingFeatureNuxFragment) this.A00;
                CHG chg7 = MigBottomSheetDialogFragment.A00;
                C27265Crd c27265Crd = metaAiMessageSharingFeatureNuxFragment.A02;
                if (c27265Crd != null) {
                    c27265Crd.A01.invoke();
                    metaAiMessageSharingFeatureNuxFragment.A0z();
                    i = 1256032905;
                    C0DX.A0B(i, iA05);
                    return;
                }
                str = "listener";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 25:
                iA05 = C0DX.A05(2065012636);
                MetaAiMessageSharingFeatureNuxFragment metaAiMessageSharingFeatureNuxFragment2 = (MetaAiMessageSharingFeatureNuxFragment) this.A00;
                CHG chg8 = MigBottomSheetDialogFragment.A00;
                C27265Crd c27265Crd2 = metaAiMessageSharingFeatureNuxFragment2.A02;
                if (c27265Crd2 != null) {
                    c27265Crd2.A02.invoke();
                    metaAiMessageSharingFeatureNuxFragment2.A0z();
                    i = -462747374;
                    C0DX.A0B(i, iA05);
                    return;
                }
                str = "listener";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 26:
                iA05 = C0DX.A05(-1916271468);
                MetaAiMessageSharingFeatureNuxFragment metaAiMessageSharingFeatureNuxFragment3 = (MetaAiMessageSharingFeatureNuxFragment) this.A00;
                CHG chg9 = MigBottomSheetDialogFragment.A00;
                C2J8 c2j85 = metaAiMessageSharingFeatureNuxFragment3.A04;
                if (c2j85 != null) {
                    Bundle bundle6 = metaAiMessageSharingFeatureNuxFragment3.mArguments;
                    Serializable serializable = bundle6 != null ? bundle6.getSerializable("MetaAiMessageSharingFeatureNuxFragment.entry_point") : null;
                    C24750yX.A0K(serializable, "null cannot be cast to non-null type com.facebook.analytics.structuredlogger.enums.AIAgentEntryPoint");
                    C2ON c2on2 = (C2ON) serializable;
                    Bundle bundle7 = metaAiMessageSharingFeatureNuxFragment3.mArguments;
                    ThreadKey threadKey4 = null;
                    if (bundle7 == null || (threadKeyA0a5 = AbstractC22352AkD.A0a(bundle7, "MetaAiMessageSharingFeatureNuxFragment.thread_key")) == null) {
                        boolValueOf = null;
                    } else {
                        threadKey4 = threadKeyA0a5;
                        boolValueOf = Boolean.valueOf(threadKeyA0a5.A15());
                    }
                    C2J8.A07(c2on2, C2J9.A00(threadKey4), c2j85, boolValueOf, "ok");
                }
                C27265Crd c27265Crd3 = metaAiMessageSharingFeatureNuxFragment3.A02;
                if (c27265Crd3 != null) {
                    if (c27265Crd3.A03) {
                        c27265Crd3.A00.invoke();
                    }
                    metaAiMessageSharingFeatureNuxFragment3.A0z();
                    i = -592234859;
                    C0DX.A0B(i, iA05);
                    return;
                }
                str = "listener";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 27:
                iA05 = C0DX.A05(-1236730173);
                WriteWithAiComposerNuxFragment writeWithAiComposerNuxFragment = (WriteWithAiComposerNuxFragment) this.A00;
                CHG chg10 = MigBottomSheetDialogFragment.A00;
                writeWithAiComposerNuxFragment.A02.invoke();
                if (writeWithAiComposerNuxFragment.A05) {
                    writeWithAiComposerNuxFragment.A03.invoke();
                }
                writeWithAiComposerNuxFragment.A0z();
                i = -710815555;
                C0DX.A0B(i, iA05);
                return;
            case 28:
                iA05 = C0DX.A05(-1638446189);
                InterfaceC875145m interfaceC875145mA00 = AbstractC44921yC.A00(view);
                long jA0x = ((ThreadSettingsManageAiDigestRow) this.A00).A02.A0x();
                if (interfaceC875145mA00.Baj()) {
                    C25718C6p c25718C6p = new C25718C6p();
                    AbstractC22362AkN.A19(c25718C6p, "thread_id", Long.valueOf(jA0x));
                    interfaceC875145mA00.DA6(c25718C6p, C0RG.A0u, C25718C6p.__redex_internal_original_name);
                }
                i = -35658889;
                C0DX.A0B(i, iA05);
                return;
            case 29:
                iA05 = C0DX.A05(1130380230);
                List listA00 = C866941r.A00((C866941r) AbstractC29061Hl.A06(AbstractC165627oS.A0L().A02(), 82269), C18O.A0g(((ThreadSettingsAiPageCustomCommandRow) this.A00).A02), false);
                if (listA00 != null) {
                    C23355B5b.A05.A00(AbstractC44921yC.A00(view), listA00, 2132034302);
                }
                i = -1225389709;
                C0DX.A0B(i, iA05);
                return;
            case 30:
                iA05 = AbstractC165627oS.A09(view, -2083620443);
                InterfaceC875145m interfaceC875145mA002 = AbstractC44921yC.A00(view);
                ThreadSummary threadSummary = ((ThreadSettingsManageAIMemoryRow) this.A00).A02;
                Long lA0k = (threadSummary == null || (threadKey = threadSummary.A0i) == null) ? null : AbstractC22356AkH.A0k(threadKey);
                if (interfaceC875145mA002.Baj() && lA0k != null) {
                    long jLongValue = lA0k.longValue();
                    C6Z c6z = new C6Z();
                    AbstractC22362AkN.A19(c6z, "thread_ID", Long.valueOf(jLongValue));
                    interfaceC875145mA002.DA6(c6z, C0RG.A0u, "ManageAiMemoryFragmentContentTag");
                }
                i = -368743179;
                C0DX.A0B(i, iA05);
                return;
            case 31:
                iA05 = C0DX.A05(-941441346);
                InterfaceC875145m interfaceC875145mA003 = AbstractC44921yC.A00(view);
                if (interfaceC875145mA003.Baj()) {
                    interfaceC875145mA003.DA6((Fragment) this.A00, C0RG.A0u, "memu_settings_fragment_content_tag");
                }
                i = 95257578;
                C0DX.A0B(i, iA05);
                return;
            case 32:
                iA05 = C0DX.A05(2009150218);
                InterfaceC875145m interfaceC875145mA004 = AbstractC44921yC.A00(view);
                ThreadSummary threadSummary2 = (ThreadSummary) this.A00;
                Long lA0k2 = (threadSummary2 == null || (threadKey2 = threadSummary2.A0i) == null) ? null : AbstractC22356AkH.A0k(threadKey2);
                if (interfaceC875145mA004.Baj() && lA0k2 != null) {
                    long jLongValue2 = lA0k2.longValue();
                    Bundle bundleA0G3 = C18N.A0G();
                    bundleA0G3.putLong("thread_ID", jLongValue2);
                    C25720C6r c25720C6r = new C25720C6r();
                    c25720C6r.setArguments(bundleA0G3);
                    interfaceC875145mA004.DA6(c25720C6r, C0RG.A0u, "AiBotEmbodimentPipSettingFragmentContentTag");
                }
                i = -918184483;
                C0DX.A0B(i, iA05);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                iA05 = C0DX.A05(1975876125);
                ((C24470BgJ) this.A00).A04.invoke();
                i = 926232524;
                C0DX.A0B(i, iA05);
                return;
            case 34:
                iA05 = C0DX.A05(2085163316);
                ((C24581Bi6) this.A00).A03.invoke();
                i = 1302417339;
                C0DX.A0B(i, iA05);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                iA05 = C0DX.A05(79336978);
                ((AbstractC27301CsG) this.A00).A00.Bqh();
                i = -1610211701;
                C0DX.A0B(i, iA05);
                return;
            case 36:
                iA05 = C0DX.A05(306949365);
                SocialStickersDisclaimerFragment socialStickersDisclaimerFragment = (SocialStickersDisclaimerFragment) this.A00;
                Context context = socialStickersDisclaimerFragment.getContext();
                if (context != null) {
                    Context contextRequireContext3 = socialStickersDisclaimerFragment.requireContext();
                    EnumC25912CJk enumC25912CJk = EnumC25912CJk.A04;
                    Intent intentA0E = C18N.A0E(contextRequireContext3, AvatarUsabilitySettingActivity.class);
                    intentA0E.putExtra("extra_entry_point", enumC25912CJk);
                    AbstractC10200Or.A09(context, intentA0E);
                    C26290Caz c26290Caz = SocialStickersDisclaimerFragment.A05;
                    if (socialStickersDisclaimerFragment.A01 != null) {
                        C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "avatar_privacy_bottom_sheet_disclaimer_tap_settings");
                        if (c62112rgA0A.isSampled()) {
                            AbstractC22361AkM.A17(c62112rgA0A);
                            c62112rgA0A.Beo();
                        }
                        socialStickersDisclaimerFragment.A02 = C0RG.A00;
                        socialStickersDisclaimerFragment.A0z();
                    }
                    str = "logger";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                i = -1862793800;
                C0DX.A0B(i, iA05);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                iA05 = C0DX.A05(1795838167);
                C26770CjH c26770CjH = ((C24182Bbf) this.A00).A01;
                C24750yX.A0C(view.getContext());
                AiAgentTakeOverBottomSheetDialogFragment aiAgentTakeOverBottomSheetDialogFragment = c26770CjH.A00;
                AiAgentTakeOverBottomSheetDialogFragment.A06(aiAgentTakeOverBottomSheetDialogFragment, "click", "confirm");
                C207639tI c207639tI = (C207639tI) AbstractC22353AkE.A0r(aiAgentTakeOverBottomSheetDialogFragment, 66845);
                AiAgentTakeOverBottomSheetDialogModel aiAgentTakeOverBottomSheetDialogModel = aiAgentTakeOverBottomSheetDialogFragment.A00;
                str = "model";
                if (aiAgentTakeOverBottomSheetDialogModel != null) {
                    String str5 = aiAgentTakeOverBottomSheetDialogModel.A01;
                    C24750yX.A0C(str5);
                    AiAgentTakeOverBottomSheetDialogModel aiAgentTakeOverBottomSheetDialogModel2 = aiAgentTakeOverBottomSheetDialogFragment.A00;
                    if (aiAgentTakeOverBottomSheetDialogModel2 != null) {
                        String str6 = aiAgentTakeOverBottomSheetDialogModel2.A00;
                        C24750yX.A0C(str6);
                        AiAgentTakeOverBottomSheetDialogModel aiAgentTakeOverBottomSheetDialogModel3 = aiAgentTakeOverBottomSheetDialogFragment.A00;
                        if (aiAgentTakeOverBottomSheetDialogModel3 != null) {
                            String str7 = aiAgentTakeOverBottomSheetDialogModel3.A02;
                            C24750yX.A0C(str7);
                            c207639tI.A02.put(str5, false);
                            GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                            C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, str6, "page_id");
                            C06T.A00(c06tA0Q, str7, "user_id");
                            GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0U, "data");
                            C1O9.A02(c207639tI.A00).A06(C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(BAD.class, "DisableAgentMutation", null, "data", "fbandroid", -197835321, 384, 1815258156L, 1815258156L, false, true)));
                            C207639tI.A00(c207639tI, str5, false);
                            aiAgentTakeOverBottomSheetDialogFragment.A0z();
                            i = -573184363;
                            C0DX.A0B(i, iA05);
                            return;
                        }
                    }
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                iA05 = C0DX.A05(-67871538);
                ((C24182Bbf) this.A00).A01.A00.A0z();
                i = -1817312953;
                C0DX.A0B(i, iA05);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                iA05 = C0DX.A05(587104092);
                ((C25082BqB) this.A00).A01.invoke();
                i = -1571443350;
                C0DX.A0B(i, iA05);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                iA05 = C0DX.A05(-1786271624);
                C24474BgN c24474BgN = (C24474BgN) this.A00;
                c24474BgN.A02.invoke();
                c24474BgN.A04.invoke(CNY.OK_BUTTON);
                i = 1892846159;
                C0DX.A0B(i, iA05);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                iA05 = C0DX.A05(1033077301);
                C23355B5b.A05.A00(AbstractC44921yC.A00(view), (List) this.A00, 2132021239);
                i = 696063839;
                C0DX.A0B(i, iA05);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                iA05 = C0DX.A05(1886227349);
                AdminAssistUnsendMessageUpsellBottomSheet adminAssistUnsendMessageUpsellBottomSheet = ((C24988Bof) this.A00).A02.A00;
                CHG chg11 = MigBottomSheetDialogFragment.A00;
                AbstractC22357AkI.A0S(adminAssistUnsendMessageUpsellBottomSheet.A06).A03(new CommunityMessagingLoggerModel(null, null, adminAssistUnsendMessageUpsellBottomSheet.A02, adminAssistUnsendMessageUpsellBottomSheet.A03, null, null, "edit_on_facebook_button", "admin_assit_upsell_bottomsheet", "switch_to_admin_assist_rules_on_fb", "thread_view", null, null));
                AbstractC272018e.A05(82100);
                FbUserSession fbUserSession6 = adminAssistUnsendMessageUpsellBottomSheet.fbUserSession;
                if (fbUserSession6 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                Context contextRequireContext4 = adminAssistUnsendMessageUpsellBottomSheet.requireContext();
                String str8 = adminAssistUnsendMessageUpsellBottomSheet.A03;
                if (str8 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                D01.A00(contextRequireContext4, fbUserSession6, str8);
                adminAssistUnsendMessageUpsellBottomSheet.A0z();
                i = -847899356;
                C0DX.A0B(i, iA05);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                iA05 = C0DX.A05(-1906196822);
                C26784CjV c26784CjV = ((C25144BrB) this.A00).A02;
                C27387Cu9 c27387Cu9 = C23350B4w.A0H;
                C23336B4g c23336B4g = c26784CjV.A00;
                int i5 = C23336B4g.A0E;
                if (c23336B4g.A00 != null) {
                    InterfaceC875145m interfaceC875145m = c23336B4g.A01;
                    if (interfaceC875145m != null) {
                        c23336B4g.requireContext();
                        c27387Cu9.A00(interfaceC875145m, CJM.A02, c23336B4g.A07, c23336B4g.A08);
                        i = -1002733369;
                        C0DX.A0B(i, iA05);
                        return;
                    }
                    str = "contentViewManager";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                str = "fbUserSession";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 44:
                iA05 = C0DX.A05(-1758080928);
                AbstractC22352AkD.A1R(this.A00);
                i = 1814971851;
                C0DX.A0B(i, iA05);
                return;
            case 45:
                iA05 = C0DX.A05(1157194350);
                ((C27437Cv5) this.A00).A00();
                i = -938220505;
                C0DX.A0B(i, iA05);
                return;
            case 46:
                iA05 = C0DX.A05(1625346856);
                B4M b4m = ((C26788CjZ) this.A00).A00;
                ParcelableSecondaryData parcelableSecondaryData = b4m.A03;
                if (parcelableSecondaryData == null || (communityExtraData = (CommunityExtraData) ParcelableSecondaryData.A01(parcelableSecondaryData, CommunityExtraData.class, null)) == null || (str2 = communityExtraData.A07) == null) {
                    throw AnonymousClass001.A0P(C18M.A00(27));
                }
                ParcelableSecondaryData parcelableSecondaryData2 = b4m.A03;
                if (parcelableSecondaryData2 == null || (communityExtraData2 = (CommunityExtraData) ParcelableSecondaryData.A01(parcelableSecondaryData2, CommunityExtraData.class, null)) == null || (lValueOf = Long.valueOf(communityExtraData2.A00)) == null) {
                    throw AnonymousClass001.A0P(C18M.A00(378));
                }
                InterfaceC875145m interfaceC875145m2 = b4m.A00;
                str = "contentViewManager";
                if (interfaceC875145m2 != null) {
                    if (interfaceC875145m2.Baj()) {
                        InterfaceC875145m interfaceC875145m3 = b4m.A00;
                        if (interfaceC875145m3 != null) {
                            interfaceC875145m3.Coh(B4M.__redex_internal_original_name);
                        }
                    }
                    int i6 = C23337B4h.A0i;
                    InterfaceC875145m interfaceC875145m4 = b4m.A00;
                    if (interfaceC875145m4 != null) {
                        AbstractC22407Al7.A00(b4m.requireContext(), interfaceC875145m4, EnumC25891CIl.A02, null, lValueOf, null, "CREATION_CLASSIC", str2, null, null, null, null, null, false, false, false, false, false, false);
                        i = 1101574919;
                        C0DX.A0B(i, iA05);
                        return;
                    }
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 47:
                iA05 = C0DX.A05(-2101972173);
                ChatCaptainInviteBottomSheetFragment chatCaptainInviteBottomSheetFragment = (ChatCaptainInviteBottomSheetFragment) this.A00;
                ChatCaptainInviteBottomSheetFragment.A0B(chatCaptainInviteBottomSheetFragment, "chat_host_confirmation_toast", "view_button", "thread_open");
                C1289265n c1289265n = chatCaptainInviteBottomSheetFragment.A03;
                if (c1289265n == null) {
                    str = "threadViewOpenHelper";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                ThreadKey threadKey5 = chatCaptainInviteBottomSheetFragment.A02;
                if (threadKey5 != null) {
                    c1289265n.A05(threadKey5, null, EnumC28021Bz.A0Z, "chat_host_open_thread_view");
                    i = -1032146815;
                    C0DX.A0B(i, iA05);
                    return;
                }
                str = "threadKey";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                iA05 = C0DX.A05(1297094353);
                ChatCaptainInviteBottomSheetFragment chatCaptainInviteBottomSheetFragment2 = (ChatCaptainInviteBottomSheetFragment) this.A00;
                ChatCaptainInviteBottomSheetFragment.A0B(chatCaptainInviteBottomSheetFragment2, "chat_host_edu_bottom_sheet", "accept_button", "accept_to_be_chat_host");
                C177708Wo c177708Wo = chatCaptainInviteBottomSheetFragment2.A00;
                if (c177708Wo != null) {
                    Integer num2 = C0RG.A00;
                    ThreadKey threadKey6 = chatCaptainInviteBottomSheetFragment2.A02;
                    if (threadKey6 != null) {
                        DGL.A00(chatCaptainInviteBottomSheetFragment2, c177708Wo.A06(C5SY.CHAT_CAPTAIN, num2, threadKey6.A0w()), C29961E3c.A00(chatCaptainInviteBottomSheetFragment2, 45), 16);
                        i = -1961731235;
                        C0DX.A0B(i, iA05);
                        return;
                    }
                    str = "threadKey";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                str = "adminActionsApi";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 49:
                iA05 = C0DX.A05(-595628517);
                ChatCaptainInviteBottomSheetFragment chatCaptainInviteBottomSheetFragment3 = (ChatCaptainInviteBottomSheetFragment) this.A00;
                ChatCaptainInviteBottomSheetFragment.A0B(chatCaptainInviteBottomSheetFragment3, "chat_host_edu_bottom_sheet", "decline_button", "decline_to_be_chat_host");
                C177708Wo c177708Wo2 = chatCaptainInviteBottomSheetFragment3.A00;
                if (c177708Wo2 != null) {
                    Integer num3 = C0RG.A01;
                    ThreadKey threadKey7 = chatCaptainInviteBottomSheetFragment3.A02;
                    if (threadKey7 != null) {
                        DGL.A00(chatCaptainInviteBottomSheetFragment3, c177708Wo2.A06(C5SY.CHAT_CAPTAIN, num3, threadKey7.A0w()), C29961E3c.A00(chatCaptainInviteBottomSheetFragment3, 46), 16);
                        i = 1719714886;
                        C0DX.A0B(i, iA05);
                        return;
                    }
                    str = "threadKey";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                str = "adminActionsApi";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                iA05 = C0DX.A05(-657710779);
                View.OnClickListener onClickListener = (View.OnClickListener) this.A00;
                if (onClickListener != null) {
                    onClickListener.onClick(view);
                }
                i = 328603834;
                C0DX.A0B(i, iA05);
                return;
            case 51:
                iA05 = C0DX.A05(-1930471332);
                View.OnClickListener onClickListener2 = (View.OnClickListener) this.A00;
                if (onClickListener2 != null) {
                    onClickListener2.onClick(view);
                }
                i = 2096002510;
                C0DX.A0B(i, iA05);
                return;
            case 52:
                iA05 = C0DX.A05(-906673571);
                C23371B5r c23371B5r = (C23371B5r) this.A00;
                C23371B5r.A02(c23371B5r, "try_it", "render_community_creation_community_category");
                Context contextRequireContext5 = c23371B5r.requireContext();
                InterfaceC875145m interfaceC875145m5 = c23371B5r.A01;
                if (interfaceC875145m5 != null) {
                    FbUserSession fbUserSession7 = c23371B5r.A00;
                    if (fbUserSession7 != null) {
                        Cv7 cv7A00 = Cv7.A00(contextRequireContext5, fbUserSession7, interfaceC875145m5, c23371B5r.A03);
                        String string3 = c23371B5r.requireArguments().getString("community_creation_nux_entry_point");
                        long j = c23371B5r.requireArguments().getLong(AbstractC76793hO.A00(428));
                        Long lValueOf2 = Long.valueOf(j);
                        Long lA0j = AbstractC22356AkH.A0j(c23371B5r.requireArguments(), "deprecated_community_id");
                        C27343Ct2 c27343Ct2 = cv7A00.A00.A00;
                        AtomicInteger atomicIntegerA15 = C18N.A15();
                        C1YE c1ye = c27343Ct2.A06;
                        c1ye.A05("messaging.communitymessaging.communitycreation.navigation.CommunityCreationNavigationInterfaceSpec", "navigateToCreation");
                        try {
                            if (C27343Ct2.A00(c27343Ct2)) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04("messaging.communitymessaging.communitycreation.navigation.impl.CommunityCreationNavigationImplementation", "navigateToCreation");
                                try {
                                    try {
                                        CommunityCreationNavigationImplementation communityCreationNavigationImplementation = c27343Ct2.A04;
                                        if (C24750yX.areEqual(string3, "group_chat_upgrades")) {
                                            C23339B4j.A0E.A00(communityCreationNavigationImplementation.A02, communityCreationNavigationImplementation.A05, lValueOf2, null, string3, null);
                                        } else if (C24750yX.areEqual(string3, "community_deprecation_upsell")) {
                                            C23339B4j.A0E.A00(communityCreationNavigationImplementation.A02, communityCreationNavigationImplementation.A05, null, lA0j, string3, null);
                                        } else {
                                            InterfaceC875145m interfaceC875145m6 = communityCreationNavigationImplementation.A02;
                                            C4CP c4cp = communityCreationNavigationImplementation.A05;
                                            Bundle bundleA0C = AbstractC22356AkH.A0C(interfaceC875145m6, 1);
                                            bundleA0C.putString("community_creation_template_entry_point", string3);
                                            if (lValueOf2 != null) {
                                                bundleA0C.putLong("community_creation_template_upgraded_from_group_thread_id", j);
                                            }
                                            C23372B5s c23372B5s = new C23372B5s();
                                            c23372B5s.setArguments(bundleA0C);
                                            AbstractC22352AkD.A17(c23372B5s, interfaceC875145m6, C23372B5s.__redex_internal_original_name);
                                            c23372B5s.A03 = c4cp;
                                        }
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    C18P.A18(c1ye);
                                }
                            }
                            c1ye.A00();
                            i = 1331106912;
                            C0DX.A0B(i, iA05);
                            return;
                        } catch (Throwable th2) {
                            c1ye.A00();
                            throw th2;
                        }
                    }
                    str = "fbUserSession";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                str = "contentViewManager";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 53:
                iA05 = C0DX.A05(1127995935);
                C23371B5r c23371B5r2 = (C23371B5r) this.A00;
                C23371B5r.A02(c23371B5r2, "learn_more_button", "render_learn_more");
                C140926iV c140926iVA0d = AbstractC22359AkK.A0d();
                FbUserSession fbUserSession8 = c23371B5r2.A00;
                if (fbUserSession8 != null) {
                    c140926iVA0d.A0M(c23371B5r2.requireContext(), AbstractC93734aB.A0G("https://www.facebook.com/help/messenger-app/685507703461811?ref=ipl"), fbUserSession8, "CommunityCreationNuxFragment.learnMoreClickListener");
                    i = -1085135028;
                    C0DX.A0B(i, iA05);
                    return;
                }
                str = "fbUserSession";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 54:
                iA05 = C0DX.A05(-1823267957);
                ((C24483BgW) this.A00).A04.CcD();
                i = -1683736864;
                C0DX.A0B(i, iA05);
                return;
            case 55:
                iA05 = C0DX.A05(-1424746313);
                ((C24941Bnu) this.A00).A02.invoke();
                i = -109058741;
                C0DX.A0B(i, iA05);
                return;
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                iA05 = C0DX.A05(1202729787);
                ((C24941Bnu) this.A00).A03.invoke();
                i = 1962853345;
                C0DX.A0B(i, iA05);
                return;
            case 57:
                iA05 = C0DX.A05(-116527309);
                DirectAddDisclosureBottomSheetFragment directAddDisclosureBottomSheetFragment = (DirectAddDisclosureBottomSheetFragment) this.A00;
                C27392CuF c27392CuF = DirectAddDisclosureBottomSheetFragment.A0C;
                if (directAddDisclosureBottomSheetFragment.A03 != null) {
                    C27744D2f c27744D2f = (C27744D2f) C273418w.A0D(directAddDisclosureBottomSheetFragment.A08);
                    FbUserSession fbUserSession9 = directAddDisclosureBottomSheetFragment.fbUserSession;
                    String strValueOf = String.valueOf(directAddDisclosureBottomSheetFragment.A00);
                    DisclosureBottomSheetParentSurface disclosureBottomSheetParentSurface = directAddDisclosureBottomSheetFragment.A03;
                    if (disclosureBottomSheetParentSurface == null) {
                        str = "disclosureBottomSheetParentSurface";
                        C24750yX.A0O(str);
                        throw C0RU.createAndThrow();
                    }
                    C24750yX.A0G(fbUserSession9, 0);
                    int iOrdinal = disclosureBottomSheetParentSurface.ordinal();
                    if (iOrdinal == 0) {
                        co8 = CO8.A04;
                    } else {
                        if (iOrdinal != 1) {
                            throw C18N.A16();
                        }
                        co8 = CO8.A0m;
                    }
                    AbstractC22357AkI.A0S(c27744D2f.A00).A03(new CommunityMessagingLoggerModel(co8, null, strValueOf, null, null, null, "learn_more", "direct_add_disclosure_bottom_sheet", "render_about_community_bottom_sheet", null, null, null));
                }
                new AboutCommunityFragment().A0x(directAddDisclosureBottomSheetFragment.getParentFragmentManager(), "AboutCommunityFragment");
                i = -259067140;
                C0DX.A0B(i, iA05);
                return;
            case 58:
                iA05 = C0DX.A05(-1938173422);
                ((C25016Bp7) this.A00).A04.invoke();
                i = 340612944;
                C0DX.A0B(i, iA05);
                return;
            case 59:
                iA05 = C0DX.A05(-1610487438);
                ((C25016Bp7) this.A00).A05.invoke();
                i = 455259288;
                C0DX.A0B(i, iA05);
                return;
            case 60:
                iA05 = C0DX.A05(-1975766655);
                C140926iV c140926iVA0d2 = AbstractC22359AkK.A0d();
                BaseMigBottomSheetDialogFragment baseMigBottomSheetDialogFragment2 = (BaseMigBottomSheetDialogFragment) this.A00;
                CHG chg12 = MigBottomSheetDialogFragment.A00;
                c140926iVA0d2.A0L(baseMigBottomSheetDialogFragment2.requireContext(), AbstractC93734aB.A0G("https://www.facebook.com/help/messenger-app/685507703461811?ref=ipl"), baseMigBottomSheetDialogFragment2.fbUserSession, EnumC93794aH.A1V);
                i = 1714645800;
                C0DX.A0B(i, iA05);
                return;
            case 61:
                iA05 = C0DX.A05(1170341653);
                ((C2JG) this.A00).A02();
                i = -1880812496;
                C0DX.A0B(i, iA05);
                return;
            case 62:
                iA05 = C0DX.A05(-1380421777);
                AbstractC22352AkD.A1T(this.A00);
                i = 66394487;
                C0DX.A0B(i, iA05);
                return;
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                iA05 = C0DX.A05(-1422085061);
                ((C25181Brm) this.A00).A00.onClick(view);
                i = 137163148;
                C0DX.A0B(i, iA05);
                return;
            case 64:
                iA05 = C0DX.A05(627306017);
                ((C25173Bre) this.A00).A01.A04.invoke();
                i = -367571426;
                C0DX.A0B(i, iA05);
                return;
            case 65:
                iA05 = C0DX.A05(223749690);
                ((C25173Bre) this.A00).A01.A06.invoke();
                i = 1900028315;
                C0DX.A0B(i, iA05);
                return;
            case 66:
                iA05 = C0DX.A05(482455954);
                ((C25173Bre) this.A00).A00.onClick(view);
                i = 2099703931;
                C0DX.A0B(i, iA05);
                return;
            case 67:
                iA05 = C0DX.A05(-64236834);
                ((C24758Bkx) this.A00).A01.DAK();
                i = 2001061751;
                C0DX.A0B(i, iA05);
                return;
            case 68:
                iA05 = C0DX.A05(1586782366);
                InterfaceC875145m interfaceC875145mA005 = AbstractC44921yC.A00(view);
                ThreadSummary threadSummary3 = ((CommunityInviteLinkRowImplementation) this.A00).A02;
                if (threadSummary3 != null && (threadKey3 = threadSummary3.A0i) != null) {
                    Bundle bundleA0C2 = AbstractC22356AkH.A0C(interfaceC875145mA005, 1);
                    bundleA0C2.putParcelable("THREAD_KEY", threadKey3);
                    B4O b4o = new B4O();
                    b4o.setArguments(bundleA0C2);
                    interfaceC875145mA005.DA5(b4o, B4O.__redex_internal_original_name);
                }
                i = -194271709;
                C0DX.A0B(i, iA05);
                return;
            case 69:
                iA05 = C0DX.A05(166461030);
                CommunityMembersRowImplementation communityMembersRowImplementation = (CommunityMembersRowImplementation) this.A00;
                C24750yX.A0F(view);
                InterfaceC875145m interfaceC875145mA006 = AbstractC44921yC.A00(view);
                Object objA02 = communityMembersRowImplementation.A03.A02(null, Community.class);
                if (objA02 == null) {
                    throw AnonymousClass001.A0L("Required value was null.");
                }
                Community community = (Community) objA02;
                ThreadSummary threadSummary4 = communityMembersRowImplementation.A02;
                if (threadSummary4 == null) {
                    throw AnonymousClass001.A0L("Required value was null.");
                }
                ThreadKey threadKeyA0b = AbstractC22352AkD.A0b(threadSummary4);
                String str9 = community.A0T;
                C24750yX.A0C(str9);
                String str10 = community.A0U;
                ParcelableSecondaryData parcelableSecondaryDataA00 = C27797D4s.A00(new CommunityExtraData(null, null, Boolean.valueOf(AbstractC26328Cbf.A00(community)), null, null, null, str9, null, AbstractC93734aB.A09(str10)), new C27797D4s());
                QuickPerformanceLogger quickPerformanceLoggerA0m = AbstractC22359AkK.A0m();
                quickPerformanceLoggerA0m.markerStart(231286113);
                quickPerformanceLoggerA0m.markerAnnotate(231286113, "entry_point", "community_info_members_row");
                C23338B4i.A0d.A01(interfaceC875145mA006, EnumC28011By.A0F, threadKeyA0b, parcelableSecondaryDataA00);
                AbstractC165627oS.A0a().A03(new CommunityMessagingLoggerModel(null, null, str10, str9, null, null, "members_button", "community_settings", "render_community_member_list", "messenger", null, null));
                i = -1246669289;
                C0DX.A0B(i, iA05);
                return;
            case 70:
                iA05 = C0DX.A05(819766407);
                C25157BrO c25157BrO = (C25157BrO) this.A00;
                C27440Cv9 c27440Cv9 = c25157BrO.A01;
                BQW bqw = c25157BrO.A00;
                c27440Cv9.A00(bqw.A04, bqw.A09, true, bqw.A01);
                i = -1582882866;
                C0DX.A0B(i, iA05);
                return;
            case 71:
                iA05 = C0DX.A05(1460636241);
                C25157BrO c25157BrO2 = (C25157BrO) this.A00;
                C27440Cv9 c27440Cv92 = c25157BrO2.A01;
                BQW bqw2 = c25157BrO2.A00;
                c27440Cv92.A00(bqw2.A04, bqw2.A09, false, bqw2.A01);
                i = 1739915100;
                C0DX.A0B(i, iA05);
                return;
            case 72:
                iA05 = C0DX.A05(1815418111);
                View.OnClickListener onClickListener3 = ((C24594BiJ) this.A00).A00;
                if (onClickListener3 != null) {
                    onClickListener3.onClick(view);
                }
                i = 76700803;
                C0DX.A0B(i, iA05);
                return;
            case 73:
                iA05 = C0DX.A05(-1276789974);
                SidechatsGenericNuxFragment sidechatsGenericNuxFragment = (SidechatsGenericNuxFragment) this.A00;
                C27395CuI c27395CuI = SidechatsGenericNuxFragment.A04;
                A0O a0o = sidechatsGenericNuxFragment.A01;
                if (a0o == null) {
                    str = "falcoLogger";
                } else {
                    FbUserSession fbUserSession10 = sidechatsGenericNuxFragment.fbUserSession;
                    ThreadKey threadKey8 = sidechatsGenericNuxFragment.A02;
                    if (threadKey8 == null) {
                        str = "parentThreadKey";
                    } else {
                        long jA0w = threadKey8.A0w();
                        CL9 cl9 = sidechatsGenericNuxFragment.A00;
                        if (cl9 != null) {
                            String str11 = cl9.parentSurface;
                            AbstractC93754aD.A1K(fbUserSession10, str11);
                            A0O.A00(a0o).A03(new CommunityMessagingLoggerModel(null, null, null, null, String.valueOf(jA0w), null, "got_it", "sidechat_nux", "contextual_upsell_nux", str11, null, null));
                            sidechatsGenericNuxFragment.A0z();
                            i = 17078271;
                            C0DX.A0B(i, iA05);
                            return;
                        }
                        str = "entryPoint";
                    }
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 74:
                iA05 = C0DX.A05(-1530053294);
                B69.A07((B69) this.A00, false);
                i = 916300086;
                C0DX.A0B(i, iA05);
                return;
            case 75:
                iA05 = C0DX.A05(-342331577);
                B69.A07((B69) this.A00, true);
                i = 115729766;
                C0DX.A0B(i, iA05);
                return;
            case 76:
                iA05 = C0DX.A05(266666098);
                AbstractC22352AkD.A1R(this.A00);
                i = 970437881;
                C0DX.A0B(i, iA05);
                return;
            case 77:
                iA05 = C0DX.A05(-1265784381);
                AbstractC165617oR.A1Z(((C24192Bbp) this.A00).A02, true);
                i = -416240689;
                C0DX.A0B(i, iA05);
                return;
            case 78:
                iA05 = C0DX.A05(1921129536);
                ((C24725BkQ) this.A00).A05.invoke();
                i = 136332504;
                C0DX.A0B(i, iA05);
                return;
            case 79:
                iA05 = C0DX.A05(911349615);
                AbstractC22352AkD.A1V(this.A00, view);
                i = -1835370900;
                C0DX.A0B(i, iA05);
                return;
            case 80:
                iA05 = C0DX.A05(-274754130);
                C09Z c09z = (C09Z) this.A00;
                Intent intentA0E2 = C18N.A0E(c09z.requireContext(), c09z.requireActivity().getClass());
                intentA0E2.putExtra(AbstractC76793hO.A00(449), true);
                AbstractC22353AkE.A18(intentA0E2, c09z, C18O.A0M());
                c09z.A0z();
                i = 1108081235;
                C0DX.A0B(i, iA05);
                return;
            case 81:
                iA05 = C0DX.A05(1947899251);
                GeneratedThemeCreationFragment generatedThemeCreationFragment = (GeneratedThemeCreationFragment) this.A00;
                ArrayList arrayListA1E = AbstractC16250gj.A1E(AbstractC93744aC.A05(generatedThemeCreationFragment).getString(2132018238), AbstractC93744aC.A05(generatedThemeCreationFragment).getString(2132018239), AbstractC93744aC.A05(generatedThemeCreationFragment).getString(2132018240), AbstractC93744aC.A05(generatedThemeCreationFragment).getString(2132018241), AbstractC93744aC.A05(generatedThemeCreationFragment).getString(2132018242));
                C08020Dh c08020Dh = AbstractC08010Dg.A00;
                Object obj = arrayListA1E.get(AbstractC08010Dg.A01.A05(arrayListA1E.size()));
                C24750yX.A0C(obj);
                String str12 = (String) obj;
                EditText editText = generatedThemeCreationFragment.A02;
                if (editText != null) {
                    editText.setText(str12);
                }
                EditText editText2 = generatedThemeCreationFragment.A02;
                if (editText2 != null && (text = editText2.getText()) != null) {
                    int length = text.length();
                    EditText editText3 = generatedThemeCreationFragment.A02;
                    if (editText3 != null) {
                        editText3.setSelection(length);
                    }
                }
                i = 70208642;
                C0DX.A0B(i, iA05);
                return;
            case 82:
                iA05 = C0DX.A05(1809960493);
                ((C24193Bbq) this.A00).A01.A01.A0z();
                i = -1734669845;
                C0DX.A0B(i, iA05);
                return;
            case 83:
                iA05 = C0DX.A05(1028870300);
                C27118CpA c27118CpA = ((C24193Bbq) this.A00).A01;
                GTB gtbA0W = AbstractC22359AkK.A0W();
                CutoverEducationInterstitialBottomSheetFragment cutoverEducationInterstitialBottomSheetFragment = c27118CpA.A01;
                CHG chg13 = MigBottomSheetDialogFragment.A00;
                AbstractC22355AkG.A13(c27118CpA.A00.A0C, cutoverEducationInterstitialBottomSheetFragment.fbUserSession, gtbA0W, "https://www.facebook.com/help/messenger-app/786613221989782?ref=learn_more");
                i = 1810559853;
                C0DX.A0B(i, iA05);
                return;
            case 84:
                iA05 = C0DX.A05(-1898475133);
                ((C24352BeP) this.A00).A01.A01.A0z();
                i = -1179690350;
                C0DX.A0B(i, iA05);
                return;
            case 85:
                iA05 = C0DX.A05(-662155997);
                C27119CpB c27119CpB = ((C24352BeP) this.A00).A01;
                DualThreadCutoverInterstitialBottomSheetFragment dualThreadCutoverInterstitialBottomSheetFragment = c27119CpB.A01;
                CHG chg14 = MigBottomSheetDialogFragment.A00;
                AbstractC22355AkG.A13(c27119CpB.A00.A0C, dualThreadCutoverInterstitialBottomSheetFragment.fbUserSession, AbstractC22359AkK.A0W(), "https://www.facebook.com/help/messenger-app/786613221989782?ref=learn_more");
                i = -1784738317;
                C0DX.A0B(i, iA05);
                return;
            case 86:
                iA05 = C0DX.A05(-754052449);
                AbstractC22359AkK.A0d().A0L(AbstractC22354AkF.A03(this.A00), AbstractC93734aB.A0G("https://www.messenger.com/help/899115185262737"), C18P.A0K(), EnumC93794aH.A13);
                i = -157057333;
                C0DX.A0B(i, iA05);
                return;
            case 87:
                iA05 = C0DX.A05(1577682762);
                AbstractC22352AkD.A1Q(this.A00);
                i = 147758327;
                C0DX.A0B(i, iA05);
                return;
            case 88:
                iA05 = C0DX.A05(-392469228);
                ((C24197Bbu) this.A00).A01.A01.A0z();
                i = -1892061224;
                C0DX.A0B(i, iA05);
                return;
            case 89:
                iA05 = C0DX.A05(522073009);
                C27123CpF c27123CpF = ((C24197Bbu) this.A00).A01;
                C187228rQ c187228rQA0c = AbstractC165627oS.A0c();
                EducationInterstitialBottomSheetFragment educationInterstitialBottomSheetFragment = c27123CpF.A01;
                CHG chg15 = MigBottomSheetDialogFragment.A00;
                c187228rQA0c.A01(C41681s6.A00(c27123CpF.A00), AbstractC93734aB.A0G("https://www.facebook.com/help/messenger-app/786613221989782?ref=learn_more"), educationInterstitialBottomSheetFragment.fbUserSession);
                i = 967437416;
                C0DX.A0B(i, iA05);
                return;
            case Kaleidoscope.DANGEROUS_THREAT_SCORE /* 90 */:
                iA05 = C0DX.A05(357156925);
                C26858Cki c26858Cki = ((C24727BkS) this.A00).A01;
                if (c26858Cki != null) {
                    Cr2 cr2 = c26858Cki.A00.A01;
                    EbOneTimeCodeWaitFragment ebOneTimeCodeWaitFragment = cr2.A00;
                    DMR dmr = ebOneTimeCodeWaitFragment.A00;
                    if (dmr != null) {
                        ebOneTimeCodeWaitFragment.A1b();
                        dmr.A08("OTC_DEVICE_LIST_VIEW_ALL_DEVICES_CLICK");
                        cr2.A01.A06();
                    }
                    str = "restoreFlowLogger";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                i = 255672637;
                C0DX.A0B(i, iA05);
                return;
            case 91:
                iA05 = C0DX.A05(-259823497);
                ((C24353BeQ) this.A00).A02.A00.mFragmentManager.A1P("EbUpsellBsIntroFragment", AbstractC071909t.A00(AbstractC93754aD.A1b("fragmentResult", true)));
                i = 101350705;
                C0DX.A0B(i, iA05);
                return;
            case 92:
                iA05 = C0DX.A05(-913420589);
                EbDefaultUpsellFragment ebDefaultUpsellFragment = ((C24199Bbw) this.A00).A01.A00;
                Aws aws = ebDefaultUpsellFragment.A01;
                if (aws != null) {
                    Bundle bundleA1a = ebDefaultUpsellFragment.A1a();
                    AbstractC22357AkI.A0T(aws.A06).A09("DEFAULT_EB_UPSELL_TURN_ON_CLICK");
                    AbstractC22357AkI.A0T(aws.A06).A0D("DEFAULT_EB_REQUESTED", ConstantsKt.CAMERA_ID_BACK);
                    AbstractC22356AkH.A0U(aws.A05).A0K(true);
                    C273418w.A0G(aws.A04);
                    AbstractC22358AkJ.A13(bundleA1a, aws.A02, ebDefaultUpsellFragment, EnumC26000CMu.A14.key);
                    i = -1948659088;
                    C0DX.A0B(i, iA05);
                    return;
                }
                str = "viewModel";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 93:
                iA05 = C0DX.A05(665523800);
                C24354BeR c24354BeR = (C24354BeR) this.A00;
                if (!c24354BeR.A03) {
                    c24354BeR.A01.A00.A1i(true);
                }
                i = -1143651593;
                C0DX.A0B(i, iA05);
                return;
            case 94:
                iA05 = C0DX.A05(1060524343);
                C24354BeR c24354BeR2 = (C24354BeR) this.A00;
                if (!c24354BeR2.A03) {
                    c24354BeR2.A01.A00.A1c();
                }
                i = -397356148;
                C0DX.A0B(i, iA05);
                return;
            case 95:
                iA05 = C0DX.A05(-1850250751);
                C24355BeS c24355BeS = (C24355BeS) this.A00;
                if (!c24355BeS.A03) {
                    c24355BeS.A01.A00.A1i(true);
                }
                i = -2036508997;
                C0DX.A0B(i, iA05);
                return;
            case 96:
                iA05 = C0DX.A05(2132776454);
                C24355BeS c24355BeS2 = (C24355BeS) this.A00;
                if (!c24355BeS2.A03) {
                    c24355BeS2.A01.A00.A1c();
                }
                i = 643020510;
                C0DX.A0B(i, iA05);
                return;
            case 97:
                iA05 = C0DX.A05(2054617456);
                C24597BiM c24597BiM = (C24597BiM) this.A00;
                if (!c24597BiM.A05) {
                    c24597BiM.A01.BvQ();
                }
                i = -643779233;
                C0DX.A0B(i, iA05);
                return;
            case 98:
                iA05 = C0DX.A05(-1291850088);
                C24597BiM c24597BiM2 = (C24597BiM) this.A00;
                if (!c24597BiM2.A05) {
                    c24597BiM2.A01.BvK();
                }
                i = -985933166;
                C0DX.A0B(i, iA05);
                return;
            case 99:
                iA05 = C0DX.A05(366165554);
                C25045Bpa c25045Bpa = (C25045Bpa) this.A00;
                if (!c25045Bpa.A06) {
                    c25045Bpa.A01.A00.A1i(true);
                }
                i = -2068681068;
                C0DX.A0B(i, iA05);
                return;
            case 100:
                iA05 = C0DX.A05(3357032);
                C25045Bpa c25045Bpa2 = (C25045Bpa) this.A00;
                if (!c25045Bpa2.A06) {
                    c25045Bpa2.A01.A00.A1c();
                }
                i = 1207538553;
                C0DX.A0B(i, iA05);
                return;
            case 101:
                iA05 = C0DX.A05(1090454754);
                C25045Bpa c25045Bpa3 = (C25045Bpa) this.A00;
                if (!c25045Bpa3.A06) {
                    c25045Bpa3.A01.A00.A1i(true);
                }
                i = -416721266;
                C0DX.A0B(i, iA05);
                return;
            case 102:
                iA05 = C0DX.A05(-586460021);
                PinReminderConfirmFragment pinReminderConfirmFragment = ((C24809Blm) this.A00).A04.A00;
                boolean z2 = pinReminderConfirmFragment.A04;
                str = "logger";
                C27645CzG c27645CzG = pinReminderConfirmFragment.A02;
                if (!z2) {
                    if (c27645CzG != null) {
                        str3 = "LOW_FRICTION_PIN_REMINDER_FORGOT_PIN_TAP";
                        c27645CzG.A01(str3);
                        Bundle bundleA0G4 = C18N.A0G();
                        bundleA0G4.putString("pr_entrypoint", pinReminderConfirmFragment.A03);
                        if (pinReminderConfirmFragment.A04) {
                        }
                        i = 474137686;
                    }
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                if (c27645CzG != null) {
                    str3 = "HIGH_FRICTION_PIN_REMINDER_FORGOT_PIN_TAP";
                    c27645CzG.A01(str3);
                    Bundle bundleA0G42 = C18N.A0G();
                    bundleA0G42.putString("pr_entrypoint", pinReminderConfirmFragment.A03);
                    if (pinReminderConfirmFragment.A04) {
                        bundleA0G42.putString("RESET_ENTRY_POINT", "LOW_FRICTION_PIN_REMINDER");
                        PinResetEducationFragment pinResetEducationFragment = new PinResetEducationFragment();
                        pinResetEducationFragment.setArguments(bundleA0G42);
                        C0A7 c0a7A0H = AbstractC22353AkE.A0H(pinReminderConfirmFragment);
                        c0a7A0H.A0O(pinResetEducationFragment, R.id._name_removed__res_0x7f0b07af);
                        c0a7A0H.A0X(null);
                        c0a7A0H.A06();
                    } else {
                        bundleA0G42.putString("RESET_ENTRY_POINT", "HIGH_FRICTION_PIN_REMINDER");
                        pinReminderConfirmFragment.A1u(EnumC26000CMu.A0f.key, bundleA0G42);
                    }
                    i = 474137686;
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
                C0DX.A0B(i, iA05);
                return;
            case 103:
                iA05 = C0DX.A05(-410495086);
                PinReminderBottomSheetFragment pinReminderBottomSheetFragment = ((C24200Bbx) this.A00).A01.A00;
                CHG chg16 = MigBottomSheetDialogFragment.A00;
                C27645CzG c27645CzG2 = pinReminderBottomSheetFragment.A00;
                if (c27645CzG2 != null) {
                    c27645CzG2.A01("LOW_FRICTION_INTRO_CONTINUE_TAP");
                    pinReminderBottomSheetFragment.A01 = false;
                    Intent intentA0E3 = C18N.A0E(pinReminderBottomSheetFragment.requireContext(), PinReminderV2Activity.class);
                    intentA0E3.putExtra("is_forgot_pin", false);
                    intentA0E3.putExtra("pr_entrypoint", "bottomsheet");
                    AbstractC22361AkM.A11(intentA0E3, pinReminderBottomSheetFragment);
                    pinReminderBottomSheetFragment.A0z();
                    i = -514902351;
                    C0DX.A0B(i, iA05);
                    return;
                }
                str = "logger";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1 /* 104 */:
                iA05 = C0DX.A05(1338961986);
                PinReminderBottomSheetFragment pinReminderBottomSheetFragment2 = ((C24200Bbx) this.A00).A01.A00;
                CHG chg17 = MigBottomSheetDialogFragment.A00;
                C27645CzG c27645CzG3 = pinReminderBottomSheetFragment2.A00;
                if (c27645CzG3 != null) {
                    c27645CzG3.A01("LOW_FRICTION_INTRO_FORGOT_PIN_TAP");
                    pinReminderBottomSheetFragment2.A01 = false;
                    Intent intentA0E4 = C18N.A0E(pinReminderBottomSheetFragment2.requireContext(), PinReminderV2Activity.class);
                    intentA0E4.putExtra("is_forgot_pin", true);
                    intentA0E4.putExtra("pr_entrypoint", "bottomsheet");
                    intentA0E4.putExtra("RESET_ENTRY_POINT", "LOW_FRICTION_INTRO");
                    AbstractC22361AkM.A11(intentA0E4, pinReminderBottomSheetFragment2);
                    pinReminderBottomSheetFragment2.A0z();
                    i = 546304217;
                    C0DX.A0B(i, iA05);
                    return;
                }
                str = "logger";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 105:
                iA05 = C0DX.A05(650774038);
                PinReminderEducationFragment pinReminderEducationFragment = ((C24201Bby) this.A00).A01.A00;
                C27645CzG c27645CzG4 = pinReminderEducationFragment.A01;
                if (c27645CzG4 != null) {
                    c27645CzG4.A01("HIGH_FRICTION_INTRO_CONTINUE");
                    C462021k c462021k = pinReminderEducationFragment.A00;
                    if (c462021k != null) {
                        c462021k.A01 = false;
                        AbstractC22357AkI.A1K(EnumC26000CMu.A0g, pinReminderEducationFragment);
                        i = -1917465201;
                        C0DX.A0B(i, iA05);
                        return;
                    }
                    str = "pinReminderV2Provider";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                str = "logger";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 106:
                iA05 = C0DX.A05(119779460);
                PinReminderEducationFragment pinReminderEducationFragment2 = ((C24201Bby) this.A00).A01.A00;
                C27645CzG c27645CzG5 = pinReminderEducationFragment2.A01;
                if (c27645CzG5 != null) {
                    c27645CzG5.A01("HIGH_FRICTION_INTRO_FORGOT_PIN");
                    C462021k c462021k2 = pinReminderEducationFragment2.A00;
                    if (c462021k2 != null) {
                        c462021k2.A01 = false;
                        AbstractC22357AkI.A1K(EnumC26000CMu.A0f, pinReminderEducationFragment2);
                        i = -1071670415;
                        C0DX.A0B(i, iA05);
                        return;
                    }
                    str = "pinReminderV2Provider";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                str = "logger";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 107:
                iA05 = C0DX.A05(227028420);
                ((C24495Bgi) this.A00).A03.invoke();
                i = 1434089734;
                C0DX.A0B(i, iA05);
                return;
            case MinidumpReader.MODULE_FULL_SIZE /* 108 */:
                iA05 = C0DX.A05(938062205);
                HsmPinCodeRestoreFragment hsmPinCodeRestoreFragment = ((C24728BkT) this.A00).A03.A00;
                C27376Ctp c27376Ctp = hsmPinCodeRestoreFragment.A04;
                if (c27376Ctp != null) {
                    EZI ezi = new EZI(84);
                    FbUserSession fbUserSession11 = c27376Ctp.A02;
                    ezi.A0A("actor_id", ((FbUserSessionImpl) fbUserSession11).A00);
                    ezi.A0A("caller_family_device_id", "");
                    ezi.A0A("client_mutation_id", "");
                    ezi.A0B("device_ids", C17700kr.A00);
                    try {
                        Object objInvoke = C27666Czb.class.getMethod("create", null).invoke(null, null);
                        C24750yX.A0K(objInvoke, "null cannot be cast to non-null type com.facebook.messaging.encryptedbackups.graphql.EotrPinResetSendNotificationMutation.BuilderForData");
                        DJ1 dj1 = (DJ1) objInvoke;
                        dj1.A01.A01(ezi, "data");
                        C1E6.A0E(C28534DcO.A00(c27376Ctp, 31), AbstractC22360AkL.A0k(fbUserSession11, DJ1.A00(dj1)), C4aJ.A00);
                        C93834aM c93834aM = hsmPinCodeRestoreFragment.A06;
                        if (c93834aM != null) {
                            c93834aM.A01(null, hsmPinCodeRestoreFragment.requireView(), hsmPinCodeRestoreFragment.A1f(), null, AbstractC22354AkF.A0x(hsmPinCodeRestoreFragment, 2132022315), null, 2000);
                            i = -2042351722;
                            C0DX.A0B(i, iA05);
                            return;
                        }
                        str = "migSnackbar";
                    } catch (Exception e2) {
                        if (!(e2 instanceof ClassNotFoundException) && !(e2 instanceof IllegalAccessException) && !(e2 instanceof InstantiationException) && !(e2 instanceof InvocationTargetException) && !(e2 instanceof NoSuchMethodException)) {
                            throw e2;
                        }
                        throw AnonymousClass001.A0U(e2);
                    }
                } else {
                    str = "troubleshootPinResetViewData";
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 109:
                iA05 = C0DX.A05(2142906843);
                HsmPinCodeRestoreFragment hsmPinCodeRestoreFragment2 = ((C24810Bln) this.A00).A04.A00;
                C29054DmG.A04(hsmPinCodeRestoreFragment2, null, LifecycleOwnerKt.getLifecycleScope(hsmPinCodeRestoreFragment2), 45);
                i = -1420552193;
                C0DX.A0B(i, iA05);
                return;
            case 110:
                iA05 = C0DX.A05(227194116);
                DMO dmo = (DMO) ((C25204BsG) this.A00).A04;
                if (3 - dmo.f1250$t == 0) {
                    EbNuxPinSetupFragment ebNuxPinSetupFragment = (EbNuxPinSetupFragment) dmo.A00;
                    if (ebNuxPinSetupFragment.A01 == null) {
                        str = "intentBuilder";
                        C24750yX.A0O(str);
                        throw C0RU.createAndThrow();
                    }
                    AbstractC22358AkJ.A13(Bundle.EMPTY, ebNuxPinSetupFragment.A1b(), ebNuxPinSetupFragment, EnumC26000CMu.A0m.key);
                }
                i = -2145074523;
                C0DX.A0B(i, iA05);
                return;
            case 111:
                iA05 = C0DX.A05(-705634756);
                StorageSettingsEbUpsellFragment storageSettingsEbUpsellFragment = ((C24202Bbz) this.A00).A01.A00;
                C27627Cyt c27627Cyt = storageSettingsEbUpsellFragment.A01;
                if (c27627Cyt == null) {
                    str = "storageManagementSettingsLogger";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                c27627Cyt.A00("STORAGE_SETTINGS_EB_SETUP_NUX_CTA_CLICKED");
                AbstractC165627oS.A0L().A05(storageSettingsEbUpsellFragment);
                C23089Awv c23089Awv = storageSettingsEbUpsellFragment.A00;
                if (c23089Awv != null) {
                    Context contextRequireContext6 = storageSettingsEbUpsellFragment.requireContext();
                    Integer num4 = C0RG.A0N;
                    C24750yX.A0G(num4, 1);
                    Intent intentA0E5 = C18N.A0E(contextRequireContext6, EncryptedBackupsTltvFlowActivity.class);
                    intentA0E5.putExtra("USER_FLOW_ARG", 2 - num4.intValue() != 0 ? "PIN" : "SETUP_BACKUP_SETTING");
                    AbstractC22362AkN.A15(contextRequireContext6, intentA0E5, c23089Awv.A00);
                    AbstractC22359AkK.A1C(storageSettingsEbUpsellFragment);
                    i = 1172693270;
                    C0DX.A0B(i, iA05);
                    return;
                }
                str = "viewModel";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 112:
                iA05 = C0DX.A05(-2010314948);
                AbstractC22352AkD.A1R(this.A00);
                i = 828890993;
                C0DX.A0B(i, iA05);
                return;
            case 113:
                iA05 = C0DX.A05(-1247097796);
                NetworkVerificationAskQRCodeFragment networkVerificationAskQRCodeFragment = ((C24203Bc0) this.A00).A01.A00;
                if (C24750yX.areEqual(networkVerificationAskQRCodeFragment.A00, "inbox_banner")) {
                    NetworkVerificationScanFriendCodeFragment networkVerificationScanFriendCodeFragment = new NetworkVerificationScanFriendCodeFragment();
                    Bundle bundleA0G5 = C18N.A0G();
                    bundleA0G5.putString("entrypoint", "inbox_banner");
                    networkVerificationScanFriendCodeFragment.setArguments(bundleA0G5);
                    C0A7 c0a7A0H2 = AbstractC22353AkE.A0H(networkVerificationAskQRCodeFragment);
                    c0a7A0H2.A0O(networkVerificationScanFriendCodeFragment, R.id._name_removed__res_0x7f0b07af);
                    c0a7A0H2.A0X(null);
                    c0a7A0H2.A06();
                } else {
                    networkVerificationAskQRCodeFragment.A1r();
                    networkVerificationAskQRCodeFragment.A1Y(NL1.A01(EnumC26000CMu.A0U.key, Bundle.EMPTY));
                }
                i = 2096267720;
                C0DX.A0B(i, iA05);
                return;
            case 114:
                iA05 = C0DX.A05(-1179394120);
                NetworkVerificationScanFriendCodeFragment networkVerificationScanFriendCodeFragment2 = ((C24204Bc1) this.A00).A01.A00;
                Context context2 = networkVerificationScanFriendCodeFragment2.getContext();
                if (context2 != null) {
                    FbUserSession fbUserSessionA1b = networkVerificationScanFriendCodeFragment2.A1b();
                    C0X0 c0x0BH4 = networkVerificationScanFriendCodeFragment2.requireActivity().BH4();
                    C24750yX.A0C(c0x0BH4);
                    D0P.A00(context2, c0x0BH4, fbUserSessionA1b, C29688Dwh.A01(networkVerificationScanFriendCodeFragment2, 41));
                }
                i = -727934312;
                C0DX.A0B(i, iA05);
                return;
            case 115:
                iA05 = C0DX.A05(-1635476380);
                AbstractC22353AkE.A1A(((C24205Bc2) this.A00).A01.A00);
                i = 1381314379;
                C0DX.A0B(i, iA05);
                return;
            case 116:
                iA05 = C0DX.A05(737929313);
                NetworkVerificationViewData networkVerificationViewDataA1X = ((C24206Bc3) this.A00).A01.A00.A1X();
                AbstractC22357AkI.A0G(networkVerificationViewDataA1X.A04).A01(networkVerificationViewDataA1X.A02, EnumC25915CJn.A05);
                i = -1793928755;
                C0DX.A0B(i, iA05);
                return;
            case 117:
                iA05 = C0DX.A05(-998410837);
                NetworkVerificationRestoreSuccessConfirmationFragment networkVerificationRestoreSuccessConfirmationFragment = ((C24207Bc4) this.A00).A01.A00;
                Bundle bundleA0G6 = C18N.A0G();
                bundleA0G6.putString("ENTRY_POINT_KEY", EnumC25999CMt.A0J.toString());
                HsmPinCodeSetupFragment hsmPinCodeSetupFragment = new HsmPinCodeSetupFragment();
                hsmPinCodeSetupFragment.setArguments(bundleA0G6);
                networkVerificationRestoreSuccessConfirmationFragment.A1k(hsmPinCodeSetupFragment, "pin setup fragment");
                i = 1233521447;
                C0DX.A0B(i, iA05);
                return;
            case 118:
                iA05 = C0DX.A05(788610145);
                ((C24209Bc6) this.A00).A01.A00.A1v();
                i = 777798034;
                C0DX.A0B(i, iA05);
                return;
            case 119:
                iA05 = C0DX.A05(-1490762106);
                ((C24210Bc7) this.A00).A01.A00.A1v();
                i = -929220912;
                C0DX.A0B(i, iA05);
                return;
            case HucClient.BODY_UPLOAD_TIMEOUT_SECONDS /* 120 */:
                iA05 = C0DX.A05(-615539372);
                ((C24211Bc8) this.A00).A01.A00.A1v();
                i = -1869125843;
                C0DX.A0B(i, iA05);
                return;
            case 121:
                iA05 = C0DX.A05(1938869465);
                AbstractC22352AkD.A1R(this.A00);
                i = -895847923;
                C0DX.A0B(i, iA05);
                return;
            case 122:
                iA05 = C0DX.A05(-2074070925);
                C27371Cte c27371Cte = ((C24359BeW) this.A00).A02.A00;
                int iOrdinal2 = ((CK8) c27371Cte.A02.getValue()).ordinal();
                if (iOrdinal2 == 0) {
                    AbstractC22357AkI.A0T(c27371Cte.A08).A09("SETUP_ADVANCED_SETUP_GOTO_PIN_CODE_SETUP");
                    c22gA0G = AbstractC22357AkI.A0G(c27371Cte.A06);
                    mutableLiveData = c27371Cte.A00;
                    ckg = CKG.A05;
                } else if (iOrdinal2 != 4) {
                    C273418w.A0G(c27371Cte.A09);
                    i = -945966676;
                    C0DX.A0B(i, iA05);
                    return;
                } else {
                    C22F c22fA0U = AbstractC22356AkH.A0U(c27371Cte.A07);
                    AbstractC22354AkF.A1X(C22F.A02(c22fA0U), AbstractC462821t.A00(c22fA0U, C1DM.A5M), true);
                    ((C100514mk) C273418w.A0D(c27371Cte.A05)).A03(true);
                    AbstractC22357AkI.A0T(c27371Cte.A08).A07("SETUP_MORE_OPTIONS_REMIND_ME_LATER");
                    c22gA0G = AbstractC22357AkI.A0G(c27371Cte.A06);
                    mutableLiveData = c27371Cte.A00;
                    ckg = CKG.A06;
                }
                c22gA0G.A00(mutableLiveData, ckg);
                i = -945966676;
                C0DX.A0B(i, iA05);
                return;
            case 123:
                iA05 = C0DX.A05(1956220009);
                ((C24212Bc9) this.A00).A01.A00.A1v();
                i = -498608702;
                C0DX.A0B(i, iA05);
                return;
            case 124:
                iA05 = C0DX.A05(421851719);
                EncryptedBackupsSetupFragment encryptedBackupsSetupFragment = ((C24212Bc9) this.A00).A01.A00;
                encryptedBackupsSetupFragment.A1d().A09("SETUP_INTRO_SCREEN_ADVANCED_OPTIONS_TAP");
                AbstractC22354AkF.A1S(EnumC26000CMu.A0a, encryptedBackupsSetupFragment);
                i = -1571316496;
                C0DX.A0B(i, iA05);
                return;
            case AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS /* 125 */:
                iA05 = C0DX.A05(1840285032);
                ((C24213BcA) this.A00).A01.CG2();
                i = 1204218430;
                C0DX.A0B(i, iA05);
                return;
            case 126:
                iA05 = C0DX.A05(-225854632);
                ((C24214BcB) this.A00).A01.A00.A1v();
                i = -672081470;
                C0DX.A0B(i, iA05);
                return;
            case StringTreeSet.OFFSET_BASE_ENCODING /* 127 */:
                iA05 = C0DX.A05(1617548531);
                ((C24215BcC) this.A00).A01.A00.A1v();
                i = -1185483;
                C0DX.A0B(i, iA05);
                return;
            case 128:
                iA05 = C0DX.A05(1608523993);
                C24497Bgk c24497Bgk = (C24497Bgk) this.A00;
                if (!c24497Bgk.A04) {
                    EbSetupOptOutFragment ebSetupOptOutFragment = c24497Bgk.A01.A00;
                    ebSetupOptOutFragment.A1d().A09("SETUP_ADVANCED_SETUP_LOCAL_STORAGE_SETUP_CONFIRM");
                    ebSetupOptOutFragment.A1m(C29671DwQ.A00(ebSetupOptOutFragment, 41), C29671DwQ.A00(ebSetupOptOutFragment, 42), 2132033571, 2132033570, 2132029544, 2132033569);
                }
                i = -219898981;
                C0DX.A0B(i, iA05);
                return;
            case 129:
                iA05 = C0DX.A05(-1525885752);
                ((C24217BcE) this.A00).A01.A00.A1v();
                i = 1451381726;
                C0DX.A0B(i, iA05);
                return;
            case 130:
                iA05 = C0DX.A05(-1231065141);
                EncryptedBackupsSetupFragment encryptedBackupsSetupFragment2 = ((C24217BcE) this.A00).A01.A00;
                encryptedBackupsSetupFragment2.A1d().A09("SETUP_INTRO_SCREEN_ADVANCED_OPTIONS_TAP");
                AbstractC22354AkF.A1S(EnumC26000CMu.A0a, encryptedBackupsSetupFragment2);
                i = 1874377885;
                C0DX.A0B(i, iA05);
                return;
            case 131:
                iA05 = C0DX.A05(-358927591);
                AbstractC22352AkD.A1R(this.A00);
                i = 1897589551;
                C0DX.A0B(i, iA05);
                return;
            case 132:
                iA05 = C0DX.A05(-213701191);
                C25217BsU c25217BsU = (C25217BsU) this.A00;
                if (!c25217BsU.A06) {
                    C27371Cte c27371Cte2 = c25217BsU.A03.A00;
                    int iOrdinal3 = ((CK8) c27371Cte2.A02.getValue()).ordinal();
                    if (iOrdinal3 == 2) {
                        AbstractC22357AkI.A0T(c27371Cte2.A08).A09("SETUP_ADVANCED_SETUP_GOTO_LOCAL_STORAGE_SETUP");
                        c22gA0G2 = AbstractC22357AkI.A0G(c27371Cte2.A06);
                        mutableLiveData2 = c27371Cte2.A00;
                        ckg2 = CKG.A07;
                    } else if (iOrdinal3 == 1) {
                        AbstractC22357AkI.A0T(c27371Cte2.A08).A09("SETUP_ADVANCED_SETUP_GOTO_GOOGLE_DRIVE_SETUP");
                        c22gA0G2 = AbstractC22357AkI.A0G(c27371Cte2.A06);
                        mutableLiveData2 = c27371Cte2.A00;
                        ckg2 = CKG.A04;
                    } else if (iOrdinal3 == 0) {
                        AbstractC22357AkI.A0T(c27371Cte2.A08).A09("SETUP_ADVANCED_SETUP_GOTO_PIN_CODE_SETUP");
                        c22gA0G2 = AbstractC22357AkI.A0G(c27371Cte2.A06);
                        mutableLiveData2 = c27371Cte2.A00;
                        ckg2 = CKG.A05;
                    } else if (iOrdinal3 != 3) {
                        C273418w.A0G(c27371Cte2.A09);
                    } else {
                        AbstractC22357AkI.A0T(c27371Cte2.A08).A09("SETUP_ADVANCED_SETUP_GOTO_40DIGIT_ACCESS_CODE_SETUP");
                        c22gA0G2 = AbstractC22357AkI.A0G(c27371Cte2.A06);
                        mutableLiveData2 = c27371Cte2.A00;
                        ckg2 = CKG.A03;
                    }
                    c22gA0G2.A00(mutableLiveData2, ckg2);
                }
                i = 77900673;
                C0DX.A0B(i, iA05);
                return;
            case 133:
                iA05 = C0DX.A05(-202546505);
                ((C24218BcF) this.A00).A01.CPx();
                i = -1478389305;
                C0DX.A0B(i, iA05);
                return;
            case 134:
                iA05 = C0DX.A05(-340987641);
                ((C24599BiO) this.A00).A01.CPx();
                i = -394069172;
                C0DX.A0B(i, iA05);
                return;
            case 135:
                iA05 = C0DX.A05(-1308928232);
                ((C24219BcG) this.A00).A01.A00.A1v();
                i = -30175187;
                C0DX.A0B(i, iA05);
                return;
            case 136:
                iA05 = C0DX.A05(-352752935);
                EncryptedBackupsSetupFragment encryptedBackupsSetupFragment3 = ((C24219BcG) this.A00).A01.A00;
                encryptedBackupsSetupFragment3.A1d().A09("SETUP_INTRO_SCREEN_ADVANCED_OPTIONS_TAP");
                AbstractC22354AkF.A1S(EnumC26000CMu.A0a, encryptedBackupsSetupFragment3);
                i = -1926985268;
                C0DX.A0B(i, iA05);
                return;
            case 137:
                iA05 = C0DX.A05(1035854931);
                C24360BeX c24360BeX = (C24360BeX) this.A00;
                if (!c24360BeX.A03) {
                    c24360BeX.A01.BvQ();
                }
                i = -216121397;
                C0DX.A0B(i, iA05);
                return;
            case 138:
                iA05 = C0DX.A05(673756251);
                C24360BeX c24360BeX2 = (C24360BeX) this.A00;
                if (!c24360BeX2.A03) {
                    c24360BeX2.A01.BvK();
                }
                i = -1398577197;
                C0DX.A0B(i, iA05);
                return;
            case 139:
                iA05 = C0DX.A05(-1503644322);
                ((C24220BcH) this.A00).A01.BvQ();
                i = 1636353381;
                C0DX.A0B(i, iA05);
                return;
            case 140:
                iA05 = C0DX.A05(607471471);
                AbstractC22354AkF.A1S(EnumC26000CMu.A0z, ((C24221BcI) this.A00).A01.A00);
                i = -1431609917;
                C0DX.A0B(i, iA05);
                return;
            case 141:
                iA05 = C0DX.A05(312540688);
                C25166BrX c25166BrX = (C25166BrX) this.A00;
                if (!c25166BrX.A04) {
                    c25166BrX.A01.BvQ();
                }
                i = 126693484;
                C0DX.A0B(i, iA05);
                return;
            case 142:
                iA05 = C0DX.A05(1037244585);
                C25166BrX c25166BrX2 = (C25166BrX) this.A00;
                if (!c25166BrX2.A04) {
                    c25166BrX2.A01.BvK();
                }
                i = 1199514936;
                C0DX.A0B(i, iA05);
                return;
            case 143:
                iA05 = C0DX.A05(-1339422133);
                C27134CpQ c27134CpQ = ((C24811Blo) this.A00).A03;
                EbOneTimeCodeRestoreFragment ebOneTimeCodeRestoreFragment = c27134CpQ.A00;
                DMR dmr2 = ebOneTimeCodeRestoreFragment.A00;
                if (dmr2 != null) {
                    ebOneTimeCodeRestoreFragment.A1b();
                    dmr2.A08("OTC_RESTORE_RESEND_CODE_CLICK");
                    c27134CpQ.A01.A05();
                    i = 705412780;
                    C0DX.A0B(i, iA05);
                    return;
                }
                str = "restoreFlowLogger";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 144:
                iA05 = C0DX.A05(-1736012679);
                C27134CpQ c27134CpQ2 = ((C24811Blo) this.A00).A03;
                EbOneTimeCodeRestoreFragment ebOneTimeCodeRestoreFragment2 = c27134CpQ2.A00;
                DMR dmr3 = ebOneTimeCodeRestoreFragment2.A00;
                if (dmr3 != null) {
                    ebOneTimeCodeRestoreFragment2.A1b();
                    dmr3.A08("OTC_RESTORE_VIEW_ALL_DEVICES_CLICK");
                    c27134CpQ2.A01.A06();
                    i = -171785562;
                    C0DX.A0B(i, iA05);
                    return;
                }
                str = "restoreFlowLogger";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 145:
                iA05 = C0DX.A05(1544846950);
                EbConfirmRecoveryCodeFragment ebConfirmRecoveryCodeFragment = ((C24729BkU) this.A00).A03.A00;
                AbstractC22357AkI.A0T(ebConfirmRecoveryCodeFragment.A02).A09("CREATE_PIN_INSTEAD_TAP");
                AbstractC22354AkF.A1S(EnumC26000CMu.A0s, ebConfirmRecoveryCodeFragment);
                i = 46329774;
                C0DX.A0B(i, iA05);
                return;
            case 146:
                iA05 = C0DX.A05(74527651);
                EbRestoreComprehensionBottomSheetFragment ebRestoreComprehensionBottomSheetFragment = ((C24362BeZ) this.A00).A01.A00;
                ebRestoreComprehensionBottomSheetFragment.A01 = false;
                AbstractC22359AkK.A0q().A06().A0B(ebRestoreComprehensionBottomSheetFragment.getContext(), AbstractC26378CcU.A00(ebRestoreComprehensionBottomSheetFragment.requireContext(), EnumC25999CMt.A02, CJR.A03, false, false));
                C27126CpI c27126CpI = (C27126CpI) C273418w.A0D(ebRestoreComprehensionBottomSheetFragment.A02);
                Long l = c27126CpI.A00;
                if (l != null) {
                    long jLongValue3 = l.longValue();
                    C0M4 c0m4 = c27126CpI.A01.A00;
                    AbstractC22355AkG.A0b(c0m4).flowMarkPoint(jLongValue3, "COMPREHENSION_RESTORE_NOW_CTA");
                    AbstractC22355AkG.A0b(c0m4).flowEndSuccess(jLongValue3);
                }
                ebRestoreComprehensionBottomSheetFragment.A0z();
                i = -1928588499;
                C0DX.A0B(i, iA05);
                return;
            case 147:
                iA05 = C0DX.A05(1185199038);
                EbRestoreComprehensionBottomSheetFragment ebRestoreComprehensionBottomSheetFragment2 = ((C24362BeZ) this.A00).A01.A00;
                CHG chg18 = MigBottomSheetDialogFragment.A00;
                C27126CpI c27126CpI2 = (C27126CpI) C273418w.A0D(ebRestoreComprehensionBottomSheetFragment2.A02);
                Long l2 = c27126CpI2.A00;
                if (l2 != null) {
                    AbstractC93744aC.A0O(c27126CpI2.A01).flowMarkPoint(l2.longValue(), "COMPREHENSION_LEARN_MORE_CTA");
                }
                AbstractC22355AkG.A13(ebRestoreComprehensionBottomSheetFragment2.requireContext(), ebRestoreComprehensionBottomSheetFragment2.fbUserSession, AbstractC22359AkK.A0W(), "https://www.facebook.com/help/messenger-app/431055522328649?ref=learn_more");
                i = -1488497535;
                C0DX.A0B(i, iA05);
                return;
            case 148:
                iA05 = C0DX.A05(-1706889943);
                i = -1041671404;
                C0DX.A0B(i, iA05);
                return;
            case 149:
                iA05 = C0DX.A05(-1226168693);
                AbstractC22352AkD.A1R(this.A00);
                i = -29463400;
                C0DX.A0B(i, iA05);
                return;
            case MapboxConstants.ANIMATION_DURATION_SHORT /* 150 */:
                iA05 = C0DX.A05(1793423634);
                C25215BsS c25215BsS = (C25215BsS) this.A00;
                if (!c25215BsS.A05) {
                    C27445CvE c27445CvE = c25215BsS.A01;
                    C19p c19pA0L = AbstractC165627oS.A0L();
                    EbRestoreOptionsFragment ebRestoreOptionsFragment = c27445CvE.A00;
                    FbUserSession fbUserSessionA05 = c19pA0L.A05(ebRestoreOptionsFragment);
                    CZK czk = ebRestoreOptionsFragment.A02;
                    str = "viewData";
                    if (czk != null) {
                        int iOrdinal4 = czk.A00().ordinal();
                        if (iOrdinal4 == 9) {
                            DMR dmr4 = ebRestoreOptionsFragment.A00;
                            if (dmr4 != null) {
                                dmr4.A08("RESTORE_SKIP_CONFIRMATION_ALERT_SHOW");
                                ebRestoreOptionsFragment.A1h();
                                C23061AwO c23061AwOA0U = AbstractC22363AkO.A0U(ebRestoreOptionsFragment);
                                DDE.A01(c23061AwOA0U, fbUserSessionA05, ebRestoreOptionsFragment, 20, 2132022134);
                                c23061AwOA0U.A0B(new DDE(fbUserSessionA05, ebRestoreOptionsFragment, 21), 2132031742);
                                c23061AwOA0U.A03();
                            }
                            str = "restoreFlowLogger";
                        } else if (iOrdinal4 != 31) {
                            CZK czk2 = ebRestoreOptionsFragment.A02;
                            if (czk2 != null) {
                                czk2.A02();
                                CZK czk3 = ebRestoreOptionsFragment.A02;
                                if (czk3 != null) {
                                    EbRestoreOptionsFragment.A07(ebRestoreOptionsFragment, czk3.A00().key);
                                }
                            }
                        } else {
                            C22448Alo.A02(ebRestoreOptionsFragment, AbstractC93754aD.A10(), 37);
                        }
                    }
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                i = 1104085580;
                C0DX.A0B(i, iA05);
                return;
            case 151:
                iA05 = C0DX.A05(242238076);
                C24812Blp c24812Blp = (C24812Blp) this.A00;
                C27135CpR c27135CpR = c24812Blp.A03;
                AbstractC26031CPa abstractC26031CPa = c24812Blp.A04;
                EbRestoreRecoveryCodeFragment ebRestoreRecoveryCodeFragment = c27135CpR.A01;
                C26142CTt c26142CTt = ebRestoreRecoveryCodeFragment.A04;
                str = "viewData";
                if (c26142CTt != null) {
                    AbstractC22356AkH.A0T(c26142CTt.A02).A08("RESTORE_ENTER_RECOVERY_CODE_SCREEN_ACTION_DONT_HAVE_RC");
                    CPZ cpzA02 = abstractC26031CPa != null ? ((C27850D9t) ebRestoreRecoveryCodeFragment.A06.getValue()).A02(abstractC26031CPa, false) : null;
                    if (!(cpzA02 instanceof C25676C3j)) {
                        if (cpzA02 instanceof C25677C3k) {
                            C26142CTt c26142CTt2 = ebRestoreRecoveryCodeFragment.A04;
                            if (c26142CTt2 != null) {
                                AbstractC22356AkH.A0T(c26142CTt2.A02).A08("RESTORE_OPEN_HELP_CENTER");
                                GTB gtb = ebRestoreRecoveryCodeFragment.A01;
                                if (gtb == null) {
                                    str = "messengerBrowserLauncher";
                                } else {
                                    gtb.A0B(ebRestoreRecoveryCodeFragment.requireContext(), ((C25677C3k) cpzA02).A00, c27135CpR.A00);
                                }
                            }
                        } else if (((EncryptedBackupsBaseFragment) ebRestoreRecoveryCodeFragment).A04 == null) {
                            str = "squeak";
                        }
                        C0DX.A0B(i, iA05);
                        return;
                    }
                    Intent intentA02 = ebRestoreRecoveryCodeFragment.A1r().A02(ebRestoreRecoveryCodeFragment.A1a(), c27135CpR.A00, ebRestoreRecoveryCodeFragment, ((C25676C3j) cpzA02).A00.key, ebRestoreRecoveryCodeFragment.A1n());
                    if (intentA02 != null) {
                        ebRestoreRecoveryCodeFragment.A1Y(intentA02);
                    }
                    i = 1660724177;
                    C0DX.A0B(i, iA05);
                    return;
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 152:
                iA05 = C0DX.A05(-173909631);
                EncryptedBackupsHsmPinDisabledFragment encryptedBackupsHsmPinDisabledFragment = ((C24224BcL) this.A00).A00.A00;
                C27279Crs c27279Crs = encryptedBackupsHsmPinDisabledFragment.A01;
                if (c27279Crs != null) {
                    AbstractC22356AkH.A0T(c27279Crs.A02).A08("PIN_BLOCKED_USE_OTC_CLICK");
                    AbstractC22352AkD.A1M(EnumC26000CMu.A0o, encryptedBackupsHsmPinDisabledFragment);
                    i = 873885602;
                    C0DX.A0B(i, iA05);
                    return;
                }
                str = "hsmPinDisabledViewData";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 153:
                iA05 = C0DX.A05(1029410397);
                EncryptedBackupsHsmPinDisabledFragment encryptedBackupsHsmPinDisabledFragment2 = ((C24224BcL) this.A00).A00.A00;
                C27279Crs c27279Crs2 = encryptedBackupsHsmPinDisabledFragment2.A01;
                if (c27279Crs2 != null) {
                    AbstractC22356AkH.A0T(c27279Crs2.A02).A08("PIN_BLOCKED_CREATE_NEW_BACKUP_CLICK");
                    AbstractC22352AkD.A1M(EnumC26000CMu.A0w, encryptedBackupsHsmPinDisabledFragment2);
                    i = -927328843;
                    C0DX.A0B(i, iA05);
                    return;
                }
                str = "hsmPinDisabledViewData";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 154:
                iA05 = C0DX.A05(1911636078);
                EncryptedBackupsHsmPinTryAgainFragment encryptedBackupsHsmPinTryAgainFragment = ((C24602BiR) this.A00).A03.A00;
                CTM ctm = encryptedBackupsHsmPinTryAgainFragment.A00;
                if (ctm != null) {
                    AbstractC22356AkH.A0T(ctm.A02).A08("PIN_LOCKED_USE_OTC_CLICK");
                    AbstractC22352AkD.A1M(EnumC26000CMu.A0o, encryptedBackupsHsmPinTryAgainFragment);
                    i = -294179128;
                    C0DX.A0B(i, iA05);
                    return;
                }
                str = "hsmPinTryAgainViewData";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 155:
                iA05 = C0DX.A05(276157273);
                EncryptedBackupsHsmPinTryAgainFragment encryptedBackupsHsmPinTryAgainFragment2 = ((C24602BiR) this.A00).A03.A00;
                CTM ctm2 = encryptedBackupsHsmPinTryAgainFragment2.A00;
                if (ctm2 != null) {
                    AbstractC22356AkH.A0T(ctm2.A02).A08("PIN_LOCKED_CREATE_NEW_BACKUP_CLICK");
                    AbstractC22352AkD.A1M(EnumC26000CMu.A0w, encryptedBackupsHsmPinTryAgainFragment2);
                    i = -345942840;
                    C0DX.A0B(i, iA05);
                    return;
                }
                str = "hsmPinTryAgainViewData";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 156:
                iA05 = C0DX.A05(557914495);
                EncryptedBackupsGdriveRestoreFailureFragment encryptedBackupsGdriveRestoreFailureFragment = ((C24498Bgl) this.A00).A00.A00;
                CTu cTu = encryptedBackupsGdriveRestoreFailureFragment.A03;
                if (cTu != null) {
                    AbstractC22352AkD.A1M((C18O.A1Y(AbstractC22357AkI.A0U(cTu.A02).A00(), true) && AbstractC22357AkI.A0V(cTu.A01).A0C()) ? EnumC26000CMu.A0o : EnumC26000CMu.A0w, encryptedBackupsGdriveRestoreFailureFragment);
                    i = 722422793;
                    C0DX.A0B(i, iA05);
                    return;
                }
                str = "viewData";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 157:
                iA05 = C0DX.A05(-273916284);
                EncryptedBackupsGdriveRestoreFailureFragment encryptedBackupsGdriveRestoreFailureFragment2 = ((C24498Bgl) this.A00).A00.A00;
                AbstractC22353AkE.A0a(encryptedBackupsGdriveRestoreFailureFragment2).A08("RESTORE_TROUBLESHOOTING_3P_TRY_AGAIN_CLICK");
                EncryptedBackupsGdriveRestoreFailureFragment.A08(encryptedBackupsGdriveRestoreFailureFragment2, true);
                i = 1878600226;
                C0DX.A0B(i, iA05);
                return;
            case 158:
                iA05 = C0DX.A05(-1853474496);
                EncryptedBackupsGdriveRestoreFailureFragment encryptedBackupsGdriveRestoreFailureFragment3 = ((C24498Bgl) this.A00).A00.A00;
                CTu cTu2 = encryptedBackupsGdriveRestoreFailureFragment3.A03;
                if (cTu2 != null) {
                    cTu2.A03 = true;
                    encryptedBackupsGdriveRestoreFailureFragment3.A1g();
                    Intent intentA08 = AnonymousClass001.A08("android.settings.ADD_ACCOUNT_SETTINGS");
                    AbstractC22353AkE.A0a(encryptedBackupsGdriveRestoreFailureFragment3).A08("RESTORE_TROUBLESHOOTING_3P_DEVICE_SETTINGS_CLICK");
                    Context context3 = encryptedBackupsGdriveRestoreFailureFragment3.getContext();
                    if (context3 != null) {
                        C06I c06i = encryptedBackupsGdriveRestoreFailureFragment3.A04;
                        if (c06i != null) {
                            c06i.A03().A0B(context3, intentA08);
                        } else {
                            str = "secureContextHelper";
                        }
                    }
                    i = -1997145074;
                    C0DX.A0B(i, iA05);
                    return;
                }
                str = "viewData";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 159:
                iA05 = C0DX.A05(918288344);
                EncryptedBackupsHsmPinResetYourPinFragment encryptedBackupsHsmPinResetYourPinFragment = ((C24363Bea) this.A00).A02.A00;
                CSX csx = encryptedBackupsHsmPinResetYourPinFragment.A00;
                if (csx != null) {
                    AbstractC22356AkH.A0T(csx.A01).A08("RESTORE_BACKUP_RESET_PIN_ENTER_NEW_PIN_BUTTON_CLICK");
                    AbstractC22353AkE.A1A(encryptedBackupsHsmPinResetYourPinFragment);
                    i = -2095886197;
                    C0DX.A0B(i, iA05);
                    return;
                }
                str = "pinResetYourPinViewData";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 160:
                iA05 = C0DX.A05(-2043102600);
                EncryptedBackupsHsmPinResetYourPinFragment encryptedBackupsHsmPinResetYourPinFragment2 = ((C24363Bea) this.A00).A02.A00;
                CSX csx2 = encryptedBackupsHsmPinResetYourPinFragment2.A00;
                if (csx2 != null) {
                    AbstractC22356AkH.A0T(csx2.A01).A08("RESTORE_BACKUP_RESET_PIN_CANT_RESET_PIN_BUTTON_CLICK");
                    encryptedBackupsHsmPinResetYourPinFragment2.A1t(encryptedBackupsHsmPinResetYourPinFragment2.A1a(), EnumC26000CMu.A08);
                    i = -2108788179;
                    C0DX.A0B(i, iA05);
                    return;
                }
                str = "pinResetYourPinViewData";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 161:
                iA05 = C0DX.A05(-2058174790);
                EncryptedBackupsOtcFirstGreetingFragment encryptedBackupsOtcFirstGreetingFragment = ((C24603BiS) this.A00).A01.A00;
                CV2 cv2 = encryptedBackupsOtcFirstGreetingFragment.A00;
                if (cv2 != null) {
                    AbstractC22356AkH.A0T(cv2.A03).A08("OTC_RESTORE_INTRO_SCREEN_PRIMARY_ACTION");
                    EnumC26000CMu enumC26000CMu = EnumC26000CMu.A0o;
                    FbUserSession fbUserSessionA1b2 = encryptedBackupsOtcFirstGreetingFragment.A1b();
                    String str13 = enumC26000CMu.key;
                    encryptedBackupsOtcFirstGreetingFragment.A1r();
                    Intent intentA00 = AbstractC26397Cco.A00(fbUserSessionA1b2, encryptedBackupsOtcFirstGreetingFragment, str13);
                    if (intentA00 != null) {
                        encryptedBackupsOtcFirstGreetingFragment.A1Y(intentA00);
                    }
                    i = 464245161;
                    C0DX.A0B(i, iA05);
                    return;
                }
                str = "viewData";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 162:
                iA05 = C0DX.A05(-434627454);
                EncryptedBackupsOtcFirstGreetingFragment encryptedBackupsOtcFirstGreetingFragment2 = ((C24603BiS) this.A00).A01.A00;
                CV2 cv22 = encryptedBackupsOtcFirstGreetingFragment2.A00;
                str = "viewData";
                if (cv22 != null) {
                    AbstractC22356AkH.A0T(cv22.A03).A08("OTC_RESTORE_INTRO_SCREEN_SECONDARY_ACTION");
                    CV2 cv23 = encryptedBackupsOtcFirstGreetingFragment2.A00;
                    if (cv23 != null) {
                        if (cv23.A05.getValue() == EnumC22467Am7.A07) {
                            EnumC26000CMu enumC26000CMu2 = EnumC26000CMu.A0l;
                            FbUserSession fbUserSessionA1b3 = encryptedBackupsOtcFirstGreetingFragment2.A1b();
                            String str14 = enumC26000CMu2.key;
                            encryptedBackupsOtcFirstGreetingFragment2.A1r();
                            Intent intentA002 = AbstractC26397Cco.A00(fbUserSessionA1b3, encryptedBackupsOtcFirstGreetingFragment2, str14);
                            if (intentA002 != null) {
                                encryptedBackupsOtcFirstGreetingFragment2.A1Y(intentA002);
                            }
                        } else {
                            GTB gtb2 = ((EncryptedBackupsBaseFragment) encryptedBackupsOtcFirstGreetingFragment2).A00;
                            if (gtb2 != null) {
                                AbstractC22355AkG.A13(encryptedBackupsOtcFirstGreetingFragment2.requireContext(), encryptedBackupsOtcFirstGreetingFragment2.A1b(), gtb2, "https://www.facebook.com/help/messenger-app/431055522328649?ref=learn_more");
                            } else {
                                str = "mMessengerBrowserLauncher";
                            }
                        }
                        i = 762740005;
                        C0DX.A0B(i, iA05);
                        return;
                    }
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 163:
                iA05 = C0DX.A05(-1028912464);
                EncryptedBackupsOtherStepsToRestoreFragment encryptedBackupsOtherStepsToRestoreFragment = ((C24604BiT) this.A00).A02.A00;
                CSW csw = encryptedBackupsOtherStepsToRestoreFragment.A00;
                if (csw == null) {
                    str = "otherStepsToRestoreViewData";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                AbstractC22356AkH.A0T(csw.A01).A02(csw.A00, "RESTORE_END_OF_THE_ROAD_ACTION_END_FLOW");
                encryptedBackupsOtherStepsToRestoreFragment.A1t(encryptedBackupsOtherStepsToRestoreFragment.A1a(), EnumC26000CMu.A0F);
                i = -675698428;
                C0DX.A0B(i, iA05);
                return;
            case 164:
                iA05 = C0DX.A05(-1794149121);
                EndOfTheRoadBackupResetFragment endOfTheRoadBackupResetFragment = ((C24225BcM) this.A00).A01.A00;
                C26167CVp c26167CVp = endOfTheRoadBackupResetFragment.A00;
                if (c26167CVp != null) {
                    AbstractC22356AkH.A0T(c26167CVp.A07).A02(c26167CVp.A01, "RESTORE_END_OF_ROAD_TROUBLESHOOTING_GO_TO_CHATS_CLICK");
                    AbstractC22352AkD.A1M(EnumC26000CMu.A07, endOfTheRoadBackupResetFragment);
                    if (!endOfTheRoadBackupResetFragment.A1n()) {
                        if (endOfTheRoadBackupResetFragment.A01 == null) {
                            str = "deepLinkLauncher";
                        } else {
                            endOfTheRoadBackupResetFragment.A1b();
                            D0U.A00(endOfTheRoadBackupResetFragment.requireContext(), "fb-messenger-secure://encrypted_backup");
                        }
                    }
                    i = -389073787;
                    C0DX.A0B(i, iA05);
                    return;
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            default:
                iA05 = C0DX.A05(1568346000);
                EndOfTheRoadBackupResetFragment endOfTheRoadBackupResetFragment2 = ((C24225BcM) this.A00).A01.A00;
                C26167CVp c26167CVp2 = endOfTheRoadBackupResetFragment2.A00;
                if (c26167CVp2 != null) {
                    AbstractC22356AkH.A0T(c26167CVp2.A07).A02(c26167CVp2.A01, "RESTORE_END_OF_ROAD_TROUBLESHOOTING_VISIT_SETTINGS_CLICK");
                    AbstractC22352AkD.A1M(EnumC26000CMu.A07, endOfTheRoadBackupResetFragment2);
                    str = "deepLinkLauncher";
                    if (endOfTheRoadBackupResetFragment2.A1n()) {
                        if (endOfTheRoadBackupResetFragment2.A01 != null) {
                            endOfTheRoadBackupResetFragment2.A1b();
                            contextRequireContext = endOfTheRoadBackupResetFragment2.requireContext();
                            str4 = "fb-messenger-secure://encrypted_backup/settings?source=END_OF_ROAD_NUX";
                            D0U.A00(contextRequireContext, str4);
                        }
                    } else if (endOfTheRoadBackupResetFragment2.A1a().getBoolean("is_from_deep_link")) {
                        if (endOfTheRoadBackupResetFragment2.A01 != null) {
                            endOfTheRoadBackupResetFragment2.A1b();
                            contextRequireContext = endOfTheRoadBackupResetFragment2.requireContext();
                            str4 = "fb-messenger-secure://encrypted_backup/settings?source=END_OF_ROAD_SETTINGS";
                            D0U.A00(contextRequireContext, str4);
                        }
                    }
                    i = -812404856;
                    C0DX.A0B(i, iA05);
                    return;
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
        }
    }

    public DFG(Object obj, int i) {
        this.f1187$t = i;
        this.A00 = obj;
    }
}
