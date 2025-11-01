package p000X;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.view.MenuItem;
import android.view.View;
import android.widget.CompoundButton;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import androidx.viewpager2.widget.ViewPager2;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;
import com.facebook.messaging.aibot.autopin.AiBotAutoPinNuxFragment;
import com.facebook.messaging.aibot.botpicker.ugcbot.creation.gallery.CircularCanvasCropOverlayView;
import com.facebook.messaging.aibot.botpicker.ugcbot.creation.gallery.ImageOverlayCropView;
import com.facebook.messaging.aibot.botpicker.ugcbot.creation.plugins.threadsettingsentrypoint.UgcCreationThreadSettingsActionButtonHeaderImplementation;
import com.facebook.messaging.aibot.botpicker.ugcbot.creation.viewmodels.AiBotCreationViewModel;
import com.facebook.messaging.aibot.nux.AiBotMentionsNuxFragmentV2;
import com.facebook.messaging.aibot.nux.Air131InvocationNuxFragment;
import com.facebook.messaging.aibot.nux.CommunityAiBotMentionsNuxFragment;
import com.facebook.messaging.aibot.plugins.core.threadsettings.groupbutton.ThreadSettingsAiBotAssocFbGroupButton;
import com.facebook.messaging.business.customerfeedback.view.CustomerFeedbackActivity;
import com.facebook.messaging.communitymessaging.adminassist.adminassistupsell.AdminAssistUpsellBottomSheet;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.communitymessaging.model.Community;
import com.facebook.messaging.communitymessaging.model.CommunityExtraData;
import com.facebook.messaging.communitymessaging.model.CommunityMessagingFbGroupType;
import com.facebook.messaging.communitymessaging.model.MemberRequestApprovalSetting;
import com.facebook.messaging.communitymessaging.plugins.communityinfo.editcommunitybutton.CommunityMessagingEditCommunityButtonImplementation;
import com.facebook.messaging.communitymessaging.plugins.memberrequest.communitymemberrequestsettingsrow.CommunityMemberRequestSettingsRowImplementation;
import com.facebook.messaging.data.communitymessaging.memberlist.model.CommunityMemberListSource;
import com.facebook.messaging.data.viewdata.threadsettings.magicwords.MagicWordsViewData;
import com.facebook.messaging.encryptedbackups.onetimecode.restoreflow.fragment.EbOneTimeCodeWaitFragment;
import com.facebook.messaging.encryptedbackups.onetimecode.restoreflow.viewmodel.EbOneTimeCodeRestoreViewModel;
import com.facebook.messaging.encryptedbackups.recoverycodemigration.fragment.EbEmployeeRecoveryCodeMigrationFragment;
import com.facebook.messaging.encryptedbackups.recoverycodemigration.fragment.EbProdRecoveryCodeMigrationFragment;
import com.facebook.messaging.events.plugins.p048qp.communitymessaging.CommunityEventBanner;
import com.facebook.messaging.magicwords.model.MagicWord;
import com.facebook.messaging.media.mediapicker.dialog.PickMediaDialogFragment;
import com.facebook.messaging.media.mediapicker.dialog.params.CropImageParams;
import com.facebook.messaging.media.mediapicker.dialog.params.PickMediaDialogParams;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.montage.composer.crop.CanvasOverlayCropOverlayView;
import com.facebook.messaging.nativepagereply.plugins.adscontextprovider.threadviewbanner.CTMAdsThreadViewBannerImplementation;
import com.facebook.messaging.nativepagereply.savedreplies.creation.p056ui.SwipeableSavedRepliesTrayCreationView;
import com.facebook.messaging.navigation.home.drawer.model.FolderNameDrawerFolderKey;
import com.facebook.messaging.publicchats.creatorcue.membershipmilestone.component.BroadcastChannelMembershipMilestoneBottomsheet;
import com.facebook.messaging.quicksnap.consumption.viewer.MsgrQuicksnapViewerFragment;
import com.facebook.messaging.rtc.incall.impl.coplay.views.CoplayPlayerView;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.messaging.viewonce.nux.ViewOnceMessageNuxFragment;
import com.facebook.messaging.viewonce.nux.ViewOnceMessageViewedEducationFragment;
import com.facebook.messaging.wellbeing.ondevicenudity.userconsent.view.NudityProtectionDefaultOnNuxFragment;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.p104rp.platform.metaai.rsys.MetaAiRsysSdkRealTimeSession;
import com.facebook.p116ui.emoji.model.BasicEmoji;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.smartcapture.logging.C0251MC;
import com.facebook.stickers.store.StickerStoreActivity;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;
import com.facebook.xapp.messaging.publicchats.join.jointointeract.ChannelJoinToInteractBottomSheetFragment;
import com.facebook.xapp.messaging.threadview.renderer.audio.voicetranscription.VoiceTranscriptionLearnMoreFragment;
import com.google.common.base.Preconditions;
import com.google.common.collect.SingletonImmutableSet;
import com.mapbox.mapboxsdk.C0424R;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;

/* loaded from: classes6.dex */
public final class DFI implements View.OnClickListener {

    /* renamed from: $t */
    public final int f1189$t;
    public final Object A00;
    public final Object A01;

    public DFI(DialogC23010AvO dialogC23010AvO, C23067AwY c23067AwY, int i) {
        this.f1189$t = i;
        if (71 - i != 0) {
            this.A00 = dialogC23010AvO;
            this.A01 = c23067AwY;
        } else {
            this.A01 = c23067AwY;
            this.A00 = dialogC23010AvO;
        }
    }

    public static int A00(DFI dfi, int i) {
        int iA05 = C0DX.A05(i);
        ViewOnceMessageNuxFragment.A06((FbUserSession) dfi.A00, (ViewOnceMessageNuxFragment) dfi.A01);
        return iA05;
    }

    public static DFI A01(Object obj, Object obj2, int i) {
        return new DFI(obj, obj2, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:339:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:597:0x0e7c  */
    /* JADX WARN: Removed duplicated region for block: B:600:0x0ebf  */
    /* JADX WARN: Removed duplicated region for block: B:603:0x0ec8  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) throws NumberFormatException {
        int iA05;
        int i;
        Rect rect;
        C62112rg c62112rgA02;
        ImageOverlayCropView imageOverlayCropView;
        String str;
        ThreadKey threadKeyA0a;
        ThreadKey threadKeyA0a2;
        String str2;
        C41681s6 c41681s6;
        String str3;
        DU2 du2;
        switch (this.f1189$t) {
            case 0:
                iA05 = C0DX.A05(1447127608);
                HTZ htz = (HTZ) this.A01;
                InterfaceC44543KyP interfaceC44543KyPA0A = htz.A0A();
                if (interfaceC44543KyPA0A != null) {
                    AbstractC22360AkL.A1M(htz, AbstractC22355AkG.A0k(htz), interfaceC44543KyPA0A, this.A00);
                }
                i = 1430941588;
                C0DX.A0B(i, iA05);
                return;
            case 1:
                iA05 = C0DX.A05(1120745298);
                Uri uriA0G = AbstractC93734aB.A0G("https://www.facebook.com/help/messenger-app/820841429347610?ref=learn_more");
                C140926iV c140926iVA0d = AbstractC22359AkK.A0d();
                if (c140926iVA0d != null) {
                    c140926iVA0d.A0M((Context) this.A00, uriA0G, (FbUserSession) this.A01, "ResourcesScope.createXmaPreviewSettingBody");
                } else {
                    AbstractC10200Or.A0B((Context) this.A00, AbstractC93734aB.A0D(uriA0G));
                }
                i = -1961186374;
                C0DX.A0B(i, iA05);
                return;
            case 2:
                iA05 = C0DX.A05(946062981);
                C273418w c273418w = (C273418w) this.A00;
                CHG chg = MigBottomSheetDialogFragment.A00;
                C82J c82j = (C82J) C273418w.A0D(c273418w);
                AiBotAutoPinNuxFragment aiBotAutoPinNuxFragment = (AiBotAutoPinNuxFragment) this.A01;
                Context contextRequireContext = aiBotAutoPinNuxFragment.requireContext();
                C273418w.A0G(aiBotAutoPinNuxFragment.A00);
                C82J.A01(aiBotAutoPinNuxFragment.requireActivity(), contextRequireContext, c82j, Long.parseLong(C34781ei.A0E(aiBotAutoPinNuxFragment.fbUserSession)), true);
                C2J8 c2j8A0d = AbstractC22357AkI.A0d(aiBotAutoPinNuxFragment.A01);
                AbstractC22356AkH.A1J(aiBotAutoPinNuxFragment);
                C2J8.A0N(c2j8A0d, "meta_ai_pinned_thread_nux_unpin", 49);
                aiBotAutoPinNuxFragment.A0z();
                i = 512308227;
                C0DX.A0B(i, iA05);
                return;
            case 3:
                iA05 = C0DX.A05(909851932);
                B5Z b5z = (B5Z) this.A01;
                Integer num = b5z.A0D;
                Integer num2 = C0RG.A00;
                if (num == num2) {
                    i = 2094485340;
                } else if (b5z.A0F) {
                    CircularCanvasCropOverlayView circularCanvasCropOverlayView = b5z.A05;
                    if (circularCanvasCropOverlayView != null) {
                        rect = circularCanvasCropOverlayView.A0E;
                        if (rect != null) {
                            ViewModel viewModelA0J = AbstractC22353AkE.A0J(b5z.A0P);
                            C29038Dm0.A00(new P1K(rect.left, rect.top, rect.width(), rect.height(), 0), viewModelA0J, ViewModelKt.getViewModelScope(viewModelA0J), 27);
                        }
                    }
                    DA3 da3A0X = AbstractC22358AkJ.A0X(b5z.A0L);
                    C0K4 c0k4 = b5z.A0P;
                    C2ON c2onA01 = AiBotCreationViewModel.A01(c0k4);
                    String strA08 = AiBotCreationViewModel.A08(c0k4);
                    String strA07 = AiBotCreationViewModel.A07(c0k4);
                    C24750yX.A0G(strA07, 2);
                    c62112rgA02 = DA3.A02(da3A0X);
                    if (c62112rgA02.isSampled()) {
                        AbstractC22363AkO.A17(c2onA01, c62112rgA02, strA07, "image_crop_chat_background_clicked", strA08);
                    }
                    imageOverlayCropView = b5z.A06;
                    if (imageOverlayCropView != null) {
                        imageOverlayCropView.A01((Uri) this.A00, B5Z.A0Q, num2);
                    }
                    B5Z.A04(b5z, num2);
                    i = 1052861902;
                } else {
                    CanvasOverlayCropOverlayView canvasOverlayCropOverlayView = b5z.A09;
                    if (canvasOverlayCropOverlayView != null) {
                        rect = canvasOverlayCropOverlayView.A0I;
                        if (rect != null) {
                        }
                    }
                    DA3 da3A0X2 = AbstractC22358AkJ.A0X(b5z.A0L);
                    C0K4 c0k42 = b5z.A0P;
                    C2ON c2onA012 = AiBotCreationViewModel.A01(c0k42);
                    String strA082 = AiBotCreationViewModel.A08(c0k42);
                    String strA072 = AiBotCreationViewModel.A07(c0k42);
                    C24750yX.A0G(strA072, 2);
                    c62112rgA02 = DA3.A02(da3A0X2);
                    if (c62112rgA02.isSampled()) {
                    }
                    imageOverlayCropView = b5z.A06;
                    if (imageOverlayCropView != null) {
                    }
                    B5Z.A04(b5z, num2);
                    i = 1052861902;
                }
                C0DX.A0B(i, iA05);
                return;
            case 4:
                iA05 = C0DX.A05(675285478);
                B5Z b5z2 = (B5Z) this.A01;
                Integer num3 = b5z2.A0D;
                Integer num4 = C0RG.A01;
                if (num3 == num4) {
                    i = 1230387653;
                } else {
                    DA3 da3A0X3 = AbstractC22358AkJ.A0X(b5z2.A0L);
                    C0K4 c0k43 = b5z2.A0P;
                    C2ON c2onA013 = AiBotCreationViewModel.A01(c0k43);
                    String strA083 = AiBotCreationViewModel.A08(c0k43);
                    String strA073 = AiBotCreationViewModel.A07(c0k43);
                    C24750yX.A0G(strA073, 2);
                    C62112rg c62112rgA022 = DA3.A02(da3A0X3);
                    if (c62112rgA022.isSampled()) {
                        AbstractC22363AkO.A17(c2onA013, c62112rgA022, strA073, "image_crop_chat_profile_clicked", strA083);
                    }
                    B5Z.A03(b5z2, C0RG.A00);
                    Uri uri = b5z2.A01;
                    if (uri == null) {
                        uri = (Uri) this.A00;
                    }
                    ImageOverlayCropView imageOverlayCropView2 = b5z2.A06;
                    if (imageOverlayCropView2 != null) {
                        imageOverlayCropView2.A01(uri, B5Z.A0Q, num4);
                    }
                    B5Z.A04(b5z2, num4);
                    i = 1039936643;
                }
                C0DX.A0B(i, iA05);
                return;
            case 5:
                iA05 = C0DX.A05(-2024376343);
                UgcCreationThreadSettingsActionButtonHeaderImplementation ugcCreationThreadSettingsActionButtonHeaderImplementation = (UgcCreationThreadSettingsActionButtonHeaderImplementation) this.A01;
                InterfaceC30131E9r interfaceC30131E9rA0f = AbstractC22361AkM.A0f(ugcCreationThreadSettingsActionButtonHeaderImplementation.A01);
                MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSessionAhw = interfaceC30131E9rA0f.Ahw();
                String strA01 = metaAiRsysSdkRealTimeSessionAhw != null ? metaAiRsysSdkRealTimeSessionAhw.A01() : null;
                ThreadKey threadKey = ugcCreationThreadSettingsActionButtonHeaderImplementation.A02;
                if (C24750yX.areEqual(strA01, threadKey != null ? C18O.A0g(threadKey) : null)) {
                    Context context = ugcCreationThreadSettingsActionButtonHeaderImplementation.A00;
                    C29682Dwb c29682DwbA01 = C29682Dwb.A01(interfaceC30131E9rA0f, 22);
                    C24750yX.A0G(context, 1);
                    C23061AwO c23061AwOA0b = AbstractC165637oT.A0b(context);
                    c23061AwOA0b.A0M(2132022246);
                    c23061AwOA0b.A05(2132022245);
                    DDF.A04(c23061AwOA0b, c29682DwbA01, 11, 2132022247);
                    c23061AwOA0b.A0B(DialogInterfaceOnClickListenerC27883DBx.A00, 2132033822);
                    c23061AwOA0b.A03();
                } else {
                    Cu0 cu0 = B5X.A0A;
                    InterfaceC875145m interfaceC875145mA00 = AbstractC44921yC.A00(view);
                    EnumC25885CIf enumC25885CIf = EnumC25885CIf.A03;
                    C2ON c2on = C2ON.A0u;
                    C5TO c5to = (C5TO) this.A00;
                    cu0.A00(c2on, interfaceC875145mA00, enumC25885CIf, "", String.valueOf(c5to != null ? c5to.A04 : null), false);
                }
                DA3 da3 = (DA3) AbstractC272018e.A05(82350);
                C5TO c5to2 = (C5TO) this.A00;
                String strValueOf = String.valueOf(c5to2 != null ? c5to2.A04 : null);
                C56332fO c56332fOA01 = DA3.A01(da3);
                if (C0JZ.A00(c56332fOA01)) {
                    AbstractC22356AkH.A18(c56332fOA01, AbstractC22361AkM.A0k(c56332fOA01, "thread_details_edit_ai_button_clicked", strValueOf));
                }
                i = 941835404;
                C0DX.A0B(i, iA05);
                return;
            case 6:
                iA05 = C0DX.A05(2140347381);
                AiBotMentionsNuxFragmentV2 aiBotMentionsNuxFragmentV2 = (AiBotMentionsNuxFragmentV2) this.A01;
                CHG chg2 = MigBottomSheetDialogFragment.A00;
                C2J8 c2j8 = aiBotMentionsNuxFragmentV2.A02;
                if (c2j8 != null) {
                    FbUserSession fbUserSession = (FbUserSession) this.A00;
                    C2ON c2onA06 = AiBotMentionsNuxFragmentV2.A06(aiBotMentionsNuxFragmentV2);
                    ThreadKey threadKeyA0B = AiBotMentionsNuxFragmentV2.A0B(aiBotMentionsNuxFragmentV2);
                    Bundle bundle = aiBotMentionsNuxFragmentV2.mArguments;
                    c2j8.A0Y(c2onA06, fbUserSession, threadKeyA0B, bundle != null ? bundle.getBoolean("AiBotMentionsNuxFragmentV2.enable_unified_nux") : false);
                    aiBotMentionsNuxFragmentV2.A0z();
                    i = -715339411;
                    C0DX.A0B(i, iA05);
                    return;
                }
                str = "logger";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 7:
                iA05 = C0DX.A05(-1071570654);
                AiBotMentionsNuxFragmentV2 aiBotMentionsNuxFragmentV22 = (AiBotMentionsNuxFragmentV2) this.A01;
                CHG chg3 = MigBottomSheetDialogFragment.A00;
                C2J8 c2j82 = aiBotMentionsNuxFragmentV22.A02;
                if (c2j82 != null) {
                    FbUserSession fbUserSession2 = (FbUserSession) this.A00;
                    C2ON c2onA062 = AiBotMentionsNuxFragmentV2.A06(aiBotMentionsNuxFragmentV22);
                    ThreadKey threadKeyA0B2 = AiBotMentionsNuxFragmentV2.A0B(aiBotMentionsNuxFragmentV22);
                    C24750yX.A0G(fbUserSession2, 0);
                    C2J8.A08(c2onA062, C2J9.A00(threadKeyA0B2), c2j82, AbstractC165647oU.A0W(threadKeyA0B2), "learn_more", 10);
                    C143036mS c143036mS = aiBotMentionsNuxFragmentV22.A00;
                    if (c143036mS != null) {
                        Context contextRequireContext2 = aiBotMentionsNuxFragmentV22.requireContext();
                        C143036mS.A03(c143036mS);
                        C143036mS.A0C(contextRequireContext2, fbUserSession2, c143036mS, null, C34781ei.A06(), false);
                        i = -1232295302;
                        C0DX.A0B(i, iA05);
                        return;
                    }
                    str = "aiBotNuxUtils";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                str = "logger";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 8:
                iA05 = C0DX.A05(-1590648012);
                Air131InvocationNuxFragment air131InvocationNuxFragment = (Air131InvocationNuxFragment) this.A01;
                CHG chg4 = MigBottomSheetDialogFragment.A00;
                C2J8 c2j83 = air131InvocationNuxFragment.A03;
                if (c2j83 != null) {
                    C2ON c2onA063 = Air131InvocationNuxFragment.A06(air131InvocationNuxFragment);
                    Bundle bundle2 = air131InvocationNuxFragment.mArguments;
                    if (bundle2 == null || (threadKeyA0a = AbstractC22352AkD.A0a(bundle2, "Air131InvocationNuxFragment.thread_key")) == null) {
                        threadKeyA0a = null;
                    }
                    C2J8.A07(c2onA063, C2J9.A00(threadKeyA0a), c2j83, AbstractC165647oU.A0W(threadKeyA0a), "learn_more");
                }
                C143036mS c143036mS2 = air131InvocationNuxFragment.A01;
                if (c143036mS2 != null) {
                    FbUserSession fbUserSession3 = (FbUserSession) this.A00;
                    Context contextRequireContext3 = air131InvocationNuxFragment.requireContext();
                    C24750yX.A0G(fbUserSession3, 0);
                    C143036mS.A03(c143036mS2);
                    C1BN.A0A();
                    C143036mS.A0C(contextRequireContext3, fbUserSession3, c143036mS2, null, C18O.A0l(C1CO.A08(), C18M.A00(1390), 36884002333853186L), false);
                    i = 124740659;
                    C0DX.A0B(i, iA05);
                    return;
                }
                str = "aiBotNuxUtils";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 9:
                iA05 = C0DX.A05(1276912724);
                CommunityAiBotMentionsNuxFragment communityAiBotMentionsNuxFragment = (CommunityAiBotMentionsNuxFragment) this.A01;
                CHG chg5 = MigBottomSheetDialogFragment.A00;
                C2J8 c2j84 = communityAiBotMentionsNuxFragment.A02;
                if (c2j84 != null) {
                    FbUserSession fbUserSession4 = (FbUserSession) this.A00;
                    Bundle bundle3 = communityAiBotMentionsNuxFragment.mArguments;
                    C2ON c2onA0H = AbstractC22356AkH.A0H(bundle3 != null ? bundle3.getSerializable("arg_entry_point") : null);
                    Bundle bundle4 = communityAiBotMentionsNuxFragment.mArguments;
                    if (bundle4 == null || (threadKeyA0a2 = AbstractC22352AkD.A0a(bundle4, "arg_thread_key")) == null) {
                        threadKeyA0a2 = null;
                    }
                    c2j84.A0Y(c2onA0H, fbUserSession4, threadKeyA0a2, false);
                    AbstractC22363AkO.A12(communityAiBotMentionsNuxFragment);
                    communityAiBotMentionsNuxFragment.A0z();
                    i = 1985233850;
                    C0DX.A0B(i, iA05);
                    return;
                }
                str = "logger";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 10:
                iA05 = C0DX.A05(914447367);
                C5TO c5to3 = (C5TO) this.A00;
                if (c5to3 != null && (str2 = c5to3.A08) != null) {
                    ThreadSettingsAiBotAssocFbGroupButton threadSettingsAiBotAssocFbGroupButton = (ThreadSettingsAiBotAssocFbGroupButton) this.A01;
                    C45611zV c45611zVA0f = AbstractC22358AkJ.A0f();
                    Integer num5 = C0RG.A15;
                    Context context2 = threadSettingsAiBotAssocFbGroupButton.A00;
                    try {
                        Uri uriA04 = C0C4.A04(str2);
                        if (uriA04 != null) {
                            FbUserSession fbUserSession5 = threadSettingsAiBotAssocFbGroupButton.A01;
                            c45611zVA0f.A0G(context2, uriA04, fbUserSession5, num5, ((FbUserSessionImpl) fbUserSession5).A00);
                        }
                    } catch (SecurityException | UnsupportedOperationException unused) {
                    }
                    IllegalStateException illegalStateExceptionA0O = AnonymousClass001.A0O();
                    C0DX.A0B(2036582571, iA05);
                    throw illegalStateExceptionA0O;
                }
                i = -487882565;
                C0DX.A0B(i, iA05);
                return;
            case 11:
                iA05 = C0DX.A05(-1747368115);
                ((Dialog) this.A00).dismiss();
                ((CustomerFeedbackActivity) this.A01).A01 = true;
                i = 53448777;
                C0DX.A0B(i, iA05);
                return;
            case 12:
                iA05 = C0DX.A05(570811140);
                AdminAssistUpsellBottomSheet adminAssistUpsellBottomSheet = (AdminAssistUpsellBottomSheet) this.A01;
                Context contextA03 = AbstractC22354AkF.A03(this.A00);
                CHG chg6 = MigBottomSheetDialogFragment.A00;
                AbstractC272018e.A05(82100);
                AbstractC165627oS.A0a().A03(new CommunityMessagingLoggerModel(null, null, adminAssistUpsellBottomSheet.A00, adminAssistUpsellBottomSheet.A01, null, null, "setup_in_fb_button", "admin_assit_upsell_bottomsheet", "transition_admin_assist_setup_to_fb", "channel_list", null, null));
                FbUserSession fbUserSession6 = adminAssistUpsellBottomSheet.fbUserSession;
                String str4 = adminAssistUpsellBottomSheet.A01;
                if (str4 == null) {
                    throw AnonymousClass001.A0O();
                }
                D01.A00(contextA03, fbUserSession6, str4);
                i = 1695963018;
                C0DX.A0B(i, iA05);
                return;
            case 13:
                iA05 = C0DX.A05(845296859);
                ((C25181Brm) this.A01).A03.A05.invoke();
                AbstractC22352AkD.A1T(this.A00);
                i = -1063775986;
                C0DX.A0B(i, iA05);
                return;
            case 14:
                iA05 = C0DX.A05(897668906);
                ((C25181Brm) this.A01).A03.A02.invoke();
                AbstractC22352AkD.A1T(this.A00);
                i = -819118757;
                C0DX.A0B(i, iA05);
                return;
            case 15:
                iA05 = C0DX.A05(-23391045);
                ((C25173Bre) this.A01).A01.A05.invoke();
                AbstractC22352AkD.A1T(this.A00);
                i = -577255238;
                C0DX.A0B(i, iA05);
                return;
            case 16:
                iA05 = C0DX.A05(-464012778);
                ((C25173Bre) this.A01).A01.A02.invoke();
                AbstractC22352AkD.A1T(this.A00);
                i = -232628099;
                C0DX.A0B(i, iA05);
                return;
            case 17:
                iA05 = C0DX.A05(1338469762);
                GQ3 gq3A0f = AbstractC22359AkK.A0f();
                C24750yX.A0F(view);
                C25173Bre c25173Bre = (C25173Bre) this.A01;
                MigColorScheme migColorScheme = c25173Bre.A04;
                EOX eoxA01 = gq3A0f.A01(view, migColorScheme);
                MenuItem menuItemAdd = eoxA01.A04.add(2132024456);
                AbstractC22359AkK.A18(menuItemAdd, EnumC34131dQ.A1h, (C45761zk) this.A00, migColorScheme);
                menuItemAdd.setOnMenuItemClickListener(new DEf(c25173Bre, 2));
                eoxA01.A01();
                i = 769784688;
                C0DX.A0B(i, iA05);
                return;
            case 18:
                iA05 = C0DX.A05(1169421190);
                CommunityMessagingEditCommunityButtonImplementation communityMessagingEditCommunityButtonImplementation = (CommunityMessagingEditCommunityButtonImplementation) this.A01;
                ThreadSummary threadSummary = communityMessagingEditCommunityButtonImplementation.A03;
                if (threadSummary == null) {
                    IllegalStateException illegalStateExceptionA0O2 = AnonymousClass001.A0O();
                    C0DX.A0B(-302346496, iA05);
                    throw illegalStateExceptionA0O2;
                }
                ThreadKey threadKeyA0b = AbstractC22352AkD.A0b(threadSummary);
                long jA0w = threadKeyA0b.A0w();
                AbstractC22357AkI.A0S(communityMessagingEditCommunityButtonImplementation.A02).A03(new CommunityMessagingLoggerModel(null, null, String.valueOf(jA0w), null, null, null, "edit_community_button", "community_settings", "render_edit_community_sheet", "messenger", null, null));
                C23334B4e.A0P.A00(AbstractC44921yC.A00(view), threadKeyA0b, Long.valueOf(jA0w), (Long) this.A00);
                i = -1618803792;
                C0DX.A0B(i, iA05);
                return;
            case 19:
                iA05 = C0DX.A05(1030560051);
                InterfaceC875145m interfaceC875145mA002 = AbstractC44921yC.A00(view);
                Community community = (Community) this.A00;
                MemberRequestApprovalSetting memberRequestApprovalSettingA03 = community.A03();
                C24750yX.A0C(memberRequestApprovalSettingA03);
                CommunityMessagingFbGroupType communityMessagingFbGroupType = community.A0L;
                if (communityMessagingFbGroupType == null) {
                    communityMessagingFbGroupType = CommunityMessagingFbGroupType.A03;
                }
                C27797D4s c27797D4s = new C27797D4s();
                String str5 = community.A0T;
                C24750yX.A0C(str5);
                String str6 = community.A0U;
                c27797D4s.A02(new CommunityExtraData(null, null, C18N.A0g(), null, null, null, str5, null, AbstractC93734aB.A09(str6)));
                c27797D4s.A02(CommunityMemberListSource.A0K);
                c27797D4s.A02(memberRequestApprovalSettingA03);
                ParcelableSecondaryData parcelableSecondaryDataA00 = C27797D4s.A00(communityMessagingFbGroupType, c27797D4s);
                C27775D3n c27775D3n = C23338B4i.A0d;
                CommunityMemberRequestSettingsRowImplementation communityMemberRequestSettingsRowImplementation = (CommunityMemberRequestSettingsRowImplementation) this.A01;
                c27775D3n.A01(interfaceC875145mA002, EnumC28011By.A0F, communityMemberRequestSettingsRowImplementation.A04, parcelableSecondaryDataA00);
                AbstractC22357AkI.A0S(communityMemberRequestSettingsRowImplementation.A02).A03(new CommunityMessagingLoggerModel(null, null, str6, str5, null, null, "member_requests_button", "community_settings", "render_member_requests", "messenger", null, null));
                i = 726943280;
                C0DX.A0B(i, iA05);
                return;
            case 20:
                iA05 = C0DX.A05(1282959463);
                C25077Bq6 c25077Bq6 = (C25077Bq6) this.A01;
                CallerContext callerContext = C25077Bq6.A08;
                Function0 function0 = c25077Bq6.A07;
                if (function0 != null) {
                    function0.invoke();
                }
                AbstractC22352AkD.A1R(this.A00);
                i = 1221409385;
                C0DX.A0B(i, iA05);
                return;
            case 21:
                iA05 = C0DX.A05(-594227533);
                D0I.A01(AbstractC165617oR.A09(this.A00), ((C24192Bbp) this.A01).A00, "https://www.messenger.com/help/2750564398424947");
                i = 1457006559;
                C0DX.A0B(i, iA05);
                return;
            case 22:
                iA05 = C0DX.A05(577396753);
                C27596CyH c27596CyH = ((C27533Cwp) this.A01).A00.A09;
                if (c27596CyH != null) {
                    c27596CyH.A02.A10();
                }
                C18O.A0M().A0B(((C41681s6) this.A00).A0C, new Intent("android.intent.action.VIEW", Uri.parse("fb-messenger://account_theme_picker?entrypoint=msgr_theme_picker")));
                i = -1901702371;
                C0DX.A0B(i, iA05);
                return;
            case 23:
                iA05 = C0DX.A05(842052293);
                Function3 function3 = (Function3) this.A00;
                C24785BlO c24785BlO = (C24785BlO) this.A01;
                function3.invoke(Boolean.valueOf(c24785BlO.A05), Boolean.valueOf(c24785BlO.A08), c24785BlO.A03);
                i = -39818678;
                C0DX.A0B(i, iA05);
                return;
            case 24:
                iA05 = C0DX.A05(-2146842863);
                C24785BlO c24785BlO2 = (C24785BlO) this.A01;
                boolean z = c24785BlO2.A06;
                Cr2 cr2 = c24785BlO2.A01;
                EbOneTimeCodeWaitFragment ebOneTimeCodeWaitFragment = cr2.A00;
                DMR dmr = ebOneTimeCodeWaitFragment.A00;
                if (z) {
                    if (dmr != null) {
                        ebOneTimeCodeWaitFragment.A1b();
                        dmr.A08("OTC_DONT_HAVE_OTHER_DEVICES_CLICK");
                        NL1 nl1 = ebOneTimeCodeWaitFragment.A05;
                        if (nl1 != null) {
                            Intent intentA02 = nl1.A02(ebOneTimeCodeWaitFragment.A1a(), ebOneTimeCodeWaitFragment.A1b(), ebOneTimeCodeWaitFragment, EnumC26000CMu.A0q.key, ebOneTimeCodeWaitFragment.A1n());
                            if (intentA02 != null) {
                                ebOneTimeCodeWaitFragment.A1Y(intentA02);
                            }
                            i = 741488951;
                            C0DX.A0B(i, iA05);
                            return;
                        }
                        str = "intentBuilder";
                    } else {
                        str = "restoreFlowLogger";
                    }
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                if (dmr != null) {
                    ebOneTimeCodeWaitFragment.A1b();
                    dmr.A08("OTC_DEVICE_LIST_SECONDARY_CTA_CLICK");
                    C27850D9t c27850D9t = cr2.A02;
                    CLB clb = CLB.A04;
                    EbOneTimeCodeRestoreViewModel ebOneTimeCodeRestoreViewModel = cr2.A01;
                    AbstractC26031CPa abstractC26031CPaA03 = c27850D9t.A03(clb, AbstractC22359AkK.A1a(ebOneTimeCodeRestoreViewModel.A0P));
                    ebOneTimeCodeWaitFragment.requireContext();
                    ebOneTimeCodeRestoreViewModel.A07(abstractC26031CPaA03);
                    i = 741488951;
                    C0DX.A0B(i, iA05);
                    return;
                }
                str = "restoreFlowLogger";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 25:
                iA05 = C0DX.A05(-950361767);
                EbEmployeeRecoveryCodeMigrationFragment ebEmployeeRecoveryCodeMigrationFragment = ((C24601BiQ) this.A01).A01.A00;
                AbstractC22357AkI.A0T(ebEmployeeRecoveryCodeMigrationFragment.A04).A09("CREATE_PIN_TAP");
                CX3 cx3 = ebEmployeeRecoveryCodeMigrationFragment.A00;
                if (cx3 == null) {
                    str = "viewData";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                cx3.A00();
                i = 1681813362;
                C0DX.A0B(i, iA05);
                return;
            case 26:
                iA05 = C0DX.A05(1979278808);
                EbProdRecoveryCodeMigrationFragment ebProdRecoveryCodeMigrationFragment = ((C24361BeY) this.A01).A01.A00;
                AbstractC22357AkI.A0T(ebProdRecoveryCodeMigrationFragment.A04).A09("CREATE_PIN_TAP");
                AbstractC22354AkF.A1S(EnumC26000CMu.A0s, ebProdRecoveryCodeMigrationFragment);
                i = 2063451792;
                C0DX.A0B(i, iA05);
                return;
            case 27:
                iA05 = C0DX.A05(2141382150);
                EbProdRecoveryCodeMigrationFragment ebProdRecoveryCodeMigrationFragment2 = ((C24361BeY) this.A01).A01.A00;
                AbstractC22357AkI.A0T(ebProdRecoveryCodeMigrationFragment2.A04).A09("ENTER_40C_TAP");
                AbstractC22354AkF.A1S(EnumC26000CMu.A0u, ebProdRecoveryCodeMigrationFragment2);
                i = 1781589829;
                C0DX.A0B(i, iA05);
                return;
            case 28:
                iA05 = C0DX.A05(220250753);
                List list = (List) this.A00;
                CommunityEventBanner communityEventBanner = (CommunityEventBanner) this.A01;
                ThreadSummary threadSummary2 = communityEventBanner.A07;
                Context context3 = communityEventBanner.A00;
                C24750yX.A0G(context3, 2);
                AbstractC165627oS.A0a().A03(AbstractC27860DAt.A00(threadSummary2, "events_qp_primary_click", list));
                C24750yX.A0F(view);
                AbstractC27860DAt.A02(context3, view, communityEventBanner.A03, list, C22496Ama.A00(view, communityEventBanner, communityEventBanner.A06, 13), C29843DzO.A00);
                i = -1164879682;
                C0DX.A0B(i, iA05);
                return;
            case 29:
                iA05 = C0DX.A05(-2146363522);
                AbstractC22359AkK.A0d().A0L((Context) this.A00, AbstractC93734aB.A0G("https://www.facebook.com/help/messenger-app/1946238052392522?ref=learn_more"), (FbUserSession) this.A01, EnumC93794aH.A1V);
                i = -646060083;
                C0DX.A0B(i, iA05);
                return;
            case 30:
                iA05 = C0DX.A05(-883208888);
                AbstractC22359AkK.A0d().A0L((Context) this.A00, AbstractC93734aB.A0G("https://www.facebook.com/help/messenger-app/1946238052392522?ref=learn_more"), (FbUserSession) this.A01, EnumC93794aH.A1V);
                i = -375788397;
                C0DX.A0B(i, iA05);
                return;
            case 31:
                iA05 = C0DX.A05(-962115676);
                AbstractC10200Or.A09((Context) this.A00, C18Q.A07(AbstractC93724aA.A00(38)));
                C27763D2y c27763D2y = (C27763D2y) this.A01;
                C28051Cd c28051Cd = C27763D2y.A02;
                AbstractC22359AkK.A1Q(C273418w.A0A(c27763D2y.A01), C27763D2y.A02);
                i = -1530883377;
                C0DX.A0B(i, iA05);
                return;
            case 32:
                iA05 = C0DX.A05(1737429983);
                C25119Bqm.A05(AbstractC22359AkK.A09(this.A00), (C25119Bqm) this.A01);
                i = -213352392;
                C0DX.A0B(i, iA05);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                iA05 = C0DX.A05(671031776);
                C18N.A1I(C273418w.A0A(((C27754D2p) AbstractC165617oR.A0o(this.A00)).A00), C27754D2p.A01, false);
                ((C24677Bje) this.A01).A05.A02();
                i = 278306630;
                C0DX.A0B(i, iA05);
                return;
            case 34:
                iA05 = C0DX.A05(-1477822992);
                C27572Cxq c27572Cxq = ((C24503Bgq) this.A01).A01;
                AbstractC165607oQ.A1O(AbstractC22353AkE.A0R(this.A00));
                c27572Cxq.A00();
                i = -1675851887;
                C0DX.A0B(i, iA05);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                iA05 = C0DX.A05(-776836282);
                ((C24503Bgq) this.A01).A01.A01(AbstractC22359AkK.A09(this.A00));
                i = -895437101;
                C0DX.A0B(i, iA05);
                return;
            case 36:
                iA05 = C0DX.A05(311052732);
                ((C24377Beo) this.A01).A01.A01(AbstractC22359AkK.A09(this.A00));
                i = 1131021800;
                C0DX.A0B(i, iA05);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                iA05 = C0DX.A05(1787999413);
                C26917Clg c26917Clg = (C26917Clg) this.A00;
                Object value = ((Map.Entry) this.A01).getValue();
                C24750yX.A0C(value);
                MagicWord magicWord = (MagicWord) value;
                C24750yX.A0G(magicWord, 0);
                String str7 = magicWord.A02;
                C24750yX.A0C(str7);
                BasicEmoji basicEmoji = new BasicEmoji(str7);
                B53 b53 = c26917Clg.A00;
                MagicWordsViewData magicWordsViewData = b53.A04;
                str = "magicWordsViewData";
                if (magicWordsViewData != null) {
                    magicWordsViewData.A0I = basicEmoji;
                    String str8 = magicWord.A03;
                    magicWordsViewData.A0J = str8;
                    LithoView lithoView = b53.A03;
                    if (lithoView != null) {
                        ComponentTree componentTree = lithoView.A00;
                        if (componentTree != null && (c41681s6 = componentTree.A0V) != null) {
                            magicWordsViewData.A0O = false;
                            magicWordsViewData.A00 = 1;
                            C190488y4 c190488y4 = (C190488y4) C273418w.A0D(b53.A0B);
                            FbUserSession fbUserSession7 = b53.A02;
                            if (fbUserSession7 == null) {
                                str = "fbUserSession";
                            } else {
                                Bundle bundle5 = b53.mArguments;
                                if (bundle5 == null) {
                                    throw AnonymousClass001.A0P("Required value was null.");
                                }
                                ThreadKey threadKeyA0T = AbstractC22355AkG.A0T(bundle5);
                                Bundle bundle6 = b53.mArguments;
                                if (bundle6 == null) {
                                    throw AnonymousClass001.A0P("Required value was null.");
                                }
                                c190488y4.A03(fbUserSession7, threadKeyA0T, Integer.valueOf(magicWord.A00), bundle6.getString("entry_point_key"));
                                C57162hE c57162hE = b53.A0D;
                                C24750yX.A0C(str8);
                                C24750yX.A0G(c57162hE, 1);
                                C52052Sj eventTrigger = C1GB.getEventTrigger(c41681s6, -1370434174, c57162hE);
                                if (eventTrigger != null) {
                                    C26824Ck9 c26824Ck9 = new C26824Ck9();
                                    c26824Ck9.A00 = str8;
                                    AbstractC22352AkD.A1J(eventTrigger, c26824Ck9);
                                }
                                C52052Sj eventTrigger2 = C1GB.getEventTrigger(c41681s6, -2024464949, c57162hE);
                                if (eventTrigger2 != null) {
                                    C26825CkA c26825CkA = new C26825CkA();
                                    c26825CkA.A00 = basicEmoji;
                                    AbstractC22352AkD.A1J(eventTrigger2, c26825CkA);
                                }
                            }
                        }
                        i = 1308475025;
                        C0DX.A0B(i, iA05);
                        return;
                    }
                    str = "lithoView";
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                iA05 = C0DX.A05(1977528443);
                B4P b4p = (B4P) this.A01;
                AbstractC165607oQ.A1G((Context) this.A00, AbstractC22354AkF.A0x(b4p, 2132025516), 0);
                B4P.A01(b4p);
                B4P.A02(b4p, true);
                i = 1999467152;
                C0DX.A0B(i, iA05);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                iA05 = C0DX.A05(-361983730);
                B4P b4p2 = (B4P) this.A01;
                AbstractC165607oQ.A1G((Context) this.A00, AbstractC22354AkF.A0x(b4p2, 2132025513), 0);
                B4P.A01(b4p2);
                B4P.A02(b4p2, false);
                i = 255637216;
                C0DX.A0B(i, iA05);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                iA05 = C0DX.A05(1330863176);
                AbstractC22359AkK.A0d().A0M(AbstractC480329m.A00((InterfaceC881248q) this.A01), AbstractC93734aB.A0G("https://www.facebook.com/help/messenger-app/786613221989782?ref=learn_more"), (FbUserSession) this.A00, "SecurityAlertsAndLoginsLayout.ResourcesScope.getSummaryTextWithLink");
                i = -1553472493;
                C0DX.A0B(i, iA05);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                iA05 = C0DX.A05(402656068);
                AbstractC165627oS.A0c().A01(AbstractC22354AkF.A03(this.A00), AbstractC93734aB.A0G("https://facebook.com/help/messenger-app/147596532316790?ref=learn_more"), (FbUserSession) this.A01);
                i = 991571296;
                C0DX.A0B(i, iA05);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                iA05 = C0DX.A05(643374448);
                AbstractC165627oS.A0c().A01(AbstractC22354AkF.A03(this.A00), AbstractC93734aB.A0G("https://facebook.com/help/messenger-app/147596532316790?ref=learn_more"), (FbUserSession) this.A01);
                i = 343928093;
                C0DX.A0B(i, iA05);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                iA05 = C0DX.A05(1774472830);
                AbstractC165627oS.A0c().A01(AbstractC22359AkK.A09(this.A01), AbstractC93734aB.A0G("https://www.facebook.com/help/messenger-app/1039542879410863"), (FbUserSession) this.A00);
                i = 199128691;
                C0DX.A0B(i, iA05);
                return;
            case 44:
                iA05 = C0DX.A05(1989532681);
                C18O.A0M().A0B(((C41681s6) this.A00).A0C, AbstractC93734aB.A0D(Uri.parse("fb-messenger://account_theme_picker?entrypoint=msgr_theme_picker")));
                ((InterfaceC30105E8r) this.A01).C1D();
                i = 1632614623;
                C0DX.A0B(i, iA05);
                return;
            case 45:
                iA05 = C0DX.A05(863946865);
                DYP.A00(AbstractC22354AkF.A03(this.A00), (DYP) this.A01);
                i = 1093384455;
                C0DX.A0B(i, iA05);
                return;
            case 46:
                iA05 = C0DX.A05(1236906537);
                ((LC1) this.A00).A00();
                CTMAdsThreadViewBannerImplementation cTMAdsThreadViewBannerImplementation = (CTMAdsThreadViewBannerImplementation) this.A01;
                CB1 cb1 = cTMAdsThreadViewBannerImplementation.A03;
                long jA0x = cTMAdsThreadViewBannerImplementation.A04.A0x();
                InterfaceExecutorC879147r interfaceExecutorC879147rARm = cb1.mMailboxApiHandleMetaProvider.ARm(0);
                MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
                C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm, new C28276DSw(12, jA0x, cb1, mailboxFutureImplA04), false);
                i = -1420013392;
                C0DX.A0B(i, iA05);
                return;
            case 47:
                iA05 = C0DX.A05(-513863380);
                SwipeableSavedRepliesTrayCreationView swipeableSavedRepliesTrayCreationView = (SwipeableSavedRepliesTrayCreationView) this.A00;
                FKM fkm = FKM.A03;
                CropImageParams cropImageParams = new CropImageParams();
                C5VO c5vo = C5VO.A0G;
                new SingletonImmutableSet(c5vo);
                PickMediaDialogFragment pickMediaDialogFragmentA06 = PickMediaDialogFragment.A06(new PickMediaDialogParams(cropImageParams, fkm, null, new SingletonImmutableSet(c5vo), false));
                pickMediaDialogFragmentA06.A08 = new C28146DNw(swipeableSavedRepliesTrayCreationView, 3);
                C0X0 c0x0 = swipeableSavedRepliesTrayCreationView.A02;
                if (c0x0 != null) {
                    pickMediaDialogFragmentA06.A1H(c0x0, "SwipeableSavedRepliesTrayCreationView", true);
                }
                i = -398308725;
                C0DX.A0B(i, iA05);
                return;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                iA05 = C0DX.A05(1490582369);
                C24750yX.A0F(view);
                BRK brk = (BRK) this.A01;
                C24750yX.A0G(view, 0);
                FolderNameDrawerFolderKey folderNameDrawerFolderKey = AbstractC140106h3.A0U;
                View.OnClickListener onClickListener = brk.A00;
                if (onClickListener != null) {
                    onClickListener.onClick(view);
                }
                i = 1130690022;
                C0DX.A0B(i, iA05);
                return;
            case 49:
                iA05 = C0DX.A05(-856627852);
                AbstractC22359AkK.A0d().A0L(AbstractC22354AkF.A03(this.A00), AbstractC93734aB.A0G("https://www.facebook.com/help/messenger-app/786613221989782"), (FbUserSession) this.A01, EnumC93794aH.A1I);
                i = -742851537;
                C0DX.A0B(i, iA05);
                return;
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                iA05 = C0DX.A05(-1129557781);
                BroadcastChannelMembershipMilestoneBottomsheet broadcastChannelMembershipMilestoneBottomsheet = (BroadcastChannelMembershipMilestoneBottomsheet) this.A01;
                CHG chg7 = MigBottomSheetDialogFragment.A00;
                C273418w.A0G(broadcastChannelMembershipMilestoneBottomsheet.A02);
                Object obj = this.A00;
                Long lValueOf = Long.valueOf(broadcastChannelMembershipMilestoneBottomsheet.A01);
                int i2 = broadcastChannelMembershipMilestoneBottomsheet.A00;
                C24750yX.A0G(obj, 0);
                C22369AkV.A04(CO7.A0Y, lValueOf, null, null, C18O.A0x("milestone_number", String.valueOf(i2)), 344, 2, 62, C22369AkV.A00());
                broadcastChannelMembershipMilestoneBottomsheet.A0z();
                i = -1819800786;
                C0DX.A0B(i, iA05);
                return;
            case 51:
                iA05 = C0DX.A05(1393416798);
                C24266Bd1 c24266Bd1 = (C24266Bd1) this.A01;
                C479229a c479229a = (C479229a) this.A00;
                int iOrdinal = c24266Bd1.A01.ordinal();
                if (iOrdinal == 1) {
                    str3 = "https://www.facebook.com/help/messenger-app/1759354747722950/?ref=learn_more";
                } else {
                    if (iOrdinal != 0) {
                        throw C18N.A16();
                    }
                    str3 = "https://www.facebook.com/help/messenger-app/685507703461811?ref=learn_more";
                }
                Uri uriA0H = AbstractC93734aB.A0H(str3);
                if (uriA0H != null) {
                    AbstractC22359AkK.A0W().A0D(AbstractC480329m.A00(c479229a), uriA0H, c24266Bd1.A00, EnumC93794aH.A0u);
                }
                i = -1866296151;
                C0DX.A0B(i, iA05);
                return;
            case 52:
                iA05 = C0DX.A05(242028899);
                Uri uri2 = (Uri) this.A00;
                if (uri2 != null) {
                    C23322B3r c23322B3r = (C23322B3r) this.A01;
                    C273418w.A0E(c23322B3r.A04).execute(new RunnableC28754DgF(uri2, c23322B3r));
                }
                i = 1398517860;
                C0DX.A0B(i, iA05);
                return;
            case 53:
                iA05 = C0DX.A05(1165159304);
                MsgrQuicksnapViewerFragment.A09((ViewPager2) this.A00, (MsgrQuicksnapViewerFragment) this.A01);
                i = -1720719904;
                C0DX.A0B(i, iA05);
                return;
            case 54:
                iA05 = C0DX.A05(1714093932);
                C273418w c273418w2 = (C273418w) this.A00;
                CHG chg8 = MigBottomSheetDialogFragment.A00;
                D8H.A00(EnumC26020CNu.TRY_IT_BUTTON, CNa.QUICKSNAP_CREATION_HOMEBASE, EnumC26021CNv.QUICKSNAP_NUX, EnumC26015CNp.BUTTON, (D8H) C273418w.A0D(c273418w2));
                AbstractC22352AkD.A1Q(this.A01);
                i = 660260559;
                C0DX.A0B(i, iA05);
                return;
            case 55:
                iA05 = C0DX.A05(-446761901);
                C24416BfR c24416BfR = (C24416BfR) this.A01;
                Me3.A00(((C2H4) this.A00).A00.A0C, new CEE(c24416BfR.A00, c24416BfR, 1), C0RG.A01);
                i = 1969128461;
                C0DX.A0B(i, iA05);
                return;
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                iA05 = C0DX.A05(818643247);
                C176248Ks c176248Ks = (C176248Ks) this.A01;
                C27792D4l c27792D4lA00 = C22539AnJ.A00(c176248Ks);
                c27792D4lA00.A01 = EnumC26023CNx.A09;
                c27792D4lA00.A00 = CO3.A0E;
                c27792D4lA00.A01();
                Context context4 = (Context) this.A00;
                DDF ddf = new DDF(c176248Ks, 123);
                DDF ddf2 = new DDF(c176248Ks, 122);
                FbUserSession fbUserSession8 = c176248Ks.A04;
                MigColorScheme migColorScheme2 = c176248Ks.A0M;
                C24750yX.A0H(fbUserSession8, 0, migColorScheme2);
                C23061AwO c23061AwOA00 = C23061AwO.A00(context4, migColorScheme2);
                c23061AwOA00.A0M(2132020978);
                c23061AwOA00.A05(2132020977);
                c23061AwOA00.A0B(ddf2, 2132020996);
                c23061AwOA00.A0D(ddf, 2132020982);
                DialogInterfaceC37358Hog dialogInterfaceC37358HogA0L = c23061AwOA00.A0L();
                dialogInterfaceC37358HogA0L.setOnShowListener(new DDL(1, dialogInterfaceC37358HogA0L, migColorScheme2, true));
                dialogInterfaceC37358HogA0L.show();
                C27792D4l c27792D4lA03 = C176248Ks.A00(c176248Ks).A03(fbUserSession8);
                c27792D4lA03.A01 = EnumC26023CNx.A04;
                c27792D4lA03.A01();
                i = -1719853937;
                C0DX.A0B(i, iA05);
                return;
            case 57:
                iA05 = C0DX.A05(1846534144);
                CoplayPlayerView coplayPlayerView = (CoplayPlayerView) this.A01;
                if (coplayPlayerView.A00 == null) {
                    coplayPlayerView.A00 = AnonymousClass001.A09();
                }
                if (coplayPlayerView.A07 == null) {
                    i = 1743884225;
                } else {
                    NR6 nr6 = null;
                    coplayPlayerView.A07 = null;
                    NzB nzB = coplayPlayerView.A06;
                    if (nzB != null) {
                        nr6 = nzB.A02;
                    }
                    AtomicBoolean atomicBoolean = coplayPlayerView.A0C;
                    if (atomicBoolean.get() && coplayPlayerView.A06 != null && nr6 != null) {
                        coplayPlayerView.getContext().unbindService(nr6);
                        atomicBoolean.set(false);
                        coplayPlayerView.A06 = null;
                    }
                    Handler handler = coplayPlayerView.A00;
                    if (handler != null) {
                        handler.postDelayed(new RunnableC28758DgJ((FbUserSession) this.A00, coplayPlayerView), 2000L);
                    }
                    i = 1909860355;
                }
                C0DX.A0B(i, iA05);
                return;
            case 58:
                iA05 = C0DX.A05(457032412);
                ((C24998Bop) this.A01).A04.invoke(this.A00);
                i = -817872363;
                C0DX.A0B(i, iA05);
                return;
            case 59:
                iA05 = C0DX.A05(2084602573);
                ((C24998Bop) this.A01).A04.invoke(this.A00);
                i = -915624710;
                C0DX.A0B(i, iA05);
                return;
            case 60:
                iA05 = C0DX.A05(-485054275);
                D9E.A02((D9E) this.A01, null, new C22386Akm(this.A00, 6));
                i = -1856392931;
                C0DX.A0B(i, iA05);
                return;
            case 61:
                iA05 = C0DX.A05(1705704752);
                C24934Bnn c24934Bnn = (C24934Bnn) this.A01;
                long j = C24934Bnn.A05;
                c24934Bnn.A02.invoke(Long.valueOf(((BQY) this.A00).A00));
                i = -851999610;
                C0DX.A0B(i, iA05);
                return;
            case 62:
                iA05 = A00(this, 1840518510);
                i = -777779876;
                C0DX.A0B(i, iA05);
                return;
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                iA05 = A00(this, -1784746942);
                i = 44472032;
                C0DX.A0B(i, iA05);
                return;
            case 64:
                iA05 = A00(this, 1153268162);
                i = 2138975274;
                C0DX.A0B(i, iA05);
                return;
            case 65:
                iA05 = A00(this, -2083215298);
                i = 943925396;
                C0DX.A0B(i, iA05);
                return;
            case 66:
                iA05 = C0DX.A05(1684584598);
                ViewOnceMessageViewedEducationFragment.A06((FbUserSession) this.A00, (ViewOnceMessageViewedEducationFragment) this.A01);
                i = -879763454;
                C0DX.A0B(i, iA05);
                return;
            case 67:
                iA05 = C0DX.A05(-45992551);
                C27767D3c c27767D3c = (C27767D3c) this.A01;
                Object obj2 = this.A00;
                C273418w.A0G(c27767D3c.A03);
                FbUserSession fbUserSession9 = c27767D3c.A01;
                if (C18N.A1X(C1CO.A05(fbUserSession9), 72341985297637469L)) {
                    AbstractC22360AkL.A1B(c27767D3c.A02, fbUserSession9);
                    C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "mwb_safe_browsing_warning_events");
                    if (c62112rgA0A.isSampled()) {
                        c62112rgA0A.A7f(TraceFieldType.AdhocEventName, "settings_learn_more_clicked");
                        AbstractC93734aB.A1M(c62112rgA0A, "account_settings");
                        c62112rgA0A.Beo();
                    }
                }
                C22556Anb.A00(obj2, c27767D3c, AbstractC93754aD.A10(), 40);
                i = 1572610059;
                C0DX.A0B(i, iA05);
                return;
            case 68:
                iA05 = C0DX.A05(-1884435158);
                NudityProtectionDefaultOnNuxFragment nudityProtectionDefaultOnNuxFragment = (NudityProtectionDefaultOnNuxFragment) this.A01;
                C165727oc c165727oc = nudityProtectionDefaultOnNuxFragment.A02;
                if (c165727oc == null) {
                    str = "consentManager";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                nudityProtectionDefaultOnNuxFragment.requireContext();
                c165727oc.A00(new C28229DRb((C41681s6) this.A00, nudityProtectionDefaultOnNuxFragment), false);
                nudityProtectionDefaultOnNuxFragment.A0z();
                i = 1550101179;
                C0DX.A0B(i, iA05);
                return;
            case 69:
                iA05 = C0DX.A05(1307702059);
                AbstractC22353AkE.A0k(((C23066AwX) this.A01).A00).A01(CDI.A00);
                ((Dialog) this.A00).dismiss();
                i = -1228054566;
                C0DX.A0B(i, iA05);
                return;
            case 70:
                iA05 = C0DX.A05(-706499921);
                C0K4 c0k44 = ((C23066AwX) this.A01).A00;
                Object value2 = AbstractC22353AkE.A0k(c0k44).A07.getValue();
                E8U e8u = value2 instanceof EC3 ? (E8U) value2 : null;
                AbstractC22353AkE.A0k(c0k44).A01(new CDZ(C18O.A0x("isCancelable", String.valueOf(AnonymousClass001.A1S(e8u)))));
                if (e8u != null) {
                    e8u.DG2();
                }
                ((Dialog) this.A00).dismiss();
                i = 2051632893;
                C0DX.A0B(i, iA05);
                return;
            case 71:
                iA05 = C0DX.A05(536446902);
                C0K4 c0k45 = ((C23067AwY) this.A01).A00;
                AbstractC22353AkE.A0k(c0k45).A01(CDV.A00);
                Object value3 = AbstractC22353AkE.A0k(c0k45).A07.getValue();
                if ((value3 instanceof C25808CDu) && (du2 = (DU2) value3) != null) {
                    final D9l d9l = du2.A00.A03;
                    d9l.A03.A01(new Runnable() { // from class: X.DeU
                        public static final String __redex_internal_original_name = "StateManager$$ExternalSyntheticLambda0";

                        @Override // java.lang.Runnable
                        public final void run() {
                            D9l d9l2 = d9l;
                            if (d9l2.A02.A00 instanceof C25808CDu) {
                                C26161CUr c26161CUr = d9l2.A01;
                                CUK cuk = c26161CUr.A02;
                                cuk.A01 = null;
                                cuk.A03 = true;
                                D9l.A02(d9l2, null);
                                d9l2.A03();
                                CVB cvb = c26161CUr.A04;
                                if (cvb.A01.BYQ()) {
                                    cvb.A05.A01(new RunnableC28648DeX(cvb));
                                }
                            }
                        }
                    });
                }
                ((Dialog) this.A00).dismiss();
                i = -1011431501;
                C0DX.A0B(i, iA05);
                return;
            case 72:
                iA05 = C0DX.A05(972976167);
                ((Dialog) this.A00).dismiss();
                AbstractC22353AkE.A1B((Fragment) this.A01);
                i = 1056200644;
                C0DX.A0B(i, iA05);
                return;
            case 73:
                iA05 = C0DX.A05(1629940105);
                C23070Awb c23070Awb = (C23070Awb) this.A01;
                CompoundButton compoundButton = (CompoundButton) this.A00;
                if (compoundButton.getVisibility() == 0) {
                    boolean z2 = compoundButton.isChecked();
                    C0K4 c0k46 = c23070Awb.A01;
                    AbstractC22353AkE.A0k(c0k46).A01(new CDF(C0RG.A00, C18O.A0x("allowMobileData", String.valueOf(z2))));
                    AbstractC22353AkE.A0k(c0k46).A02(z2);
                    i = -1810748691;
                }
                C0DX.A0B(i, iA05);
                return;
            case 74:
                iA05 = C0DX.A05(242624632);
                Bundle bundle7 = (Bundle) this.A00;
                bundle7.putSerializable("notes_nux_result_action", CJC.A03);
                C09Z c09z = (C09Z) this.A01;
                AbstractC22354AkF.A14(bundle7, c09z, "notes_nux_result_key");
                c09z.A0z();
                i = 601732537;
                C0DX.A0B(i, iA05);
                return;
            case 75:
                SIQ siq = (SIQ) this.A00;
                C0M4 c0m4 = siq.A0D;
                Preconditions.checkNotNull(c0m4);
                c0m4.get();
                Context context5 = siq.getContext();
                Intent intentA0E = C18N.A0E(context5, StickerStoreActivity.class);
                intentA0E.putExtra("stickerContext", EnumC147146tj.A06);
                AbstractC22359AkK.A16(context5, intentA0E);
                return;
            case 76:
                iA05 = C0DX.A05(-455405339);
                ChannelJoinToInteractBottomSheetFragment channelJoinToInteractBottomSheetFragment = (ChannelJoinToInteractBottomSheetFragment) this.A01;
                FbUserSession fbUserSession10 = channelJoinToInteractBottomSheetFragment.fbUserSession;
                InterfaceC23460v8 interfaceC23460v8 = channelJoinToInteractBottomSheetFragment.A01;
                C0K8[] c0k8Arr = ChannelJoinToInteractBottomSheetFragment.A02;
                long jA0B = AbstractC22360AkL.A0B(interfaceC23460v8, c0k8Arr, 0);
                C24750yX.A0G(fbUserSession10, 0);
                C22369AkV.A02(CO7.A0L, Long.valueOf(jA0B), 37, 1, C22369AkV.A00());
                SJ0 sj0 = (SJ0) AbstractC22353AkE.A0r(channelJoinToInteractBottomSheetFragment, 68617);
                LithoView lithoViewA1d = channelJoinToInteractBottomSheetFragment.A1d();
                BZ5 bz5A05 = C25451Bwp.A05(channelJoinToInteractBottomSheetFragment.A1d().A0A);
                bz5A05.A2P(channelJoinToInteractBottomSheetFragment.A1U());
                BW5 bw5A1e = channelJoinToInteractBottomSheetFragment.A1e();
                C25451Bwp c25451Bwp = bz5A05.A01;
                c25451Bwp.A01 = bw5A1e;
                c25451Bwp.A00 = CJ9.A03;
                bz5A05.A0y(20.0f);
                bz5A05.A01.A04 = true;
                lithoViewA1d.A11(bz5A05.A2N());
                long jA0B2 = AbstractC22360AkL.A0B(interfaceC23460v8, c0k8Arr, 0);
                String str9 = channelJoinToInteractBottomSheetFragment.A00;
                if (str9 == null) {
                    str = "threadEntrypoint";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                if (str9.length() == 0) {
                    str9 = Pj8.A0g.mValue;
                }
                sj0.A01(null, C22388Ako.A00(channelJoinToInteractBottomSheetFragment, 156), str9, jA0B2);
                i = 1345905922;
                C0DX.A0B(i, iA05);
                return;
            default:
                iA05 = C0DX.A05(-999347607);
                VoiceTranscriptionLearnMoreFragment voiceTranscriptionLearnMoreFragment = (VoiceTranscriptionLearnMoreFragment) this.A01;
                Context contextA032 = AbstractC22354AkF.A03(this.A00);
                CHG chg9 = MigBottomSheetDialogFragment.A00;
                ((C187228rQ) C273418w.A0D(voiceTranscriptionLearnMoreFragment.A00)).A04(contextA032, AbstractC93734aB.A0G("https://www.facebook.com/help/messenger-app/661184376273031?ref=ipl"), voiceTranscriptionLearnMoreFragment.fbUserSession, EnumC93794aH.A1X);
                i = -2120720298;
                C0DX.A0B(i, iA05);
                return;
        }
    }

    public DFI(Object obj, Object obj2, int i) {
        this.f1189$t = i;
        this.A01 = obj2;
        this.A00 = obj;
    }
}
