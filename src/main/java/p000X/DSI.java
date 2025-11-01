package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.Html;
import android.text.SpannableString;
import android.view.MenuItem;
import android.view.View;
import android.widget.EditText;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelKt;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.messaging.aibot.botpicker.ugcbot.creation.viewmodels.AiBotCreationViewModel;
import com.facebook.messaging.communitymessaging.adminactions.banmemberfromchat.BanMemberFromChatBottomSheet;
import com.facebook.messaging.communitymessaging.adminactions.mutememberoptions.MuteMemberOptionsFragment;
import com.facebook.messaging.communitymessaging.adminactions.mutememberoptions.model.CommunityRule;
import com.facebook.messaging.communitymessaging.adminassist.adminassistupsell.AdminAssistUnsendMessageUpsellBottomSheet;
import com.facebook.messaging.communitymessaging.adminassist.adminassistupsell.model.AdminAssistCommandSequence;
import com.facebook.messaging.communitymessaging.adminassist.adminassistupsell.model.AdminAssistCommandSequenceViewModel;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.communitymessaging.categorycreation.CreateOrRenameCategoryDialogFragment;
import com.facebook.messaging.communitymessaging.channelcreation.channelcreationmodel.ChannelCreationViewState;
import com.facebook.messaging.communitymessaging.channeljoining.bottomsheet.ChannelJoiningBottomSheetDialogFragment;
import com.facebook.messaging.communitymessaging.channeljoining.bottomsheet.ChannelJoiningBottomSheetModel;
import com.facebook.messaging.communitymessaging.communitycreation.communitycreationmodel.ChatTemplate;
import com.facebook.messaging.communitymessaging.communitycreation.communitycreationmodel.CommunityCreationState;
import com.facebook.messaging.communitymessaging.communitylistmanagement.model.CommunityItem;
import com.facebook.messaging.communitymessaging.model.CommunityChannelPrivacyType;
import com.facebook.messaging.communitymessaging.model.MessengerApprovalMode;
import com.facebook.messaging.encryptedbackups.hsm.p043ui.fragment.HsmPinCodeSetupBaseFragment;
import com.facebook.messaging.encryptedbackups.hsm.reminderv2.fragment.PinReminderConfirmFragment;
import com.facebook.messaging.encryptedbackups.networkverification.fragment.NetworkVerificationAskQRCodeFragment;
import com.facebook.messaging.encryptedbackups.nux.evergreenrestore.fragment.EbEvergreenResetBackupFragment;
import com.facebook.messaging.encryptedbackups.onetimecode.restoreflow.fragment.EbOneTimeCodeRestoreFragment;
import com.facebook.messaging.encryptedbackups.restoreflow.fragment.EbRestoreRecoveryCodeFragment;
import com.facebook.messaging.encryptedbackups.restoreflow.fragment.EncryptedBackupsOtcFirstGreetingFragment;
import com.facebook.messaging.encryptedbackups.restoreflow.fragment.EncryptedBackupsResetYourRecoveryCodeFragment;
import com.facebook.messaging.encryptedbackups.restoreflow.fragment.EndOfTheRoadResetBackupUsingPinFragment;
import com.facebook.messaging.friending.bottomsheet.SuggestedConnectionsExplainerBottomSheetFragment;
import com.facebook.messaging.history.DeletionFlowFragment;
import com.facebook.messaging.integrity.frx.messagepicker.MessagePickerFragment;
import com.facebook.messaging.internalprefs.presence.MessengerInternalPresenceDebugActivity;
import com.facebook.messaging.media.resharehub.model.ReshareHubPreviewModel;
import com.facebook.messaging.media.resharehub.p053ui.ReshareHubMediaPreviewFragment;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.share.Share;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.msys.thread.pins.bottomsheet.PinnedMessagesLongClickBottomSheet;
import com.facebook.messaging.nativepagereply.savedreplies.mtv.event.ChangeSavedRepliesModeEvent;
import com.facebook.messaging.presence.settings.activestatus.pausedialog.ActiveStatusPauseBottomSheetDialog;
import com.facebook.messaging.publicchats.prompts.PromptResponsesThreeDotMenusBottomSheetFragment;
import com.facebook.messaging.qrcode.fragments.fullscreenfragment.QrCodeFragment;
import com.facebook.messaging.service.model.EditUsernameParams;
import com.facebook.messaging.settings.mesettings.surface.MessengerMePreferenceActivity;
import com.facebook.messaging.storagemanagement.mediamanager.fragment.FullScreenMediaViewFragment;
import com.facebook.messaging.storagemanagement.mediamanager.model.MediaItem;
import com.facebook.messaging.storagemanagement.threadmanager.fragment.ThreadManagerSeeAllFragment;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.messaging.threadview.summary.bottomsheet.MetaAiThreadSummaryBottomSheet;
import com.facebook.messaging.users.username.EditUsernameEditText;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.payments.p2p.awareness.PaymentAwarenessActivity;
import com.facebook.presence.DefaultPresenceManager;
import com.facebook.smartcapture.logging.C0251MC;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.facebook.user.model.User;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.facebook.xapp.messaging.commmunitymessaging.category.model.CommunityCategory;
import com.facebook.xapp.messaging.publicchats.prompt.model.PromptArgs;
import com.facebook.xapp.messaging.reactions.model.Reaction;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.RegularImmutableMap;
import com.google.common.util.concurrent.ListenableFuture;
import com.mapbox.mapboxsdk.C0424R;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class DSI implements S2B {

    /* renamed from: $t */
    public final int f1310$t;
    public final Object A00;

    public DSI(Object obj, int i) {
        this.f1310$t = i;
        this.A00 = obj;
    }

    public static C114015Wm A00(C141436jZ c141436jZ, Object obj, int i) {
        c141436jZ.A04 = new DSI(obj, i);
        return new C114015Wm(c141436jZ);
    }

    public static DSI A01(Object obj, int i) {
        return new DSI(obj, i);
    }

    public static void A02(C94034ah c94034ah, Object obj, int i) {
        c94034ah.A2S(new DSI(obj, i));
    }

    /* JADX WARN: Code restructure failed: missing block: B:1553:0x0b6f, code lost:
    
        if (r1 == null) goto L1898;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:1195:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:1204:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:1435:0x07a7  */
    /* JADX WARN: Removed duplicated region for block: B:1438:0x07bb  */
    /* JADX WARN: Removed duplicated region for block: B:1444:0x07d1  */
    /* JADX WARN: Removed duplicated region for block: B:1446:0x07d9  */
    /* JADX WARN: Removed duplicated region for block: B:1447:0x07dd  */
    /* JADX WARN: Removed duplicated region for block: B:1449:0x07e7  */
    /* JADX WARN: Removed duplicated region for block: B:1498:0x098b  */
    /* JADX WARN: Removed duplicated region for block: B:1503:0x09b1  */
    /* JADX WARN: Removed duplicated region for block: B:1506:0x09e0  */
    /* JADX WARN: Removed duplicated region for block: B:1593:0x0c82  */
    /* JADX WARN: Removed duplicated region for block: B:1691:0x0f0f  */
    /* JADX WARN: Removed duplicated region for block: B:1707:0x0f5e  */
    /* JADX WARN: Removed duplicated region for block: B:1717:0x0f85  */
    /* JADX WARN: Removed duplicated region for block: B:1722:0x0fe8  */
    /* JADX WARN: Removed duplicated region for block: B:1725:0x0ff0  */
    /* JADX WARN: Removed duplicated region for block: B:1786:0x114e  */
    /* JADX WARN: Removed duplicated region for block: B:1845:0x1375  */
    /* JADX WARN: Removed duplicated region for block: B:1871:0x1423  */
    /* JADX WARN: Removed duplicated region for block: B:1957:0x1624  */
    /* JADX WARN: Removed duplicated region for block: B:2005:0x17ce  */
    /* JADX WARN: Removed duplicated region for block: B:2046:0x18cf  */
    /* JADX WARN: Removed duplicated region for block: B:2049:0x18dd  */
    /* JADX WARN: Removed duplicated region for block: B:2051:0x18f0  */
    /* JADX WARN: Removed duplicated region for block: B:2060:0x196a  */
    /* JADX WARN: Removed duplicated region for block: B:2078:0x19ab A[PHI: r4 r12
      0x19ab: PHI (r4v17 java.lang.Object) = (r4v9 java.lang.Object), (r4v18 java.lang.Object) binds: [B:2077:0x19a9, B:2075:0x19a5] A[DONT_GENERATE, DONT_INLINE]
      0x19ab: PHI (r12v9 java.lang.String) = (r12v2 java.lang.String), (r12v10 java.lang.String) binds: [B:2077:0x19a9, B:2075:0x19a5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:2084:0x19bb A[PHI: r4 r12
      0x19bb: PHI (r4v10 java.lang.Object) = (r4v9 java.lang.Object), (r4v17 java.lang.Object), (r4v17 java.lang.Object), (r4v17 java.lang.Object) binds: [B:2077:0x19a9, B:2079:0x19ad, B:2081:0x19b5, B:2083:0x19b9] A[DONT_GENERATE, DONT_INLINE]
      0x19bb: PHI (r12v3 java.lang.String) = (r12v2 java.lang.String), (r12v9 java.lang.String), (r12v9 java.lang.String), (r12v9 java.lang.String) binds: [B:2077:0x19a9, B:2079:0x19ad, B:2081:0x19b5, B:2083:0x19b9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:2086:0x19bf A[PHI: r3 r4 r12
      0x19bf: PHI (r3v15 java.lang.Object) = (r3v9 java.lang.Object), (r3v16 java.lang.Object) binds: [B:2085:0x19bd, B:2083:0x19b9] A[DONT_GENERATE, DONT_INLINE]
      0x19bf: PHI (r4v16 java.lang.Object) = (r4v10 java.lang.Object), (r4v17 java.lang.Object) binds: [B:2085:0x19bd, B:2083:0x19b9] A[DONT_GENERATE, DONT_INLINE]
      0x19bf: PHI (r12v8 java.lang.String) = (r12v3 java.lang.String), (r12v9 java.lang.String) binds: [B:2085:0x19bd, B:2083:0x19b9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:2092:0x19cf A[PHI: r3 r4 r12
      0x19cf: PHI (r3v10 java.lang.Object) = (r3v9 java.lang.Object), (r3v15 java.lang.Object), (r3v15 java.lang.Object), (r3v15 java.lang.Object) binds: [B:2085:0x19bd, B:2087:0x19c1, B:2089:0x19c9, B:2091:0x19cd] A[DONT_GENERATE, DONT_INLINE]
      0x19cf: PHI (r4v11 java.lang.Object) = (r4v10 java.lang.Object), (r4v16 java.lang.Object), (r4v16 java.lang.Object), (r4v16 java.lang.Object) binds: [B:2085:0x19bd, B:2087:0x19c1, B:2089:0x19c9, B:2091:0x19cd] A[DONT_GENERATE, DONT_INLINE]
      0x19cf: PHI (r12v4 java.lang.String) = (r12v3 java.lang.String), (r12v8 java.lang.String), (r12v8 java.lang.String), (r12v8 java.lang.String) binds: [B:2085:0x19bd, B:2087:0x19c1, B:2089:0x19c9, B:2091:0x19cd] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:2094:0x19d3 A[PHI: r3 r4 r11 r12
      0x19d3: PHI (r3v14 java.lang.Object) = (r3v10 java.lang.Object), (r3v15 java.lang.Object) binds: [B:2093:0x19d1, B:2091:0x19cd] A[DONT_GENERATE, DONT_INLINE]
      0x19d3: PHI (r4v15 java.lang.Object) = (r4v11 java.lang.Object), (r4v16 java.lang.Object) binds: [B:2093:0x19d1, B:2091:0x19cd] A[DONT_GENERATE, DONT_INLINE]
      0x19d3: PHI (r11v4 java.lang.Object) = (r11v1 java.lang.Object), (r11v5 java.lang.Object) binds: [B:2093:0x19d1, B:2091:0x19cd] A[DONT_GENERATE, DONT_INLINE]
      0x19d3: PHI (r12v7 java.lang.String) = (r12v4 java.lang.String), (r12v8 java.lang.String) binds: [B:2093:0x19d1, B:2091:0x19cd] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:2100:0x19e3 A[PHI: r3 r4 r11 r12
      0x19e3: PHI (r3v11 java.lang.Object) = (r3v10 java.lang.Object), (r3v14 java.lang.Object), (r3v14 java.lang.Object), (r3v14 java.lang.Object) binds: [B:2093:0x19d1, B:2095:0x19d5, B:2097:0x19dd, B:2099:0x19e1] A[DONT_GENERATE, DONT_INLINE]
      0x19e3: PHI (r4v12 java.lang.Object) = (r4v11 java.lang.Object), (r4v15 java.lang.Object), (r4v15 java.lang.Object), (r4v15 java.lang.Object) binds: [B:2093:0x19d1, B:2095:0x19d5, B:2097:0x19dd, B:2099:0x19e1] A[DONT_GENERATE, DONT_INLINE]
      0x19e3: PHI (r11v2 java.lang.Object) = (r11v1 java.lang.Object), (r11v4 java.lang.Object), (r11v4 java.lang.Object), (r11v4 java.lang.Object) binds: [B:2093:0x19d1, B:2095:0x19d5, B:2097:0x19dd, B:2099:0x19e1] A[DONT_GENERATE, DONT_INLINE]
      0x19e3: PHI (r12v5 java.lang.String) = (r12v4 java.lang.String), (r12v7 java.lang.String), (r12v7 java.lang.String), (r12v7 java.lang.String) binds: [B:2093:0x19d1, B:2095:0x19d5, B:2097:0x19dd, B:2099:0x19e1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:2103:0x19f3  */
    /* JADX WARN: Removed duplicated region for block: B:2182:0x1c99  */
    /* JADX WARN: Removed duplicated region for block: B:2257:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v500, types: [com.facebook.messaging.media.resharehub.ui.ReshareHubMediaPreviewFragment] */
    /* JADX WARN: Type inference failed for: r1v97, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v33, types: [com.facebook.messaging.encryptedbackups.networkverification.fragment.NetworkVerificationScanFriendCodeFragment] */
    /* JADX WARN: Type inference failed for: r2v88, types: [com.facebook.messaging.encryptedbackups.restoreflow.fragment.EncryptedBackupsHsmPinResetYourPinFragment] */
    /* JADX WARN: Type inference failed for: r2v92, types: [com.facebook.messaging.encryptedbackups.basefragment.BaseFragment, com.facebook.messaging.encryptedbackups.hsm.ui.fragment.HsmPinCodeSetupBaseFragment, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v50, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r3v51, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v56, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v107, types: [com.facebook.messaging.encryptedbackups.onetimecode.restoreflow.viewmodel.EbOneTimeCodeRestoreViewModel, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v57, types: [X.5I4, X.5I5] */
    /* JADX WARN: Type inference failed for: r5v36, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r5v37, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v42, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v29, types: [X.5I4, X.5I5] */
    /* JADX WARN: Type inference failed for: r6v53 */
    /* JADX WARN: Type inference failed for: r6v54 */
    /* JADX WARN: Type inference failed for: r6v55 */
    /* JADX WARN: Type inference failed for: r6v56, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r6v57, types: [java.util.AbstractCollection, java.util.ArrayList] */
    @Override // p000X.S2B
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) throws Resources.NotFoundException, NumberFormatException {
        View.OnClickListener onClickListener;
        int i;
        int i2;
        int i3;
        int i4;
        Function0 function0A01;
        Function0 function0A012;
        EAB eab;
        Object value;
        BTG btg;
        String str;
        String str2;
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        C62112rg c62112rgA02;
        C22454Alu c22454Alu;
        C22454Alu c22454Alu2;
        C22454Alu c22454Alu3;
        C22454Alu c22454Alu4;
        C23896BPy c23896BPy;
        AbstractC27651CzM abstractC27651CzM;
        EnumC25960CLg enumC25960CLg;
        String str3;
        C0WC c0wc;
        BSa bSa;
        C0C c0c;
        AiBotCreationViewModel aiBotCreationViewModel;
        String string;
        C62112rg c62112rgA022;
        C22456Alw c22456AlwA03;
        String str4;
        C23061AwO c23061AwO;
        C34491e2 c34491e2;
        String str5;
        String str6;
        NetworkVerificationAskQRCodeFragment networkVerificationAskQRCodeFragment;
        Map mapA0x;
        String str7;
        String str8;
        String str9;
        ChannelJoiningBottomSheetModel channelJoiningBottomSheetModel;
        String str10;
        Function0 function0;
        String str11;
        String str12;
        boolean z;
        boolean z2;
        boolean z3;
        boolean zA0X;
        boolean zA0T;
        boolean zA0V;
        boolean zA0U;
        boolean zA0W;
        ?? A1R;
        C62112rg c62112rgA023;
        C0WC c0wc2;
        C22456Alw c22456AlwA0Y;
        List<C23949BSm> list;
        C0WF c0wf;
        BQF bqf;
        C0WC c0wc3;
        C22456Alw c22456AlwA0Y2;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean zA0X2;
        boolean zA0T2;
        boolean zA0V2;
        boolean zA0U2;
        boolean zA0W2;
        ?? A1R2;
        Object value2;
        Object value3;
        C22456Alw c22456Alw;
        Object value4;
        List<C23949BSm> list2;
        C0WC c0wc4;
        C22456Alw c22456AlwA0Y3;
        String str13;
        boolean z7;
        C62112rg c62112rgA0A;
        Object value5;
        C22456Alw c22456AlwA0Y4;
        C0WC c0wc5;
        C22456Alw c22456AlwA0Y5;
        String str14;
        SuggestedConnectionsExplainerBottomSheetFragment suggestedConnectionsExplainerBottomSheetFragment;
        DMR dmrA0T;
        String str15;
        EncryptedBackupsResetYourRecoveryCodeFragment encryptedBackupsResetYourRecoveryCodeFragment;
        int i5;
        int i6;
        EndOfTheRoadResetBackupUsingPinFragment endOfTheRoadResetBackupUsingPinFragment;
        String str16;
        String str17;
        String strA0r;
        ImmutableList immutableListA01;
        C03R c03rA17;
        CommunityCategory communityCategory;
        Long lValueOf;
        String str18;
        CXr cXr;
        Boolean bool;
        List<ChatTemplate> list3;
        String strValueOf;
        List listA1R;
        boolean z8;
        String strA0g;
        Long lValueOf2;
        User user;
        Map mapA00;
        ThreadKey threadKey;
        ThreadKey threadKey2;
        EbEvergreenResetBackupFragment ebEvergreenResetBackupFragment;
        switch (this.f1310$t) {
            case 0:
            case 1:
                C25194Brz c25194Brz = (C25194Brz) this.A00;
                CZN czn = c25194Brz.A05;
                C2ON c2on = C2ON.A04;
                czn.A01(c2on);
                C56332fO c56332fOA01 = DA3.A01(AbstractC22358AkJ.A0X(c25194Brz.A03));
                if (C0JZ.A00(c56332fOA01)) {
                    AbstractC22359AkK.A1E(c2on, c56332fOA01, "ai_home_create_button_clicked");
                    c56332fOA01.Beo();
                    return;
                }
                return;
            case 2:
                function0 = ((C24982BoZ) this.A00).A01;
                function0.invoke();
                return;
            case 3:
                C25239Bsr c25239Bsr = (C25239Bsr) this.A00;
                AbstractC27651CzM abstractC27651CzM2 = c25239Bsr.A0A;
                boolean zA0B = C25239Bsr.A0B(c25239Bsr);
                boolean z9 = c25239Bsr.A0H;
                String str19 = c25239Bsr.A0C;
                C0C c0c2 = (C0C) abstractC27651CzM2;
                if (z9) {
                    D8F d8f = (D8F) C273418w.A0D(c0c2.A08);
                    AiBotCreationViewModel aiBotCreationViewModel2 = c0c2.A0A;
                    long j = (aiBotCreationViewModel2 == null || (c0wc5 = aiBotCreationViewModel2.A0G) == null || (c22456AlwA0Y5 = AbstractC22353AkE.A0Y(c0wc5)) == null || (str14 = c22456AlwA0Y5.A0G) == null) ? 0L : Long.parseLong(str14);
                    C2ON c2on2 = c0c2.A02;
                    if (aiBotCreationViewModel2 != null) {
                        str13 = aiBotCreationViewModel2.A0B;
                        C0WC c0wc6 = aiBotCreationViewModel2.A0G;
                        if (c0wc6 != null && (c22456AlwA0Y4 = AbstractC22353AkE.A0Y(c0wc6)) != null) {
                            z7 = true;
                            if (!c22456AlwA0Y4.A0R) {
                            }
                        }
                        c62112rgA0A = C18O.A0A(C273418w.A03(d8f.A00), "gen_ai_studio_msgr_creation_client_event");
                        if (c62112rgA0A.isSampled()) {
                            AbstractC22361AkM.A16(c2on2, c62112rgA0A, "edit_ai_details_screen_chat_with_ai_clicked", str13);
                            AbstractC22352AkD.A1E(c62112rgA0A, AbstractC165637oT.A0z("remixed_from_persona_id", String.valueOf(j), C18N.A17("flow_type", "remix"), C18N.A17("remix", z7 ? "enabled" : "disabled")));
                            AbstractC22359AkK.A1G(c62112rgA0A);
                        }
                        C27855DAk.A00(400898017);
                        C27855DAk.A03("flow", "remix", 400898017);
                        if (aiBotCreationViewModel2 != null || (value5 = aiBotCreationViewModel2.A0G.getValue()) == null) {
                            return;
                        }
                        AbstractC42681u7.A02(null, AbstractC22353AkE.A14(), new C22684Apk(aiBotCreationViewModel2.A0P.getValue(), aiBotCreationViewModel2, value5, aiBotCreationViewModel2.A0L.getValue(), aiBotCreationViewModel2.A0N.getValue(), (InterfaceC09350Kg) null, 11), ViewModelKt.getViewModelScope(aiBotCreationViewModel2), 2);
                        return;
                    }
                    str13 = null;
                    z7 = false;
                    c62112rgA0A = C18O.A0A(C273418w.A03(d8f.A00), "gen_ai_studio_msgr_creation_client_event");
                    if (c62112rgA0A.isSampled()) {
                    }
                    C27855DAk.A00(400898017);
                    C27855DAk.A03("flow", "remix", 400898017);
                    if (aiBotCreationViewModel2 != null) {
                        return;
                    } else {
                        return;
                    }
                }
                AiBotCreationViewModel aiBotCreationViewModel3 = c0c2.A0A;
                C22454Alu c22454Alu5 = (aiBotCreationViewModel3 == null || (c0wc4 = aiBotCreationViewModel3.A0G) == null || (c22456AlwA0Y3 = AbstractC22353AkE.A0Y(c0wc4)) == null) ? null : c22456AlwA0Y3.A04;
                DA3 da3A0X = AbstractC22358AkJ.A0X(c0c2.A06);
                FbUserSession fbUserSession = c0c2.A03;
                String str20 = aiBotCreationViewModel3 != null ? aiBotCreationViewModel3.A0B : null;
                C2ON c2on3 = c0c2.A02;
                if (aiBotCreationViewModel3 != null) {
                    z4 = AiBotCreationViewModel.A03(aiBotCreationViewModel3) != null ? !C24750yX.areEqual(r1.A05, r1.A06) : false;
                    z5 = AiBotCreationViewModel.A03(aiBotCreationViewModel3) != null ? !C24750yX.areEqual(r1.A0J, r1.A0F) : false;
                    z6 = AiBotCreationViewModel.A03(aiBotCreationViewModel3) != null ? !C24750yX.areEqual(r1.A0B, r1.A0E) : false;
                    zA0X2 = aiBotCreationViewModel3.A0X();
                    zA0T2 = aiBotCreationViewModel3.A0T();
                    zA0V2 = aiBotCreationViewModel3.A0V();
                    zA0U2 = aiBotCreationViewModel3.A0U();
                    zA0W2 = aiBotCreationViewModel3.A0W();
                } else {
                    z4 = false;
                    z5 = false;
                    z6 = false;
                    zA0X2 = false;
                    zA0T2 = false;
                    zA0V2 = false;
                    zA0U2 = false;
                    zA0W2 = false;
                }
                String str21 = c22454Alu5 != null ? c22454Alu5.A06 : null;
                ?? r6 = C5I4.A03;
                if (c22454Alu5 == null || (list2 = (List) c22454Alu5.A01) == null) {
                    A1R2 = C17700kr.A00;
                } else {
                    A1R2 = AnonymousClass177.A1R(list2);
                    for (C23949BSm c23949BSm : list2) {
                        String str22 = c23949BSm.A02;
                        boolean z10 = c23949BSm.A03;
                        C24750yX.A0G(str22, 1);
                        C23909BQm c23909BQm = new C23909BQm();
                        c23909BQm.A00 = str22;
                        c23909BQm.A01 = z10;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        A1R2.add(c23909BQm);
                    }
                }
                String strA01 = r6.A01(A1R2, new C2WP(HHA.A00));
                C24750yX.A0G(fbUserSession, 0);
                C62112rg c62112rgA024 = DA3.A02(da3A0X);
                if (c62112rgA024.isSampled()) {
                    AbstractC22361AkM.A16(c2on3, c62112rgA024, "edit_ai_details_screen_chat_with_ai_clicked", str20);
                    AbstractC22352AkD.A1E(c62112rgA024, C05A.A0D(AbstractC22357AkI.A14("is_description_changed", z4), AbstractC22357AkI.A14("is_tagline_changed", z5), AbstractC22357AkI.A14("is_name_changed", z6), AbstractC22357AkI.A14("is_photo_changed", zA0X2), AbstractC22357AkI.A14("is_audience_changed", zA0T2), AbstractC22357AkI.A14("is_knowledge_changed", zA0W2), AbstractC22357AkI.A14("is_conversation_changed", zA0V2), AbstractC22357AkI.A14("is_capabilities_changed", zA0U2), C18N.A17("audience", str21), C18N.A17("capabilities", strA01), C18N.A17("flow_type", str19)));
                    AbstractC22359AkK.A1G(c62112rgA024);
                }
                C27855DAk.A00(400898017);
                if (zA0B) {
                    C27855DAk.A03("flow", "enhanced", 400898017);
                    if (aiBotCreationViewModel3 == null || (c22456Alw = (C22456Alw) aiBotCreationViewModel3.A0G.getValue()) == null || (value4 = aiBotCreationViewModel3.A0N.getValue()) == null) {
                        return;
                    }
                    AbstractC42681u7.A02(null, AbstractC22353AkE.A14(), new C22715AqH(aiBotCreationViewModel3, c22456Alw, value4, c22456Alw.A00, aiBotCreationViewModel3.A0P.getValue(), aiBotCreationViewModel3.A0L.getValue(), (InterfaceC09350Kg) null, 6), ViewModelKt.getViewModelScope(aiBotCreationViewModel3), 2);
                    return;
                }
                C27855DAk.A03("flow", "personal", 400898017);
                if (aiBotCreationViewModel3 == null || (value2 = aiBotCreationViewModel3.A0G.getValue()) == null || (value3 = aiBotCreationViewModel3.A0N.getValue()) == null) {
                    return;
                }
                AbstractC42681u7.A02(null, AbstractC22353AkE.A14(), new C22938AuA(aiBotCreationViewModel3, value2, value3, (InterfaceC09350Kg) null, 0), ViewModelKt.getViewModelScope(aiBotCreationViewModel3), 2);
                return;
            case 4:
                C25239Bsr c25239Bsr2 = (C25239Bsr) this.A00;
                int[] iArr = C25239Bsr.A0O;
                C0C c0c3 = (C0C) c25239Bsr2.A0A;
                AiBotCreationViewModel aiBotCreationViewModel4 = c0c3.A0A;
                C22454Alu c22454Alu6 = (aiBotCreationViewModel4 == null || (c0wc3 = aiBotCreationViewModel4.A0G) == null || (c22456AlwA0Y2 = AbstractC22353AkE.A0Y(c0wc3)) == null) ? null : c22456AlwA0Y2.A04;
                DA3 da3A0X2 = AbstractC22358AkJ.A0X(c0c3.A06);
                if (aiBotCreationViewModel4 == null || (c0wf = aiBotCreationViewModel4.A0b) == null || (bqf = (BQF) c0wf.getValue()) == null) {
                    str11 = null;
                    if (aiBotCreationViewModel4 == null) {
                        str12 = null;
                        z = false;
                        z2 = false;
                        z3 = false;
                        zA0X = false;
                        zA0T = false;
                        zA0V = false;
                        zA0U = false;
                        zA0W = false;
                    }
                    String str23 = c22454Alu6 != null ? c22454Alu6.A06 : null;
                    ?? r4 = C5I4.A03;
                    if (c22454Alu6 != null || (list = (List) c22454Alu6.A01) == null) {
                        A1R = C17700kr.A00;
                    } else {
                        A1R = AnonymousClass177.A1R(list);
                        for (C23949BSm c23949BSm2 : list) {
                            String str24 = c23949BSm2.A02;
                            boolean z11 = c23949BSm2.A03;
                            C24750yX.A0G(str24, 1);
                            C23909BQm c23909BQm2 = new C23909BQm();
                            c23909BQm2.A00 = str24;
                            c23909BQm2.A01 = z11;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            A1R.add(c23909BQm2);
                        }
                    }
                    String strA012 = r4.A01(A1R, new C2WP(HHA.A00));
                    boolean z12 = (aiBotCreationViewModel4 != null || (c0wc2 = aiBotCreationViewModel4.A0G) == null || (c22456AlwA0Y = AbstractC22353AkE.A0Y(c0wc2)) == null) ? false : c22456AlwA0Y.A0R;
                    c62112rgA023 = DA3.A02(da3A0X2);
                    if (c62112rgA023.isSampled()) {
                        AbstractC22352AkD.A1D(c62112rgA023, "settings_main_screen_save_clicked");
                        AbstractC22352AkD.A1C(c62112rgA023, AbstractC22358AkJ.A0t(str11));
                        AbstractC93734aB.A1L(c62112rgA023, str12);
                        AbstractC22352AkD.A1E(c62112rgA023, C05A.A0D(AbstractC22357AkI.A14("is_description_changed", z), AbstractC22357AkI.A14("is_tagline_changed", z2), AbstractC22357AkI.A14("is_name_changed", z3), AbstractC22357AkI.A14("is_photo_changed", zA0X), AbstractC22357AkI.A14("is_audience_changed", zA0T), AbstractC22357AkI.A14("is_knowledge_changed", zA0W), AbstractC22357AkI.A14("is_conversation_changed", zA0V), AbstractC22357AkI.A14("is_capabilities_changed", zA0U), C18N.A17("audience", str23), C18N.A17("capabilities", strA012), C18N.A17("remix", z12 ? "enabled" : "disabled")));
                        AbstractC22359AkK.A1G(c62112rgA023);
                    }
                    if (aiBotCreationViewModel4 == null) {
                        aiBotCreationViewModel4.A0R(false);
                        return;
                    }
                    return;
                }
                str11 = bqf.A06;
                str12 = aiBotCreationViewModel4.A0B;
                z = AiBotCreationViewModel.A03(aiBotCreationViewModel4) != null ? !C24750yX.areEqual(r0.A05, r0.A06) : false;
                z2 = AiBotCreationViewModel.A03(aiBotCreationViewModel4) != null ? !C24750yX.areEqual(r0.A0J, r0.A0F) : false;
                z3 = AiBotCreationViewModel.A03(aiBotCreationViewModel4) != null ? !C24750yX.areEqual(r0.A0B, r0.A0E) : false;
                zA0X = aiBotCreationViewModel4.A0X();
                zA0T = aiBotCreationViewModel4.A0T();
                zA0V = aiBotCreationViewModel4.A0V();
                zA0U = aiBotCreationViewModel4.A0U();
                zA0W = aiBotCreationViewModel4.A0W();
                if (c22454Alu6 != null) {
                }
                ?? r42 = C5I4.A03;
                if (c22454Alu6 != null) {
                    A1R = C17700kr.A00;
                }
                String strA0122 = r42.A01(A1R, new C2WP(HHA.A00));
                if (aiBotCreationViewModel4 != null) {
                }
                c62112rgA023 = DA3.A02(da3A0X2);
                if (c62112rgA023.isSampled()) {
                }
                if (aiBotCreationViewModel4 == null) {
                }
                break;
            case 5:
                C25239Bsr c25239Bsr3 = (C25239Bsr) this.A00;
                int[] iArr2 = C25239Bsr.A0O;
                abstractC27651CzM = c25239Bsr3.A0A;
                enumC25960CLg = EnumC25960CLg.A08;
                c0c = (C0C) abstractC27651CzM;
                C24750yX.A0G(enumC25960CLg, 0);
                DA3 da3A0X3 = AbstractC22358AkJ.A0X(c0c.A06);
                aiBotCreationViewModel = c0c.A0A;
                string = null;
                String str25 = aiBotCreationViewModel == null ? aiBotCreationViewModel.A0B : null;
                String str26 = enumC25960CLg.stepName;
                c62112rgA022 = DA3.A02(da3A0X3);
                if (c62112rgA022.isSampled()) {
                    AbstractC22352AkD.A1D(c62112rgA022, "enhanced_creation_cancel_button_clicked");
                    AbstractC22352AkD.A1E(c62112rgA022, C18O.A0x("screen_name", str26));
                    AbstractC22363AkO.A18(null, c62112rgA022, str25);
                }
                if (aiBotCreationViewModel != null && (c22456AlwA03 = AiBotCreationViewModel.A03(aiBotCreationViewModel)) != null && c22456AlwA03.A0G != null && C18N.A1X(C34781ei.A03(AbstractC22357AkI.A0P(aiBotCreationViewModel.A03), aiBotCreationViewModel.A02), 72341650291695002L)) {
                    string = c0c.A00.getResources().getString(2132018479);
                }
                C93784aG c93784aG = c0c.A0C;
                Context context = c0c.A00;
                C23061AwO c23061AwOA04 = c93784aG.A04(context);
                AbstractC22355AkG.A14(context.getResources(), c23061AwOA04, 2132018422);
                AbstractC22354AkF.A13(context.getResources(), c23061AwOA04, 2132018421);
                DDF.A01(c23061AwOA04, context.getResources().getString(2132018418), c0c, 7);
                c23061AwOA04.A0E(new DDE(enumC25960CLg, c0c, 2), context.getResources().getString(2132018432));
                c23061AwOA04.A0F(new DDE(enumC25960CLg, c0c, 3), string);
                AbstractC22355AkG.A17(c23061AwOA04);
                return;
            case 6:
                C25203BsF c25203BsF = (C25203BsF) this.A00;
                c25203BsF.A09.invoke(c25203BsF.A01.A04.A06);
                return;
            case 7:
                function0 = ((C25107Bqa) this.A00).A07;
                function0.invoke();
                return;
            case 8:
                BsJ bsJ = (BsJ) this.A00;
                CallerContext callerContext = BsJ.A0N;
                abstractC27651CzM = bsJ.A06;
                enumC25960CLg = bsJ.A04;
                c0c = (C0C) abstractC27651CzM;
                C24750yX.A0G(enumC25960CLg, 0);
                DA3 da3A0X32 = AbstractC22358AkJ.A0X(c0c.A06);
                aiBotCreationViewModel = c0c.A0A;
                string = null;
                if (aiBotCreationViewModel == null) {
                }
                String str262 = enumC25960CLg.stepName;
                c62112rgA022 = DA3.A02(da3A0X32);
                if (c62112rgA022.isSampled()) {
                }
                if (aiBotCreationViewModel != null) {
                    string = c0c.A00.getResources().getString(2132018479);
                    break;
                }
                C93784aG c93784aG2 = c0c.A0C;
                Context context2 = c0c.A00;
                C23061AwO c23061AwOA042 = c93784aG2.A04(context2);
                AbstractC22355AkG.A14(context2.getResources(), c23061AwOA042, 2132018422);
                AbstractC22354AkF.A13(context2.getResources(), c23061AwOA042, 2132018421);
                DDF.A01(c23061AwOA042, context2.getResources().getString(2132018418), c0c, 7);
                c23061AwOA042.A0E(new DDE(enumC25960CLg, c0c, 2), context2.getResources().getString(2132018432));
                c23061AwOA042.A0F(new DDE(enumC25960CLg, c0c, 3), string);
                AbstractC22355AkG.A17(c23061AwOA042);
                return;
            case 9:
                C25199BsA c25199BsA = (C25199BsA) this.A00;
                AbstractC27651CzM abstractC27651CzM3 = c25199BsA.A03;
                EnumC25885CIf enumC25885CIf = c25199BsA.A02;
                C0C c0c4 = (C0C) abstractC27651CzM3;
                C24750yX.A0G(enumC25885CIf, 0);
                DA3 da3A0X4 = AbstractC22358AkJ.A0X(c0c4.A06);
                AiBotCreationViewModel aiBotCreationViewModel5 = c0c4.A0A;
                String str27 = aiBotCreationViewModel5 != null ? aiBotCreationViewModel5.A0B : null;
                C2ON c2on4 = c0c4.A02;
                String strA013 = C0C.A01(c0c4);
                String strA05 = aiBotCreationViewModel5 != null ? AiBotCreationViewModel.A05(aiBotCreationViewModel5) : null;
                String string2 = c0c4.A09.toString();
                C24750yX.A0G(string2, 4);
                C62112rg c62112rgA025 = DA3.A02(da3A0X4);
                if (c62112rgA025.isSampled()) {
                    AbstractC22352AkD.A1D(c62112rgA025, "advanced_settings_screen_done_button_clicked");
                    AbstractC22352AkD.A1C(c62112rgA025, AbstractC22358AkJ.A0t(strA05));
                    AbstractC22356AkH.A17(c2on4, c62112rgA025, "session_id", str27);
                    AbstractC22362AkN.A1J(c62112rgA025, "creation_mode", string2, C18N.A17("flow_type", strA013));
                    AbstractC22359AkK.A1G(c62112rgA025);
                }
                if (c0c4.A0N(enumC25885CIf)) {
                    c0c4.A0C();
                }
                function0 = c25199BsA.A0B;
                function0.invoke();
                return;
            case 10:
                C25199BsA c25199BsA2 = (C25199BsA) this.A00;
                c25199BsA2.A03.A0C();
                function0 = c25199BsA2.A0B;
                function0.invoke();
                return;
            case 11:
                C25236Bsn c25236Bsn = (C25236Bsn) this.A00;
                int i7 = C25236Bsn.A0K;
                AbstractC27651CzM abstractC27651CzM4 = c25236Bsn.A04;
                String str28 = c25236Bsn.A09;
                String str29 = c25236Bsn.A08;
                C0C c0c5 = (C0C) abstractC27651CzM4;
                DA3 da3A0X5 = AbstractC22358AkJ.A0X(c0c5.A06);
                C2ON c2on5 = c0c5.A02;
                AiBotCreationViewModel aiBotCreationViewModel6 = c0c5.A0A;
                String str30 = aiBotCreationViewModel6 != null ? aiBotCreationViewModel6.A0B : null;
                String strA014 = C0C.A01(c0c5);
                if (aiBotCreationViewModel6 == null || (c0wc = aiBotCreationViewModel6.A0N) == null || (bSa = (BSa) c0wc.getValue()) == null || (str3 = bSa.A03) == null) {
                    str3 = "";
                }
                C62112rg c62112rgA026 = DA3.A02(da3A0X5);
                if (c62112rgA026.isSampled()) {
                    AbstractC22361AkM.A15(c2on5, c62112rgA026, "enhanced_creation_avatar_screen_next_clicked", str30);
                    AbstractC22362AkN.A1J(c62112rgA026, "image_prompt", str3, C18N.A17("flow_type", strA014));
                    AbstractC22359AkK.A1G(c62112rgA026);
                }
                C0C.A02(EnumC25960CLg.A02, c0c5, str28, null, str29);
                return;
            case 12:
                C25236Bsn c25236Bsn2 = (C25236Bsn) this.A00;
                int i8 = C25236Bsn.A0K;
                abstractC27651CzM = c25236Bsn2.A04;
                enumC25960CLg = EnumC25960CLg.A02;
                c0c = (C0C) abstractC27651CzM;
                C24750yX.A0G(enumC25960CLg, 0);
                DA3 da3A0X322 = AbstractC22358AkJ.A0X(c0c.A06);
                aiBotCreationViewModel = c0c.A0A;
                string = null;
                if (aiBotCreationViewModel == null) {
                }
                String str2622 = enumC25960CLg.stepName;
                c62112rgA022 = DA3.A02(da3A0X322);
                if (c62112rgA022.isSampled()) {
                }
                if (aiBotCreationViewModel != null) {
                }
                C93784aG c93784aG22 = c0c.A0C;
                Context context22 = c0c.A00;
                C23061AwO c23061AwOA0422 = c93784aG22.A04(context22);
                AbstractC22355AkG.A14(context22.getResources(), c23061AwOA0422, 2132018422);
                AbstractC22354AkF.A13(context22.getResources(), c23061AwOA0422, 2132018421);
                DDF.A01(c23061AwOA0422, context22.getResources().getString(2132018418), c0c, 7);
                c23061AwOA0422.A0E(new DDE(enumC25960CLg, c0c, 2), context22.getResources().getString(2132018432));
                c23061AwOA0422.A0F(new DDE(enumC25960CLg, c0c, 3), string);
                AbstractC22355AkG.A17(c23061AwOA0422);
                return;
            case 13:
                C25238Bsp c25238Bsp = (C25238Bsp) this.A00;
                AbstractC27651CzM abstractC27651CzM5 = c25238Bsp.A05;
                String str31 = c25238Bsp.A08;
                String str32 = c25238Bsp.A07;
                C0C c0c6 = (C0C) abstractC27651CzM5;
                C24750yX.A0I(str31, str32);
                AiBotCreationViewModel aiBotCreationViewModel7 = c0c6.A0A;
                if (aiBotCreationViewModel7 == null || (c23896BPy = aiBotCreationViewModel7.A07) == null || (str = c23896BPy.A01) == null) {
                    str = "CUSTOM_AI";
                }
                DA3 da3A0X6 = AbstractC22358AkJ.A0X(c0c6.A06);
                C2ON c2on6 = c0c6.A02;
                if (aiBotCreationViewModel7 != null) {
                    str2 = aiBotCreationViewModel7.A0B;
                    C0WC c0wc7 = aiBotCreationViewModel7.A0K;
                    if (c0wc7 != null && (c22454Alu4 = (C22454Alu) c0wc7.getValue()) != null && (obj = c22454Alu4.A02) != null) {
                        C0WC c0wc8 = aiBotCreationViewModel7.A0K;
                        if (c0wc8 == null || (c22454Alu3 = (C22454Alu) c0wc8.getValue()) == null || (obj2 = c22454Alu3.A04) == null) {
                            obj2 = C17700kr.A00;
                            if (aiBotCreationViewModel7 != null) {
                                C0WC c0wc9 = aiBotCreationViewModel7.A0K;
                                if (c0wc9 == null || (c22454Alu2 = (C22454Alu) c0wc9.getValue()) == null || (obj3 = c22454Alu2.A03) == null) {
                                    obj3 = C17700kr.A00;
                                    if (aiBotCreationViewModel7 != null) {
                                        C0WC c0wc10 = aiBotCreationViewModel7.A0K;
                                        if (c0wc10 == null || (c22454Alu = (C22454Alu) c0wc10.getValue()) == null || (obj4 = c22454Alu.A05) == null) {
                                            obj4 = C17700kr.A00;
                                        }
                                    }
                                }
                            }
                        }
                    }
                    C24750yX.A0G(str, 3);
                    c62112rgA02 = DA3.A02(da3A0X6);
                    if (c62112rgA02.isSampled()) {
                        AbstractC22356AkH.A17(c2on6, c62112rgA02, "event", "enhanced_creation_personality_screen_next_clicked");
                        AbstractC22352AkD.A1C(c62112rgA02, AbstractC18180ln.A0g(str31));
                        AbstractC93734aB.A1L(c62112rgA02, str2);
                        AbstractC22352AkD.A1E(c62112rgA02, C05A.A0D(AbstractC165617oR.A0z(obj, "selected_roles"), AbstractC165617oR.A0z(obj2, "suggested_roles"), AbstractC165617oR.A0z(obj3, "selected_traits"), AbstractC165617oR.A0z(obj4, "suggested_traits"), C18N.A17("flow_type", str)));
                        AbstractC22359AkK.A1G(c62112rgA02);
                    }
                    C0C.A02(EnumC25960CLg.A06, c0c6, str31, null, str32);
                    return;
                }
                str2 = null;
                obj = C17700kr.A00;
                if (aiBotCreationViewModel7 != null) {
                }
                C24750yX.A0G(str, 3);
                c62112rgA02 = DA3.A02(da3A0X6);
                if (c62112rgA02.isSampled()) {
                }
                C0C.A02(EnumC25960CLg.A06, c0c6, str31, null, str32);
                return;
            case 14:
                abstractC27651CzM = ((C25238Bsp) this.A00).A05;
                enumC25960CLg = EnumC25960CLg.A06;
                c0c = (C0C) abstractC27651CzM;
                C24750yX.A0G(enumC25960CLg, 0);
                DA3 da3A0X3222 = AbstractC22358AkJ.A0X(c0c.A06);
                aiBotCreationViewModel = c0c.A0A;
                string = null;
                if (aiBotCreationViewModel == null) {
                }
                String str26222 = enumC25960CLg.stepName;
                c62112rgA022 = DA3.A02(da3A0X3222);
                if (c62112rgA022.isSampled()) {
                }
                if (aiBotCreationViewModel != null) {
                }
                C93784aG c93784aG222 = c0c.A0C;
                Context context222 = c0c.A00;
                C23061AwO c23061AwOA04222 = c93784aG222.A04(context222);
                AbstractC22355AkG.A14(context222.getResources(), c23061AwOA04222, 2132018422);
                AbstractC22354AkF.A13(context222.getResources(), c23061AwOA04222, 2132018421);
                DDF.A01(c23061AwOA04222, context222.getResources().getString(2132018418), c0c, 7);
                c23061AwOA04222.A0E(new DDE(enumC25960CLg, c0c, 2), context222.getResources().getString(2132018432));
                c23061AwOA04222.A0F(new DDE(enumC25960CLg, c0c, 3), string);
                AbstractC22355AkG.A17(c23061AwOA04222);
                return;
            case 15:
                function0 = ((C24461BgA) this.A00).A02;
                function0.invoke();
                return;
            case 16:
                function0 = ((C24665BjS) this.A00).A03;
                function0.invoke();
                return;
            case 17:
                function0 = ((C25148BrF) this.A00).A01;
                function0.invoke();
                return;
            case 18:
                ((EB1) this.A00).Bv6();
                return;
            case 19:
                ((EB1) this.A00).Bv8();
                return;
            case 20:
                ((EB1) this.A00).Bv9();
                return;
            case 21:
            case 59:
            default:
                return;
            case 22:
                function0 = ((C25233Bsk) this.A00).A09;
                function0.invoke();
                return;
            case 23:
                C25233Bsk c25233Bsk = (C25233Bsk) this.A00;
                c25233Bsk.A0C.invoke(c25233Bsk.A01);
                return;
            case 24:
                C25041BpW c25041BpW = (C25041BpW) this.A00;
                if (c25041BpW.A01.A06) {
                    return;
                }
                function0 = c25041BpW.A04;
                function0.invoke();
                return;
            case 25:
                function0 = ((C24577Bi2) this.A00).A04;
                function0.invoke();
                return;
            case 26:
                function0 = ((C24803Blg) this.A00).A05;
                function0.invoke();
                return;
            case 27:
                C23098Ax4 c23098Ax4 = (C23098Ax4) ((C25717C6o) this.A00).A04.getValue();
                C0WC c0wc11 = c23098Ax4.A06;
                do {
                    value = c0wc11.getValue();
                    btg = (BTG) value;
                } while (!c0wc11.AH4(value, BTG.A00((InterfaceC60216UDy) btg.A00, btg.A02, btg.A03, !btg.A04, btg.A01)));
                c23098Ax4.A01();
                return;
            case 28:
                C24750yX.A0G(view, 0);
                BanMemberFromChatBottomSheet banMemberFromChatBottomSheet = (BanMemberFromChatBottomSheet) this.A00;
                CHG chg = MigBottomSheetDialogFragment.A00;
                C22724AqU c22724AqU = (C22724AqU) banMemberFromChatBottomSheet.A03.getValue();
                ThreadSummary threadSummary = banMemberFromChatBottomSheet.A01;
                if (threadSummary == null || (threadKey2 = threadSummary.A0g) == null) {
                    strA0g = null;
                    if (threadSummary == null) {
                        lValueOf2 = null;
                    }
                    String strValueOf2 = String.valueOf(lValueOf2);
                    ThreadSummary threadSummary2 = banMemberFromChatBottomSheet.A01;
                    String strA0g2 = (threadSummary2 != null || (threadKey = threadSummary2.A0i) == null) ? null : C18O.A0g(threadKey);
                    user = banMemberFromChatBottomSheet.A02;
                    str10 = "user";
                    if (user != null) {
                        String str33 = user.A17;
                        if (threadSummary2 != null) {
                            FbUserSession fbUserSession2 = banMemberFromChatBottomSheet.fbUserSession;
                            Context contextRequireContext = banMemberFromChatBottomSheet.requireContext();
                            ThreadSummary threadSummary3 = banMemberFromChatBottomSheet.A01;
                            if (threadSummary3 == null) {
                                throw AnonymousClass001.A0O();
                            }
                            mapA00 = AbstractC26305CbE.A00(contextRequireContext, fbUserSession2, threadSummary3);
                        } else {
                            mapA00 = null;
                        }
                        c22724AqU.A03(new CommunityMessagingLoggerModel(null, null, strA0g, strValueOf2, strA0g2, str33, null, "ban_from_chat_bottom_sheet", "ban_chat_member", "thread_view", null, mapA00));
                        C177708Wo c177708Wo = (C177708Wo) AbstractC22353AkE.A0r(banMemberFromChatBottomSheet, 67866);
                        ThreadKey threadKey3 = banMemberFromChatBottomSheet.A00;
                        if (threadKey3 == null) {
                            str10 = "threadKey";
                        } else {
                            long jA0w = threadKey3.A0w();
                            User user2 = banMemberFromChatBottomSheet.A02;
                            if (user2 != null) {
                                DGL.A00(banMemberFromChatBottomSheet.getViewLifecycleOwner(), c177708Wo.A0A(C0RG.A00, jA0w, AbstractC22358AkJ.A0B(user2)), C29961E3c.A00(banMemberFromChatBottomSheet, 3), 5);
                                return;
                            }
                        }
                    }
                    C24750yX.A0O(str10);
                    throw C0RU.createAndThrow();
                }
                strA0g = C18O.A0g(threadKey2);
                lValueOf2 = Long.valueOf(threadSummary.A06);
                String strValueOf22 = String.valueOf(lValueOf2);
                ThreadSummary threadSummary22 = banMemberFromChatBottomSheet.A01;
                if (threadSummary22 != null) {
                    user = banMemberFromChatBottomSheet.A02;
                    str10 = "user";
                    if (user != null) {
                    }
                    C24750yX.A0O(str10);
                }
                throw C0RU.createAndThrow();
            case 29:
                MuteMemberOptionsFragment muteMemberOptionsFragment = ((C26779CjQ) this.A00).A00;
                FbUserSession fbUserSession3 = muteMemberOptionsFragment.A02;
                if (fbUserSession3 != null) {
                    C177708Wo c177708Wo2 = (C177708Wo) C1C7.A05(fbUserSession3, 67866);
                    User user3 = muteMemberOptionsFragment.A06;
                    if (user3 == null) {
                        str10 = "user";
                    } else {
                        String str34 = user3.A17;
                        String str35 = muteMemberOptionsFragment.A09;
                        if (str35 == null) {
                            str10 = "adminNotes";
                        } else {
                            boolean z13 = muteMemberOptionsFragment.A0D;
                            ArrayList arrayListA0t = AnonymousClass001.A0t();
                            Iterator itA10 = AnonymousClass001.A10(muteMemberOptionsFragment.A0B);
                            while (itA10.hasNext()) {
                                Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                                CommunityRule communityRule = (CommunityRule) entryA13.getKey();
                                if (AnonymousClass001.A1U(entryA13.getValue())) {
                                    C18N.A1R(arrayListA0t, communityRule.A00);
                                }
                            }
                            Map mapA0D = C05A.A0D(C18N.A17("radio_button_tag_12_hr", 43200L), C18N.A17("radio_button_tag_24_hr", 86400L), C18N.A17("radio_button_tag_3_day", 259200L), C18N.A17("radio_button_tag_7_day", 604800L), C18N.A17("radio_button_tag_14_day", 1209600L), C18N.A17("radio_button_tag_28_day", 2419200L));
                            String str36 = muteMemberOptionsFragment.A0A;
                            if (str36 != null) {
                                Number numberA0m = C18N.A0m(str36, mapA0D);
                                long jLongValue = numberA0m != null ? numberA0m.longValue() : 86400L;
                                if (muteMemberOptionsFragment.A0C) {
                                    z8 = muteMemberOptionsFragment.A01 != 0;
                                }
                                if (z8) {
                                    Long l = muteMemberOptionsFragment.A08;
                                    if (l == null) {
                                        throw AnonymousClass001.A0P("Required value was null.");
                                    }
                                    long jLongValue2 = l.longValue();
                                    long j2 = muteMemberOptionsFragment.A01;
                                    C24750yX.A0F(str34);
                                    c177708Wo2.A0B(jLongValue2, j2, Long.parseLong(str34));
                                }
                                long j3 = muteMemberOptionsFragment.A00;
                                C24750yX.A0F(str34);
                                long j4 = Long.parseLong(str34);
                                Long l2 = muteMemberOptionsFragment.A08;
                                if (l2 == null) {
                                    throw AnonymousClass001.A0P("Required value was null.");
                                }
                                DGL.A00(muteMemberOptionsFragment, c177708Wo2.A08(muteMemberOptionsFragment.A07, Boolean.valueOf(z13), Boolean.valueOf(muteMemberOptionsFragment.A0C), Long.valueOf(muteMemberOptionsFragment.A01), Long.valueOf(jLongValue), str35, arrayListA0t, 0, j3, j4, l2.longValue()), new C29705Dwy(jLongValue, muteMemberOptionsFragment, 3), 7);
                                return;
                            }
                            str10 = "selectedMuteLengthIndex";
                        }
                    }
                } else {
                    str10 = "fbUserSession";
                }
                C24750yX.A0O(str10);
                throw C0RU.createAndThrow();
            case 30:
                AdminAssistUnsendMessageUpsellBottomSheet adminAssistUnsendMessageUpsellBottomSheet = ((C24988Bof) this.A00).A02.A00;
                CHG chg2 = MigBottomSheetDialogFragment.A00;
                List list4 = adminAssistUnsendMessageUpsellBottomSheet.A04;
                if (list4 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                for (Object obj5 : list4) {
                    if (((AdminAssistCommandSequenceViewModel) obj5).A01) {
                        arrayListA0t2.add(obj5);
                    }
                }
                ArrayList arrayListA1R = AnonymousClass177.A1R(arrayListA0t2);
                Iterator it = arrayListA0t2.iterator();
                while (it.hasNext()) {
                    AdminAssistCommandSequence adminAssistCommandSequence = ((AdminAssistCommandSequenceViewModel) it.next()).A00;
                    if (adminAssistCommandSequence == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    arrayListA1R.add(adminAssistCommandSequence);
                }
                C0M4 c0m4 = adminAssistUnsendMessageUpsellBottomSheet.A00;
                if (c0m4 == null) {
                    str10 = "adminAssistCommandSequenceResource";
                    C24750yX.A0O(str10);
                    throw C0RU.createAndThrow();
                }
                C26079CQw c26079CQw = (C26079CQw) c0m4.get();
                String str37 = adminAssistUnsendMessageUpsellBottomSheet.A02;
                if (str37 != null) {
                    long j5 = Long.parseLong(str37);
                    if (Long.valueOf(j5) != null) {
                        C27108Coz c27108Coz = new C27108Coz(adminAssistUnsendMessageUpsellBottomSheet, arrayListA1R);
                        ArrayList arrayListA0t3 = AnonymousClass001.A0t();
                        Iterator it2 = arrayListA1R.iterator();
                        while (it2.hasNext()) {
                            AdminAssistCommandSequence adminAssistCommandSequence2 = (AdminAssistCommandSequence) it2.next();
                            ImmutableMap.Builder builder = new ImmutableMap.Builder();
                            builder.put("command_sequence_id", adminAssistCommandSequence2.A02);
                            builder.put("command_sequence_type", Integer.valueOf(adminAssistCommandSequence2.A01));
                            builder.put("command_bot_action_type", Integer.valueOf(adminAssistCommandSequence2.A00));
                            arrayListA0t3.add(AbstractC93744aC.A0R(builder));
                        }
                        MailboxFeature mailboxFeatureA0Z = AbstractC22357AkI.A0Z(c26079CQw.A00);
                        C22388Ako c22388AkoA00 = C22388Ako.A00(c27108Coz, 34);
                        InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeatureA0Z.mMailboxApiHandleMetaProvider.ARm(0);
                        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
                        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, c22388AkoA00);
                        if (interfaceExecutorC879147rARm.CtE(new GxE(0, j5, mailboxFeatureA0Z, mailboxFutureImplA04, mailboxFutureImplA06, arrayListA0t3))) {
                            return;
                        }
                        mailboxFutureImplA04.cancel(false);
                        mailboxFutureImplA06.cancel(false);
                        return;
                    }
                }
                throw AnonymousClass001.A0P("Required value was null.");
            case 31:
                B3i b3i = (B3i) this.A00;
                String str38 = b3i.A02;
                if (str38 == null) {
                    str10 = "emailText";
                    C24750yX.A0O(str10);
                    throw C0RU.createAndThrow();
                }
                B3g b3g = new B3g();
                Bundle bundleA0G = C18N.A0G();
                bundleA0G.putString("email", str38);
                b3g.setArguments(bundleA0G);
                InterfaceC875145m interfaceC875145m = b3i.A01;
                if (interfaceC875145m != null) {
                    AbstractC22352AkD.A18(b3g, interfaceC875145m, B3g.__redex_internal_original_name);
                    return;
                }
                str10 = "contentViewManager";
                C24750yX.A0O(str10);
                throw C0RU.createAndThrow();
            case 32:
                B3i b3i2 = new B3i();
                InterfaceC875145m interfaceC875145m2 = ((B3f) this.A00).A01;
                if (interfaceC875145m2 != null) {
                    AbstractC22352AkD.A18(b3i2, interfaceC875145m2, B3i.__redex_internal_original_name);
                    return;
                }
                str10 = "contentViewManager";
                C24750yX.A0O(str10);
                throw C0RU.createAndThrow();
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                DQI dqi = (DQI) this.A00;
                Cu7 cu7 = CreateOrRenameCategoryDialogFragment.A07;
                B4E b4e = dqi.A00;
                C0X0 c0x0A0C = AbstractC22355AkG.A0C(b4e);
                ThreadKey threadKey4 = b4e.A02;
                if (threadKey4 == null) {
                    str10 = "folderThreadKey";
                } else {
                    String str39 = b4e.A05;
                    if (str39 != null) {
                        cu7.A00(c0x0A0C, threadKey4, null, str39, null);
                        return;
                    }
                    str10 = "groupId";
                }
                C24750yX.A0O(str10);
                throw C0RU.createAndThrow();
            case 34:
                C23336B4g c23336B4g = ((C25144BrB) this.A00).A02.A00;
                if (!C23336B4g.A08(c23336B4g)) {
                    C23128Axf c23128Axf = c23336B4g.A03;
                    str4 = "channelCreationViewModel";
                    if (c23128Axf != null) {
                        C03R c03rA172 = C18N.A17("privacy", c23128Axf.A00().name());
                        C23128Axf c23128Axf2 = c23336B4g.A03;
                        if (c23128Axf2 != null) {
                            Object value6 = c23128Axf2.A05.getValue();
                            if (value6 == null) {
                                throw AnonymousClass001.A0O();
                            }
                            C03R c03rA173 = C18N.A17("thread_name", AbstractC93744aC.A0r((String) value6));
                            C23128Axf c23128Axf3 = c23336B4g.A03;
                            if (c23128Axf3 != null) {
                                C23336B4g.A07(c23336B4g, "thread_create", null, AbstractC165637oT.A0z("member_join_request_enabled", String.valueOf(c23128Axf3.A01().value), c03rA172, c03rA173));
                            }
                        }
                    }
                    C24750yX.A0O(str4);
                    throw C0RU.createAndThrow();
                }
                ChannelCreationViewState channelCreationViewStateA00 = C27807D5h.A00(c23336B4g);
                String strName = channelCreationViewStateA00.A01.name();
                if (strName == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                C03R c03rA174 = C18N.A17("privacy", strName);
                String strA0r2 = AbstractC93744aC.A0r(channelCreationViewStateA00.A0B);
                if (strA0r2 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                C23336B4g.A07(c23336B4g, "thread_create", "create_chat_button", AbstractC165637oT.A0z("member_join_request_enabled", String.valueOf(channelCreationViewStateA00.A02.value), c03rA174, C18N.A17("thread_name", strA0r2)));
                if (C23336B4g.A08(c23336B4g)) {
                    C27807D5h c27807D5hA01 = C23336B4g.A01(c23336B4g);
                    FbUserSession fbUserSession4 = c23336B4g.A00;
                    if (fbUserSession4 != null) {
                        ChannelCreationViewState channelCreationViewStateA02 = c27807D5hA01.A02();
                        C22724AqU c22724AqU2 = (C22724AqU) AbstractC93744aC.A0f(c27807D5hA01.A03, 83048);
                        LinkedHashMap linkedHashMapA10 = C18N.A10();
                        String str40 = channelCreationViewStateA02.A07;
                        if (str40 != null) {
                            linkedHashMapA10.put("entry_point", str40);
                        }
                        MessengerApprovalMode messengerApprovalMode = channelCreationViewStateA02.A02;
                        linkedHashMapA10.put("member_join_request_enabled", String.valueOf(messengerApprovalMode.value));
                        Long l3 = channelCreationViewStateA02.A04;
                        String strValueOf3 = String.valueOf(l3);
                        String str41 = channelCreationViewStateA02.A09;
                        c22724AqU2.A03(new CommunityMessagingLoggerModel(null, null, strValueOf3, str41, null, null, "chat_create_button", "chat_creation_sheet", "thread_create", channelCreationViewStateA02.A0C, null, linkedHashMapA10));
                        Cx1 cx1 = (Cx1) C273418w.A0D(c27807D5hA01.A04);
                        if (l3 == null) {
                            throw AnonymousClass001.A0L("Required value was null.");
                        }
                        long jLongValue3 = l3.longValue();
                        if (str41 != null) {
                            long j6 = Long.parseLong(str41);
                            if (Long.valueOf(j6) != null) {
                                String str42 = channelCreationViewStateA02.A0B;
                                int chatPrivacy = channelCreationViewStateA02.A01.getChatPrivacy();
                                Long l4 = channelCreationViewStateA02.A03;
                                if (str40 == null) {
                                    str40 = "";
                                }
                                long j7 = messengerApprovalMode.value;
                                String str43 = channelCreationViewStateA02.A08;
                                List list5 = channelCreationViewStateA02.A0D;
                                boolean z14 = channelCreationViewStateA02.A0G;
                                Long lValueOf3 = Long.valueOf(j7);
                                AbstractC165617oR.A1U(str42, 3, list5);
                                C22463Am3 c22463Am3A00 = C22463Am3.A00(fbUserSession4, cx1, 33);
                                C52742Wq c52742Wq = (C52742Wq) C1C7.A02(null, fbUserSession4, 65699);
                                Integer numValueOf = Integer.valueOf(chatPrivacy);
                                Integer numValueOf2 = Integer.valueOf(z14 ? 1 : 0);
                                InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c52742Wq, 0);
                                MailboxFutureImpl mailboxFutureImplA062 = AbstractC62092re.A06(interfaceExecutorC879147rA0P, c22463Am3A00);
                                C18P.A1A(mailboxFutureImplA062, interfaceExecutorC879147rA0P, new C59085Thy(c52742Wq, mailboxFutureImplA062, l4, numValueOf, numValueOf2, lValueOf3, str42, str43, str40, list5, jLongValue3), false);
                                Cxj cxj = (Cxj) C273418w.A0D(cx1.A02);
                                String strValueOf4 = String.valueOf(j6);
                                C0M4 c0m42 = cxj.A00.A00;
                                C18N.A0W(c0m42).markerStart(231287744);
                                C18N.A0W(c0m42).markerAnnotate(231287744, "group_id", strValueOf4);
                                ((Cx1) C273418w.A0D(c27807D5hA01.A04)).A01.observeForever(c27807D5hA01.A01);
                                return;
                            }
                        }
                        throw AnonymousClass001.A0L("Required value was null.");
                    }
                    str4 = "fbUserSession";
                } else {
                    CXr cXr2 = c23336B4g.A05;
                    if (cXr2 == null) {
                        str4 = "channelEditingInterface";
                    } else {
                        C23128Axf c23128Axf4 = c23336B4g.A03;
                        str4 = "channelCreationViewModel";
                        if (c23128Axf4 != null) {
                            String str44 = c23128Axf4.A0B;
                            Object value7 = c23128Axf4.A05.getValue();
                            if (value7 == null) {
                                throw AnonymousClass001.A0O();
                            }
                            String strA0r3 = AbstractC93744aC.A0r((String) value7);
                            C23128Axf c23128Axf5 = c23336B4g.A03;
                            if (c23128Axf5 != null) {
                                CommunityChannelPrivacyType communityChannelPrivacyTypeA00 = c23128Axf5.A00();
                                C23128Axf c23128Axf6 = c23336B4g.A03;
                                if (c23128Axf6 != null) {
                                    Long l5 = c23128Axf6.A07;
                                    String str45 = c23128Axf6.A0A;
                                    Long l6 = c23128Axf6.A08;
                                    String str46 = c23128Axf6.A0C;
                                    String str47 = c23128Axf6.A09;
                                    String str48 = (String) c23128Axf6.A01.getValue();
                                    ImmutableList immutableListA02 = C23336B4g.A02(c23336B4g);
                                    C23128Axf c23128Axf7 = c23336B4g.A03;
                                    if (c23128Axf7 != null) {
                                        MessengerApprovalMode messengerApprovalModeA01 = c23128Axf7.A01();
                                        c23336B4g.requireArguments().getString("ARG_SOURCE");
                                        cXr2.A00(communityChannelPrivacyTypeA00, messengerApprovalModeA01, null, immutableListA02, l5, l6, "create_chat", str44, strA0r3, null, null, str45, str46, null, str47, str48);
                                        return;
                                    }
                                }
                            }
                        }
                    }
                }
                C24750yX.A0O(str4);
                throw C0RU.createAndThrow();
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                C23337B4h c23337B4h = ((C27437Cv5) this.A00).A00;
                int i9 = C23337B4h.A0i;
                String str49 = c23337B4h.A0E;
                if (str49 != null) {
                    boolean zEquals = str49.equals("CREATION_TEMPLATE");
                    str17 = "channelDescription";
                    str10 = "channelName";
                    String strA0r4 = c23337B4h.A0F;
                    if (zEquals) {
                        if (strA0r4 != null) {
                            strA0r = c23337B4h.A0D;
                            if (strA0r != null) {
                                immutableListA01 = null;
                                if (!C23337B4h.A0A(c23337B4h) || C23337B4h.A09(c23337B4h)) {
                                    String str50 = c23337B4h.A0B;
                                    if (C27816D5r.A01(c23337B4h.A09)) {
                                        ImmutableList immutableList = c23337B4h.A09;
                                        ImmutableList.Builder builder2 = ImmutableList.builder();
                                        Iterator it3 = immutableList.iterator();
                                        while (it3.hasNext()) {
                                            builder2.add((Object) AbstractC93754aD.A0t(AbstractC22363AkO.A0p(it3)));
                                        }
                                        immutableListA01 = C1C4.A01(builder2);
                                    }
                                    c03rA17 = C18N.A17(str50, immutableListA01);
                                } else {
                                    c03rA17 = new C03R(null, null);
                                }
                                String str51 = (String) c03rA17.first;
                                ImmutableList immutableList2 = (ImmutableList) c03rA17.second;
                                communityCategory = c23337B4h.A07;
                                if (communityCategory == null) {
                                    lValueOf = Long.valueOf(communityCategory.A00);
                                    str18 = communityCategory.A01;
                                } else {
                                    lValueOf = null;
                                    str18 = null;
                                }
                                if (C24750yX.areEqual(C23337B4h.A01(c23337B4h), "edit_chat")) {
                                    if (C24750yX.areEqual(c23337B4h.A07, c23337B4h.A08)) {
                                        lValueOf = null;
                                        str18 = null;
                                    } else if (lValueOf == null) {
                                        lValueOf = -1L;
                                    }
                                }
                                cXr = c23337B4h.A04;
                                if (cXr == null) {
                                    cXr.A00(null, c23337B4h.A0O ? MessengerApprovalMode.A03 : MessengerApprovalMode.A04, c23337B4h.A06, immutableList2, lValueOf, c23337B4h.A0A, C23337B4h.A01(c23337B4h), c23337B4h.A0J, strA0r4, strA0r, str18, c23337B4h.A0G, c23337B4h.A0K, c23337B4h.A0M, c23337B4h.A0C, str51);
                                    return;
                                }
                                str17 = "channelEditingOperationInterface";
                            }
                        }
                        C24750yX.A0O(str10);
                    } else {
                        if (strA0r4 != null) {
                            strA0r4 = !strA0r4.equals(c23337B4h.A0I) ? AbstractC93744aC.A0r(strA0r4) : null;
                            String str52 = c23337B4h.A0D;
                            if (str52 != null) {
                                strA0r = !str52.equals(c23337B4h.A0H) ? AbstractC93744aC.A0r(str52) : null;
                                immutableListA01 = null;
                                if (C23337B4h.A0A(c23337B4h)) {
                                    String str502 = c23337B4h.A0B;
                                    if (C27816D5r.A01(c23337B4h.A09)) {
                                    }
                                    c03rA17 = C18N.A17(str502, immutableListA01);
                                    String str512 = (String) c03rA17.first;
                                    ImmutableList immutableList22 = (ImmutableList) c03rA17.second;
                                    communityCategory = c23337B4h.A07;
                                    if (communityCategory == null) {
                                    }
                                    if (C24750yX.areEqual(C23337B4h.A01(c23337B4h), "edit_chat")) {
                                    }
                                    cXr = c23337B4h.A04;
                                    if (cXr == null) {
                                    }
                                }
                            }
                        }
                        C24750yX.A0O(str10);
                    }
                    throw C0RU.createAndThrow();
                }
                str17 = "channelEditingVersion";
                C24750yX.A0O(str17);
                throw C0RU.createAndThrow();
            case 36:
                ((C24857BmY) this.A00).A03.CRJ();
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                C24750yX.A0G(view, 0);
                C19p c19p = (C19p) C272118f.A01(66011);
                ChannelJoiningBottomSheetDialogFragment channelJoiningBottomSheetDialogFragment = (ChannelJoiningBottomSheetDialogFragment) this.A00;
                FbUserSession fbUserSessionA05 = c19p.A05(channelJoiningBottomSheetDialogFragment);
                CHG chg3 = MigBottomSheetDialogFragment.A00;
                C22724AqU c22724AqUA0a = AbstractC165627oS.A0a();
                FbUserSession fbUserSessionA0I = AbstractC22359AkK.A0I(channelJoiningBottomSheetDialogFragment);
                ChannelJoiningBottomSheetModel channelJoiningBottomSheetModel2 = channelJoiningBottomSheetDialogFragment.A00;
                if (channelJoiningBottomSheetModel2 == null) {
                    str5 = "model";
                } else {
                    int iIntValue = AbstractC26311CbK.A00(fbUserSessionA0I, channelJoiningBottomSheetModel2).intValue();
                    if (iIntValue != 1) {
                        if (iIntValue == 3) {
                            mapA0x = null;
                            str7 = "cancel_chat_join_request";
                            str8 = "chat_join_sheet";
                            str9 = "cancel_request_button";
                        }
                        channelJoiningBottomSheetModel = channelJoiningBottomSheetDialogFragment.A00;
                        str5 = "model";
                        if (channelJoiningBottomSheetModel != null) {
                            Integer numA00 = AbstractC26311CbK.A00(fbUserSessionA05, channelJoiningBottomSheetModel);
                            Integer num = C0RG.A0N;
                            str4 = "threadSummary";
                            D8U d8u = (D8U) C273418w.A0D(channelJoiningBottomSheetDialogFragment.A03);
                            if (numA00 != num) {
                                ThreadSummary threadSummary4 = channelJoiningBottomSheetDialogFragment.A02;
                                if (threadSummary4 != null) {
                                    Context contextRequireContext2 = channelJoiningBottomSheetDialogFragment.requireContext();
                                    C0X0 parentFragmentManager = channelJoiningBottomSheetDialogFragment.getParentFragmentManager();
                                    LifecycleOwner viewLifecycleOwner = channelJoiningBottomSheetDialogFragment.getViewLifecycleOwner();
                                    ChannelJoiningBottomSheetModel channelJoiningBottomSheetModel3 = channelJoiningBottomSheetDialogFragment.A00;
                                    if (channelJoiningBottomSheetModel3 != null) {
                                        D8U.A00(contextRequireContext2, parentFragmentManager, viewLifecycleOwner, Pj8.A0u, fbUserSessionA05, d8u, CL6.A05, threadSummary4, channelJoiningBottomSheetModel3.A02, null, null, C22602AoL.A01(channelJoiningBottomSheetDialogFragment, 38), channelJoiningBottomSheetModel3.A09);
                                        return;
                                    }
                                }
                            } else {
                                if (fbUserSessionA05 == null) {
                                    throw AnonymousClass001.A0O();
                                }
                                ThreadSummary threadSummary5 = channelJoiningBottomSheetDialogFragment.A02;
                                if (threadSummary5 != null) {
                                    Context contextRequireContext3 = channelJoiningBottomSheetDialogFragment.requireContext();
                                    C0X0 parentFragmentManager2 = channelJoiningBottomSheetDialogFragment.getParentFragmentManager();
                                    C27361CtQ c27361CtQ = (C27361CtQ) AbstractC93754aD.A0m(d8u.A01, fbUserSessionA05, 82748);
                                    ((C52742Wq) C273418w.A0D(c27361CtQ.A03)).A02(null, AbstractC22357AkI.A0f(c27361CtQ.A05).A00("1897100123826373"), threadSummary5.A0i.A04);
                                    String strA0t = C18N.A0t(contextRequireContext3, 2132023324);
                                    Fragment fragment = null;
                                    D8U.A01(parentFragmentManager2, d8u, null);
                                    C271918d c271918dA0J = AbstractC22352AkD.A0J(contextRequireContext3, 67082);
                                    ListIterator listIteratorA14 = AbstractC22362AkN.A14(parentFragmentManager2);
                                    while (true) {
                                        if (listIteratorA14.hasPrevious()) {
                                            ?? Previous = listIteratorA14.previous();
                                            if (((Fragment) Previous).mView != null) {
                                                fragment = Previous;
                                            }
                                        }
                                    }
                                    Fragment fragment2 = fragment;
                                    if (fragment2 != null) {
                                        ((C93834aM) c271918dA0J.get()).A04(AbstractC22361AkM.A06(fragment2), AbstractC165627oS.A0o(d8u.A03), strA0t);
                                        return;
                                    }
                                    return;
                                }
                            }
                            C24750yX.A0O(str4);
                            throw C0RU.createAndThrow();
                        }
                    } else {
                        mapA0x = C18O.A0x("member_join_request_enabled", ConstantsKt.CAMERA_ID_BACK);
                        str7 = "request_to_participate";
                        str8 = "request_to_participate_bottom_sheet";
                        str9 = "request_to_participate_button";
                    }
                    c22724AqUA0a.A03(ChannelJoiningBottomSheetDialogFragment.A06(channelJoiningBottomSheetDialogFragment, str7, str8, str9, mapA0x));
                    channelJoiningBottomSheetModel = channelJoiningBottomSheetDialogFragment.A00;
                    str5 = "model";
                    if (channelJoiningBottomSheetModel != null) {
                    }
                }
                C24750yX.A0O(str5);
                throw C0RU.createAndThrow();
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                C23369B5p c23369B5p = ((C24483BgW) this.A00).A02.A00;
                DAT dat = c23369B5p.A04;
                str16 = "communityCreationViewData";
                if (dat != null) {
                    Pj8 pj8 = c23369B5p.A00;
                    String str53 = "creationFlowEntrypoint";
                    if (pj8 != null) {
                        CommunityCreationState communityCreationStateA00 = DAT.A00(dat);
                        if (communityCreationStateA00 != null) {
                            DAT.A02(CommunityCreationState.A00(pj8, communityCreationStateA00, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 98303, false), dat);
                        }
                        DAT dat2 = c23369B5p.A04;
                        if (dat2 != null) {
                            if (c23369B5p.A01 == null) {
                                str53 = "fbUserSession";
                            } else {
                                C22724AqU c22724AqUA0a2 = AbstractC165627oS.A0a();
                                CommunityCreationState communityCreationStateA002 = DAT.A00(dat2);
                                c22724AqUA0a2.A03(new CommunityMessagingLoggerModel(null, null, null, null, null, null, "community_create_button", "community_creation_sheet_guided", "render_first_chat_creation_sheet", "community_creation_sheet_guided", null, null));
                                if (communityCreationStateA002 != null) {
                                    List list6 = communityCreationStateA002.A0D;
                                    if (list6 != null) {
                                        ArrayList arrayListA0t4 = AnonymousClass001.A0t();
                                        for (Object obj6 : list6) {
                                            if (((ChatTemplate) obj6).A05) {
                                                arrayListA0t4.add(obj6);
                                            }
                                        }
                                        listA1R = AnonymousClass177.A1R(arrayListA0t4);
                                        Iterator it4 = arrayListA0t4.iterator();
                                        while (it4.hasNext()) {
                                            C18N.A1R(listA1R, ((ChatTemplate) it4.next()).A00);
                                        }
                                    } else {
                                        listA1R = 0;
                                    }
                                    Long l7 = communityCreationStateA002.A07;
                                    Long l8 = (l7 == null || l7.longValue() != 0) ? l7 : null;
                                    Long l9 = communityCreationStateA002.A05;
                                    Long l10 = (l9 == null || l9.longValue() != 0) ? l9 : null;
                                    D55 d55 = dat2.A03;
                                    String str54 = communityCreationStateA002.A09;
                                    String str55 = communityCreationStateA002.A08;
                                    Integer num2 = communityCreationStateA002.A03;
                                    String strA015 = num2 != null ? AbstractC27818D5t.A01(num2) : null;
                                    List list7 = communityCreationStateA002.A0E;
                                    if (list7 == null) {
                                        list7 = C17700kr.A00;
                                    }
                                    if (listA1R == 0) {
                                        listA1R = C17700kr.A00;
                                    }
                                    D55.A00(communityCreationStateA002.A00, d55, l8, l10, str54, str55, strA015, list7, listA1R, C17700kr.A00, communityCreationStateA002.A0F, false);
                                    d55.A03.observeForever(dat2.A01);
                                }
                                DAT dat3 = c23369B5p.A04;
                                if (dat3 != null) {
                                    CommunityCreationState communityCreationStateA003 = DAT.A00(dat3);
                                    String strA0Z = "";
                                    if (communityCreationStateA003 != null && (list3 = communityCreationStateA003.A0D) != null) {
                                        for (ChatTemplate chatTemplate : list3) {
                                            if (chatTemplate.A05) {
                                                if (strA0Z.length() > 0) {
                                                    StringBuilder sbA0k = AnonymousClass001.A0k();
                                                    sbA0k.append(',');
                                                    sbA0k.append(chatTemplate.A00);
                                                    strValueOf = sbA0k.toString();
                                                } else {
                                                    strValueOf = String.valueOf(chatTemplate.A00);
                                                }
                                                strA0Z = AbstractC10760Rg.A0Z(strA0Z, strValueOf);
                                            }
                                        }
                                    }
                                    C22724AqU c22724AqUA0S = AbstractC22357AkI.A0S(c23369B5p.A08);
                                    Pj8 pj82 = c23369B5p.A00;
                                    if (pj82 != null) {
                                        DAT dat4 = c23369B5p.A04;
                                        if (dat4 != null) {
                                            CommunityCreationState communityCreationStateA004 = DAT.A00(dat4);
                                            MediaResource mediaResource = communityCreationStateA004 != null ? communityCreationStateA004.A02 : null;
                                            String str56 = ConstantsKt.CAMERA_ID_BACK;
                                            C03R c03rA175 = C18N.A17("uploaded_community_image", mediaResource != null ? ConstantsKt.CAMERA_ID_BACK : ConstantsKt.CAMERA_ID_FRONT);
                                            C03R c03rA176 = C18N.A17("first_chats", strA0Z);
                                            DAT dat5 = c23369B5p.A04;
                                            if (dat5 != null) {
                                                CommunityCreationState communityCreationStateA005 = DAT.A00(dat5);
                                                if (communityCreationStateA005 == null || communityCreationStateA005.A0F) {
                                                    str56 = "2";
                                                }
                                                c22724AqUA0S.A03(new CommunityMessagingLoggerModel(null, pj82, null, null, null, null, "create_community_button", "community_creation_chat_bundle", ECE.A00(60), "community_creation_sheet_guided", null, AbstractC165637oT.A0z("privacy_type", str56, c03rA175, c03rA176)));
                                                return;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        C24750yX.A0O(str16);
                    }
                    C24750yX.A0O(str53);
                } else {
                    C24750yX.A0O(str16);
                }
                throw C0RU.createAndThrow();
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                C23334B4e c23334B4e = ((C24831Bm8) this.A00).A03.A00;
                if (c23334B4e.A07 != null) {
                    FbUserSession fbUserSession5 = c23334B4e.A02;
                    str17 = "fbUserSession";
                    if (fbUserSession5 != null) {
                        MailboxFeature mailboxFeature = (MailboxFeature) C1C7.A02(null, fbUserSession5, 65699);
                        if (!AbstractC93744aC.A0r(c23334B4e.A0A).equals(c23334B4e.A0D) && AbstractC93744aC.A0r(c23334B4e.A0A).length() > 0) {
                            C23334B4e.A04(c23334B4e, "community_name_text_box");
                            Long l11 = c23334B4e.A07;
                            if (l11 == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            long jLongValue4 = l11.longValue();
                            String strA0r5 = AbstractC93744aC.A0r(c23334B4e.A0A);
                            InterfaceExecutorC879147r interfaceExecutorC879147rARm2 = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
                            MailboxFutureImpl mailboxFutureImplA042 = AbstractC62092re.A04(interfaceExecutorC879147rARm2);
                            C18P.A1A(mailboxFutureImplA042, interfaceExecutorC879147rARm2, new DT5(mailboxFutureImplA042, mailboxFeature, strA0r5, 2, jLongValue4), false);
                        }
                        if (!AbstractC93744aC.A0r(c23334B4e.A09).equals(c23334B4e.A0C) && AbstractC93744aC.A0r(c23334B4e.A0A).length() > 0) {
                            C23334B4e.A04(c23334B4e, "community_description_text_box");
                            Long l12 = c23334B4e.A07;
                            if (l12 == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            long jLongValue5 = l12.longValue();
                            String strA0r6 = AbstractC93744aC.A0r(c23334B4e.A09);
                            InterfaceExecutorC879147r interfaceExecutorC879147rARm3 = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
                            MailboxFutureImpl mailboxFutureImplA043 = AbstractC62092re.A04(interfaceExecutorC879147rARm3);
                            C18P.A1A(mailboxFutureImplA043, interfaceExecutorC879147rARm3, new DT5(mailboxFutureImplA043, mailboxFeature, strA0r6, 1, jLongValue5), false);
                        }
                        if ((!C24750yX.areEqual(c23334B4e.A06, c23334B4e.A05)) && (bool = c23334B4e.A05) != null) {
                            boolean zBooleanValue = bool.booleanValue();
                            C22724AqU c22724AqUA0S2 = AbstractC22357AkI.A0S(c23334B4e.A0I);
                            String strValueOf5 = String.valueOf(c23334B4e.A07);
                            if (zBooleanValue) {
                                c22724AqUA0S2.A03(new CommunityMessagingLoggerModel(null, null, strValueOf5, null, null, null, null, "community_edit_sheet", "pin_community_intro_from_toggle", null, null, null));
                                AbstractC272018e.A05(82428);
                                c23334B4e.requireContext();
                                Long l13 = c23334B4e.A07;
                                EnumC25914CJm enumC25914CJm = EnumC25914CJm.A02;
                                FbUserSession fbUserSession6 = c23334B4e.A02;
                                if (fbUserSession6 != null) {
                                    GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                                    String strValueOf6 = String.valueOf(l13);
                                    C24750yX.A0G(strValueOf6, 0);
                                    graphQlQueryParamSetA0U.A06("community_id", strValueOf6);
                                    graphQlQueryParamSetA0U.A03("pin_for_everyone");
                                    String string3 = enumC25914CJm.toString();
                                    C24750yX.A0G(string3, 0);
                                    graphQlQueryParamSetA0U.A06("task_type", string3);
                                    C1O9.A02(fbUserSession6).A04(C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(BAX.class, "CommunityPinOnboardingTask", null, null, "fbandroid", -1254715003, 0, 4088011434L, 4088011434L, false, true)));
                                }
                            } else {
                                c22724AqUA0S2.A03(new CommunityMessagingLoggerModel(null, null, strValueOf5, null, null, null, null, "community_edit_sheet", "unpin_community_intro_from_toggle", null, null, null));
                                AbstractC272018e.A05(82427);
                                c23334B4e.requireContext();
                                Long l14 = c23334B4e.A07;
                                EnumC25914CJm enumC25914CJm2 = EnumC25914CJm.A02;
                                FbUserSession fbUserSession7 = c23334B4e.A02;
                                if (fbUserSession7 != null) {
                                    D02.A00(fbUserSession7, enumC25914CJm2, l14, true);
                                }
                            }
                            throw C0RU.createAndThrow();
                        }
                    }
                    C24750yX.A0O(str17);
                    throw C0RU.createAndThrow();
                }
                C23334B4e.A02(c23334B4e);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                C23372B5s c23372B5s = ((C24586BiB) this.A00).A01;
                AbstractC22357AkI.A0S(c23372B5s.A07).A03(new CommunityMessagingLoggerModel(null, D0D.A01(c23372B5s.A04), null, null, null, null, AbstractC76793hO.A00(147), "community_creation_community_category", "render_community_creation_sheet_guided", "community_creation_nux_interstitial", null, C18O.A0x("community_topics", C18O.A0j(", ", c23372B5s.A06, null))));
                C27388CuB c27388CuB = C23339B4j.A0E;
                if (c23372B5s.A00 == null) {
                    str17 = "fbUserSession";
                } else {
                    InterfaceC875145m interfaceC875145m3 = c23372B5s.A01;
                    if (interfaceC875145m3 != null) {
                        c27388CuB.A00(interfaceC875145m3, c23372B5s.A03, AbstractC22356AkH.A0j(c23372B5s.requireArguments(), "community_creation_template_upgraded_from_group_thread_id"), AbstractC22356AkH.A0j(c23372B5s.requireArguments(), "arg_deprecated_community_id"), c23372B5s.requireArguments().getString("community_creation_template_entry_point"), c23372B5s.A06);
                        return;
                    }
                    str17 = "contentViewManager";
                }
                C24750yX.A0O(str17);
                throw C0RU.createAndThrow();
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                C23351B4x c23351B4x = ((C24587BiC) this.A00).A01;
                c23351B4x.A0A = true;
                AbstractC22357AkI.A0S(c23351B4x.A0D).A03(new CommunityMessagingLoggerModel(CO8.A0C, D0D.A01(c23351B4x.A06), null, null, null, null, "send_button", "community_creation_message_group_chat", AbstractC93724aA.A00(95), null, null, null));
                C35454GsY c35454GsY = new C35454GsY(c23351B4x.A04, c23351B4x.A07, c23351B4x.A05, null, null, null, true);
                ThreadKey threadKey5 = c23351B4x.A01;
                if (threadKey5 != null) {
                    C34366GKc c34366GKc = (C34366GKc) AbstractC272018e.A05(82549);
                    Context contextRequireContext4 = c23351B4x.requireContext();
                    FbUserSession fbUserSession8 = c23351B4x.A00;
                    if (fbUserSession8 != null) {
                        List listA07 = C24750yX.A07(threadKey5);
                        String str57 = c23351B4x.A09;
                        String str58 = c23351B4x.A08;
                        if (str58 == null) {
                            str58 = "";
                        }
                        c34366GKc.A01(contextRequireContext4, fbUserSession8, new C26795Cjg(c23351B4x), c35454GsY, str57, str58, listA07, AbstractC93754aD.A0A(c23351B4x.A03), true, true, true);
                        C23351B4x.A01(c23351B4x);
                        return;
                    }
                    str10 = "fbUserSession";
                    C24750yX.A0O(str10);
                    throw C0RU.createAndThrow();
                }
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                C23373B5u c23373B5u = ((C25180Brl) this.A00).A03.A00;
                C26797Cji c26797Cji = (C26797Cji) C273418w.A0D(c23373B5u.A0F);
                str16 = "fbUserSession";
                if (c23373B5u.A03 != null) {
                    ImmutableList immutableList3 = c23373B5u.A05;
                    ImmutableList immutableList4 = c23373B5u.A06;
                    C18P.A1I(immutableList3, immutableList4);
                    ArrayList arrayListA0t5 = AnonymousClass001.A0t();
                    ArrayList arrayListA0t6 = AnonymousClass001.A0t();
                    ArrayList arrayListA0t7 = AnonymousClass001.A0t();
                    ArrayList arrayListA0t8 = AnonymousClass001.A0t();
                    LinkedHashSet linkedHashSetA1B = AbstractC165607oQ.A1B();
                    Iterator it5 = immutableList4.iterator();
                    while (it5.hasNext()) {
                        CommunityItem communityItem = (CommunityItem) it5.next();
                        if (communityItem.A00) {
                            linkedHashSetA1B.add(communityItem.A02.A01);
                        }
                    }
                    Iterator it6 = immutableList3.iterator();
                    while (it6.hasNext()) {
                        CommunityItem communityItem2 = (CommunityItem) it6.next();
                        boolean z15 = communityItem2.A00;
                        String str59 = communityItem2.A02.A01;
                        if (z15) {
                            arrayListA0t6.add(str59);
                            if (!linkedHashSetA1B.contains(str59)) {
                                arrayListA0t8.add(str59);
                            }
                        } else {
                            arrayListA0t5.add(str59);
                            if (linkedHashSetA1B.contains(str59)) {
                                arrayListA0t7.add(str59);
                            }
                        }
                    }
                    AbstractC22357AkI.A0S(c26797Cji.A00).A03(new CommunityMessagingLoggerModel(null, null, null, null, null, null, "ia_inbox", "messenger", "manage_communities_submit", null, null, AbstractC165637oT.A10("removed", AbstractC12100Xa.A0b(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, "", "", arrayListA0t8, C29808Dyp.A00, -1), C18N.A17("isVisible", AbstractC12100Xa.A0b(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, "", "", arrayListA0t5, C29805Dym.A00, -1)), C18N.A17("isHidden", AbstractC12100Xa.A0b(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, "", "", arrayListA0t6, C29806Dyn.A00, -1)), C18N.A17("added", AbstractC12100Xa.A0b(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, "", "", arrayListA0t7, C29807Dyo.A00, -1)))));
                    ArrayList arrayListA0t9 = AnonymousClass001.A0t();
                    Iterator it7 = c23373B5u.A05.iterator();
                    while (it7.hasNext()) {
                        CommunityItem communityItem3 = (CommunityItem) it7.next();
                        ImmutableMap.Builder builder3 = new ImmutableMap.Builder();
                        builder3.put("community_id", Long.valueOf(communityItem3.A02.A00));
                        builder3.put("is_hidden", Boolean.valueOf(communityItem3.A00));
                        arrayListA0t9.add(AbstractC93744aC.A0R(builder3));
                    }
                    FbUserSession fbUserSession9 = c23373B5u.A03;
                    if (fbUserSession9 != null) {
                        ((C52742Wq) C1C7.A02(null, fbUserSession9, 65699)).A0O(AbstractC07670Bu.A00(arrayListA0t9));
                        C23373B5u.A01(c23373B5u);
                        return;
                    }
                }
                C24750yX.A0O(str16);
                throw C0RU.createAndThrow();
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                E9J e9j = ((C25207BsK) this.A00).A06.A00.A01;
                if (e9j != null) {
                    e9j.BQ8();
                    return;
                } else {
                    str10 = "eventCreationContentCallback";
                    C24750yX.A0O(str10);
                    throw C0RU.createAndThrow();
                }
            case 44:
                C25663C0v c25663C0v = ((C24720BkL) this.A00).A01.A00;
                C27801Bb c27801Bb = new C27801Bb(c25663C0v.requireContext(), 82561);
                int i10 = B4N.A09;
                str4 = "fbUserSession";
                String str60 = null;
                if (!D9H.A00(c25663C0v).A0A) {
                    c27801Bb.get();
                    if (c25663C0v.A00 != null) {
                        long j8 = ((B4N) c25663C0v).A00;
                        C62112rg c62112rgA0A2 = C18O.A0A(AbstractC93754aD.A0K(), "c4g_engagement");
                        if (c62112rgA0A2.isSampled()) {
                            c62112rgA0A2.A7f("action", "tap");
                            c62112rgA0A2.A7f("community_id", String.valueOf(j8));
                            c62112rgA0A2.A7f("event", "new_event_chat_create_attempt");
                            c62112rgA0A2.A7f(Property.SYMBOL_Z_ORDER_SOURCE, "event");
                            c62112rgA0A2.A7f("surface", "cc_top_level_event_creation");
                            AbstractC22359AkK.A1G(c62112rgA0A2);
                        }
                        c25663C0v.A1Y(Pi7.A03, str60);
                        return;
                    }
                    C24750yX.A0O(str4);
                } else {
                    if (!C24750yX.areEqual(((B4N) c25663C0v).A04, "create_event")) {
                        if (C24750yX.areEqual(((B4N) c25663C0v).A04, "select_chat")) {
                            str60 = c25663C0v.A03;
                            if (str60 == null) {
                                throw AnonymousClass001.A0O();
                            }
                            c25663C0v.A1Y(Pi7.A03, str60);
                            return;
                        }
                        return;
                    }
                    c27801Bb.get();
                    if (c25663C0v.A00 != null) {
                        long j9 = ((B4N) c25663C0v).A00;
                        C62112rg c62112rgA0A3 = C18O.A0A(AbstractC93754aD.A0K(), "c4g_engagement");
                        if (c62112rgA0A3.isSampled()) {
                            c62112rgA0A3.A7f("action", "tap");
                            c62112rgA0A3.A7f("community_id", String.valueOf(j9));
                            c62112rgA0A3.A7f("event", "link_event_to_existing_chat_attempt");
                            c62112rgA0A3.A7f(Property.SYMBOL_Z_ORDER_SOURCE, "event");
                            c62112rgA0A3.A7f("surface", "cc_top_level_event_creation");
                            AbstractC22359AkK.A1G(c62112rgA0A3);
                        }
                        c25663C0v.A1Z("select_chat");
                        c25663C0v.A04 = c25663C0v.getString(2132020710);
                        C25663C0v.A03(c25663C0v);
                        return;
                    }
                    C24750yX.A0O(str4);
                }
                throw C0RU.createAndThrow();
            case 45:
                AbstractC22352AkD.A1Q(this.A00);
                return;
            case 46:
                function0 = ((C24807Blk) this.A00).A09;
                function0.invoke();
                return;
            case 47:
                C24750yX.A0G(view, 0);
                C22724AqU c22724AqUA0a3 = AbstractC165627oS.A0a();
                AbstractC1072652a.A01(view);
                C24722BkN c24722BkN = (C24722BkN) this.A00;
                String str61 = c24722BkN.A07;
                C4CP c4cp = c24722BkN.A04;
                Long l15 = c24722BkN.A06;
                Bundle bundleA0G2 = C18N.A0G();
                bundleA0G2.putString("community_creation_fragment_entry_point", str61);
                if (l15 != null) {
                    bundleA0G2.putLong("community_creation_preview_upgraded_from_group_thread_id", l15.longValue());
                }
                C23369B5p c23369B5p2 = new C23369B5p();
                c23369B5p2.setArguments(bundleA0G2);
                c23369B5p2.A06 = c4cp;
                c22724AqUA0a3.A03(new CommunityMessagingLoggerModel(CO8.A0B, D0D.A01(str61), null, null, null, null, "community_preview_button", "community_creation_sheet_guided", "render_community_creation_chat_bundle", null, null, null));
                DAT dat6 = c24722BkN.A03;
                C24750yX.A0G(dat6, 0);
                c23369B5p2.A04 = dat6;
                c24722BkN.A02.DA5(c23369B5p2, C23369B5p.__redex_internal_original_name);
                return;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                function0 = ((C24842BmJ) this.A00).A06;
                function0.invoke();
                return;
            case 49:
                function0 = ((C24842BmJ) this.A00).A08;
                function0.invoke();
                return;
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                eab = ((C24597BiM) this.A00).A01;
                eab.CcD();
                return;
            case 51:
                C26834CkJ c26834CkJ = ((C24809Blm) this.A00).A04;
                PinReminderConfirmFragment pinReminderConfirmFragment = c26834CkJ.A00;
                if (!pinReminderConfirmFragment.A04) {
                    if (pinReminderConfirmFragment.A04) {
                        C27645CzG c27645CzG = pinReminderConfirmFragment.A02;
                        if (c27645CzG != null) {
                            c27645CzG.A01("HIGH_FRICTION_SKIP_DIALOGUE_IMPRESSION");
                        }
                        str10 = "logger";
                        C24750yX.A0O(str10);
                    }
                    Context contextRequireContext5 = pinReminderConfirmFragment.requireContext();
                    pinReminderConfirmFragment.A1h();
                    MigColorScheme migColorSchemeA1f = pinReminderConfirmFragment.A1f();
                    C24750yX.A0I(contextRequireContext5, migColorSchemeA1f);
                    C23061AwO c23061AwO2 = new C23061AwO(contextRequireContext5, migColorSchemeA1f);
                    AbstractC22354AkF.A12(contextRequireContext5, c23061AwO2, 2132030530);
                    c23061AwO2.A0J(!pinReminderConfirmFragment.A04 ? new SpannableString(Html.fromHtml(C18N.A0t(contextRequireContext5, 2132030529))) : AbstractC22353AkE.A0v(contextRequireContext5, 2132030528));
                    DDE.A00(c23061AwO2, contextRequireContext5.getString(2132020935), c26834CkJ, pinReminderConfirmFragment, 16);
                    DDF.A00(c23061AwO2, contextRequireContext5.getString(2132023265), c26834CkJ, 67);
                    AbstractC22355AkG.A17(c23061AwO2);
                    return;
                }
                C27645CzG c27645CzG2 = pinReminderConfirmFragment.A02;
                if (c27645CzG2 != null) {
                    c27645CzG2.A01("HIGH_FRICTION_PIN_REMINDER_SKIP_TAP");
                    if (pinReminderConfirmFragment.A04) {
                    }
                    Context contextRequireContext52 = pinReminderConfirmFragment.requireContext();
                    pinReminderConfirmFragment.A1h();
                    MigColorScheme migColorSchemeA1f2 = pinReminderConfirmFragment.A1f();
                    C24750yX.A0I(contextRequireContext52, migColorSchemeA1f2);
                    C23061AwO c23061AwO22 = new C23061AwO(contextRequireContext52, migColorSchemeA1f2);
                    AbstractC22354AkF.A12(contextRequireContext52, c23061AwO22, 2132030530);
                    c23061AwO22.A0J(!pinReminderConfirmFragment.A04 ? new SpannableString(Html.fromHtml(C18N.A0t(contextRequireContext52, 2132030529))) : AbstractC22353AkE.A0v(contextRequireContext52, 2132030528));
                    DDE.A00(c23061AwO22, contextRequireContext52.getString(2132020935), c26834CkJ, pinReminderConfirmFragment, 16);
                    DDF.A00(c23061AwO22, contextRequireContext52.getString(2132023265), c26834CkJ, 67);
                    AbstractC22355AkG.A17(c23061AwO22);
                    return;
                }
                str10 = "logger";
                C24750yX.A0O(str10);
                throw C0RU.createAndThrow();
            case 52:
                ((C24810Bln) this.A00).A04.A00.A1r();
                return;
            case 53:
                DMO dmo = (DMO) ((C25204BsG) this.A00).A04;
                int i11 = dmo.f1250$t;
                ?? r2 = (HsmPinCodeSetupBaseFragment) dmo.A00;
                if (i11 != 0) {
                    r2.A1y();
                    return;
                }
                DMR dmr = r2.A04;
                if (dmr != null) {
                    dmr.AV3("SETUP_PIN_CODE_SETUP_SKIP_CLICK");
                    DMR dmr2 = r2.A04;
                    if (dmr2 != null) {
                        r2.A1b();
                        dmr2.A08("RESET_BACKUP_CANCEL_ALERT_IMPRESSION");
                        i = 2132022303;
                        i2 = 2132022302;
                        i3 = 2132022301;
                        i4 = 2132022300;
                        function0A01 = C29688Dwh.A01(r2, 12);
                        function0A012 = C29688Dwh.A01(r2, 13);
                        endOfTheRoadResetBackupUsingPinFragment = r2;
                        endOfTheRoadResetBackupUsingPinFragment.A1m(function0A01, function0A012, i, i2, i3, i4);
                        return;
                    }
                }
                str10 = "restoreFlowLogger";
                C24750yX.A0O(str10);
                throw C0RU.createAndThrow();
            case 54:
                NetworkVerificationAskQRCodeFragment networkVerificationAskQRCodeFragment2 = ((C24203Bc0) this.A00).A01.A00;
                str6 = networkVerificationAskQRCodeFragment2.A00;
                networkVerificationAskQRCodeFragment = networkVerificationAskQRCodeFragment2;
                if (C24750yX.areEqual(str6, "inbox_banner")) {
                    networkVerificationAskQRCodeFragment.A1r();
                    networkVerificationAskQRCodeFragment.A1Y(NL1.A01(EnumC26000CMu.A0W.key, Bundle.EMPTY));
                    return;
                } else {
                    FragmentActivity activity = networkVerificationAskQRCodeFragment.getActivity();
                    if (activity != null) {
                        activity.finish();
                        return;
                    }
                    return;
                }
            case 55:
                ?? r22 = ((C24204Bc1) this.A00).A01.A00;
                str6 = r22.A00;
                networkVerificationAskQRCodeFragment = r22;
                if (C24750yX.areEqual(str6, "inbox_banner")) {
                }
                break;
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                EbEvergreenResetBackupFragment ebEvergreenResetBackupFragment2 = ((C24221BcI) this.A00).A01.A00;
                AbstractC22353AkE.A0a(ebEvergreenResetBackupFragment2).A08("RESTORE_SKIP_CONFIRMATION_ALERT_SHOW");
                if (ebEvergreenResetBackupFragment2.A00 != null) {
                    c23061AwO = AbstractC22360AkL.A0c(ebEvergreenResetBackupFragment2);
                    c23061AwO.A0M(2132022411);
                    c23061AwO.A05(2132022410);
                    DDF.A04(c23061AwO, ebEvergreenResetBackupFragment2, 70, 2132022409);
                    i5 = 2132022408;
                    i6 = 71;
                    ebEvergreenResetBackupFragment = ebEvergreenResetBackupFragment2;
                    DDF.A03(c23061AwO, ebEvergreenResetBackupFragment, i6, i5);
                    c23061AwO.A03();
                    return;
                }
                str10 = "dialogBuilder";
                C24750yX.A0O(str10);
                throw C0RU.createAndThrow();
            case 57:
                eab = ((C25166BrX) this.A00).A01;
                eab.CcD();
                return;
            case 58:
                C27134CpQ c27134CpQ = ((C24811Blo) this.A00).A03;
                ?? r43 = c27134CpQ.A01;
                AbstractC22356AkH.A0T(r43.A09).A08("RESTORE_SKIP_CONFIRMATION_ALERT_SHOW");
                EbOneTimeCodeRestoreFragment ebOneTimeCodeRestoreFragment = c27134CpQ.A00;
                if (ebOneTimeCodeRestoreFragment.A05 != null) {
                    c23061AwO = AbstractC22363AkO.A0U(ebOneTimeCodeRestoreFragment);
                    DDE.A01(c23061AwO, r43, ebOneTimeCodeRestoreFragment, 19, 2132022134);
                    i5 = 2132031742;
                    i6 = 79;
                    ebEvergreenResetBackupFragment = r43;
                    DDF.A03(c23061AwO, ebEvergreenResetBackupFragment, i6, i5);
                    c23061AwO.A03();
                    return;
                }
                str10 = "dialogBuilder";
                C24750yX.A0O(str10);
                throw C0RU.createAndThrow();
            case 60:
                EbRestoreRecoveryCodeFragment.A08(((C24812Blp) this.A00).A03.A01);
                return;
            case 61:
                ?? r23 = ((C24363Bea) this.A00).A02.A00;
                CSX csx = r23.A00;
                if (csx == null) {
                    str10 = "pinResetYourPinViewData";
                    C24750yX.A0O(str10);
                    throw C0RU.createAndThrow();
                }
                dmrA0T = AbstractC22356AkH.A0T(csx.A01);
                str15 = "RESTORE_BACKUP_RESET_PIN_SKIP_BUTTON_CLICK";
                encryptedBackupsResetYourRecoveryCodeFragment = r23;
                dmrA0T.A08(str15);
                encryptedBackupsResetYourRecoveryCodeFragment.A1s();
                return;
            case 62:
                ((C24786BlP) this.A00).A05.A00();
                return;
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                EncryptedBackupsOtcFirstGreetingFragment encryptedBackupsOtcFirstGreetingFragment = ((C24603BiS) this.A00).A01.A00;
                CV2 cv2 = encryptedBackupsOtcFirstGreetingFragment.A00;
                if (cv2 != null) {
                    AbstractC22356AkH.A0T(cv2.A03).A08("RESTORE_SCREEN_SKIP_CLICK");
                    EncryptedBackupsOtcFirstGreetingFragment.A08(encryptedBackupsOtcFirstGreetingFragment);
                    return;
                }
                str10 = "viewData";
                C24750yX.A0O(str10);
                throw C0RU.createAndThrow();
            case 64:
                EncryptedBackupsResetYourRecoveryCodeFragment encryptedBackupsResetYourRecoveryCodeFragment2 = ((C24364Beb) this.A00).A02.A00;
                CSV csv = encryptedBackupsResetYourRecoveryCodeFragment2.A00;
                if (csv == null) {
                    str10 = "resetYourRecoveryCodeViewData";
                    C24750yX.A0O(str10);
                    throw C0RU.createAndThrow();
                }
                dmrA0T = AbstractC22356AkH.A0T(csv.A01);
                str15 = "RESTORE_BACKUP_GENERATE_NEW_RECOVERY_CODE_SKIP_BUTTON_CLICK";
                encryptedBackupsResetYourRecoveryCodeFragment = encryptedBackupsResetYourRecoveryCodeFragment2;
                dmrA0T.A08(str15);
                encryptedBackupsResetYourRecoveryCodeFragment.A1s();
                return;
            case 65:
                EndOfTheRoadResetBackupUsingPinFragment endOfTheRoadResetBackupUsingPinFragment2 = ((C24366Bed) this.A00).A01.A00;
                AbstractC22353AkE.A0a(endOfTheRoadResetBackupUsingPinFragment2).A08("RESTORE_AND_CREATE_BACKUP_UPSELL_NUX_CANCEL_CLICKED");
                AbstractC22353AkE.A0a(endOfTheRoadResetBackupUsingPinFragment2).A08("RESTORE_AND_CREATE_BACKUP_UPSELL_CANCEL_UPSELL_CONFIRMATION_ALERT_IMPRESSION");
                i = 2132022264;
                i2 = 2132022263;
                i3 = 2132022262;
                i4 = 2132022261;
                function0A01 = C29690Dwj.A01(endOfTheRoadResetBackupUsingPinFragment2, 26);
                function0A012 = C29690Dwj.A01(endOfTheRoadResetBackupUsingPinFragment2, 27);
                endOfTheRoadResetBackupUsingPinFragment = endOfTheRoadResetBackupUsingPinFragment2;
                endOfTheRoadResetBackupUsingPinFragment.A1m(function0A01, function0A012, i, i2, i3, i4);
                return;
            case 66:
                suggestedConnectionsExplainerBottomSheetFragment = ((C24232BcT) this.A00).A01.A00;
                suggestedConnectionsExplainerBottomSheetFragment.A0z();
                return;
            case 67:
                C24813Blq c24813Blq = (C24813Blq) this.A00;
                C0X0 c0x0 = c24813Blq.A00;
                if (c0x0 != null) {
                    new SuggestedConnectionsExplainerBottomSheetFragment().A0x(c0x0, "SuggestedConnectionsExplainerBottomSheetFragment");
                    c24813Blq.A02.A06(EnumC81693qi.A11, null, C2KN.A02, C2KO.A0y, C2KS.A06, C2KL.SINGLE_CLICK, null, null, null, "pymk_messenger_onboarding_app_launch", AbstractC22355AkG.A0s(c24813Blq.A05));
                    return;
                }
                return;
            case 68:
                C24750yX.A0G(view, 0);
                DeletionFlowFragment deletionFlowFragment = (DeletionFlowFragment) this.A00;
                if (deletionFlowFragment.getContext() == null || (c34491e2 = deletionFlowFragment.A06) == null) {
                    return;
                }
                C26908ClX c26908ClX = (C26908ClX) C273418w.A0D(deletionFlowFragment.A09);
                if (deletionFlowFragment.A02 != null) {
                    MigColorScheme migColorScheme = deletionFlowFragment.A07;
                    if (migColorScheme != null) {
                        boolean zA1f = c34491e2.A1f();
                        C26909ClY c26909ClY = deletionFlowFragment.A05;
                        int i12 = 1;
                        EOX eoxA01 = ((GQ3) C273418w.A0D(c26908ClX.A00)).A01(view, migColorScheme);
                        eoxA01.A01 = new C27941DFo(c26909ClY, 1);
                        K2O k2o = eoxA01.A04;
                        C24750yX.A0C(k2o);
                        int i13 = 2132023572;
                        if (!zA1f) {
                            i12 = 0;
                            i13 = 2132023569;
                        }
                        k2o.add(0, i12, 0, i13);
                        eoxA01.A01();
                        return;
                    }
                    str5 = "colorScheme";
                } else {
                    str5 = "fbUserSession";
                }
                C24750yX.A0O(str5);
                throw C0RU.createAndThrow();
            case 69:
                C205689pL c205689pL = ((C9MG) this.A00).A01;
                if (c205689pL != null) {
                    MessagePickerFragment messagePickerFragment = c205689pL.A00;
                    Context contextRequireContext6 = messagePickerFragment.requireContext();
                    C34203GCg c34203GCg = (C34203GCg) AbstractC272018e.A07(contextRequireContext6, 100133);
                    if (messagePickerFragment.A00 != null) {
                        DDF ddf = new DDF(messagePickerFragment, 101);
                        MigColorScheme migColorScheme2 = c34203GCg.A03;
                        C24750yX.A0I(contextRequireContext6, migColorScheme2);
                        c23061AwO = new C23061AwO(contextRequireContext6, migColorScheme2);
                        c23061AwO.A0M(2132031636);
                        c23061AwO.A05(2132031635);
                        c23061AwO.A0D(ddf, 2132031634);
                        c23061AwO.A08(new GTN());
                        c23061AwO.A03();
                        return;
                    }
                    str10 = "fbUserSession";
                    C24750yX.A0O(str10);
                    throw C0RU.createAndThrow();
                }
                return;
            case 70:
                DefaultPresenceManager defaultPresenceManager = (DefaultPresenceManager) ((C46M) C273418w.A0D(((MessengerInternalPresenceDebugActivity) this.A00).A09));
                defaultPresenceManager.A0x.clear();
                DefaultPresenceManager.A0N(defaultPresenceManager, true);
                return;
            case 71:
                ?? r0 = (ReshareHubMediaPreviewFragment) this.A00;
                C1OF c1of = (C1OF) C273418w.A0D(r0.A08);
                if (r0.A00 != null) {
                    List listEmptyList = Collections.emptyList();
                    C24750yX.A0C(listEmptyList);
                    List listEmptyList2 = Collections.emptyList();
                    C24750yX.A0C(listEmptyList2);
                    ReshareHubPreviewModel reshareHubPreviewModel = r0.A03;
                    str10 = "reshareHubPreviewModel";
                    if (reshareHubPreviewModel != null) {
                        String str62 = reshareHubPreviewModel.A0B;
                        Share share = new Share(null, null, null, null, null, null, null, null, null, str62, AbstractC10760Rg.A0Z(AbstractC93724aA.A00(86), str62), reshareHubPreviewModel.A05, null, null, null, null, str62, null, listEmptyList, listEmptyList2);
                        A6P a6p = (A6P) C273418w.A0D(r0.A0A);
                        FbUserSession fbUserSession10 = r0.A00;
                        if (fbUserSession10 != null) {
                            Message messageA0F = a6p.A0F(fbUserSession10, GF5.A01(share), r0.A04, null, ImmutableList.m410of(), C51X.A00(r0.A09), "", ImmutableList.m410of(), ImmutableList.m410of(), RegularImmutableMap.A03, 0L);
                            Intent intentA08 = AnonymousClass001.A08("com.facebook.orca.ACTION_RESHARE_HUB_MEDIA_SENT");
                            intentA08.putExtra("reshare_hub_preview_sent_message", messageA0F);
                            C1OF.A02(intentA08, c1of);
                            C273418w.A0G(r0.A07);
                            ReshareHubPreviewModel reshareHubPreviewModel2 = r0.A03;
                            if (reshareHubPreviewModel2 != null) {
                                ThreadKey threadKey6 = reshareHubPreviewModel2.A04;
                                String.valueOf(threadKey6 != null ? AbstractC165617oR.A0j(threadKey6) : null);
                                ReshareHubPreviewModel reshareHubPreviewModel3 = r0.A03;
                                if (reshareHubPreviewModel3 != null) {
                                    C24750yX.A0C(reshareHubPreviewModel3.A0C);
                                    ReshareHubPreviewModel reshareHubPreviewModel4 = r0.A03;
                                    if (reshareHubPreviewModel4 != null) {
                                        C24750yX.A0C(reshareHubPreviewModel4.A03);
                                        ReshareHubPreviewModel reshareHubPreviewModel5 = r0.A03;
                                        if (reshareHubPreviewModel5 != null) {
                                            C24750yX.A0C(reshareHubPreviewModel5.A06);
                                            ReshareHubPreviewModel reshareHubPreviewModel6 = r0.A03;
                                            if (reshareHubPreviewModel6 != null) {
                                                C24750yX.A0C(reshareHubPreviewModel6.A09);
                                                ReshareHubPreviewModel reshareHubPreviewModel7 = r0.A03;
                                                suggestedConnectionsExplainerBottomSheetFragment = r0;
                                                break;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    C24750yX.A0O(str10);
                }
                throw C0RU.createAndThrow();
            case 72:
                function0 = ((C24615Bie) this.A00).A03;
                function0.invoke();
                return;
            case 73:
                function0 = ((C24615Bie) this.A00).A02;
                function0.invoke();
                return;
            case 74:
                PinnedMessagesLongClickBottomSheet.A06((PinnedMessagesLongClickBottomSheet) this.A00);
                return;
            case 75:
                ((C24513Bh0) this.A00).A03.ARf(new ChangeSavedRepliesModeEvent(null, C0RG.A01));
                return;
            case 76:
                InterfaceC30118E9e interfaceC30118E9e = (InterfaceC30118E9e) this.A00;
                if (interfaceC30118E9e != null) {
                    interfaceC30118E9e.C5q();
                    return;
                }
                return;
            case 77:
                ActiveStatusPauseBottomSheetDialog activeStatusPauseBottomSheetDialog = (ActiveStatusPauseBottomSheetDialog) this.A00;
                activeStatusPauseBottomSheetDialog.A0z();
                CHG chg4 = MigBottomSheetDialogFragment.A00;
                ImmutableList immutableList5 = activeStatusPauseBottomSheetDialog.A02;
                if (immutableList5 == null) {
                    str4 = "pauseDialogOptionsData";
                } else {
                    InterfaceC30120E9g interfaceC30120E9g = (InterfaceC30120E9g) AbstractC93744aC.A0g(immutableList5, activeStatusPauseBottomSheetDialog.A00);
                    Integer numB3V = interfaceC30120E9g.B3V();
                    str4 = "paramValueForPauseOptions";
                    if (numB3V == C0RG.A01) {
                        InterfaceC30181EBx interfaceC30181EBx = (InterfaceC30181EBx) interfaceC30120E9g;
                        C0M4 c0m43 = activeStatusPauseBottomSheetDialog.A06.A00;
                        ActiveStatusPauseBottomSheetDialog.A06(activeStatusPauseBottomSheetDialog, interfaceC30181EBx.BJg((C27523Cwf) c0m43.get()));
                        C273418w.A0G(activeStatusPauseBottomSheetDialog.A05);
                        FbUserSession fbUserSession11 = activeStatusPauseBottomSheetDialog.fbUserSession;
                        if (fbUserSession11 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        String str63 = activeStatusPauseBottomSheetDialog.A03;
                        if (str63 != null) {
                            D3F.A00(fbUserSession11, Long.valueOf(interfaceC30181EBx.B4r((C27523Cwf) c0m43.get())), str63, activeStatusPauseBottomSheetDialog.A00);
                            return;
                        }
                    } else {
                        if (numB3V != C0RG.A0C) {
                            return;
                        }
                        C0M4 c0m44 = activeStatusPauseBottomSheetDialog.A08.A00;
                        ((C31951Xi) c0m44.get()).A06(false);
                        FbUserSession fbUserSessionA08 = C1BN.A08(AbstractC165617oR.A0l(activeStatusPauseBottomSheetDialog, 65552));
                        ((C31951Xi) c0m44.get()).A03(fbUserSessionA08, 0L);
                        C273418w.A0G(activeStatusPauseBottomSheetDialog.A05);
                        if (fbUserSessionA08 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        String str64 = activeStatusPauseBottomSheetDialog.A03;
                        if (str64 != null) {
                            D3F.A00(fbUserSessionA08, null, str64, activeStatusPauseBottomSheetDialog.A00);
                            return;
                        }
                    }
                }
                C24750yX.A0O(str4);
                throw C0RU.createAndThrow();
            case 78:
                B5M b5m = ((C24629Bis) this.A00).A03;
                InterfaceC875145m interfaceC875145mA00 = AbstractC44921yC.A00(b5m.A01);
                PromptArgs promptArgs = b5m.A02;
                if (promptArgs != null) {
                    AbstractC93754aD.A1K(interfaceC875145mA00, C0RG.A01);
                    B5A b5a = new B5A();
                    Bundle bundleA0G3 = C18N.A0G();
                    bundleA0G3.putString("arg_prompt_title", promptArgs.A02);
                    bundleA0G3.putString("arg_prompt_id", promptArgs.A03);
                    bundleA0G3.putLong("prompt_expiration_in_ms", promptArgs.A00);
                    bundleA0G3.putLong("thread_id", AbstractC22360AkL.A09(promptArgs.A01));
                    bundleA0G3.putBoolean("is_viewer_creator", promptArgs.A05);
                    bundleA0G3.putString("entry_point", "RESPONSE_SHEET_ADD_RESPONSE_BUTTON");
                    b5a.setArguments(bundleA0G3);
                    interfaceC875145mA00.DA6(b5a, C0RG.A0u, B5A.__redex_internal_original_name);
                    return;
                }
                str10 = "promptArgs";
                C24750yX.A0O(str10);
                throw C0RU.createAndThrow();
            case 79:
                B5M b5m2 = ((C24527BhE) this.A00).A01;
                CHG chg5 = MigBottomSheetDialogFragment.A00;
                C0X0 c0x0A09 = AbstractC22352AkD.A09(b5m2);
                PromptArgs promptArgs2 = b5m2.A02;
                if (promptArgs2 != null) {
                    PromptResponsesThreeDotMenusBottomSheetFragment promptResponsesThreeDotMenusBottomSheetFragment = new PromptResponsesThreeDotMenusBottomSheetFragment();
                    promptResponsesThreeDotMenusBottomSheetFragment.A02 = promptArgs2;
                    promptResponsesThreeDotMenusBottomSheetFragment.A0x(c0x0A09, "PROMPT_RESPONSES_THREE_DOT_MENU_FRAGMENT");
                    return;
                }
                str10 = "promptArgs";
                C24750yX.A0O(str10);
                throw C0RU.createAndThrow();
            case 80:
                function0 = ((C24531BhI) this.A00).A03;
                function0.invoke();
                return;
            case 81:
                ((C25164BrV) this.A00).A01.CRX();
                return;
            case 82:
                function0 = ((C24846BmN) this.A00).A04;
                function0.invoke();
                return;
            case 83:
                DHY dhy = (DHY) this.A00;
                CallerContext callerContext2 = DHY.A0e;
                dhy.A0X = true;
                Arrays.fill(dhy.A0d, false);
                Arrays.fill(dhy.A0a, CL1.A03);
                List listAjH = dhy.A0R.AjH();
                ArrayList arrayListA1R2 = AnonymousClass177.A1R(listAjH);
                Iterator it8 = listAjH.iterator();
                while (it8.hasNext()) {
                    arrayListA1R2.add(((Reaction) it8.next()).A01);
                }
                dhy.A0b = C18N.A1b(arrayListA1R2, 0);
                DHY.A03(dhy);
                return;
            case 84:
                DHY dhy2 = (DHY) this.A00;
                CallerContext callerContext3 = DHY.A0e;
                C26991Cmt c26991Cmt = dhy2.A0K;
                if (c26991Cmt != null) {
                    c26991Cmt.A00.A10();
                    return;
                }
                return;
            case 85:
                C24750yX.A0G(view, 0);
                ((C209369xS) this.A00).A01.onClick(view);
                return;
            case 86:
                MessengerMePreferenceActivity messengerMePreferenceActivity = (MessengerMePreferenceActivity) this.A00;
                C41161r5 c41161r5 = messengerMePreferenceActivity.A02;
                if (c41161r5 != null) {
                    FbUserSession fbUserSession12 = messengerMePreferenceActivity.A01;
                    C27413Cuc c27413Cuc = QrCodeFragment.A0D;
                    C24750yX.A0G(fbUserSession12, 0);
                    c27413Cuc.A00(c41161r5, null, "settings_top");
                    return;
                }
                return;
            case 87:
            case 88:
                InterfaceC875145m interfaceC875145m4 = ((C78) ((C24699Bk0) this.A00).A01).A03;
                if (interfaceC875145m4.Baj()) {
                    interfaceC875145m4.Coh(B5W.__redex_internal_original_name);
                    return;
                }
                return;
            case 89:
                ((C2JG) this.A00).A05(E1V.A00);
                return;
            case Kaleidoscope.DANGEROUS_THREAT_SCORE /* 90 */:
                FullScreenMediaViewFragment fullScreenMediaViewFragment = ((C27012CnO) this.A00).A00;
                C27606CyT c27606CyT = fullScreenMediaViewFragment.A02;
                if (c27606CyT == null) {
                    str10 = "mediaManagerLogger";
                } else if (fullScreenMediaViewFragment.A01 != null) {
                    c27606CyT.A01("MEDIA_MANAGER_DELETE_CLICK", "SURFACE", "SINGLE_MEDIA_VIEW");
                    Context contextA0D = AbstractC22358AkJ.A0D(fullScreenMediaViewFragment);
                    MigColorScheme migColorScheme3 = fullScreenMediaViewFragment.A05;
                    if (migColorScheme3 != null) {
                        c23061AwO = new C23061AwO(contextA0D, migColorScheme3);
                        AbstractC22355AkG.A14(AbstractC93744aC.A05(fullScreenMediaViewFragment), c23061AwO, 2132025374);
                        c23061AwO.A0J(fullScreenMediaViewFragment.getString(2132025373));
                        DDF.A01(c23061AwO, fullScreenMediaViewFragment.getString(2132025364), fullScreenMediaViewFragment, StringTreeSet.OFFSET_BASE_ENCODING);
                        c23061AwO.A0F(new DDF(fullScreenMediaViewFragment, 128), fullScreenMediaViewFragment.getString(2132025367));
                        c23061AwO.A03();
                        return;
                    }
                    str10 = "colorScheme";
                }
                C24750yX.A0O(str10);
                throw C0RU.createAndThrow();
            case 91:
                FullScreenMediaViewFragment fullScreenMediaViewFragment2 = ((C27012CnO) this.A00).A00;
                MediaItem mediaItem = fullScreenMediaViewFragment2.A03;
                if (mediaItem != null) {
                    D9E d9e = fullScreenMediaViewFragment2.A04;
                    if (d9e != null) {
                        Context contextRequireContext7 = fullScreenMediaViewFragment2.requireContext();
                        C24750yX.A0G(C29907E1a.A00, 2);
                        D9E.A00(d9e).A01("MEDIA_MANAGER_SAVE_CLICK", "SURFACE", "SINGLE_MEDIA_VIEW");
                        D9E.A01(contextRequireContext7, d9e, C24750yX.A07(mediaItem));
                        return;
                    }
                    str10 = "viewData";
                    C24750yX.A0O(str10);
                    throw C0RU.createAndThrow();
                }
                return;
            case 92:
                ((C24640Bj3) this.A00).A03.A01();
                return;
            case 93:
                ((C24640Bj3) this.A00).A03.A00();
                return;
            case 94:
                ((C24640Bj3) this.A00).A03.A02();
                return;
            case 95:
                C34491e2 c34491e22 = ((ThreadManagerSeeAllFragment) this.A00).A03;
                if (c34491e22 != null) {
                    c34491e22.A1Z();
                    return;
                }
                return;
            case 96:
                C34491e2 c34491e23 = ((ThreadManagerSeeAllFragment) this.A00).A03;
                if (c34491e23 != null) {
                    c34491e23.A1a();
                    return;
                }
                return;
            case 97:
                C24750yX.A0G(view, 0);
                CAg cAg = (CAg) this.A00;
                int i14 = AbstractC93944aY.A00;
                onClickListener = cAg.A00;
                if (onClickListener == null) {
                    return;
                }
                onClickListener.onClick(view);
                return;
            case 98:
                C24750yX.A0G(view, 0);
                C24642Bj5 c24642Bj5 = (C24642Bj5) this.A00;
                c24642Bj5.A04.invoke(3L);
                CV9 cv9 = c24642Bj5.A01;
                GQ3 gq3 = cv9.A03;
                MigColorScheme migColorScheme4 = cv9.A04;
                EOX eoxA012 = gq3.A01(view, migColorScheme4);
                for (BSN bsn : cv9.A05) {
                    MenuItem menuItemAdd = eoxA012.A04.add(bsn.A00);
                    AbstractC22359AkK.A18(menuItemAdd, (EnumC34131dQ) bsn.A02, cv9.A01, migColorScheme4);
                    menuItemAdd.setOnMenuItemClickListener(new DEg(bsn, cv9, 3));
                }
                eoxA012.A00();
                MetaAiThreadSummaryBottomSheet metaAiThreadSummaryBottomSheet = cv9.A02.A00;
                CHG chg6 = MigBottomSheetDialogFragment.A00;
                C23139Axq c23139AxqA0U = AbstractC22355AkG.A0U(metaAiThreadSummaryBottomSheet);
                C140706i8.A00(AbstractC22356AkH.A0g(c23139AxqA0U), null, c23139AxqA0U.A07, 7L);
                eoxA012.A01();
                return;
            case 99:
                C25716C6n c25716C6n = (C25716C6n) this.A00;
                EditUsernameEditText editUsernameEditText = c25716C6n.A0A;
                if (editUsernameEditText != null) {
                    EditText editText = editUsernameEditText.A02;
                    if (editText == null) {
                        str5 = "editText";
                    } else {
                        String strA0p = AbstractC22356AkH.A0p(editText);
                        if (c25716C6n.A0B == null || strA0p == null || c25716C6n.A0K) {
                            return;
                        }
                        if (c25716C6n.A0C == null) {
                            str5 = "usernameFormatUtil";
                        } else {
                            String strA00 = C27825D8f.A00();
                            c25716C6n.A0K = true;
                            C57202Sik c57202Sik = c25716C6n.A0B;
                            if (c57202Sik == null) {
                                throw AnonymousClass001.A0O();
                            }
                            FbUserSession fbUserSession13 = c25716C6n.A05;
                            if (fbUserSession13 != null) {
                                int i15 = c25716C6n.A00;
                                C27466Cva c27466Cva = c25716C6n.A0P;
                                CallerContext callerContextA06 = CallerContext.A06(C25716C6n.class);
                                C24750yX.A0G(c27466Cva, 4);
                                ListenableFuture listenableFuture = c57202Sik.A08;
                                if (listenableFuture != null && !listenableFuture.isDone()) {
                                    ListenableFuture listenableFuture2 = c57202Sik.A08;
                                    if (listenableFuture2 == null) {
                                        throw AnonymousClass001.A0P("Required value was null.");
                                    }
                                    listenableFuture2.cancel(true);
                                }
                                if (C18N.A1X(C1CO.A08(), 36326232094235649L)) {
                                    C273418w.A0E(c57202Sik.A05).execute(new RunnableC59733TwU(fbUserSession13, c57202Sik, c27466Cva, strA0p, strA00, i15));
                                } else {
                                    Bundle bundleA0G4 = C18N.A0G();
                                    String strA002 = C18M.A00(1245);
                                    EditUsernameParams editUsernameParams = new EditUsernameParams();
                                    editUsernameParams.A00 = strA0p;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    bundleA0G4.putParcelable(strA002, editUsernameParams);
                                    C1EZ c1ezA00 = C1ER.A00(C1EO.A00(bundleA0G4, fbUserSession13, callerContextA06, (BlueServiceOperationFactory) C273418w.A0D(c57202Sik.A01), C18M.A00(240), 241178863), true);
                                    c57202Sik.A08 = c1ezA00;
                                    C24750yX.A0K(c1ezA00, "null cannot be cast to non-null type com.google.common.util.concurrent.ListenableFuture<com.facebook.fbservice.service.OperationResult>");
                                    C273418w.A0J(c57202Sik.A05, new SB2(c57202Sik, c27466Cva, strA0p, strA00, i15), c1ezA00);
                                }
                                c25716C6n.A1d();
                                return;
                            }
                            str5 = "fbUserSession";
                        }
                    }
                    C24750yX.A0O(str5);
                    throw C0RU.createAndThrow();
                }
                return;
            case 100:
                C24750yX.A0G(view, 0);
                onClickListener = (View.OnClickListener) this.A00;
                onClickListener.onClick(view);
                return;
            case 101:
                C23325B3u c23325B3u = ((C27040Cnr) this.A00).A00;
                PaymentAwarenessActivity paymentAwarenessActivity = (PaymentAwarenessActivity) c23325B3u.getActivity();
                if (paymentAwarenessActivity != null) {
                    AbstractC10200Or.A09(c23325B3u.requireContext(), paymentAwarenessActivity.A00);
                    paymentAwarenessActivity.finish();
                    return;
                }
                return;
        }
    }
}
