package p000X;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.Editable;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.facebook.acra.util.minidump.MinidumpReader;
import com.facebook.advancedcryptotransport.model.PeerDevice;
import com.facebook.auth.login.p006ui.AuthFragmentLogoViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.litho.LithoView;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.messaging.aibot.botpicker.ugcbot.creation.viewmodels.AiBotCreationViewModel;
import com.facebook.messaging.aibot.memu.fragment.MemuSettingFragment;
import com.facebook.messaging.communitymessaging.adminactions.logging.AdminActionsLoggingExtras;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.communitymessaging.categorycreation.CreateOrRenameCategoryDialogFragment;
import com.facebook.messaging.communitymessaging.communitycreation.communitycreationmodel.CommunityCreationState;
import com.facebook.messaging.communitymessaging.communitynickname.SetCommunityNicknameDialogFragment;
import com.facebook.messaging.communitymessaging.communityprofile.CommunityEditingProfileFragment;
import com.facebook.messaging.communitymessaging.model.Community;
import com.facebook.messaging.communitymessaging.model.CommunityCreationStatus;
import com.facebook.messaging.communitymessaging.plugins.memberactions.addmoderatormenuitem.AddModeratorMenuItemImplementation;
import com.facebook.messaging.communitymessaging.plugins.memberactions.canceladmininvitemenuitem.CancelAdminInviteMenuItemImplementation;
import com.facebook.messaging.communitymessaging.plugins.memberactions.cancelmoderatorinvitemenuitem.CancelModeratorInviteMenuItemImplementation;
import com.facebook.messaging.communitymessaging.plugins.memberactions.promotemembertoadminmenuitem.PromoteMemberToAdminMenuItemImplementation;
import com.facebook.messaging.communitymessaging.plugins.memberactions.removeadminmenuitem.RemoveAdminMenuItemImplementation;
import com.facebook.messaging.communitymessaging.plugins.memberactions.removemoderatormenuitem.RemoveModeratorMenuItemImplementation;
import com.facebook.messaging.customthreads.threadsettings.picker.customtheme.fragment.GeneratedThemeCreationFragment;
import com.facebook.messaging.data.viewdata.threadsettings.magicwords.MagicWordsViewData;
import com.facebook.messaging.encryptedbackups.basefragment.BaseFragment;
import com.facebook.messaging.encryptedbackups.gdrive.fragment.GDriveSetupRestoreFragment;
import com.facebook.messaging.encryptedbackups.gdrive.viewdata.GoogleDriveViewData;
import com.facebook.messaging.encryptedbackups.hsm.p043ui.fragment.HsmPinCodeRestoreFragment;
import com.facebook.messaging.encryptedbackups.hsm.reminderv2.fragment.PinReminderConfirmFragment;
import com.facebook.messaging.encryptedbackups.hsm.reminderv2.fragment.PinReminderSetupFragment;
import com.facebook.messaging.encryptedbackups.nux.fragment.EbNewUserOnboardingOptOutSettingFragment;
import com.facebook.messaging.encryptedbackups.nux.fragment.EncryptedBackupsBaseFragment;
import com.facebook.messaging.encryptedbackups.onetimecode.generateflow.EbOneTimeCodeGenerateFlowViewData;
import com.facebook.messaging.encryptedbackups.onetimecode.restoreflow.viewmodel.EbOneTimeCodeRestoreViewModel;
import com.facebook.messaging.encryptedbackups.passkey.p046ui.setup.EbPasskeySetupFragment;
import com.facebook.messaging.encryptedbackups.recoverycodemigration.fragment.EbConfirmRecoveryCodeFragment;
import com.facebook.messaging.encryptedbackups.restoreflow.fragment.EncryptedBackupsGDriveRestoreFragment;
import com.facebook.messaging.encryptedbackups.restoreflow.fragment.EncryptedBackupsHsmPinCodeRestoreFragment;
import com.facebook.messaging.encryptedbackups.restoreflow.fragment.EncryptedBackupsOtcFirstGreetingFragment;
import com.facebook.messaging.history.DeletionFlowFragment;
import com.facebook.messaging.integrity.frx.messagepicker.MessagePickerFragment;
import com.facebook.messaging.internalprefs.presence.StatusInjectDialogFragment;
import com.facebook.messaging.media.mediapicker.dialog.params.CropImageParams;
import com.facebook.messaging.media.mediapicker.dialog.params.PickMediaDialogParams;
import com.facebook.messaging.messengerprefs.advancedcrypto.activesessions.ActiveSessionsDetailMenuFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.profile.bottomsheet.dialog.UnfriendBottomSheetDialogFragment;
import com.facebook.messaging.publicchats.prompts.PromptResponsesThreeDotMenusBottomSheetFragment;
import com.facebook.messaging.qrcode.fragments.bottomsheetfragment.QrCodeBottomSheetFragment;
import com.facebook.messaging.qrcode.fragments.fullscreenfragment.QrCodeFragment;
import com.facebook.messaging.quicksnap.creation.audience.p061ui.fragment.MsgrQuicksnapAudiencePickerFragment;
import com.facebook.messaging.quicksnap.data.model.MsgrQuicksnapAudienceList;
import com.facebook.messaging.storagemanagement.mediamanager.fragment.FullScreenMediaViewFragment;
import com.facebook.messaging.storagemanagement.mediamanager.model.MediaItem;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.presence.note.music.musicpicker.model.MusicData;
import com.facebook.presence.note.p096ui.consumption.prompts.C0219xd925b5e7;
import com.facebook.presence.note.p096ui.creation.NotesCreationFragment;
import com.facebook.presence.note.settings.model.NotesAudienceControlType;
import com.facebook.privacy.e2ee.EncryptedBlob;
import com.facebook.smartcapture.logging.C0251MC;
import com.facebook.tigon.tigonhuc.HucClient;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;
import com.facebook.xapp.messaging.publicchats.prompt.model.PromptArgs;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.SingletonImmutableSet;
import com.mapbox.mapboxsdk.C0424R;
import com.mapbox.mapboxsdk.style.layers.Property;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* loaded from: classes6.dex */
public final class DDF implements DialogInterface.OnClickListener {

    /* renamed from: $t */
    public final int f1159$t;
    public final Object A00;

    public DDF(Object obj, int i) {
        this.f1159$t = i;
        this.A00 = obj;
    }

    public static void A00(HT8 ht8, CharSequence charSequence, Object obj, int i) {
        ht8.A0E(new DDF(obj, i), charSequence);
    }

    @NeverInline
    public static void A01(HT8 ht8, CharSequence charSequence, Object obj, int i) {
        ht8.A0G(new DDF(obj, i), charSequence);
    }

    @NeverInline
    public static void A02(HT8 ht8, Object obj, int i, int i2) {
        ht8.A0B(new DDF(obj, i), i2);
        ht8.A0L().show();
    }

    @NeverInline
    public static void A03(HT8 ht8, Object obj, int i, int i2) {
        ht8.A0B(new DDF(obj, i), i2);
    }

    @NeverInline
    public static void A04(HT8 ht8, Object obj, int i, int i2) {
        ht8.A0D(new DDF(obj, i), i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:1016:0x0615  */
    /* JADX WARN: Removed duplicated region for block: B:1077:0x0796  */
    /* JADX WARN: Removed duplicated region for block: B:1372:0x10a8  */
    /* JADX WARN: Removed duplicated region for block: B:1443:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:1458:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:782:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:867:0x0354  */
    /* JADX WARN: Removed duplicated region for block: B:883:0x039f  */
    /* JADX WARN: Type inference failed for: r13v16, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r14v17, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r4v50, types: [androidx.fragment.app.Fragment, com.facebook.base.fragment.AbstractNavigableFragment, com.facebook.messaging.encryptedbackups.basefragment.BaseFragment, com.facebook.messaging.encryptedbackups.hsm.ui.fragment.HsmPinCodeRestoreFragment, com.facebook.messaging.encryptedbackups.restoreflow.fragment.EncryptedBackupsHsmPinCodeRestoreFragment] */
    /* JADX WARN: Type inference failed for: r4v51, types: [com.facebook.base.fragment.AbstractNavigableFragment] */
    /* JADX WARN: Type inference failed for: r4v52 */
    /* JADX WARN: Type inference failed for: r4v54, types: [com.facebook.base.fragment.AbstractNavigableFragment, com.facebook.messaging.encryptedbackups.basefragment.BaseFragment, com.facebook.messaging.encryptedbackups.nux.fragment.EncryptedBackupsBaseFragment, com.facebook.messaging.encryptedbackups.restoreflow.fragment.EncryptedBackupsOtcFirstGreetingFragment] */
    /* JADX WARN: Type inference failed for: r4v55, types: [X.Pj8] */
    /* JADX WARN: Type inference failed for: r4v76 */
    /* JADX WARN: Type inference failed for: r4v77 */
    /* JADX WARN: Type inference failed for: r5v37, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v31, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v36, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v28, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v19, types: [java.lang.String] */
    @Override // android.content.DialogInterface.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(DialogInterface dialogInterface, int i) throws Resources.NotFoundException, NumberFormatException {
        Function0 function0;
        C62112rg c62112rgA0A;
        E9I e9i;
        CXX cxx;
        FKM fkm;
        String str;
        String str2;
        C22724AqU c22724AqUA0S;
        CommunityMessagingLoggerModel communityMessagingLoggerModel;
        AdminActionsLoggingExtras adminActionsLoggingExtrasA0R;
        AdminActionsLoggingExtras adminActionsLoggingExtrasA0R2;
        AdminActionsLoggingExtras adminActionsLoggingExtrasA0R3;
        AdminActionsLoggingExtras adminActionsLoggingExtrasA0R4;
        AdminActionsLoggingExtras adminActionsLoggingExtrasA0R5;
        AdminActionsLoggingExtras adminActionsLoggingExtrasA0R6;
        Editable text;
        DMR dmrA0a;
        C27481Cvq c27481Cvq;
        Object obj;
        LiveData liveData;
        BSf bSf;
        String str3;
        CO8 co8;
        String str4;
        String str5;
        Long l;
        Long l2;
        C0WF c0wf;
        BQF bqf;
        Activity activity;
        String str6;
        String str7;
        String str8;
        ?? r4;
        Intent intentA01;
        AbstractC27651CzM abstractC27651CzM;
        boolean z;
        C27606CyT c27606CyT;
        String str9;
        String str10;
        C81443qI c81443qI;
        int i2;
        int i3;
        switch (this.f1159$t) {
            case 1:
                C24750yX.A0G(dialogInterface, 0);
                B5Y.A02((B5Y) this.A00);
                dialogInterface.dismiss();
                return;
            case 2:
                C24750yX.A0G(dialogInterface, 0);
                D3J d3j = ((B5Y) this.A00).A0C;
                InterfaceC50405ORe interfaceC50405ORe = d3j.A00;
                if (interfaceC50405ORe != null) {
                    d3j.A02.A00.AE0(interfaceC50405ORe);
                }
                AbstractC22356AkH.A1W(d3j.A01);
                dialogInterface.dismiss();
                return;
            case 3:
                abstractC27651CzM = ((B5S) this.A00).A01;
                if (abstractC27651CzM == null) {
                    return;
                }
                abstractC27651CzM.A0A();
                return;
            case 4:
                C28420DaC c28420DaC = (C28420DaC) this.A00;
                C23103AxA.A01((C23103AxA) c28420DaC.A0A.getValue(), "IS_PARODY_AND_ACKNOWLEDGED");
                C5TO c5to = ((C23103AxA) c28420DaC.A0A.getValue()).A05;
                if (c5to == null || (l = c5to.A04) == null) {
                    return;
                }
                long jLongValue = l.longValue();
                C56332fO c56332fOA01 = DA3.A01(AbstractC22358AkJ.A0X(c28420DaC.A07));
                if (C0JZ.A00(c56332fOA01)) {
                    AbstractC22362AkN.A1E(c56332fOA01, "creation_parody_confirm_button_clicked", jLongValue);
                    return;
                }
                return;
            case 5:
                C28420DaC c28420DaC2 = (C28420DaC) this.A00;
                C23103AxA.A01((C23103AxA) c28420DaC2.A0A.getValue(), "NOT_ELIGIBLE_FOR_PARODY");
                C5TO c5to2 = ((C23103AxA) c28420DaC2.A0A.getValue()).A05;
                if (c5to2 == null || (l2 = c5to2.A04) == null) {
                    return;
                }
                long jLongValue2 = l2.longValue();
                C56332fO c56332fOA012 = DA3.A01(AbstractC22358AkJ.A0X(c28420DaC2.A07));
                if (C0JZ.A00(c56332fOA012)) {
                    AbstractC22362AkN.A1E(c56332fOA012, "creation_parody_cancel_button_clicked", jLongValue2);
                    return;
                }
                return;
            case 6:
                C0C c0c = (C0C) this.A00;
                DA3 da3A0X = AbstractC22358AkJ.A0X(c0c.A06);
                AiBotCreationViewModel aiBotCreationViewModel = c0c.A0A;
                String str11 = (aiBotCreationViewModel == null || (c0wf = aiBotCreationViewModel.A0b) == null || (bqf = (BQF) c0wf.getValue()) == null) ? null : bqf.A06;
                C56332fO c56332fOA013 = DA3.A01(da3A0X);
                if (C0JZ.A00(c56332fOA013)) {
                    AbstractC22356AkH.A18(c56332fOA013, AbstractC22361AkM.A0k(c56332fOA013, "settings_main_screen_delete_ai_confirmation_dialog_delete_clicked", str11));
                }
                if (aiBotCreationViewModel != null) {
                    aiBotCreationViewModel.A0I();
                    return;
                }
                return;
            case 7:
                AbstractC22357AkI.A18(dialogInterface);
                C0C c0c2 = (C0C) this.A00;
                AiBotCreationViewModel aiBotCreationViewModel2 = c0c2.A0A;
                if (aiBotCreationViewModel2 != null) {
                    aiBotCreationViewModel2.A0J();
                }
                Context context = c0c2.A00;
                if (context instanceof Activity) {
                    activity = (Activity) context;
                    if (activity == null) {
                        activity.finish();
                        return;
                    }
                    return;
                }
                return;
            case 8:
                C24750yX.A0G(dialogInterface, 0);
                function0 = (Function0) this.A00;
                function0.invoke();
                dialogInterface.dismiss();
                return;
            case 9:
                AbstractC22357AkI.A18(dialogInterface);
                C0C c0c3 = (C0C) this.A00;
                AiBotCreationViewModel aiBotCreationViewModel3 = c0c3.A0A;
                if (aiBotCreationViewModel3 != null) {
                    aiBotCreationViewModel3.A0J();
                }
                C56332fO c56332fOA08 = AbstractC27651CzM.A08(c0c3);
                if (C0JZ.A00(c56332fOA08)) {
                    AbstractC22352AkD.A1B(c56332fOA08, "enhanced_creation_drafts_alert_start_over_clicked");
                    c56332fOA08.Beo();
                    return;
                }
                return;
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 20:
            case 21:
            case 55:
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
            case 57:
            case 58:
            case 66:
            case 95:
            case 96:
            case 97:
            case 98:
            case 139:
            default:
                AbstractC22352AkD.A1R(this.A00);
                return;
            case 15:
                abstractC27651CzM = ((B5G) this.A00).A01;
                if (abstractC27651CzM == null) {
                    throw AnonymousClass001.A0O();
                }
                abstractC27651CzM.A0A();
                return;
            case 16:
                InterfaceC875145m interfaceC875145m = ((C23357B5d) this.A00).A00;
                if (interfaceC875145m != null) {
                    interfaceC875145m.Coh(C23357B5d.__redex_internal_original_name);
                    return;
                } else {
                    str6 = "contentViewManager";
                    C24750yX.A0O(str6);
                    throw C0RU.createAndThrow();
                }
            case 17:
                ((C24803Blg) this.A00).A04.invoke();
                return;
            case 18:
                C24750yX.A0G(dialogInterface, 0);
                MemuSettingFragment memuSettingFragment = (MemuSettingFragment) this.A00;
                ViewModel viewModelA0J = AbstractC22353AkE.A0J(memuSettingFragment.A09);
                AbstractC42681u7.A02(null, AbstractC22353AkE.A14(), new C22438Alc(viewModelA0J, null, 5, false), ViewModelKt.getViewModelScope(viewModelA0J), 2);
                C27799D4w c27799D4w = (C27799D4w) memuSettingFragment.A08.getValue();
                memuSettingFragment.A07.getValue();
                String str12 = memuSettingFragment.A01;
                c62112rgA0A = C18O.A0A(C273418w.A03(c27799D4w.A01), "gen_ai_ify_fb_events");
                if (c62112rgA0A.isSampled()) {
                    c62112rgA0A.A5q(CNI.A01, "event");
                    AbstractC22352AkD.A1E(c62112rgA0A, C18O.A0x("ify_media_id", str12));
                    c62112rgA0A.Beo();
                }
                dialogInterface.dismiss();
                return;
            case 19:
                C24750yX.A0G(dialogInterface, 0);
                function0 = ((C24466BgF) this.A00).A04;
                function0.invoke();
                dialogInterface.dismiss();
                return;
            case 22:
                CreateOrRenameCategoryDialogFragment createOrRenameCategoryDialogFragment = (CreateOrRenameCategoryDialogFragment) this.A00;
                CreateOrRenameCategoryDialogFragment.A06(createOrRenameCategoryDialogFragment);
                String str13 = createOrRenameCategoryDialogFragment.A04;
                if (str13 != null) {
                    String str14 = createOrRenameCategoryDialogFragment.A02;
                    String strA0s = AbstractC93754aD.A0s(createOrRenameCategoryDialogFragment.A01);
                    LinkedHashMap linkedHashMapA10 = C18N.A10();
                    linkedHashMapA10.put("update_category_name", "cancel");
                    linkedHashMapA10.put("rename_category_from", str13);
                    if (str14 == null) {
                        str14 = XplatRemoteAsset.UNKNOWN;
                    }
                    linkedHashMapA10.put("rename_category_to", str14);
                    if (strA0s == null) {
                        strA0s = XplatRemoteAsset.UNKNOWN;
                    }
                    linkedHashMapA10.put("category_id", strA0s);
                    CreateOrRenameCategoryDialogFragment.A09(createOrRenameCategoryDialogFragment, "community_admin_rename_category", linkedHashMapA10);
                    return;
                }
                return;
            case 23:
            case 62:
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
            case 64:
            case 140:
                dialogInterface.dismiss();
                AbstractC22352AkD.A1R(this.A00);
                return;
            case 24:
                DAT dat = ((C23369B5p) this.A00).A04;
                if (dat == null) {
                    str6 = "communityCreationViewData";
                    C24750yX.A0O(str6);
                    throw C0RU.createAndThrow();
                }
                CommunityCreationState communityCreationStateA01 = DAT.A01(dat);
                if (communityCreationStateA01 != null) {
                    DAT.A02(CommunityCreationState.A00(null, communityCreationStateA01, CommunityCreationStatus.A04, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 131069, false), dat);
                    return;
                }
                return;
            case 25:
                AbstractC26080CQx abstractC26080CQx = (AbstractC26080CQx) AbstractC22352AkD.A0o(this.A00, i);
                if (abstractC26080CQx instanceof C25658C0p) {
                    C25658C0p c25658C0p = (C25658C0p) abstractC26080CQx;
                    String str15 = c25658C0p.A03;
                    if (str15 == "community_creation_sheet_guided" || str15 == "community_edit_sheet") {
                        AbstractC165627oS.A0a().A03(new CommunityMessagingLoggerModel(null, null, null, null, null, null, "generate_image_button", str15, str15 == "community_creation_sheet_guided" ? "community_creation_update_image_tap_generate_photo" : "community_edit_update_image_tap_generate_photo", null, null, null));
                    }
                    CXX cxx2 = c25658C0p.A02;
                    E9I e9i2 = c25658C0p.A01;
                    C22367AkT c22367AkTA0G = C18O.A0G();
                    if (c22367AkTA0G != null) {
                        c22367AkTA0G.A0A(cxx2.A00, cxx2.A01, null, null, CKZ.A0N, null, C18O.A0e(), C29968E3j.A00(e9i2, 2), false, false);
                    }
                } else {
                    if (abstractC26080CQx instanceof C25657C0o) {
                        C25657C0o c25657C0o = (C25657C0o) abstractC26080CQx;
                        e9i = c25657C0o.A00;
                        cxx = c25657C0o.A01;
                        fkm = FKM.A03;
                    } else {
                        C25656C0n c25656C0n = (C25656C0n) abstractC26080CQx;
                        e9i = c25656C0n.A00;
                        cxx = c25656C0n.A01;
                        fkm = FKM.A02;
                    }
                    Integer num = cxx.A07;
                    int iIntValue = SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
                    int iIntValue2 = num != null ? num.intValue() : SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
                    Integer num2 = cxx.A08;
                    if (num2 != null) {
                        iIntValue = num2.intValue();
                    }
                    Integer num3 = cxx.A05;
                    int iIntValue3 = num3 != null ? num3.intValue() : 1;
                    Integer num4 = cxx.A06;
                    CropImageParams cropImageParams = new CropImageParams(false, iIntValue3, num4 != null ? num4.intValue() : 1, iIntValue2, iIntValue);
                    C5VO c5vo = C5VO.A0G;
                    new SingletonImmutableSet(c5vo);
                    e9i.CJv(new PickMediaDialogParams(cropImageParams, fkm, null, C18N.A13(c5vo), false));
                }
                dialogInterface.dismiss();
                return;
            case 26:
                C23373B5u c23373B5u = (C23373B5u) this.A00;
                c23373B5u.A00 = null;
                C23373B5u.A03(c23373B5u, true);
                return;
            case 27:
                ((C23373B5u) this.A00).A00 = null;
                return;
            case 28:
                C23373B5u c23373B5u2 = (C23373B5u) this.A00;
                c23373B5u2.A01 = null;
                c23373B5u2.A07 = false;
                C23373B5u.A02(c23373B5u2);
                return;
            case 29:
                C23373B5u c23373B5u3 = (C23373B5u) this.A00;
                c23373B5u3.A01 = null;
                C23373B5u.A01(c23373B5u3);
                return;
            case 30:
                SetCommunityNicknameDialogFragment setCommunityNicknameDialogFragment = (SetCommunityNicknameDialogFragment) this.A00;
                String str16 = setCommunityNicknameDialogFragment.A05;
                if (str16 != null) {
                    z = str16.length() == 0;
                }
                SetCommunityNicknameDialogFragment.A09(setCommunityNicknameDialogFragment, z);
                EditText editText = setCommunityNicknameDialogFragment.A00;
                if (editText != null) {
                    AbstractC22359AkK.A1A(editText, AbstractC22361AkM.A07(setCommunityNicknameDialogFragment.requireContext()));
                    return;
                }
                return;
            case 31:
                SetCommunityNicknameDialogFragment setCommunityNicknameDialogFragment2 = (SetCommunityNicknameDialogFragment) this.A00;
                EditText editText2 = setCommunityNicknameDialogFragment2.A00;
                if (editText2 != null) {
                    AbstractC22359AkK.A1A(editText2, AbstractC22361AkM.A07(setCommunityNicknameDialogFragment2.requireContext()));
                    return;
                }
                return;
            case 32:
                SetCommunityNicknameDialogFragment setCommunityNicknameDialogFragment3 = (SetCommunityNicknameDialogFragment) this.A00;
                SetCommunityNicknameDialogFragment.A09(setCommunityNicknameDialogFragment3, true);
                EditText editText3 = setCommunityNicknameDialogFragment3.A00;
                if (editText3 != null) {
                    AbstractC22359AkK.A1A(editText3, AbstractC22361AkM.A07(setCommunityNicknameDialogFragment3.requireContext()));
                    return;
                }
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                CommunityEditingProfileFragment communityEditingProfileFragment = (CommunityEditingProfileFragment) this.A00;
                D4P d4p = communityEditingProfileFragment.A02;
                if (d4p != null) {
                    Community community = communityEditingProfileFragment.A03;
                    str = "community";
                    if (community != null) {
                        long jA0B = AbstractC22357AkI.A0B(community);
                        Community community2 = communityEditingProfileFragment.A03;
                        if (community2 != null) {
                            D4P.A00(d4p, null, null, 7, 0, jA0B, AbstractC22358AkJ.A09(community2), AbstractC22358AkJ.A0B((User) C273418w.A0D(communityEditingProfileFragment.A0A)));
                            CommunityEditingProfileFragment.A08(communityEditingProfileFragment);
                            return;
                        }
                    }
                } else {
                    str = "communityProfileLogger";
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 34:
                CommunityEditingProfileFragment communityEditingProfileFragment2 = (CommunityEditingProfileFragment) this.A00;
                D4P d4p2 = communityEditingProfileFragment2.A02;
                if (d4p2 != null) {
                    Community community3 = communityEditingProfileFragment2.A03;
                    str = "community";
                    if (community3 != null) {
                        long jA0B2 = AbstractC22357AkI.A0B(community3);
                        Community community4 = communityEditingProfileFragment2.A03;
                        if (community4 != null) {
                            D4P.A00(d4p2, null, null, 8, 0, jA0B2, AbstractC22358AkJ.A09(community4), AbstractC22358AkJ.A0B((User) C273418w.A0D(communityEditingProfileFragment2.A0A)));
                            return;
                        }
                    }
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                CommunityEditingProfileFragment communityEditingProfileFragment3 = (CommunityEditingProfileFragment) this.A00;
                C27580Cxy c27580Cxy = communityEditingProfileFragment3.A01;
                if (c27580Cxy == null) {
                    str = "profileCache";
                } else {
                    c27580Cxy.A00(-1L, null);
                    D4P d4p3 = communityEditingProfileFragment3.A02;
                    if (d4p3 != null) {
                        Community community5 = communityEditingProfileFragment3.A03;
                        str = "community";
                        if (community5 != null) {
                            long jA0B3 = AbstractC22357AkI.A0B(community5);
                            Community community6 = communityEditingProfileFragment3.A03;
                            if (community6 != null) {
                                D4P.A00(d4p3, null, null, 11, 2, jA0B3, AbstractC22358AkJ.A09(community6), AbstractC22358AkJ.A0B((User) C273418w.A0D(communityEditingProfileFragment3.A0A)));
                                return;
                            }
                        }
                    }
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 36:
                CommunityEditingProfileFragment communityEditingProfileFragment4 = (CommunityEditingProfileFragment) this.A00;
                D4P d4p4 = communityEditingProfileFragment4.A02;
                if (d4p4 == null) {
                    str2 = "communityProfileLogger";
                } else {
                    Community community7 = communityEditingProfileFragment4.A03;
                    str2 = "community";
                    if (community7 != null) {
                        long jA0B4 = AbstractC22357AkI.A0B(community7);
                        Community community8 = communityEditingProfileFragment4.A03;
                        if (community8 != null) {
                            D4P.A00(d4p4, null, null, 12, 2, jA0B4, AbstractC22358AkJ.A09(community8), AbstractC22358AkJ.A0B((User) C273418w.A0D(communityEditingProfileFragment4.A0A)));
                            return;
                        }
                    }
                }
                C24750yX.A0O(str2);
                throw C0RU.createAndThrow();
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                C23347B4s c23347B4s = (C23347B4s) this.A00;
                if (c23347B4s.getContext() != null) {
                    AbstractC165627oS.A0N().A04(new RunnableC28703DfQ(c23347B4s, false));
                    return;
                }
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                C25663C0v.A02((C25663C0v) this.A00);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                B65 b65 = (B65) this.A00;
                C22724AqU c22724AqU = b65.A02;
                if (c22724AqU == null) {
                    str2 = "cmLogger";
                } else {
                    c22724AqU.A03(new CommunityMessagingLoggerModel(null, null, null, null, null, null, null, "reset_invite_link_confirmation", "chat_reset_invite_link", "invite_link_settings", null, null));
                    C273418w.A0C(b65.A09).markerStart(1072839188);
                    C34820Gfu c34820GfuA01 = ((GDQ) AbstractC165617oR.A0l(b65, 82473)).A01(b65.requireContext(), 2132020408);
                    c34820GfuA01.ABM();
                    C28533DcN c28533DcN = new C28533DcN(c34820GfuA01, b65, 4);
                    Context contextRequireContext = b65.requireContext();
                    ThreadKey threadKey = b65.A05;
                    if (threadKey == null) {
                        str2 = "threadKey";
                    } else {
                        FbUserSession fbUserSession = b65.A00;
                        if (fbUserSession != null) {
                            C273418w.A0J(b65.A0A, c28533DcN, D09.A00(contextRequireContext, fbUserSession, threadKey));
                            return;
                        }
                        str2 = "fbUserSession";
                    }
                }
                C24750yX.A0O(str2);
                throw C0RU.createAndThrow();
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                c22724AqUA0S = ((B65) this.A00).A02;
                if (c22724AqUA0S != null) {
                    str6 = "cmLogger";
                    C24750yX.A0O(str6);
                    throw C0RU.createAndThrow();
                }
                co8 = null;
                str4 = "reset_invite_link_confirmation";
                str5 = "dismiss";
                str3 = "invite_link_settings";
                communityMessagingLoggerModel = new CommunityMessagingLoggerModel(co8, co8, co8, co8, co8, co8, co8, str4, str5, str3, co8, co8);
                c22724AqUA0S.A03(communityMessagingLoggerModel);
                dialogInterface.dismiss();
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                c22724AqUA0S = ((B4O) this.A00).A03;
                if (c22724AqUA0S != null) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                c22724AqUA0S = (C22724AqU) this.A00;
                communityMessagingLoggerModel = new CommunityMessagingLoggerModel(null, null, null, null, null, null, null, "channel_list", "community_intro_card_unpin_for_everyone_cancel", null, null, null);
                c22724AqUA0S.A03(communityMessagingLoggerModel);
                dialogInterface.dismiss();
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                AddModeratorMenuItemImplementation addModeratorMenuItemImplementation = (AddModeratorMenuItemImplementation) this.A00;
                FbUserSession fbUserSession2 = addModeratorMenuItemImplementation.A04;
                C22724AqU c22724AqUA0S2 = AbstractC22357AkI.A0S(addModeratorMenuItemImplementation.A05);
                String strValueOf = String.valueOf(addModeratorMenuItemImplementation.A00);
                String strValueOf2 = String.valueOf(addModeratorMenuItemImplementation.A01);
                String strA0z = AbstractC22358AkJ.A0z(addModeratorMenuItemImplementation.A0B);
                String str17 = addModeratorMenuItemImplementation.A0A.A17;
                ParcelableSecondaryData parcelableSecondaryData = addModeratorMenuItemImplementation.A07.A03;
                c22724AqUA0S2.A03(new CommunityMessagingLoggerModel(null, null, strValueOf, strValueOf2, strA0z, str17, "send_invite_to_add_mod_button", "add_mod_popup", "invite_to_be_moderator_confirmed", (parcelableSecondaryData == null || (adminActionsLoggingExtrasA0R = AbstractC22357AkI.A0R(parcelableSecondaryData)) == null) ? null : adminActionsLoggingExtrasA0R.A01, null, null));
                Object objA0l = AbstractC22361AkM.A0l(addModeratorMenuItemImplementation.A03);
                if (objA0l == null) {
                    throw AnonymousClass001.A0O();
                }
                Fragment fragment = (Fragment) objA0l;
                DGL.A00(fragment.getViewLifecycleOwner(), AbstractC22358AkJ.A0Z(fbUserSession2).A03(2, addModeratorMenuItemImplementation.A01, addModeratorMenuItemImplementation.A00, AbstractC22358AkJ.A0B(addModeratorMenuItemImplementation.A0A)), new C29969E3k(31, fragment, addModeratorMenuItemImplementation), 38);
                return;
            case 44:
                CancelAdminInviteMenuItemImplementation cancelAdminInviteMenuItemImplementation = (CancelAdminInviteMenuItemImplementation) this.A00;
                C177708Wo c177708Wo = (C177708Wo) AbstractC29061Hl.A06(cancelAdminInviteMenuItemImplementation.A02, 67866);
                Object objA0l2 = AbstractC22361AkM.A0l(cancelAdminInviteMenuItemImplementation.A01);
                if (objA0l2 == null) {
                    throw AnonymousClass001.A0O();
                }
                Fragment fragment2 = (Fragment) objA0l2;
                C22724AqU c22724AqUA0S3 = AbstractC22357AkI.A0S(cancelAdminInviteMenuItemImplementation.A03);
                InterfaceC23460v8 interfaceC23460v8 = cancelAdminInviteMenuItemImplementation.A0A;
                C0K8[] c0k8Arr = CancelAdminInviteMenuItemImplementation.A0C;
                String strA11 = AbstractC22362AkN.A11(interfaceC23460v8, c0k8Arr, 1);
                String strA112 = AbstractC22362AkN.A11(cancelAdminInviteMenuItemImplementation.A0B, c0k8Arr, 2);
                String strA0z2 = AbstractC22358AkJ.A0z(cancelAdminInviteMenuItemImplementation.A09);
                String str18 = cancelAdminInviteMenuItemImplementation.A08.A17;
                ParcelableSecondaryData parcelableSecondaryData2 = cancelAdminInviteMenuItemImplementation.A05.A03;
                c22724AqUA0S3.A03(new CommunityMessagingLoggerModel(null, null, strA11, strA112, strA0z2, str18, "confirm_to_cancel_admin_invite_button", "cancel_admin_popup", "cancel_admin_invite_confirmed", (parcelableSecondaryData2 == null || (adminActionsLoggingExtrasA0R2 = AbstractC22357AkI.A0R(parcelableSecondaryData2)) == null) ? null : adminActionsLoggingExtrasA0R2.A01, null, null));
                long jA0B5 = AbstractC22360AkL.A0B(cancelAdminInviteMenuItemImplementation.A0B, c0k8Arr, 2);
                long jA0B6 = AbstractC22360AkL.A0B(cancelAdminInviteMenuItemImplementation.A0A, c0k8Arr, 1);
                long jA0B7 = AbstractC22358AkJ.A0B(cancelAdminInviteMenuItemImplementation.A08);
                MutableLiveData mutableLiveDataA0A = AbstractC22352AkD.A0A();
                C52742Wq c52742WqA00 = C177708Wo.A00(c177708Wo);
                long jA05 = AbstractC22355AkG.A05(jA0B6, jA0B5);
                PrivacyContext privacyContextA0c = AbstractC22361AkM.A0c(c177708Wo.A06);
                C22463Am3 c22463Am3A00 = C22463Am3.A00(mutableLiveDataA0A, c177708Wo, 29);
                InterfaceExecutorC879147r interfaceExecutorC879147rARm = c52742WqA00.mMailboxApiHandleMetaProvider.ARm(0);
                MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, c22463Am3A00);
                C18P.A1A(mailboxFutureImplA06, interfaceExecutorC879147rARm, new C59116TiT(c52742WqA00, mailboxFutureImplA06, privacyContextA0c, 0, jA05, jA0B7), false);
                DGL.A00(fragment2.getViewLifecycleOwner(), mutableLiveDataA0A, new C29969E3k(32, fragment2, cancelAdminInviteMenuItemImplementation), 39);
                return;
            case 45:
                CancelModeratorInviteMenuItemImplementation cancelModeratorInviteMenuItemImplementation = (CancelModeratorInviteMenuItemImplementation) this.A00;
                C22724AqU c22724AqUA0S4 = AbstractC22357AkI.A0S(cancelModeratorInviteMenuItemImplementation.A03);
                InterfaceC23460v8 interfaceC23460v82 = cancelModeratorInviteMenuItemImplementation.A0A;
                C0K8[] c0k8Arr2 = CancelModeratorInviteMenuItemImplementation.A0C;
                String strA113 = AbstractC22362AkN.A11(interfaceC23460v82, c0k8Arr2, 1);
                String strA114 = AbstractC22362AkN.A11(cancelModeratorInviteMenuItemImplementation.A0B, c0k8Arr2, 2);
                String strA0z3 = AbstractC22358AkJ.A0z(cancelModeratorInviteMenuItemImplementation.A09);
                String str19 = cancelModeratorInviteMenuItemImplementation.A08.A17;
                ParcelableSecondaryData parcelableSecondaryData3 = cancelModeratorInviteMenuItemImplementation.A05.A03;
                c22724AqUA0S4.A03(new CommunityMessagingLoggerModel(null, null, strA113, strA114, strA0z3, str19, "confirm_to_cancel_mod_invite_button", "cancel_mod_popup", "cancel_moderator_invite_confirmed", (parcelableSecondaryData3 == null || (adminActionsLoggingExtrasA0R3 = AbstractC22357AkI.A0R(parcelableSecondaryData3)) == null) ? null : adminActionsLoggingExtrasA0R3.A01, null, null));
                Object objA0l3 = AbstractC22361AkM.A0l(cancelModeratorInviteMenuItemImplementation.A01);
                if (objA0l3 == null) {
                    throw AnonymousClass001.A0O();
                }
                Fragment fragment3 = (Fragment) objA0l3;
                C177708Wo c177708Wo2 = (C177708Wo) AbstractC29061Hl.A06(cancelModeratorInviteMenuItemImplementation.A02, 67866);
                long jA0B8 = AbstractC22360AkL.A0B(cancelModeratorInviteMenuItemImplementation.A0B, c0k8Arr2, 2);
                long jA0B9 = AbstractC22360AkL.A0B(cancelModeratorInviteMenuItemImplementation.A0A, c0k8Arr2, 1);
                long jA0B10 = AbstractC22358AkJ.A0B(cancelModeratorInviteMenuItemImplementation.A08);
                MutableLiveData mutableLiveDataA0A2 = AbstractC22352AkD.A0A();
                C52742Wq c52742WqA002 = C177708Wo.A00(c177708Wo2);
                long jA052 = AbstractC22355AkG.A05(jA0B9, jA0B8);
                PrivacyContext privacyContextA0c2 = AbstractC22361AkM.A0c(c177708Wo2.A06);
                C22463Am3 c22463Am3A002 = C22463Am3.A00(mutableLiveDataA0A2, c177708Wo2, 30);
                InterfaceExecutorC879147r interfaceExecutorC879147rARm2 = c52742WqA002.mMailboxApiHandleMetaProvider.ARm(0);
                MailboxFutureImpl mailboxFutureImplA062 = AbstractC62092re.A06(interfaceExecutorC879147rARm2, c22463Am3A002);
                C18P.A1A(mailboxFutureImplA062, interfaceExecutorC879147rARm2, new C59116TiT(c52742WqA002, mailboxFutureImplA062, privacyContextA0c2, 1, jA052, jA0B10), false);
                DGL.A00(fragment3.getViewLifecycleOwner(), mutableLiveDataA0A2, new C29969E3k(33, fragment3, cancelModeratorInviteMenuItemImplementation), 40);
                return;
            case 46:
                PromoteMemberToAdminMenuItemImplementation promoteMemberToAdminMenuItemImplementation = (PromoteMemberToAdminMenuItemImplementation) this.A00;
                FbUserSession fbUserSession3 = promoteMemberToAdminMenuItemImplementation.A02;
                C22724AqU c22724AqUA0S5 = AbstractC22357AkI.A0S(promoteMemberToAdminMenuItemImplementation.A03);
                InterfaceC23460v8 interfaceC23460v83 = promoteMemberToAdminMenuItemImplementation.A0A;
                C0K8[] c0k8Arr3 = PromoteMemberToAdminMenuItemImplementation.A0C;
                String strA115 = AbstractC22362AkN.A11(interfaceC23460v83, c0k8Arr3, 1);
                String strA116 = AbstractC22362AkN.A11(promoteMemberToAdminMenuItemImplementation.A0B, c0k8Arr3, 2);
                String strA0z4 = AbstractC22358AkJ.A0z(promoteMemberToAdminMenuItemImplementation.A09);
                String str20 = promoteMemberToAdminMenuItemImplementation.A08.A17;
                ParcelableSecondaryData parcelableSecondaryData4 = promoteMemberToAdminMenuItemImplementation.A05.A03;
                c22724AqUA0S5.A03(new CommunityMessagingLoggerModel(null, null, strA115, strA116, strA0z4, str20, "send_invite_to_add_admin_button", "add_admin_popup", "invite_to_be_admin_confirmed", (parcelableSecondaryData4 == null || (adminActionsLoggingExtrasA0R4 = AbstractC22357AkI.A0R(parcelableSecondaryData4)) == null) ? null : adminActionsLoggingExtrasA0R4.A01, null, null));
                Object objA0l4 = AbstractC22361AkM.A0l(promoteMemberToAdminMenuItemImplementation.A01);
                if (objA0l4 == null) {
                    throw AnonymousClass001.A0O();
                }
                Fragment fragment4 = (Fragment) objA0l4;
                DGL.A00(fragment4.getViewLifecycleOwner(), AbstractC22358AkJ.A0Z(fbUserSession3).A03(0, AbstractC22360AkL.A0B(promoteMemberToAdminMenuItemImplementation.A0B, c0k8Arr3, 2), AbstractC22360AkL.A0B(promoteMemberToAdminMenuItemImplementation.A0A, c0k8Arr3, 1), AbstractC22358AkJ.A0B(promoteMemberToAdminMenuItemImplementation.A08)), new C29969E3k(35, fragment4, promoteMemberToAdminMenuItemImplementation), 41);
                return;
            case 47:
                RemoveAdminMenuItemImplementation removeAdminMenuItemImplementation = (RemoveAdminMenuItemImplementation) this.A00;
                FbUserSession fbUserSession4 = removeAdminMenuItemImplementation.A02;
                Object objA0l5 = AbstractC22361AkM.A0l(removeAdminMenuItemImplementation.A01);
                if (objA0l5 == null) {
                    throw AnonymousClass001.A0O();
                }
                Fragment fragment5 = (Fragment) objA0l5;
                C22724AqU c22724AqUA0S6 = AbstractC22357AkI.A0S(removeAdminMenuItemImplementation.A03);
                InterfaceC23460v8 interfaceC23460v84 = removeAdminMenuItemImplementation.A0A;
                C0K8[] c0k8Arr4 = RemoveAdminMenuItemImplementation.A0C;
                String strA117 = AbstractC22362AkN.A11(interfaceC23460v84, c0k8Arr4, 1);
                String strA118 = AbstractC22362AkN.A11(removeAdminMenuItemImplementation.A0B, c0k8Arr4, 2);
                String strA0z5 = AbstractC22358AkJ.A0z(removeAdminMenuItemImplementation.A09);
                String str21 = removeAdminMenuItemImplementation.A08.A17;
                ParcelableSecondaryData parcelableSecondaryData5 = removeAdminMenuItemImplementation.A05.A03;
                c22724AqUA0S6.A03(new CommunityMessagingLoggerModel(null, null, strA117, strA118, strA0z5, str21, "confirm_to_remove_admin_button", "remove_admin_popup", "remove_as_admin_confirmed", (parcelableSecondaryData5 == null || (adminActionsLoggingExtrasA0R5 = AbstractC22357AkI.A0R(parcelableSecondaryData5)) == null) ? null : adminActionsLoggingExtrasA0R5.A01, null, null));
                DGL.A00(fragment5.getViewLifecycleOwner(), AbstractC22358AkJ.A0Z(fbUserSession4).A03(1, AbstractC22360AkL.A0B(removeAdminMenuItemImplementation.A0B, c0k8Arr4, 2), AbstractC22360AkL.A0B(removeAdminMenuItemImplementation.A0A, c0k8Arr4, 1), AbstractC22358AkJ.A0B(removeAdminMenuItemImplementation.A08)), new C29969E3k(36, fragment5, removeAdminMenuItemImplementation), 42);
                return;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                RemoveModeratorMenuItemImplementation removeModeratorMenuItemImplementation = (RemoveModeratorMenuItemImplementation) this.A00;
                FbUserSession fbUserSession5 = removeModeratorMenuItemImplementation.A02;
                C22724AqU c22724AqUA0S7 = AbstractC22357AkI.A0S(removeModeratorMenuItemImplementation.A03);
                InterfaceC23460v8 interfaceC23460v85 = removeModeratorMenuItemImplementation.A0A;
                C0K8[] c0k8Arr5 = RemoveModeratorMenuItemImplementation.A0C;
                String strA119 = AbstractC22362AkN.A11(interfaceC23460v85, c0k8Arr5, 1);
                String strA1110 = AbstractC22362AkN.A11(removeModeratorMenuItemImplementation.A0B, c0k8Arr5, 2);
                String strA0z6 = AbstractC22358AkJ.A0z(removeModeratorMenuItemImplementation.A09);
                String str22 = removeModeratorMenuItemImplementation.A08.A17;
                ParcelableSecondaryData parcelableSecondaryData6 = removeModeratorMenuItemImplementation.A05.A03;
                c22724AqUA0S7.A03(new CommunityMessagingLoggerModel(null, null, strA119, strA1110, strA0z6, str22, "confirm_to_remove_mod_button", "remove_mod_popup", "remove_moderator_confirmed", (parcelableSecondaryData6 == null || (adminActionsLoggingExtrasA0R6 = AbstractC22357AkI.A0R(parcelableSecondaryData6)) == null) ? null : adminActionsLoggingExtrasA0R6.A01, null, null));
                Object objA0l6 = AbstractC22361AkM.A0l(removeModeratorMenuItemImplementation.A01);
                if (objA0l6 == null) {
                    throw AnonymousClass001.A0O();
                }
                Fragment fragment6 = (Fragment) objA0l6;
                DGL.A00(fragment6.getViewLifecycleOwner(), AbstractC22358AkJ.A0Z(fbUserSession5).A03(3, AbstractC22360AkL.A0B(removeModeratorMenuItemImplementation.A0B, c0k8Arr5, 2), AbstractC22360AkL.A0B(removeModeratorMenuItemImplementation.A0A, c0k8Arr5, 1), AbstractC22358AkJ.A0B(removeModeratorMenuItemImplementation.A08)), new C29969E3k(37, fragment6, removeModeratorMenuItemImplementation), 43);
                return;
            case 49:
                C23151Ay3 c23151Ay3A0Y = AbstractC22359AkK.A0Y(this.A00);
                if ((c23151Ay3A0Y.A06.getValue() instanceof BVD) && AbstractC22359AkK.A1b(c23151Ay3A0Y.A01.A0F)) {
                    C29054DmG.A04(c23151Ay3A0Y, null, ViewModelKt.getViewModelScope(c23151Ay3A0Y), 21);
                    return;
                }
                return;
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                C23151Ay3 c23151Ay3A0Y2 = AbstractC22359AkK.A0Y(this.A00);
                if (c23151Ay3A0Y2.A06.getValue() instanceof BVA) {
                    C29054DmG.A04(c23151Ay3A0Y2, null, ViewModelKt.getViewModelScope(c23151Ay3A0Y2), 22);
                    return;
                }
                return;
            case 51:
                C23151Ay3 c23151Ay3A0Y3 = AbstractC22359AkK.A0Y(this.A00);
                E6P e6p = (E6P) c23151Ay3A0Y3.A06.getValue();
                if (!(e6p instanceof BVD) || (str7 = ((BVD) e6p).A02) == null || str7.length() == 0) {
                    return;
                }
                C29046Dm8.A00(e6p, c23151Ay3A0Y3, ViewModelKt.getViewModelScope(c23151Ay3A0Y3), 27);
                return;
            case 52:
                C23344B4p c23344B4p = (C23344B4p) this.A00;
                LithoView lithoView = c23344B4p.A02;
                if (lithoView != null) {
                    AbstractC22359AkK.A1A(lithoView, (InputMethodManager) AbstractC22356AkH.A0l(c23344B4p, 131209));
                }
                InterfaceC875145m interfaceC875145mA0J = AbstractC22356AkH.A0J(c23344B4p);
                if (interfaceC875145mA0J.Baj()) {
                    interfaceC875145mA0J.Coh(C23344B4p.__redex_internal_original_name);
                    return;
                }
                return;
            case 53:
                AbstractC22357AkI.A18(dialogInterface);
                GeneratedThemeCreationFragment generatedThemeCreationFragment = (GeneratedThemeCreationFragment) this.A00;
                if (generatedThemeCreationFragment.A0K != null) {
                    GeneratedThemeCreationFragment.A0K(generatedThemeCreationFragment);
                    return;
                }
                generatedThemeCreationFragment.A0Q = C0RG.A00;
                GeneratedThemeCreationFragment.A0I(generatedThemeCreationFragment);
                GeneratedThemeCreationFragment.A0E(generatedThemeCreationFragment);
                GeneratedThemeCreationFragment.A0F(generatedThemeCreationFragment);
                EditText editText4 = generatedThemeCreationFragment.A02;
                if (editText4 != null) {
                    Context context2 = generatedThemeCreationFragment.getContext();
                    Object systemService = context2 != null ? context2.getSystemService("input_method") : null;
                    C24750yX.A0K(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
                    ((InputMethodManager) systemService).showSoftInput(editText4, 1);
                }
                EditText editText5 = generatedThemeCreationFragment.A02;
                if (editText5 != null) {
                    editText5.requestFocus();
                }
                EditText editText6 = generatedThemeCreationFragment.A02;
                if (editText6 != null && (text = editText6.getText()) != null) {
                    int length = text.length();
                    EditText editText7 = generatedThemeCreationFragment.A02;
                    if (editText7 != null) {
                        editText7.setSelection(length);
                    }
                }
                GeneratedThemeCreationFragment.A0N(generatedThemeCreationFragment, true);
                GeneratedThemeCreationFragment.A0G(generatedThemeCreationFragment);
                return;
            case 54:
                AbstractC22357AkI.A18(dialogInterface);
                CxO.A00((CxO) this.A00);
                return;
            case 59:
            case 60:
            case 61:
                ((AtomicInteger) this.A00).set(i);
                return;
            case 65:
                Function0 function02 = (Function0) this.A00;
                if (function02 != null) {
                    function02.invoke();
                    return;
                }
                return;
            case 67:
                PinReminderConfirmFragment pinReminderConfirmFragment = ((C26834CkJ) this.A00).A00;
                if (pinReminderConfirmFragment.A04) {
                    C27645CzG c27645CzG = pinReminderConfirmFragment.A02;
                    if (c27645CzG != null) {
                        c27645CzG.A01("HIGH_FRICTION_SKIP_DIALOGUE_GO_BACK");
                        return;
                    }
                    str6 = "logger";
                    C24750yX.A0O(str6);
                    throw C0RU.createAndThrow();
                }
                return;
            case 68:
                PinReminderSetupFragment pinReminderSetupFragment = (PinReminderSetupFragment) this.A00;
                if (!pinReminderSetupFragment.A03) {
                    C27645CzG c27645CzG2 = pinReminderSetupFragment.A00;
                    str8 = "logger";
                    if (c27645CzG2 != null) {
                        c27645CzG2.A01("LOW_FRICTION_SKIP_DIALOGUE_CONTINUE");
                        C27645CzG c27645CzG3 = pinReminderSetupFragment.A00;
                        if (c27645CzG3 != null) {
                            c27645CzG3.A00("LOW");
                        }
                    }
                    C24750yX.A0O(str8);
                    throw C0RU.createAndThrow();
                }
                activity = pinReminderSetupFragment.getActivity();
                if (activity == null) {
                }
                break;
            case 69:
                PinReminderSetupFragment pinReminderSetupFragment2 = (PinReminderSetupFragment) this.A00;
                if (pinReminderSetupFragment2.A03) {
                    return;
                }
                C27645CzG c27645CzG4 = pinReminderSetupFragment2.A00;
                if (c27645CzG4 != null) {
                    c27645CzG4.A01("LOW_FRICTION_SKIP_DIALOGUE_GO_BACK");
                    return;
                }
                str6 = "logger";
                C24750yX.A0O(str6);
                throw C0RU.createAndThrow();
            case 70:
                EncryptedBackupsBaseFragment encryptedBackupsBaseFragment = (EncryptedBackupsBaseFragment) this.A00;
                encryptedBackupsBaseFragment.A1o().A01(encryptedBackupsBaseFragment.A1b(), "RESTORE_SKIP_CONFIRMATION_ALERT_ACTION_YES");
                AbstractC22354AkF.A1S(EnumC26000CMu.A0W, encryptedBackupsBaseFragment);
                return;
            case 71:
                dmrA0a = AbstractC22353AkE.A0a((EncryptedBackupsBaseFragment) this.A00);
                dmrA0a.A08("RESTORE_SKIP_CONFIRMATION_ALERT_ACTION_CANCEL");
                return;
            case 72:
                EncryptedBackupsBaseFragment encryptedBackupsBaseFragment2 = (EncryptedBackupsBaseFragment) this.A00;
                encryptedBackupsBaseFragment2.A1o().A01(encryptedBackupsBaseFragment2.A1b(), "RESTORE_SKIP_CONFIRMATION_ALERT_ACTION_YES");
                encryptedBackupsBaseFragment2.A1i();
                AbstractC22354AkF.A1S(EnumC26000CMu.A0W, encryptedBackupsBaseFragment2);
                return;
            case 73:
                dmrA0a = AbstractC22353AkE.A0a((EncryptedBackupsBaseFragment) this.A00);
                dmrA0a.A08("RESTORE_SKIP_CONFIRMATION_ALERT_ACTION_CANCEL");
                return;
            case 74:
                EbNewUserOnboardingOptOutSettingFragment ebNewUserOnboardingOptOutSettingFragment = (EbNewUserOnboardingOptOutSettingFragment) this.A00;
                ebNewUserOnboardingOptOutSettingFragment.A1d().A09("NEW_USER_FLOW_SETTINGS_TURN_OFF_CONFIRMATION_DIALOG_CONFIRM");
                Cr1 cr1 = ebNewUserOnboardingOptOutSettingFragment.A00;
                if (cr1 != null) {
                    C22458Aly.A03(ebNewUserOnboardingOptOutSettingFragment.requireContext(), cr1, AbstractC93754aD.A10(), 6);
                    return;
                }
                str6 = "viewData";
                C24750yX.A0O(str6);
                throw C0RU.createAndThrow();
            case 75:
                ((BaseFragment) this.A00).A1d().A09("NEW_USER_FLOW_SETTINGS_TURN_OFF_CONFIRMATION_DIALOG_CANCEL");
                return;
            case 76:
                EbOneTimeCodeGenerateFlowViewData ebOneTimeCodeGenerateFlowViewData = ((C27611CyZ) this.A00).A03;
                if (ebOneTimeCodeGenerateFlowViewData != null) {
                    c27481Cvq = ebOneTimeCodeGenerateFlowViewData.A04;
                    if (c27481Cvq != null) {
                        obj = D5F.A00;
                        c27481Cvq.A01(obj);
                        return;
                    }
                    str2 = "stateMachine";
                    C24750yX.A0O(str2);
                    throw C0RU.createAndThrow();
                }
                str2 = "viewData";
                C24750yX.A0O(str2);
                throw C0RU.createAndThrow();
            case 77:
                EbOneTimeCodeGenerateFlowViewData ebOneTimeCodeGenerateFlowViewData2 = ((C27611CyZ) this.A00).A03;
                if (ebOneTimeCodeGenerateFlowViewData2 != null) {
                    c27481Cvq = ebOneTimeCodeGenerateFlowViewData2.A04;
                    if (c27481Cvq != null) {
                        obj = D5L.A00;
                        c27481Cvq.A01(obj);
                        return;
                    }
                    str2 = "stateMachine";
                    C24750yX.A0O(str2);
                    throw C0RU.createAndThrow();
                }
                str2 = "viewData";
                C24750yX.A0O(str2);
                throw C0RU.createAndThrow();
            case 78:
                EbOneTimeCodeGenerateFlowViewData ebOneTimeCodeGenerateFlowViewData3 = ((C27611CyZ) this.A00).A03;
                if (ebOneTimeCodeGenerateFlowViewData3 != null) {
                    c27481Cvq = ebOneTimeCodeGenerateFlowViewData3.A04;
                    if (c27481Cvq != null) {
                        obj = D5G.A00;
                        c27481Cvq.A01(obj);
                        return;
                    }
                    str2 = "stateMachine";
                    C24750yX.A0O(str2);
                    throw C0RU.createAndThrow();
                }
                str2 = "viewData";
                C24750yX.A0O(str2);
                throw C0RU.createAndThrow();
            case 79:
                dmrA0a = AbstractC22356AkH.A0T(((EbOneTimeCodeRestoreViewModel) this.A00).A09);
                dmrA0a.A08("RESTORE_SKIP_CONFIRMATION_ALERT_ACTION_CANCEL");
                return;
            case 80:
                Fragment fragment7 = (Fragment) this.A00;
                C22448Alo.A02(fragment7, LifecycleOwnerKt.getLifecycleScope(fragment7), 34);
                return;
            case 81:
                EbPasskeySetupFragment.A07((EbPasskeySetupFragment) this.A00);
                return;
            case 82:
                C27369Ctb c27369Ctb = ((CVM) this.A00).A06;
                if (c27369Ctb != null) {
                    c27481Cvq = c27369Ctb.A04;
                    if (c27481Cvq != null) {
                        obj = C27721D1g.A00;
                        c27481Cvq.A01(obj);
                        return;
                    }
                    str2 = "stateMachine";
                    C24750yX.A0O(str2);
                    throw C0RU.createAndThrow();
                }
                str2 = "viewData";
                C24750yX.A0O(str2);
                throw C0RU.createAndThrow();
            case 83:
                C27369Ctb c27369Ctb2 = ((CVM) this.A00).A06;
                if (c27369Ctb2 != null) {
                    c27481Cvq = c27369Ctb2.A04;
                    if (c27481Cvq != null) {
                        obj = D1h.A00;
                        c27481Cvq.A01(obj);
                        return;
                    }
                    str2 = "stateMachine";
                    C24750yX.A0O(str2);
                    throw C0RU.createAndThrow();
                }
                str2 = "viewData";
                C24750yX.A0O(str2);
                throw C0RU.createAndThrow();
            case 84:
                AbstractC22357AkI.A0T(((EbConfirmRecoveryCodeFragment) this.A00).A02).A09("CONFIRM_40C_CODE_API_FAILURE_DIALOG_OK_TAP");
                return;
            case 85:
                EncryptedBackupsGDriveRestoreFragment encryptedBackupsGDriveRestoreFragment = (EncryptedBackupsGDriveRestoreFragment) this.A00;
                GoogleDriveViewData googleDriveViewDataA1b = encryptedBackupsGDriveRestoreFragment.A1b();
                AbstractC22356AkH.A0T(googleDriveViewDataA1b.A0H).A08("RESTORE_SKIP_CONFIRMATION_ALERT_ACTION_YES");
                googleDriveViewDataA1b.A0G();
                EncryptedBackupsGDriveRestoreFragment.A02(encryptedBackupsGDriveRestoreFragment, EnumC26000CMu.A07.key);
                return;
            case 86:
                dmrA0a = AbstractC22356AkH.A0T(((GDriveSetupRestoreFragment) this.A00).A1b().A0H);
                dmrA0a.A08("RESTORE_SKIP_CONFIRMATION_ALERT_ACTION_CANCEL");
                return;
            case 87:
                r4 = (EncryptedBackupsHsmPinCodeRestoreFragment) this.A00;
                String str23 = EnumC26000CMu.A0W.key;
                C27562Cxb c27562CxbA1o = r4.A1o();
                AbstractC22356AkH.A0T(c27562CxbA1o.A08).A01(c27562CxbA1o.A03, "RESTORE_SKIP_CONFIRMATION_ALERT_ACTION_YES");
                str6 = "intentBuilder";
                if (r4.A1n()) {
                    r4.A1i();
                    if (r4.getContext() == null) {
                        return;
                    }
                    if (r4.A02 != null) {
                        intentA01 = NL1.A00(Bundle.EMPTY, r4.A1b(), r4, str23);
                        r4 = r4;
                        if (intentA01 == null) {
                            return;
                        }
                        r4.A1Y(intentA01);
                        return;
                    }
                } else if (r4.A02 != null) {
                    intentA01 = NL1.A01(str23, Bundle.EMPTY);
                    r4.A1Y(intentA01);
                    return;
                }
                C24750yX.A0O(str6);
                throw C0RU.createAndThrow();
            case 88:
                dmrA0a = AbstractC22356AkH.A0T(((HsmPinCodeRestoreFragment) this.A00).A1o().A08);
                dmrA0a.A08("RESTORE_SKIP_CONFIRMATION_ALERT_ACTION_CANCEL");
                return;
            case 89:
                r4 = (EncryptedBackupsOtcFirstGreetingFragment) this.A00;
                CV2 cv2 = r4.A00;
                if (cv2 != null) {
                    AbstractC22356AkH.A0T(cv2.A03).A01(cv2.A00, "RESTORE_SKIP_CONFIRMATION_ALERT_ACTION_YES");
                    String str24 = EnumC26000CMu.A07.key;
                    if (!r4.A1n()) {
                        r4.A1r();
                        intentA01 = NL1.A01(str24, r4.A1a());
                        r4.A1Y(intentA01);
                        return;
                    } else {
                        r4.A1r();
                        intentA01 = NL1.A00(r4.A1a(), r4.A1b(), r4, str24);
                        r4 = r4;
                        if (intentA01 == null) {
                        }
                        r4.A1Y(intentA01);
                        return;
                    }
                }
                str6 = "viewData";
                C24750yX.A0O(str6);
                throw C0RU.createAndThrow();
            case Kaleidoscope.DANGEROUS_THREAT_SCORE /* 90 */:
                CV2 cv22 = ((EncryptedBackupsOtcFirstGreetingFragment) this.A00).A00;
                if (cv22 != null) {
                    dmrA0a = AbstractC22356AkH.A0T(cv22.A03);
                    dmrA0a.A08("RESTORE_SKIP_CONFIRMATION_ALERT_ACTION_CANCEL");
                    return;
                }
                str6 = "viewData";
                C24750yX.A0O(str6);
                throw C0RU.createAndThrow();
            case 91:
                EncryptedBackupsBaseFragment encryptedBackupsBaseFragment3 = (EncryptedBackupsBaseFragment) this.A00;
                encryptedBackupsBaseFragment3.A1o().A01(encryptedBackupsBaseFragment3.A1b(), "RESTORE_SKIP_CONFIRMATION_ALERT_ACTION_YES");
                encryptedBackupsBaseFragment3.A1i();
                AbstractC22354AkF.A1S(EnumC26000CMu.A0W, encryptedBackupsBaseFragment3);
                return;
            case 92:
                dmrA0a = AbstractC22353AkE.A0a((EncryptedBackupsBaseFragment) this.A00);
                dmrA0a.A08("RESTORE_SKIP_CONFIRMATION_ALERT_ACTION_CANCEL");
                return;
            case 93:
                C6N c6n = (C6N) this.A00;
                CXh cXh = c6n.A01;
                str6 = "viewData";
                if (cXh != null) {
                    ((C27643CzE) C273418w.A0D(cXh.A04)).A03("OPT_OUT_ALERT_DELETE");
                    CXh cXh2 = c6n.A01;
                    if (cXh2 != null) {
                        AbstractC22357AkI.A0G(cXh2.A07).A01(cXh2.A02, C3y.A00);
                        ((C27643CzE) C273418w.A0D(cXh2.A04)).A03("OPT_OUT_START");
                        C22B c22b = AbstractC22358AkJ.A0M(cXh2.A05).A00;
                        C22I c22iA00 = C22I.A00();
                        if (c22b.A03.A00()) {
                            C24750yX.A0F(c22b.A04.A00(C22388Ako.A00(c22iA00, 3), AbstractC22354AkF.A0s(), true));
                        } else {
                            C18960nH.A0E("EncryptedBackupsManagerApi", "api disabled by GK");
                            C22B.A04(c22iA00);
                        }
                        C27991DHn.A00(c22iA00, cXh2, 25);
                        return;
                    }
                }
                C24750yX.A0O(str6);
                throw C0RU.createAndThrow();
            case 94:
                CXh cXh3 = ((C6N) this.A00).A01;
                if (cXh3 != null) {
                    ((C27643CzE) C273418w.A0D(cXh3.A04)).A03("OPT_OUT_ALERT_CANCEL");
                    C27643CzE c27643CzE = (C27643CzE) C273418w.A0D(cXh3.A04);
                    AbstractC93744aC.A0O(c27643CzE.A06).flowEndCancel(c27643CzE.A01, "OPT_OUT_ALERT_CANCEL");
                    return;
                }
                str6 = "viewData";
                C24750yX.A0O(str6);
                throw C0RU.createAndThrow();
            case 99:
                C24750yX.A0G(dialogInterface, 0);
                C23333B4d c23333B4d = (C23333B4d) this.A00;
                C21D c21d = c23333B4d.A03;
                str6 = "inboxPymkRepository";
                if (c21d != null) {
                    InterfaceC23460v8 interfaceC23460v86 = c23333B4d.A0H;
                    C0K8[] c0k8Arr6 = C23333B4d.A0I;
                    ImmutableList immutableListA01 = c21d.A01(AnonymousClass001.A01(interfaceC23460v86.BMe(c0k8Arr6[2])));
                    ArrayList arrayListA1R = AnonymousClass177.A1R(immutableListA01);
                    Iterator it = immutableListA01.iterator();
                    while (it.hasNext()) {
                        arrayListA1R.add(((C22614AoY) it.next()).A06);
                    }
                    c23333B4d.A05 = true;
                    C477828k c477828k = c23333B4d.A02;
                    if (c477828k == null) {
                        str6 = "friendRequestsRepository";
                    } else {
                        c23333B4d.requireContext();
                        c477828k.A08("PYMK_MESSENGER_ONBOARDING_SIGN_IN", null, "PYMK", "pymk_messenger_onboarding_app_launch", arrayListA1R, new C22832AsQ(c23333B4d, 48), new C22832AsQ(c23333B4d, 49));
                        C21D c21d2 = c23333B4d.A03;
                        if (c21d2 != null) {
                            C23333B4d.A04(c23333B4d, c21d2.A01(AnonymousClass001.A01(c23333B4d.A0H.BMe(c0k8Arr6[2]))));
                            dialogInterface.dismiss();
                            return;
                        }
                    }
                }
                C24750yX.A0O(str6);
                throw C0RU.createAndThrow();
            case 100:
                DeletionFlowFragment deletionFlowFragment = (DeletionFlowFragment) this.A00;
                AbstractC93744aC.A0O(deletionFlowFragment.A0B).flowMarkPoint(deletionFlowFragment.A01, "delete_popup_cancel_click");
                dialogInterface.dismiss();
                return;
            case 101:
                MessagePickerFragment messagePickerFragment = (MessagePickerFragment) this.A00;
                C27261CrZ c27261CrZ = messagePickerFragment.A01;
                if (c27261CrZ != null) {
                    InterfaceC44543KyP interfaceC44543KyP = c27261CrZ.A01;
                    C36443HSz c36443HSz = new C36443HSz();
                    c36443HSz.A02(AnonymousClass001.A0t());
                    c36443HSz.A03(c27261CrZ.A03);
                    c36443HSz.A04(c27261CrZ.A02, 2);
                    AbstractC36680HbT.A00(c27261CrZ.A00, c36443HSz.A01(), interfaceC44543KyP);
                }
                messagePickerFragment.A10();
                return;
            case 102:
                StatusInjectDialogFragment statusInjectDialogFragment = (StatusInjectDialogFragment) this.A00;
                StatusInjectDialogFragment.A06(statusInjectDialogFragment);
                statusInjectDialogFragment.A0z();
                return;
            case 103:
            case 105:
                B53.A02((B53) this.A00);
                return;
            case EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1 /* 104 */:
                B53 b53 = (B53) this.A00;
                MagicWordsViewData magicWordsViewData = b53.A04;
                if (magicWordsViewData == null) {
                    str6 = "magicWordsViewData";
                    C24750yX.A0O(str6);
                    throw C0RU.createAndThrow();
                }
                magicWordsViewData.A01();
                B53.A02(b53);
                return;
            case 106:
                C25159BrQ c25159BrQ = (C25159BrQ) this.A00;
                C26929Cls c26929Cls = c25159BrQ.A02;
                PeerDevice peerDevice = c25159BrQ.A00;
                C24750yX.A0G(peerDevice, 0);
                ActiveSessionsDetailMenuFragment activeSessionsDetailMenuFragment = c26929Cls.A00;
                CHG chg = MigBottomSheetDialogFragment.A00;
                InterfaceC30076E7n interfaceC30076E7n = activeSessionsDetailMenuFragment.A00;
                if (interfaceC30076E7n != null) {
                    interfaceC30076E7n.CP6(peerDevice);
                }
                ActiveSessionsDetailMenuFragment.A06(activeSessionsDetailMenuFragment, "armadillo_active_sessions_remove");
                activeSessionsDetailMenuFragment.A0z();
                return;
            case 107:
                AbstractC22357AkI.A18(dialogInterface);
                C27644CzF.A00((C27644CzF) this.A00);
                return;
            case MinidumpReader.MODULE_FULL_SIZE /* 108 */:
                C24750yX.A0G(dialogInterface, 0);
                C27854DAh c27854DAh = (C27854DAh) this.A00;
                Long l3 = c27854DAh.A0J;
                if (l3 != null) {
                    long jLongValue3 = l3.longValue();
                    C27854DAh.A03(c27854DAh, AbstractC93744aC.A0k(AbstractC165607oQ.A09(c27854DAh.A0B), 2132032583));
                    ((C34422GQo) C273418w.A0D(c27854DAh.A09)).A06(new DP8(c27854DAh, 1), jLongValue3);
                }
                dialogInterface.dismiss();
                return;
            case 109:
                c62112rgA0A = C18O.A0A(C273418w.A03(((C27750D2l) this.A00).A00), "messenger_business_promode_enablement_flow_turn_off_dialog_cancel");
                if (c62112rgA0A.isSampled()) {
                    C62112rg.A06(c62112rgA0A, "promode_enablement_flow");
                    AbstractC22356AkH.A19(new C23274B0g(), c62112rgA0A, "entrypoint", "settings");
                    c62112rgA0A.A6X("page_id", null);
                    c62112rgA0A.Beo();
                }
                dialogInterface.dismiss();
                return;
            case 110:
                UnfriendBottomSheetDialogFragment unfriendBottomSheetDialogFragment = (UnfriendBottomSheetDialogFragment) this.A00;
                UnfriendBottomSheetDialogFragment.A06(EnumC81693qi.A0W, unfriendBottomSheetDialogFragment);
                C26971CmZ c26971CmZ = (C26971CmZ) C272118f.A01(69402);
                InterfaceC30122E9i interfaceC30122E9i = unfriendBottomSheetDialogFragment.A03;
                if (interfaceC30122E9i != null) {
                    interfaceC30122E9i.C7A(C1CQ.CAN_REQUEST);
                }
                C1CQ c1cq = C1CQ.CAN_REQUEST;
                c26971CmZ.A00 = c1cq;
                FbUserSession fbUserSession6 = unfriendBottomSheetDialogFragment.fbUserSession;
                unfriendBottomSheetDialogFragment.requireContext();
                User user = unfriendBottomSheetDialogFragment.A04;
                if (user == null) {
                    str6 = "loadedUser";
                } else {
                    D9W.A01(fbUserSession6, c1cq, user);
                    AnonymousClass067 anonymousClass067 = GraphQlCallInput.A02;
                    String str25 = unfriendBottomSheetDialogFragment.A05;
                    if (str25 != null) {
                        C06T c06tA0Q = AbstractC93734aB.A0Q(anonymousClass067, str25, "unfriended_user_id");
                        C2KN c2kn = unfriendBottomSheetDialogFragment.A00;
                        String strA00 = "OTHER";
                        if (c2kn != null) {
                            int iOrdinal = c2kn.ordinal();
                            if (iOrdinal == 48) {
                                strA00 = ECE.A00(333);
                            } else if (iOrdinal == 47) {
                                strA00 = AbstractC93724aA.A00(772);
                            } else if (iOrdinal == 17) {
                                strA00 = "MESSENGER_IMMERSIVE_PROFILE";
                            } else if (iOrdinal == 13) {
                                strA00 = "MESSENGER_THREADVIEW_GROUP_MEMBERS";
                            }
                        }
                        GraphQlQueryParamSet graphQlQueryParamSetA0E = AbstractC93744aC.A0E(c06tA0Q, strA00, Property.SYMBOL_Z_ORDER_SOURCE);
                        GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0E, "input");
                        C99824lL c99824lLA00 = AbstractC62142rk.A00(graphQlQueryParamSetA0E, new C84803wu(BCF.class, "MsgrFriendRemoveQuery", null, "input", "fbandroid", 1075939879, 384, 1067730872L, 1067730872L, false, true));
                        FbUserSession fbUserSession7 = unfriendBottomSheetDialogFragment.fbUserSession;
                        unfriendBottomSheetDialogFragment.getContext();
                        C1E6.A0E(C28534DcO.A00(unfriendBottomSheetDialogFragment, 60), AbstractC93744aC.A0T(fbUserSession7, c99824lLA00), AbstractC22358AkJ.A10());
                        unfriendBottomSheetDialogFragment.A0z();
                        return;
                    }
                    str6 = "loadedUserId";
                }
                C24750yX.A0O(str6);
                throw C0RU.createAndThrow();
            case 111:
                dialogInterface.dismiss();
                UnfriendBottomSheetDialogFragment.A06(EnumC81693qi.A0O, (UnfriendBottomSheetDialogFragment) this.A00);
                return;
            case 112:
                dialogInterface.dismiss();
                B4Y b4y = (B4Y) this.A00;
                b4y.A1X();
                b4y.A1Y();
                return;
            case 113:
                PromptResponsesThreeDotMenusBottomSheetFragment promptResponsesThreeDotMenusBottomSheetFragment = (PromptResponsesThreeDotMenusBottomSheetFragment) this.A00;
                CHG chg2 = MigBottomSheetDialogFragment.A00;
                CT4 ct4 = promptResponsesThreeDotMenusBottomSheetFragment.A04;
                if (ct4 == null) {
                    str6 = "promptService";
                } else {
                    PromptArgs promptArgs = promptResponsesThreeDotMenusBottomSheetFragment.A02;
                    if (promptArgs != null) {
                        String str26 = promptArgs.A03;
                        C24750yX.A0G(str26, 0);
                        MailboxFeature mailboxFeature = (MailboxFeature) AbstractC29061Hl.A06(ct4.A00, 68617);
                        long j = Long.parseLong(str26);
                        InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeature, 0);
                        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
                        C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rA0P, new C28276DSw(22, j, mailboxFeature, mailboxFutureImplA04), false);
                        promptResponsesThreeDotMenusBottomSheetFragment.A10();
                        promptResponsesThreeDotMenusBottomSheetFragment.getParentFragmentManager().A0v();
                        return;
                    }
                    str6 = "promptArgs";
                }
                C24750yX.A0O(str6);
                throw C0RU.createAndThrow();
            case 114:
                QrCodeBottomSheetFragment qrCodeBottomSheetFragment = (QrCodeBottomSheetFragment) this.A00;
                CHG chg3 = MigBottomSheetDialogFragment.A00;
                D3U d3u = qrCodeBottomSheetFragment.A02;
                String str27 = (d3u == null || (liveData = d3u.A01) == null || (bSf = (BSf) liveData.getValue()) == null) ? null : bSf.A05;
                GLO glo = (GLO) C273418w.A0D(qrCodeBottomSheetFragment.A0C);
                if (str27 == null) {
                    str27 = "";
                }
                AbstractC22363AkO.A1X(GLO.A00(glo), "request_reset_qr_code", str27);
                C22724AqU c22724AqUA0S8 = AbstractC22357AkI.A0S(qrCodeBottomSheetFragment.A0A);
                ThreadSummary threadSummary = qrCodeBottomSheetFragment.A01;
                c22724AqUA0S8.A03(new CommunityMessagingLoggerModel(null, null, null, null, null, null, null, "reset_qr_link_confirmation", ThreadKey.A0a(threadSummary != null ? threadSummary.A0i : null) ? "chat_reset_qr_code" : "community_reset_qr_code", ThreadKey.A0a(threadSummary != null ? threadSummary.A0i : null) ? "chat_qr_code" : "community_qr_code", null, null));
                C22589Ao8.A09(qrCodeBottomSheetFragment, AbstractC93754aD.A10(), 41);
                return;
            case 115:
                QrCodeBottomSheetFragment qrCodeBottomSheetFragment2 = (QrCodeBottomSheetFragment) this.A00;
                CHG chg4 = MigBottomSheetDialogFragment.A00;
                c22724AqUA0S = AbstractC22357AkI.A0S(qrCodeBottomSheetFragment2.A0A);
                ThreadSummary threadSummary2 = qrCodeBottomSheetFragment2.A01;
                str3 = ThreadKey.A0a(threadSummary2 != null ? threadSummary2.A0i : null) ? "chat_qr_code" : "community_qr_code";
                co8 = null;
                str4 = "reset_qr_link_confirmation";
                str5 = "dismiss";
                communityMessagingLoggerModel = new CommunityMessagingLoggerModel(co8, co8, co8, co8, co8, co8, co8, str4, str5, str3, co8, co8);
                c22724AqUA0S.A03(communityMessagingLoggerModel);
                dialogInterface.dismiss();
                return;
            case 116:
                QrCodeFragment qrCodeFragment = (QrCodeFragment) this.A00;
                BSf bSf2 = (BSf) ((C23102Ax9) qrCodeFragment.A0C.getValue()).A01.getValue();
                String str28 = bSf2 != null ? bSf2.A05 : null;
                GLO glo2 = (GLO) C273418w.A0D(qrCodeFragment.A0A);
                if (qrCodeFragment.A00 != null) {
                    if (str28 == null) {
                        str28 = "";
                    }
                    AbstractC22363AkO.A1X(GLO.A00(glo2), "request_reset_qr_code", str28);
                    C22589Ao8.A09(qrCodeFragment, AbstractC93754aD.A10(), 42);
                    return;
                }
                str6 = "fbUserSession";
                C24750yX.A0O(str6);
                throw C0RU.createAndThrow();
            case 117:
                ((C0CN) this.A00).element = i;
                return;
            case 118:
                C23110AxH c23110AxH = (C23110AxH) ((MsgrQuicksnapAudiencePickerFragment) this.A00).A09.getValue();
                MsgrQuicksnapAudienceList msgrQuicksnapAudienceList = c23110AxH.A02;
                if (msgrQuicksnapAudienceList == null) {
                    throw AnonymousClass001.A0O();
                }
                C0WC c0wc = c23110AxH.A0E;
                BSW bsw = (BSW) c0wc.getValue();
                BSW.A01(bsw, C0RG.A0C, bsw.A02, bsw.A03, c0wc);
                AbstractC42681u7.A02(null, null, new C22471AmB(c0wc.getValue(), msgrQuicksnapAudienceList, c23110AxH, null, 0), ViewModelKt.getViewModelScope(c23110AxH), 3);
                return;
            case 119:
                AbstractC22352AkD.A1Q(this.A00);
                return;
            case HucClient.BODY_UPLOAD_TIMEOUT_SECONDS /* 120 */:
                C5Y c5y = (C5Y) this.A00;
                C5Y.A01(c5y.A01, c5y, C0RG.A01);
                return;
            case 121:
                C5Y c5y2 = (C5Y) this.A00;
                C5Y.A01(c5y2.A01, c5y2, C0RG.A00);
                return;
            case 122:
                C27792D4l c27792D4lA00 = C22539AnJ.A00((C176248Ks) this.A00);
                c27792D4lA00.A01 = EnumC26023CNx.A04;
                c27792D4lA00.A00 = CO3.A0B;
                c27792D4lA00.A01();
                return;
            case 123:
                C176248Ks c176248Ks = (C176248Ks) this.A00;
                C22539AnJ c22539AnJA00 = C176248Ks.A00(c176248Ks);
                FbUserSession fbUserSession8 = c176248Ks.A04;
                C27792D4l c27792D4lA02 = c22539AnJA00.A02(CO6.A01, fbUserSession8);
                c27792D4lA02.A01 = EnumC26023CNx.A04;
                c27792D4lA02.A00 = CO3.A0E;
                c27792D4lA02.A01();
                ((C201319gs) C273418w.A0D(c176248Ks.A07)).A00(fbUserSession8);
                return;
            case 124:
            case AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS /* 125 */:
                return;
            case 126:
                AbstractC1072652a.A01((View) this.A00);
                return;
            case StringTreeSet.OFFSET_BASE_ENCODING /* 127 */:
                FullScreenMediaViewFragment fullScreenMediaViewFragment = (FullScreenMediaViewFragment) this.A00;
                C27606CyT c27606CyT2 = fullScreenMediaViewFragment.A02;
                if (c27606CyT2 == null) {
                    str8 = "mediaManagerLogger";
                } else if (fullScreenMediaViewFragment.A01 == null) {
                    str8 = "fbUserSession";
                } else {
                    c27606CyT2.A01("MEDIA_MANAGER_DELETE_CONFIRM", "SURFACE", "SINGLE_MEDIA_VIEW");
                    MediaItem mediaItem = fullScreenMediaViewFragment.A03;
                    if (mediaItem == null) {
                        return;
                    }
                    D9E d9e = fullScreenMediaViewFragment.A04;
                    if (d9e != null) {
                        C22605AoO c22605AoOA01 = C22605AoO.A01(fullScreenMediaViewFragment, 49);
                        C22386Akm c22386Akm = new C22386Akm(fullScreenMediaViewFragment, 0);
                        D9E.A00(d9e).A01("MEDIA_MANAGER_DELETE_CLICK", "SURFACE", "SINGLE_MEDIA_VIEW");
                        AbstractC22357AkI.A0G(d9e.A07).A00(d9e.A04, AbstractC16250gj.A1E(mediaItem));
                        D9E.A02(d9e, c22605AoOA01, c22386Akm);
                        return;
                    }
                    str8 = "viewData";
                }
                C24750yX.A0O(str8);
                throw C0RU.createAndThrow();
            case 128:
                FullScreenMediaViewFragment fullScreenMediaViewFragment2 = (FullScreenMediaViewFragment) this.A00;
                c27606CyT = fullScreenMediaViewFragment2.A02;
                if (c27606CyT != null) {
                    if (fullScreenMediaViewFragment2.A01 != null) {
                        str9 = "SURFACE";
                        str10 = "SINGLE_MEDIA_VIEW";
                        c27606CyT.A01("MEDIA_MANAGER_DELETE_CANCEL", str9, str10);
                        dialogInterface.dismiss();
                        return;
                    }
                    str6 = "fbUserSession";
                    C24750yX.A0O(str6);
                    throw C0RU.createAndThrow();
                }
                str6 = "mediaManagerLogger";
                C24750yX.A0O(str6);
                throw C0RU.createAndThrow();
            case 129:
                C23324B3t c23324B3t = (C23324B3t) this.A00;
                C27606CyT c27606CyT3 = c23324B3t.A01;
                if (c27606CyT3 != null) {
                    if (c23324B3t.A00 != null) {
                        c27606CyT3.A01("MEDIA_MANAGER_DELETE_CONFIRM", "SURFACE", "MEDIA_GALLERY");
                        D9E d9e2 = c23324B3t.A02;
                        if (d9e2 != null) {
                            D9E.A02(d9e2, null, new C22386Akm(c23324B3t, 4));
                            return;
                        }
                        str6 = "viewData";
                        C24750yX.A0O(str6);
                        throw C0RU.createAndThrow();
                    }
                    str6 = "fbUserSession";
                    C24750yX.A0O(str6);
                    throw C0RU.createAndThrow();
                }
                str6 = "mediaManagerLogger";
                C24750yX.A0O(str6);
                throw C0RU.createAndThrow();
            case 130:
                C23324B3t c23324B3t2 = (C23324B3t) this.A00;
                c27606CyT = c23324B3t2.A01;
                if (c27606CyT != null) {
                    if (c23324B3t2.A00 != null) {
                        str9 = "SURFACE";
                        str10 = "MEDIA_GALLERY";
                        c27606CyT.A01("MEDIA_MANAGER_DELETE_CANCEL", str9, str10);
                        dialogInterface.dismiss();
                        return;
                    }
                    str6 = "fbUserSession";
                    C24750yX.A0O(str6);
                    throw C0RU.createAndThrow();
                }
                str6 = "mediaManagerLogger";
                C24750yX.A0O(str6);
                throw C0RU.createAndThrow();
            case 131:
                C23353B4z c23353B4z = (C23353B4z) this.A00;
                int i4 = C23353B4z.A0H;
                NotesAudienceControlType notesAudienceControlType = c23353B4z.A09;
                if (notesAudienceControlType != null) {
                    NotesAudienceControlType notesAudienceControlType2 = NotesAudienceControlType.A03;
                    str8 = "notesCreationLogger";
                    c81443qI = c23353B4z.A06;
                    if (notesAudienceControlType == notesAudienceControlType2) {
                        if (c81443qI != null) {
                            i2 = 11;
                            c81443qI.A07(i2);
                        }
                    } else if (c81443qI != null) {
                        i2 = 17;
                        c81443qI.A07(i2);
                    }
                    dialogInterface.dismiss();
                    return;
                }
                str8 = "selectedOptionTag";
                C24750yX.A0O(str8);
                throw C0RU.createAndThrow();
            case 132:
                C23353B4z c23353B4z2 = (C23353B4z) this.A00;
                int i5 = C23353B4z.A0H;
                NotesAudienceControlType notesAudienceControlType3 = c23353B4z2.A09;
                if (notesAudienceControlType3 != null) {
                    NotesAudienceControlType notesAudienceControlType4 = NotesAudienceControlType.A03;
                    str8 = "notesCreationLogger";
                    C81443qI c81443qI2 = c23353B4z2.A06;
                    if (notesAudienceControlType3 == notesAudienceControlType4) {
                        if (c81443qI2 != null) {
                            i3 = 12;
                            c81443qI2.A07(i3);
                            C23353B4z.A01(c23353B4z2);
                            return;
                        }
                    } else if (c81443qI2 != null) {
                        i3 = 18;
                        c81443qI2.A07(i3);
                        C23353B4z.A01(c23353B4z2);
                        return;
                    }
                }
                C24750yX.A0O(str8);
                throw C0RU.createAndThrow();
            case 133:
                c81443qI = ((B52) this.A00).A07;
                if (c81443qI == null) {
                    str6 = "notesCreationLogger";
                    C24750yX.A0O(str6);
                    throw C0RU.createAndThrow();
                }
                i2 = 9;
                c81443qI.A07(i2);
                dialogInterface.dismiss();
                return;
            case 134:
                B52 b52 = (B52) this.A00;
                C81443qI c81443qI3 = b52.A07;
                str6 = "notesCreationLogger";
                if (c81443qI3 != null) {
                    c81443qI3.A07(10);
                    C81443qI c81443qI4 = b52.A07;
                    if (c81443qI4 != null) {
                        if (b52.A06 != null) {
                            c81443qI4.A08(null, EnumC81693qi.A0Q, b52.A04, null, b52.A05, b52.A0D);
                            B52.A01(b52);
                            return;
                        }
                        str6 = "fbUserSession";
                    }
                }
                C24750yX.A0O(str6);
                throw C0RU.createAndThrow();
            case 135:
                C27561Cxa c27561Cxa = (C27561Cxa) this.A00;
                ((Dialog) c27561Cxa.A0E.getValue()).show();
                AbstractC22353AkE.A16(new C0219xd925b5e7(CoroutineExceptionHandler.Key, c27561Cxa), new C22689App(c27561Cxa, null, 17), c27561Cxa.A02).BUu(C22663ApP.A01(c27561Cxa, 17));
                return;
            case 136:
                C81433qH.A05(C81443qI.A00(AbstractC22355AkG.A0a((NotesCreationFragment) this.A00)), 2);
                dialogInterface.dismiss();
                return;
            case 137:
                NotesCreationFragment notesCreationFragment = (NotesCreationFragment) this.A00;
                C0K4 c0k4 = notesCreationFragment.A0X;
                C81443qI c81443qI5 = (C81443qI) c0k4.getValue();
                NotesAudienceControlType notesAudienceControlTypeA01 = ((C126815yE) C273418w.A0D(c81443qI5.A01)).A01();
                C81443qI.A00(c81443qI5);
                C81433qH.A04(null, C81443qI.A00(c81443qI5), false, null, 3, 0, C81433qH.A00(notesAudienceControlTypeA01), Integer.MIN_VALUE, Integer.MIN_VALUE);
                D4K.A00(notesCreationFragment);
                C81443qI c81443qI6 = (C81443qI) c0k4.getValue();
                C2KO c2ko = C2KO.A0l;
                EnumC131656Hr enumC131656Hr = notesCreationFragment.A03;
                EnumC81693qi enumC81693qi = EnumC81693qi.A0Q;
                FbUserSession fbUserSession9 = notesCreationFragment.A05;
                if (fbUserSession9 != null) {
                    Long lA0c = C18O.A0c(((FbUserSessionImpl) fbUserSession9).A00);
                    MusicData musicData = notesCreationFragment.A0F;
                    C81443qI.A04(enumC81693qi, notesCreationFragment.A02, enumC131656Hr, c2ko, c81443qI6, lA0c, null, musicData != null ? Long.valueOf(musicData.A01) : null, null);
                    NotesCreationFragment.A0D(notesCreationFragment);
                    return;
                }
                str6 = "fbUserSession";
                C24750yX.A0O(str6);
                throw C0RU.createAndThrow();
            case 138:
                NotesCreationFragment notesCreationFragment2 = (NotesCreationFragment) this.A00;
                D4K.A00(notesCreationFragment2);
                C81443qI c81443qIA0a = AbstractC22355AkG.A0a(notesCreationFragment2);
                C2KO c2ko2 = C2KO.A0l;
                EnumC131656Hr enumC131656Hr2 = notesCreationFragment2.A03;
                EnumC81693qi enumC81693qi2 = EnumC81693qi.A0Q;
                FbUserSession fbUserSession10 = notesCreationFragment2.A05;
                if (fbUserSession10 != null) {
                    C81443qI.A04(enumC81693qi2, notesCreationFragment2.A02, enumC131656Hr2, c2ko2, c81443qIA0a, C18O.A0c(((FbUserSessionImpl) fbUserSession10).A00), null, null, null);
                    NotesCreationFragment.A0D(notesCreationFragment2);
                    return;
                }
                str6 = "fbUserSession";
                C24750yX.A0O(str6);
                throw C0RU.createAndThrow();
            case 141:
                ((C142506lZ) this.A00).A04();
                return;
            case 142:
                AbstractC22357AkI.A18(dialogInterface);
                AbstractC22352AkD.A1R(this.A00);
                return;
            case 143:
                AbstractC22352AkD.A1Q(this.A00);
                return;
        }
    }
}
