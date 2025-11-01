package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.communitymessaging.categorycreation.C0129x7621f864;
import com.facebook.messaging.communitymessaging.categorycreation.CreateOrRenameCategoryDialogFragment;
import com.facebook.messaging.communitymessaging.plugins.chatcaptain.cancelchatcaptaininvite.CancelChatCaptainInviteImplementation;
import com.facebook.messaging.communitymessaging.plugins.chatcaptain.invitechatcaptain.InviteChatCaptainImplementation;
import com.facebook.messaging.communitymessaging.plugins.chatcaptain.removechatcaptain.RemoveChatCaptainImplementation;
import com.facebook.messaging.communitymessaging.plugins.memberactions.unmutememberfromgroupmenuitem.UnmuteMemberFromGroupMenuItemImplementation;
import com.facebook.messaging.communitymessaging.plugins.requesttojoin.requesttojoinchatheader.RequestToJoinChatHeaderImplementation;
import com.facebook.messaging.communitymessaging.plugins.requesttojoin.requesttojoincommunityheader.RequestToJoinCommunityHeaderImplementation;
import com.facebook.messaging.encryptedbackups.hsm.reminderv2.fragment.PinReminderConfirmFragment;
import com.facebook.messaging.encryptedbackups.onetimecode.restoreflow.fragment.EbOneTimeCodeRestoreFragment;
import com.facebook.messaging.encryptedbackups.onetimecode.restoreflow.viewmodel.EbOneTimeCodeRestoreViewModel;
import com.facebook.messaging.encryptedbackups.restoreflow.fragment.EbRestoreOptionsFragment;
import com.facebook.messaging.groups.create.dialog.CreateGroupWithoutBlockersDialog;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.publicchats.plugins.threadlist.voiceswitchconsentdialog.VoiceSwitchConsentDialogImplementation;
import com.facebook.messaging.publicchats.prompts.PromptResponsesThreeDotMenusBottomSheetFragment;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.presence.note.draft.NotesSavedDraft;
import com.facebook.presence.note.p096ui.creation.C0225x89c201c3;
import com.facebook.presence.note.p096ui.creation.NotesCreationFragment;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.xapp.messaging.publicchats.prompt.model.PromptArgs;
import com.google.common.collect.ImmutableSet;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.ListIterator;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CoroutineExceptionHandler;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class DDE implements DialogInterface.OnClickListener {

    /* renamed from: $t */
    public final int f1158$t;
    public final Object A00;
    public final Object A01;

    public DDE(Object obj, Object obj2, int i) {
        this.f1158$t = i;
        this.A00 = obj;
        this.A01 = obj2;
    }

    public static void A00(HT8 ht8, CharSequence charSequence, Object obj, Object obj2, int i) {
        ht8.A0G(new DDE(obj, obj2, i), charSequence);
    }

    public static void A01(HT8 ht8, Object obj, Object obj2, int i, int i2) {
        ht8.A0D(new DDE(obj, obj2, i), i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:280:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:383:0x02fd  */
    /* JADX WARN: Removed duplicated region for block: B:389:0x0329  */
    /* JADX WARN: Removed duplicated region for block: B:391:0x032e  */
    /* JADX WARN: Removed duplicated region for block: B:393:0x0333  */
    /* JADX WARN: Removed duplicated region for block: B:520:? A[RETURN, SYNTHETIC] */
    @Override // android.content.DialogInterface.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(DialogInterface dialogInterface, int i) {
        String str;
        Activity activity;
        Object objPrevious;
        MutableLiveData mutableLiveDataA08;
        LifecycleOwner viewLifecycleOwner;
        Function1 c29969E3k;
        int i2;
        CL2 cl2;
        InterfaceC89104Dm interfaceC89104Dm;
        boolean z;
        String strA0g;
        Long lValueOf;
        ThreadSummary threadSummary;
        ThreadKey threadKey;
        ThreadKey threadKey2;
        String strA0g2;
        Long lValueOf2;
        ThreadSummary threadSummary2;
        ThreadKey threadKey3;
        ThreadKey threadKey4;
        String strA0g3;
        Long lValueOf3;
        ThreadSummary threadSummary3;
        ThreadKey threadKey5;
        ThreadKey threadKey6;
        switch (this.f1158$t) {
            case 2:
                AbstractC22357AkI.A18(dialogInterface);
                DA3 da3A0X = AbstractC22358AkJ.A0X(((C0C) this.A01).A06);
                String str2 = ((EnumC25960CLg) this.A00).stepName;
                C62112rg c62112rgA02 = DA3.A02(da3A0X);
                if (c62112rgA02.isSampled()) {
                    AbstractC22352AkD.A1D(c62112rgA02, "enhanced_creation_drafts_discard_draft_clicked");
                    AbstractC22363AkO.A1G(c62112rgA02, "screen_name", str2);
                    return;
                }
                return;
            case 3:
                AbstractC22357AkI.A18(dialogInterface);
                C0C c0c = (C0C) this.A01;
                DA3 da3A0X2 = AbstractC22358AkJ.A0X(c0c.A06);
                String str3 = ((EnumC25960CLg) this.A00).stepName;
                C62112rg c62112rgA022 = DA3.A02(da3A0X2);
                if (c62112rgA022.isSampled()) {
                    AbstractC22352AkD.A1D(c62112rgA022, "enhanced_creation_drafts_save_draft_clicked");
                    AbstractC22363AkO.A1G(c62112rgA022, "screen_entry_point", str3);
                }
                Context context = c0c.A00;
                if (context instanceof Activity) {
                    activity = (Activity) context;
                    if (activity == null) {
                        activity.finish();
                        return;
                    }
                    return;
                }
                return;
            case 4:
                CreateOrRenameCategoryDialogFragment createOrRenameCategoryDialogFragment = (CreateOrRenameCategoryDialogFragment) this.A01;
                CreateOrRenameCategoryDialogFragment.A06(createOrRenameCategoryDialogFragment);
                String str4 = createOrRenameCategoryDialogFragment.A04;
                FbUserSession fbUserSession = (FbUserSession) this.A00;
                QuickPerformanceLogger quickPerformanceLoggerA0m = AbstractC22359AkK.A0m();
                if (str4 == null) {
                    quickPerformanceLoggerA0m.markerStart(1072839558);
                    if (AbstractC18180ln.A0g(createOrRenameCategoryDialogFragment.A03) == null) {
                        C18960nH.A0G("CreateCategoryDialogFragment", AbstractC10760Rg.A0Z("groupId is invalid ", createOrRenameCategoryDialogFragment.A03));
                    } else {
                        CreateOrRenameCategoryDialogFragment.A09(createOrRenameCategoryDialogFragment, "community_admin_create_category", null);
                        MailboxFeature mailboxFeature = (MailboxFeature) AbstractC29061Hl.A06(fbUserSession, 65699);
                        ThreadKey threadKey7 = createOrRenameCategoryDialogFragment.A00;
                        if (threadKey7 != null) {
                            long jA0w = threadKey7.A0w();
                            String str5 = createOrRenameCategoryDialogFragment.A02;
                            InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
                            MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
                            C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm, new DT5(mailboxFutureImplA04, mailboxFeature, str5, 0, jA0w), false);
                        }
                    }
                    ThreadKey threadKey8 = createOrRenameCategoryDialogFragment.A00;
                    if (threadKey8 != null) {
                        AbstractC42681u7.A02(null, null, new C0129x7621f864(fbUserSession, createOrRenameCategoryDialogFragment.A02, null, 1072839558, threadKey8.A0w()), AbstractC93754aD.A10(), 3);
                        return;
                    }
                } else {
                    quickPerformanceLoggerA0m.markerStart(1072828040);
                    String str6 = createOrRenameCategoryDialogFragment.A04;
                    String str7 = createOrRenameCategoryDialogFragment.A02;
                    String strA0z = AbstractC22358AkJ.A0z(createOrRenameCategoryDialogFragment.A01);
                    LinkedHashMap linkedHashMapA10 = C18N.A10();
                    linkedHashMapA10.put("update_category_name", "update");
                    if (str6 == null) {
                        str6 = XplatRemoteAsset.UNKNOWN;
                    }
                    linkedHashMapA10.put("rename_category_from", str6);
                    if (str7 == null) {
                        str7 = XplatRemoteAsset.UNKNOWN;
                    }
                    linkedHashMapA10.put("rename_category_to", str7);
                    if (strA0z == null) {
                        strA0z = XplatRemoteAsset.UNKNOWN;
                    }
                    linkedHashMapA10.put("category_id", strA0z);
                    CreateOrRenameCategoryDialogFragment.A09(createOrRenameCategoryDialogFragment, "community_admin_rename_category", linkedHashMapA10);
                    C52742Wq c52742Wq = new C52742Wq(AbstractC22357AkI.A0a(fbUserSession));
                    ThreadKey threadKey9 = createOrRenameCategoryDialogFragment.A00;
                    if (threadKey9 != null) {
                        long jA0w2 = threadKey9.A0w();
                        Long l = createOrRenameCategoryDialogFragment.A01;
                        if (l == null) {
                            throw AnonymousClass001.A0O();
                        }
                        long jLongValue = l.longValue();
                        String str8 = createOrRenameCategoryDialogFragment.A02;
                        InterfaceExecutorC879147r interfaceExecutorC879147rARm2 = c52742Wq.mMailboxApiHandleMetaProvider.ARm(0);
                        MailboxFutureImpl mailboxFutureImplA042 = AbstractC62092re.A04(interfaceExecutorC879147rARm2);
                        C18P.A1A(mailboxFutureImplA042, interfaceExecutorC879147rARm2, new DTE(c52742Wq, mailboxFutureImplA042, str8, 0, jA0w2, jLongValue), false);
                        ThreadKey threadKey10 = createOrRenameCategoryDialogFragment.A00;
                        if (threadKey10 != null) {
                            AbstractC42681u7.A02(null, null, new C0129x7621f864(fbUserSession, createOrRenameCategoryDialogFragment.A02, null, 1072828040, threadKey10.A0w()), AbstractC93754aD.A10(), 3);
                            return;
                        }
                    }
                }
                AbstractC22352AkD.A13();
                throw C0RU.createAndThrow();
            case 5:
                CancelChatCaptainInviteImplementation cancelChatCaptainInviteImplementation = (CancelChatCaptainInviteImplementation) this.A01;
                C22724AqU c22724AqUA0S = AbstractC22357AkI.A0S(cancelChatCaptainInviteImplementation.A04);
                C26140CTq c26140CTq = cancelChatCaptainInviteImplementation.A06;
                ThreadSummary threadSummary4 = c26140CTq.A02;
                String strA0g4 = null;
                if (threadSummary4 == null || (threadKey2 = threadSummary4.A0g) == null) {
                    strA0g = null;
                    if (threadSummary4 == null) {
                        lValueOf = null;
                    }
                    String strValueOf = String.valueOf(lValueOf);
                    if (threadSummary4 != null && (threadKey = threadSummary4.A0i) != null) {
                        strA0g4 = C18O.A0g(threadKey);
                    }
                    c22724AqUA0S.A03(new CommunityMessagingLoggerModel(null, null, strA0g, strValueOf, strA0g4, cancelChatCaptainInviteImplementation.A09.A17, "cancel_invite_button", "cancel_chat_host_invite_popup", "cancel_chat_host_invite_confirmed", "profile_bottom_sheet", null, AbstractC26301CbA.A00(c26140CTq.A03)));
                    C177708Wo c177708WoA0Z = AbstractC22358AkJ.A0Z((AnonymousClass473) this.A00);
                    Integer num = C0RG.A0C;
                    threadSummary = cancelChatCaptainInviteImplementation.A06.A02;
                    if (threadSummary != null) {
                        throw AnonymousClass001.A0O();
                    }
                    mutableLiveDataA08 = c177708WoA0Z.A07(C5SY.CHAT_CAPTAIN, num, AbstractC22360AkL.A0u(threadSummary.A0i.A0w()), AbstractC22358AkJ.A0B(cancelChatCaptainInviteImplementation.A09));
                    viewLifecycleOwner = cancelChatCaptainInviteImplementation.A02;
                    c29969E3k = C29964E3f.A00(cancelChatCaptainInviteImplementation, 16);
                    i2 = 34;
                    DGL.A00(viewLifecycleOwner, mutableLiveDataA08, c29969E3k, i2);
                    return;
                }
                strA0g = C18O.A0g(threadKey2);
                lValueOf = Long.valueOf(threadSummary4.A06);
                String strValueOf2 = String.valueOf(lValueOf);
                if (threadSummary4 != null) {
                    strA0g4 = C18O.A0g(threadKey);
                }
                c22724AqUA0S.A03(new CommunityMessagingLoggerModel(null, null, strA0g, strValueOf2, strA0g4, cancelChatCaptainInviteImplementation.A09.A17, "cancel_invite_button", "cancel_chat_host_invite_popup", "cancel_chat_host_invite_confirmed", "profile_bottom_sheet", null, AbstractC26301CbA.A00(c26140CTq.A03)));
                C177708Wo c177708WoA0Z2 = AbstractC22358AkJ.A0Z((AnonymousClass473) this.A00);
                Integer num2 = C0RG.A0C;
                threadSummary = cancelChatCaptainInviteImplementation.A06.A02;
                if (threadSummary != null) {
                }
                break;
            case 6:
                InviteChatCaptainImplementation inviteChatCaptainImplementation = (InviteChatCaptainImplementation) this.A01;
                C22724AqU c22724AqUA0S2 = AbstractC22357AkI.A0S(inviteChatCaptainImplementation.A04);
                C26140CTq c26140CTq2 = inviteChatCaptainImplementation.A06;
                ThreadSummary threadSummary5 = c26140CTq2.A02;
                String strA0g5 = null;
                if (threadSummary5 == null || (threadKey4 = threadSummary5.A0g) == null) {
                    strA0g2 = null;
                    if (threadSummary5 == null) {
                        lValueOf2 = null;
                    }
                    String strValueOf3 = String.valueOf(lValueOf2);
                    if (threadSummary5 != null && (threadKey3 = threadSummary5.A0i) != null) {
                        strA0g5 = C18O.A0g(threadKey3);
                    }
                    c22724AqUA0S2.A03(new CommunityMessagingLoggerModel(null, null, strA0g2, strValueOf3, strA0g5, inviteChatCaptainImplementation.A09.A17, "send_invite_button", "invite_chat_host_popup", "invite_to_be_admin_confirmed", "profile_bottom_sheet", null, AbstractC26301CbA.A00(c26140CTq2.A03)));
                    C177708Wo c177708WoA0Z3 = AbstractC22358AkJ.A0Z((AnonymousClass473) this.A00);
                    Integer num3 = C0RG.A00;
                    threadSummary2 = inviteChatCaptainImplementation.A06.A02;
                    if (threadSummary2 != null) {
                        throw AnonymousClass001.A0O();
                    }
                    mutableLiveDataA08 = c177708WoA0Z3.A07(C5SY.CHAT_CAPTAIN, num3, AbstractC22360AkL.A0u(threadSummary2.A0i.A0w()), AbstractC22358AkJ.A0B(inviteChatCaptainImplementation.A09));
                    viewLifecycleOwner = inviteChatCaptainImplementation.A02;
                    c29969E3k = C29964E3f.A00(inviteChatCaptainImplementation, 20);
                    i2 = 35;
                    DGL.A00(viewLifecycleOwner, mutableLiveDataA08, c29969E3k, i2);
                    return;
                }
                strA0g2 = C18O.A0g(threadKey4);
                lValueOf2 = Long.valueOf(threadSummary5.A06);
                String strValueOf32 = String.valueOf(lValueOf2);
                if (threadSummary5 != null) {
                    strA0g5 = C18O.A0g(threadKey3);
                }
                c22724AqUA0S2.A03(new CommunityMessagingLoggerModel(null, null, strA0g2, strValueOf32, strA0g5, inviteChatCaptainImplementation.A09.A17, "send_invite_button", "invite_chat_host_popup", "invite_to_be_admin_confirmed", "profile_bottom_sheet", null, AbstractC26301CbA.A00(c26140CTq2.A03)));
                C177708Wo c177708WoA0Z32 = AbstractC22358AkJ.A0Z((AnonymousClass473) this.A00);
                Integer num32 = C0RG.A00;
                threadSummary2 = inviteChatCaptainImplementation.A06.A02;
                if (threadSummary2 != null) {
                }
                break;
            case 7:
                RemoveChatCaptainImplementation removeChatCaptainImplementation = (RemoveChatCaptainImplementation) this.A01;
                C22724AqU c22724AqUA0S3 = AbstractC22357AkI.A0S(removeChatCaptainImplementation.A04);
                C26140CTq c26140CTq3 = removeChatCaptainImplementation.A06;
                ThreadSummary threadSummary6 = c26140CTq3.A02;
                String strA0g6 = null;
                if (threadSummary6 == null || (threadKey6 = threadSummary6.A0g) == null) {
                    strA0g3 = null;
                    if (threadSummary6 == null) {
                        lValueOf3 = null;
                    }
                    String strValueOf4 = String.valueOf(lValueOf3);
                    if (threadSummary6 != null && (threadKey5 = threadSummary6.A0i) != null) {
                        strA0g6 = C18O.A0g(threadKey5);
                    }
                    c22724AqUA0S3.A03(new CommunityMessagingLoggerModel(null, null, strA0g3, strValueOf4, strA0g6, removeChatCaptainImplementation.A09.A17, AbstractC76793hO.A00(213), "remove_chat_host_popup", "remove_chat_host_confirmed", "profile_bottom_sheet", null, AbstractC26301CbA.A00(c26140CTq3.A03)));
                    C177708Wo c177708WoA0Z4 = AbstractC22358AkJ.A0Z((AnonymousClass473) this.A00);
                    Integer num4 = C0RG.A01;
                    threadSummary3 = removeChatCaptainImplementation.A06.A02;
                    if (threadSummary3 != null) {
                        throw AnonymousClass001.A0O();
                    }
                    mutableLiveDataA08 = c177708WoA0Z4.A07(C5SY.CHAT_CAPTAIN, num4, AbstractC22360AkL.A0u(threadSummary3.A0i.A0w()), AbstractC22358AkJ.A0B(removeChatCaptainImplementation.A09));
                    viewLifecycleOwner = removeChatCaptainImplementation.A02;
                    c29969E3k = C29964E3f.A00(removeChatCaptainImplementation, 22);
                    i2 = 36;
                    DGL.A00(viewLifecycleOwner, mutableLiveDataA08, c29969E3k, i2);
                    return;
                }
                strA0g3 = C18O.A0g(threadKey6);
                lValueOf3 = Long.valueOf(threadSummary6.A06);
                String strValueOf42 = String.valueOf(lValueOf3);
                if (threadSummary6 != null) {
                    strA0g6 = C18O.A0g(threadKey5);
                }
                c22724AqUA0S3.A03(new CommunityMessagingLoggerModel(null, null, strA0g3, strValueOf42, strA0g6, removeChatCaptainImplementation.A09.A17, AbstractC76793hO.A00(213), "remove_chat_host_popup", "remove_chat_host_confirmed", "profile_bottom_sheet", null, AbstractC26301CbA.A00(c26140CTq3.A03)));
                C177708Wo c177708WoA0Z42 = AbstractC22358AkJ.A0Z((AnonymousClass473) this.A00);
                Integer num42 = C0RG.A01;
                threadSummary3 = removeChatCaptainImplementation.A06.A02;
                if (threadSummary3 != null) {
                }
                break;
            case 8:
                UnmuteMemberFromGroupMenuItemImplementation unmuteMemberFromGroupMenuItemImplementation = (UnmuteMemberFromGroupMenuItemImplementation) this.A01;
                ListIterator listIteratorA14 = AbstractC22362AkN.A14(unmuteMemberFromGroupMenuItemImplementation.A03);
                while (true) {
                    if (listIteratorA14.hasPrevious()) {
                        objPrevious = listIteratorA14.previous();
                        if (((Fragment) objPrevious).mView != null) {
                        }
                    } else {
                        objPrevious = null;
                    }
                }
                Fragment fragment = (Fragment) objPrevious;
                if (fragment != null) {
                    C177708Wo c177708Wo = (C177708Wo) AbstractC165617oR.A0o(this.A00);
                    long j = unmuteMemberFromGroupMenuItemImplementation.A01;
                    long jA0B = AbstractC22358AkJ.A0B(unmuteMemberFromGroupMenuItemImplementation.A09);
                    long j2 = unmuteMemberFromGroupMenuItemImplementation.A00;
                    Long l2 = unmuteMemberFromGroupMenuItemImplementation.A0A;
                    Long lA0Z = C18O.A0Z();
                    Boolean boolA0g = C18N.A0g();
                    mutableLiveDataA08 = c177708Wo.A08(unmuteMemberFromGroupMenuItemImplementation.A06.A03, boolA0g, boolA0g, l2, lA0Z, "", C17700kr.A00, 1, j, jA0B, j2);
                    viewLifecycleOwner = fragment.getViewLifecycleOwner();
                    c29969E3k = new C29969E3k(38, fragment, unmuteMemberFromGroupMenuItemImplementation);
                    i2 = 45;
                    DGL.A00(viewLifecycleOwner, mutableLiveDataA08, c29969E3k, i2);
                    return;
                }
                return;
            case 9:
                RequestToJoinChatHeaderImplementation.A00((C2JG) this.A00, (RequestToJoinChatHeaderImplementation) this.A01, false);
                return;
            case 10:
                RequestToJoinCommunityHeaderImplementation.A00((C2JG) this.A00, (RequestToJoinCommunityHeaderImplementation) this.A01);
                return;
            case 11:
                CTI cti = (CTI) this.A01;
                if (cti.A01.A02 && cti.A02 != null) {
                    throw AnonymousClass001.A0O();
                }
                return;
            case 12:
                if (((CTI) this.A01).A02 != null) {
                    throw AnonymousClass001.A0O();
                }
                return;
            case 13:
                int i3 = ((AtomicInteger) this.A00).get();
                if (i3 == 0) {
                    cl2 = CL2.A03;
                } else if (i3 == 1) {
                    cl2 = CL2.A05;
                } else if (i3 == 2) {
                    cl2 = CL2.A02;
                } else if (i3 != 3) {
                    return;
                } else {
                    cl2 = CL2.A04;
                }
                AbstractC22352AkD.A1V(this.A01, cl2);
                return;
            case 14:
                int i4 = ((AtomicInteger) this.A00).get();
                ((C27546Cx8) C273418w.A0D(((C27382Cty) this.A01).A0H)).A00 = i4 != 1 ? i4 != 2 ? i4 != 3 ? i4 != 4 ? null : CLT.A08 : CLT.A09 : CLT.A0A : CLT.A0I;
                return;
            case 15:
                AbstractC18000lS.A02((Context) this.A00, ((C23229AzN) this.A01).A00, null);
                return;
            case 16:
                PinReminderConfirmFragment pinReminderConfirmFragment = ((C26834CkJ) this.A00).A00;
                if (pinReminderConfirmFragment.A04) {
                    C27645CzG c27645CzG = pinReminderConfirmFragment.A02;
                    if (c27645CzG != null) {
                        c27645CzG.A01("HIGH_FRICTION_SKIP_DIALOGUE_CONTINUE");
                        C27645CzG c27645CzG2 = pinReminderConfirmFragment.A02;
                        if (c27645CzG2 != null) {
                            c27645CzG2.A00("HIGH");
                        }
                    }
                    C24750yX.A0O("logger");
                    throw C0RU.createAndThrow();
                }
                Fragment fragment2 = (Fragment) this.A01;
                FragmentActivity activity2 = fragment2.getActivity();
                if (activity2 != null) {
                    activity2.setResult(-1);
                }
                activity = fragment2.getActivity();
                if (activity == null) {
                }
                break;
            case 17:
                AbstractC22357AkI.A0T(((C27349Ct9) this.A01).A06).A09("DEFAULT_EB_UPSELL_PIN_SKIP_ALERT_CONTINUE");
                interfaceC89104Dm = (InterfaceC89104Dm) this.A00;
                if (interfaceC89104Dm.BV1()) {
                    z = true;
                    interfaceC89104Dm.resumeWith(Boolean.valueOf(z));
                    return;
                }
                return;
            case 18:
                AbstractC22357AkI.A0T(((C27349Ct9) this.A01).A06).A09("DEFAULT_EB_UPSELL_PIN_SKIP_ALERT_CANCEL");
                interfaceC89104Dm = (InterfaceC89104Dm) this.A00;
                if (interfaceC89104Dm.BV1()) {
                    z = false;
                    interfaceC89104Dm.resumeWith(Boolean.valueOf(z));
                    return;
                }
                return;
            case 19:
                EbOneTimeCodeRestoreViewModel ebOneTimeCodeRestoreViewModel = (EbOneTimeCodeRestoreViewModel) this.A00;
                AbstractC22356AkH.A0T(ebOneTimeCodeRestoreViewModel.A09).A01(ebOneTimeCodeRestoreViewModel.A03, "RESTORE_SKIP_CONFIRMATION_ALERT_ACTION_YES");
                EbOneTimeCodeRestoreFragment ebOneTimeCodeRestoreFragment = (EbOneTimeCodeRestoreFragment) this.A01;
                C27613Cyc c27613Cyc = ebOneTimeCodeRestoreFragment.A02;
                if (c27613Cyc == null) {
                    C24750yX.A0O("helper");
                    throw C0RU.createAndThrow();
                }
                c27613Cyc.A01(ebOneTimeCodeRestoreFragment, EnumC26000CMu.A0W.key);
                return;
            case 20:
                EbRestoreOptionsFragment ebRestoreOptionsFragment = (EbRestoreOptionsFragment) this.A01;
                DMR dmr = ebRestoreOptionsFragment.A00;
                if (dmr != null) {
                    dmr.A08("RESTORE_SKIP_CONFIRMATION_ALERT_ACTION_YES");
                    CZK czk = ebRestoreOptionsFragment.A02;
                    str = "viewData";
                    if (czk != null) {
                        czk.A02();
                        CZK czk2 = ebRestoreOptionsFragment.A02;
                        if (czk2 != null) {
                            EbRestoreOptionsFragment.A07(ebRestoreOptionsFragment, czk2.A00().key);
                            return;
                        }
                    }
                } else {
                    str = "restoreFlowLogger";
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 21:
                DMR dmr2 = ((EbRestoreOptionsFragment) this.A01).A00;
                if (dmr2 != null) {
                    dmr2.A08("RESTORE_SKIP_CONFIRMATION_ALERT_ACTION_CANCEL");
                    return;
                } else {
                    C24750yX.A0O("restoreFlowLogger");
                    throw C0RU.createAndThrow();
                }
            case 22:
                InterfaceC30069E7g interfaceC30069E7g = ((CreateGroupWithoutBlockersDialog) this.A01).A00;
                if (interfaceC30069E7g != null) {
                    interfaceC30069E7g.AKW(C18N.A0d((ArrayList) this.A00));
                    return;
                }
                return;
            case 23:
                InterfaceC875145m interfaceC875145mA00 = AbstractC44921yC.A00((View) this.A01);
                if (interfaceC875145mA00.Baj()) {
                    B48.A05.A00(interfaceC875145mA00, AbstractC22352AkD.A0b((ThreadSummary) this.A00));
                }
                dialogInterface.dismiss();
                return;
            case 24:
                VoiceSwitchConsentDialogImplementation voiceSwitchConsentDialogImplementation = (VoiceSwitchConsentDialogImplementation) this.A01;
                C273418w.A0G(voiceSwitchConsentDialogImplementation.A02);
                C22369AkV.A07(AbstractC165607oQ.A12(((ThreadSummary) this.A00).A0i), 280, 3, C22369AkV.A00());
                VoiceSwitchConsentDialogImplementation.A00(voiceSwitchConsentDialogImplementation);
                return;
            case 25:
                VoiceSwitchConsentDialogImplementation voiceSwitchConsentDialogImplementation2 = (VoiceSwitchConsentDialogImplementation) this.A01;
                C273418w.A0G(voiceSwitchConsentDialogImplementation2.A02);
                C22369AkV.A07(AbstractC165607oQ.A12(((ThreadSummary) this.A00).A0i), 279, 3, C22369AkV.A00());
                VoiceSwitchConsentDialogImplementation.A00(voiceSwitchConsentDialogImplementation2);
                AbstractC22359AkK.A1Q(C273418w.A0A(VoiceSwitchConsentDialogImplementation.A07), C1DM.A1G);
                return;
            case 26:
                C24750yX.A0G(dialogInterface, 0);
                C273418w.A0G(((VoiceSwitchConsentDialogImplementation) this.A01).A02);
                C22369AkV.A07(AbstractC165607oQ.A12(((ThreadSummary) this.A00).A0i), 278, 3, C22369AkV.A00());
                dialogInterface.dismiss();
                return;
            case 27:
                PromptResponsesThreeDotMenusBottomSheetFragment promptResponsesThreeDotMenusBottomSheetFragment = (PromptResponsesThreeDotMenusBottomSheetFragment) this.A01;
                CHG chg = MigBottomSheetDialogFragment.A00;
                CT4 ct4 = promptResponsesThreeDotMenusBottomSheetFragment.A04;
                if (ct4 == null) {
                    str = "promptService";
                } else {
                    PromptArgs promptArgs = promptResponsesThreeDotMenusBottomSheetFragment.A02;
                    if (promptArgs != null) {
                        String str9 = promptArgs.A03;
                        C22590Ao9 c22590Ao9 = new C22590Ao9(promptResponsesThreeDotMenusBottomSheetFragment, 43);
                        C24750yX.A0G(str9, 1);
                        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                        GraphQlQueryParamSet.A00(AbstractC93734aB.A0Q(GraphQlCallInput.A02, str9, "prompt_id"), graphQlQueryParamSetA0U, "input");
                        C273418w.A0J(ct4.A01, C28534DcO.A00(c22590Ao9, 78), AbstractC22359AkK.A0t(ct4.A00, C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(BND.class, "MessengerBroadcastChannelEndPromptMutation", null, null, "fbandroid", -26212040, 0, 591758241L, 591758241L, false, true))));
                        return;
                    }
                    str = "promptArgs";
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 28:
                C176248Ks c176248Ks = (C176248Ks) this.A01;
                if (c176248Ks.A0O) {
                    Context context2 = (Context) this.A00;
                    CSN csn = new CSN();
                    csn.A00 = context2;
                    csn.A01 = AbstractC22354AkF.A0A();
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    FbUserSession fbUserSession2 = c176248Ks.A04;
                    C24750yX.A0G(fbUserSession2, 0);
                    C273418w.A0J(csn.A01, C28534DcO.A00(csn, 23), AbstractC22359AkK.A0t(fbUserSession2, C99824lL.A02(AbstractC93734aB.A0U(), new C84803wu(C23530BBv.class, "CoplaySetArmadilloDisclaimerOptOutStatusMutation", null, null, "fbandroid", 246088170, 0, 97068643L, 97068643L, false, true))));
                    c176248Ks.A0O = false;
                }
                C27792D4l c27792D4lA00 = C22539AnJ.A00(c176248Ks);
                c27792D4lA00.A01 = EnumC26023CNx.A01;
                c27792D4lA00.A00 = CO3.A01;
                c27792D4lA00.A01();
                dialogInterface.dismiss();
                return;
            case 29:
                dialogInterface.dismiss();
                GS7 gs7 = GS7.A00;
                C463622e c463622e = (C463622e) this.A01;
                FbUserSession fbUserSession3 = c463622e.A03;
                EnumC680638i enumC680638i = EnumC680638i.DELETE;
                ImmutableSet immutableSet = (ImmutableSet) this.A00;
                gs7.A04(enumC680638i, immutableSet.size());
                ((C27497Cw9) AbstractC29061Hl.A06(fbUserSession3, 82681)).A01(immutableSet, new E55(6, immutableSet, c463622e));
                return;
            case 30:
                NotesCreationFragment notesCreationFragment = (NotesCreationFragment) this.A01;
                C81453qJ c81453qJ = (C81453qJ) notesCreationFragment.A0Z.getValue();
                NotesSavedDraft notesSavedDraft = (NotesSavedDraft) this.A00;
                Context context3 = notesCreationFragment.A00;
                if (context3 == null) {
                    str = "context";
                } else {
                    c81453qJ.A01(context3, notesSavedDraft, false);
                    D4K.A00(notesCreationFragment);
                    C81443qI c81443qIA0a = AbstractC22355AkG.A0a(notesCreationFragment);
                    C2KO c2ko = C2KO.A0k;
                    EnumC131656Hr enumC131656Hr = notesCreationFragment.A03;
                    EnumC81693qi enumC81693qi = EnumC81693qi.A1Z;
                    FbUserSession fbUserSession4 = notesCreationFragment.A05;
                    if (fbUserSession4 != null) {
                        C81443qI.A04(enumC81693qi, notesCreationFragment.A02, enumC131656Hr, c2ko, c81443qIA0a, C18O.A0c(((FbUserSessionImpl) fbUserSession4).A00), null, null, null);
                        NotesCreationFragment.A0D(notesCreationFragment);
                        return;
                    }
                    str = "fbUserSession";
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 31:
                NotesCreationFragment notesCreationFragment2 = (NotesCreationFragment) this.A01;
                AbstractC22353AkE.A16(new C0225x89c201c3(CoroutineExceptionHandler.Key, notesCreationFragment2), new C22416AlG(this.A00, notesCreationFragment2, null, 10), AbstractC22355AkG.A0E(notesCreationFragment2)).BUu(C29978E3t.A00(notesCreationFragment2.getActivity(), notesCreationFragment2, 39));
                return;
            default:
                AbstractC22357AkI.A18(dialogInterface);
                AbstractC22352AkD.A1R(this.A00);
                C0C c0c2 = (C0C) this.A01;
                c0c2.A04.Coh(c0c2.A0D);
                return;
        }
    }
}
