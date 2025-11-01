package p000X;

import android.content.Context;
import android.view.View;
import android.webkit.MimeTypeMap;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.groups.invitelink.join.model.GroupInviteLinkData;
import com.facebook.messaging.model.share.Share;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.rtc.meetups.speakeasy.model.SpeakeasyShareSheetModel;
import com.facebook.messaging.sharing.broadcastflow.intent.model.BroadcastFlowIntentModel;
import com.facebook.messaging.sharing.broadcastflow.intent.model.FacebookStoryIntentModel;
import com.facebook.messaging.sharing.broadcastflow.intent.model.InviteLinkShareIntentModel;
import com.facebook.messaging.sharing.broadcastflow.intent.model.MediaShareIntentModel;
import com.facebook.messaging.sharing.broadcastflow.intent.model.TextShareIntentModel;
import com.facebook.messaging.sharing.broadcastflow.logging.BroadcastFlowMnetItem;
import com.facebook.messaging.sharing.broadcastflow.model.SendButtonStates;
import com.facebook.messaging.sharing.broadcastflow.model.SendState;
import com.facebook.messaging.sharing.broadcastflow.model.rooms.SpeakeasyRoomShareIntentModel;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import redex.C$StoreFenceHelper;

/* renamed from: X.GtL, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35496GtL implements HR3 {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public C273418w A08;
    public C273418w A09;
    public C273418w A0A;
    public C273418w A0B;
    public C273418w A0C;
    public C273418w A0D;
    public C273418w A0E;
    public C273418w A0F;
    public InterfaceC36314HNp A0G;
    public InterfaceC36317HNs A0H;
    public InterfaceC36404HRe A0I;
    public HQG A0J;
    public C33937FyR A0K;
    public GJE A0L;
    public C33373FoS A0M;
    public Set A0N;

    public static final C209629xy A00(SpeakeasyRoomShareIntentModel speakeasyRoomShareIntentModel) {
        String str;
        HashSet hashSetA0x = AnonymousClass001.A0x();
        SpeakeasyShareSheetModel speakeasyShareSheetModel = speakeasyRoomShareIntentModel.A00;
        FOP fop = null;
        if (speakeasyShareSheetModel != null) {
            str = speakeasyShareSheetModel.A0D;
            fop = speakeasyShareSheetModel.A00;
        } else {
            str = null;
        }
        return new C209629xy(FOQ.A03, fop, str, null, null, "undo", hashSetA0x, 0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0078, code lost:
    
        if (r3 == false) goto L5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x007d, code lost:
    
        if (r24 == r2) goto L31;
     */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01b5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A01(ThreadKey threadKey, SendState sendState) {
        SendState sendState2;
        boolean z;
        BroadcastFlowIntentModel broadcastFlowIntentModelA00;
        Context context;
        C32679FVv c32679FVvA00;
        String str;
        Long lA0j;
        InterfaceC36404HRe interfaceC36404HRe = this.A0I;
        SendButtonStates sendButtonStates = interfaceC36404HRe.B0k().A0I;
        C273418w.A0G(this.A0A);
        FbUserSession fbUserSession = this.A01;
        C24750yX.A0F(sendButtonStates);
        C24750yX.A0G(fbUserSession, 0);
        C24750yX.A0G(sendButtonStates, 1);
        SendState sendStateA05 = sendButtonStates.A05(threadKey);
        C24750yX.A0C(sendStateA05);
        switch (sendStateA05.ordinal()) {
            case 1:
                if (sendState != SendState.SEND) {
                    sendState2 = SendState.SENT;
                    break;
                }
                G6B g6bB0n = interfaceC36404HRe.B0n();
                g6bB0n.A0I = SendButtonStates.A00(threadKey, sendButtonStates, sendState);
                InterfaceC36404HRe.A00(g6bB0n, interfaceC36404HRe);
                broadcastFlowIntentModelA00 = AbstractC33345Fo0.A00(this.A0H.Au4(), "notifyMessageSent");
                if (broadcastFlowIntentModelA00 != null && sendState == SendState.SENT) {
                    C33930FyJ c33930FyJ = (C33930FyJ) C273418w.A0D(this.A06);
                    FbUserSession fbUserSession2 = this.A01;
                    context = this.A0G.getContext();
                    if (context != null) {
                        throw AnonymousClass001.A0O();
                    }
                    C24750yX.A0G(fbUserSession2, 0);
                    if (GR4.A02(broadcastFlowIntentModelA00)) {
                        C32990Fgo c32990FgoA00 = GR4.A00(FON.A01, broadcastFlowIntentModelA00, null);
                        Share share = ((FacebookStoryIntentModel) broadcastFlowIntentModelA00).A00;
                        c32679FVvA00 = C34353GJo.A00(context, c33930FyJ, c32990FgoA00);
                        str = share.A0E;
                        if (str == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                    } else {
                        if (C18N.A1X(C1CO.A08(), 36317397358293450L) && GR4.A03(broadcastFlowIntentModelA00)) {
                            c32679FVvA00 = C34353GJo.A00(context, c33930FyJ, GR4.A01(FON.A01, null));
                            str = "";
                        }
                        long jA0w = threadKey.A0w();
                        if (broadcastFlowIntentModelA00 instanceof InviteLinkShareIntentModel) {
                            GroupInviteLinkData groupInviteLinkData = ((InviteLinkShareIntentModel) broadcastFlowIntentModelA00).A00;
                            FLX flx = groupInviteLinkData.A04;
                            if (flx == FLX.A06) {
                                ThreadKey threadKey2 = groupInviteLinkData.A05;
                                lA0j = threadKey2 != null ? AbstractC165617oR.A0j(threadKey2) : null;
                                C273418w.A0G(this.A0C);
                                FbUserSession fbUserSession3 = this.A01;
                                String str2 = groupInviteLinkData.A0F;
                                C24750yX.A0G(fbUserSession3, 0);
                                C30185ECc.A0A(fbUserSession3, lA0j, null, AbstractC22360AkL.A0u(jA0w), C18O.A0x("target_user_id", String.valueOf(jA0w)), 87, 2, 12, C30185ECc.A01(str2), 1);
                            } else if (flx == FLX.A05) {
                                ThreadKey threadKey3 = groupInviteLinkData.A05;
                                lA0j = threadKey3 != null ? AbstractC165617oR.A0j(threadKey3) : null;
                                C273418w.A0G(this.A05);
                                FbUserSession fbUserSession4 = this.A01;
                                String str3 = groupInviteLinkData.A0F;
                                C24750yX.A0G(fbUserSession4, 0);
                                C22369AkV.A04(CO7.A0T, lA0j, null, AbstractC22360AkL.A0u(jA0w), null, 17, 1, 17, C118315hS.A02(str3));
                            }
                        }
                    }
                    String str4 = 4 - C0RG.A0Y.intValue() != 0 ? "share_as_message_attempt" : "share_as_message_successful";
                    C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), "fb_sharing_send");
                    if (c62112rgA0A.isSampled()) {
                        c62112rgA0A.A7f("event_type", str4);
                        c62112rgA0A.A7f("navigation_chain", str);
                        C32990Fgo c32990Fgo = c32679FVvA00.A01;
                        c62112rgA0A.A7f("sharing_component_name", c32990Fgo.A01.mValue);
                        c62112rgA0A.A7f("sharing_component_names_displayed", C1C4.A01(AbstractC93734aB.A0x()).toString());
                        c62112rgA0A.A7f("feed_tracking", c32990Fgo.A07);
                        c62112rgA0A.A5q(null, "sharing_session_starter_component_name");
                        AbstractC93734aB.A1M(c62112rgA0A, "");
                        c62112rgA0A.A7f("receiver_account_fbid", null);
                        c62112rgA0A.A6X("receiver_absolute_index", null);
                        c62112rgA0A.A7f("shareable_entity_audience", c32990Fgo.A00.mValue);
                        c62112rgA0A.A5q(null, "receiver_type");
                        c62112rgA0A.A5N("is_text_attached", c32990Fgo.A03);
                        c62112rgA0A.A7f("shared_content_type", null);
                        c62112rgA0A.A7f("embedded_shared_content_type", null);
                        c62112rgA0A.A5N("is_forward", c32990Fgo.A02);
                        c62112rgA0A.A5N("is_receiver_from_search", null);
                        c62112rgA0A.A5q(null, "sharing_session_abandon_action");
                        c62112rgA0A.A5N("is_link_sharing_url_used", null);
                        c62112rgA0A.A5N("is_share_of_original_user_content", null);
                        c62112rgA0A.A7f("recipient_selection_session_id", null);
                        c62112rgA0A.A5q(null, "sharing_component_variant");
                        c62112rgA0A.A5N("is_thread_creation", null);
                        c62112rgA0A.A7f("creation_entry_point", null);
                        c62112rgA0A.A6X("receiver_count", null);
                        c62112rgA0A.Beo();
                    }
                    long jA0w2 = threadKey.A0w();
                    if (broadcastFlowIntentModelA00 instanceof InviteLinkShareIntentModel) {
                    }
                }
                C273418w.A07(this.A03).A06(new HEI(threadKey, sendState, this));
                return true;
            case 2:
            case 12:
                if (sendState != SendState.UNDO) {
                    sendState2 = SendState.CANCEL;
                    break;
                }
                G6B g6bB0n2 = interfaceC36404HRe.B0n();
                g6bB0n2.A0I = SendButtonStates.A00(threadKey, sendButtonStates, sendState);
                InterfaceC36404HRe.A00(g6bB0n2, interfaceC36404HRe);
                broadcastFlowIntentModelA00 = AbstractC33345Fo0.A00(this.A0H.Au4(), "notifyMessageSent");
                if (broadcastFlowIntentModelA00 != null) {
                    C33930FyJ c33930FyJ2 = (C33930FyJ) C273418w.A0D(this.A06);
                    FbUserSession fbUserSession22 = this.A01;
                    context = this.A0G.getContext();
                    if (context != null) {
                    }
                    break;
                }
                C273418w.A07(this.A03).A06(new HEI(threadKey, sendState, this));
                return true;
            case 3:
                if (sendState != SendState.CANCEL) {
                    sendState2 = SendState.CALLED;
                    break;
                }
                G6B g6bB0n22 = interfaceC36404HRe.B0n();
                g6bB0n22.A0I = SendButtonStates.A00(threadKey, sendButtonStates, sendState);
                InterfaceC36404HRe.A00(g6bB0n22, interfaceC36404HRe);
                broadcastFlowIntentModelA00 = AbstractC33345Fo0.A00(this.A0H.Au4(), "notifyMessageSent");
                if (broadcastFlowIntentModelA00 != null) {
                }
                C273418w.A07(this.A03).A06(new HEI(threadKey, sendState, this));
                return true;
            case 4:
            case 7:
            case 8:
            case 10:
            case 13:
            case 14:
            default:
                C18960nH.A0P("SendButtonStateChangeValidator", "Invalid state. Attempting to change from %s to %s.", sendStateA05, sendState);
                return false;
            case 5:
                if (sendState != SendState.CALLED) {
                    sendState2 = SendState.CALL;
                    break;
                }
                G6B g6bB0n222 = interfaceC36404HRe.B0n();
                g6bB0n222.A0I = SendButtonStates.A00(threadKey, sendButtonStates, sendState);
                InterfaceC36404HRe.A00(g6bB0n222, interfaceC36404HRe);
                broadcastFlowIntentModelA00 = AbstractC33345Fo0.A00(this.A0H.Au4(), "notifyMessageSent");
                if (broadcastFlowIntentModelA00 != null) {
                }
                C273418w.A07(this.A03).A06(new HEI(threadKey, sendState, this));
                return true;
            case 6:
                if (C18N.A1X(ECG.A0d(68201), 36323002279349968L)) {
                    z = true;
                    if (sendState != SendState.OPEN) {
                    }
                    if (sendState != SendState.SENT) {
                        if (sendState != SendState.SEND) {
                        }
                    }
                    G6B g6bB0n2222 = interfaceC36404HRe.B0n();
                    g6bB0n2222.A0I = SendButtonStates.A00(threadKey, sendButtonStates, sendState);
                    InterfaceC36404HRe.A00(g6bB0n2222, interfaceC36404HRe);
                    broadcastFlowIntentModelA00 = AbstractC33345Fo0.A00(this.A0H.Au4(), "notifyMessageSent");
                    if (broadcastFlowIntentModelA00 != null) {
                    }
                    C273418w.A07(this.A03).A06(new HEI(threadKey, sendState, this));
                    return true;
                }
                z = false;
                if (sendState != SendState.SENT) {
                }
                G6B g6bB0n22222 = interfaceC36404HRe.B0n();
                g6bB0n22222.A0I = SendButtonStates.A00(threadKey, sendButtonStates, sendState);
                InterfaceC36404HRe.A00(g6bB0n22222, interfaceC36404HRe);
                broadcastFlowIntentModelA00 = AbstractC33345Fo0.A00(this.A0H.Au4(), "notifyMessageSent");
                if (broadcastFlowIntentModelA00 != null) {
                }
                C273418w.A07(this.A03).A06(new HEI(threadKey, sendState, this));
                return true;
            case 9:
            case 11:
            case 15:
                sendState2 = SendState.SEND;
                break;
        }
    }

    @Override // p000X.HR3
    public void AEF(ThreadKey threadKey) {
        BroadcastFlowIntentModel broadcastFlowIntentModelA00 = AbstractC33345Fo0.A00(this.A0H.Au4(), "undoMessageSend");
        if (broadcastFlowIntentModelA00 instanceof SpeakeasyRoomShareIntentModel) {
            ((C185128nE) C273418w.A0D(this.A0D)).A04(A00((SpeakeasyRoomShareIntentModel) broadcastFlowIntentModelA00));
        }
        GJE gje = this.A0L;
        FbUserSession fbUserSession = this.A01;
        C24750yX.A0G(fbUserSession, 0);
        C33937FyR c33937FyR = gje.A0B;
        if (c33937FyR.A00.A01(threadKey, SendState.CALL)) {
            ((C8JM) AbstractC29061Hl.A04(gje.A00, fbUserSession, 68187)).A0C(C18O.A0g(threadKey), "incall_invitation_broadcast_flow");
            C4XH c4xh = (C4XH) gje.A04.get(threadKey);
            if (c4xh != null) {
                c4xh.cancel(true);
            }
        }
    }

    @Override // p000X.HR3
    public void CgC(ThreadKey threadKey, User user) {
        String strA00 = AbstractC165597oP.A00(341);
        String strA002 = AbstractC165597oP.A00(137);
        if (threadKey.A19() || threadKey.A1L() || threadKey.A17()) {
            ((C1289265n) C273418w.A0D(this.A0E)).A06(threadKey, "broadcast_flow");
            return;
        }
        if (user == null) {
            UserKey userKeyA0R = ThreadKey.A0R(threadKey);
            if (userKeyA0R == null) {
                throw AnonymousClass001.A0O();
            }
            Context context = this.A00;
            AbstractC165617oR.A0L(C273318u.A01(context, 66826)).A00(context, this.A01, userKeyA0R).A01(new C21190ABu(threadKey, this, 2));
            return;
        }
        try {
            ((C1289265n) C273418w.A0D(this.A0E)).A06((ThreadKey) ECF.A1D(((C112695Px) AbstractC93754aD.A0l(82912)).A04(this.A01, user, false)), "broadcast_flow");
        } catch (InterruptedException | ExecutionException e) {
            C18960nH.A0J(strA002, strA00, e);
            ((C1289265n) C273418w.A0D(this.A0E)).A06(threadKey, "broadcast_flow");
        }
    }

    @Override // p000X.HR3
    public void CpY(C33934FyO c33934FyO) {
        C24750yX.A0G(c33934FyO, 0);
        ECI.A1M(this.A03);
        this.A0N.remove(c33934FyO);
    }

    @Override // p000X.HR3
    public void Cu0(View view, C1CR c1cr, ThreadKey threadKey, ThreadSummary threadSummary, BroadcastFlowMnetItem broadcastFlowMnetItem, SendState sendState, User user, String str, boolean z) {
        TextShareIntentModel textShareIntentModel;
        C23061AwO c23061AwOA0U;
        String str2;
        ListenableFuture listenableFutureAu4 = this.A0H.Au4();
        if (!listenableFutureAu4.isDone()) {
            C18960nH.A0G(AbstractC165597oP.A00(137), "Error. Attempt to schedule message send with unset intent model.");
        } else if (AbstractC33345Fo0.A00(listenableFutureAu4, "validateMessageSend") == null) {
            C273418w.A0E(this.A0F).execute(new HB6(this));
            return;
        }
        BroadcastFlowIntentModel broadcastFlowIntentModelA00 = AbstractC33345Fo0.A00(listenableFutureAu4, "validateMessageSend");
        if (broadcastFlowIntentModelA00 instanceof MediaShareIntentModel) {
            ImmutableList immutableList = ((MediaShareIntentModel) broadcastFlowIntentModelA00).A03;
            if (!immutableList.isEmpty() && AbstractC93734aB.A0r(immutableList, 0).A0y != null) {
                String str3 = AbstractC93734aB.A0r(immutableList, 0).A0y;
                if (str3 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                if (C24750yX.A0W(AbstractC165597oP.A00(419), 1, str3)) {
                    Context context = this.A0G.getContext();
                    if (context != null) {
                        String str4 = AbstractC93734aB.A0r(immutableList, 0).A0y;
                        if (str4 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        String extensionFromMimeType = MimeTypeMap.getSingleton().getExtensionFromMimeType(str4);
                        Integer[] numArrA00 = C0RG.A00(25);
                        int length = numArrA00.length;
                        int i = 0;
                        while (true) {
                            if (i < length) {
                                switch (numArrA00[i].intValue()) {
                                    case 1:
                                        str2 = "z";
                                        break;
                                    case 2:
                                        str2 = "gz";
                                        break;
                                    case 3:
                                        str2 = "xz";
                                        break;
                                    case 4:
                                        str2 = "rar";
                                        break;
                                    case 5:
                                        str2 = "zipx";
                                        break;
                                    case 6:
                                        str2 = "ace";
                                        break;
                                    case 7:
                                        str2 = "arc";
                                        break;
                                    case 8:
                                        str2 = "zpaq";
                                        break;
                                    case 9:
                                        str2 = "quad";
                                        break;
                                    case 10:
                                        str2 = "balz";
                                        break;
                                    case 11:
                                        str2 = "cab";
                                        break;
                                    case 12:
                                        str2 = "arj";
                                        break;
                                    case 13:
                                        str2 = "lzh";
                                        break;
                                    case 14:
                                        str2 = "uue";
                                        break;
                                    case 15:
                                        str2 = "bz2";
                                        break;
                                    case 16:
                                        str2 = "bzip2";
                                        break;
                                    case 17:
                                        str2 = "jar";
                                        break;
                                    case 18:
                                        str2 = "iso";
                                        break;
                                    case 19:
                                        str2 = "tar";
                                        break;
                                    case 20:
                                        str2 = "exe";
                                        break;
                                    case 21:
                                        str2 = "apk";
                                        break;
                                    case 22:
                                        str2 = "lnk";
                                        break;
                                    case 23:
                                        str2 = "dmg";
                                        break;
                                    case 24:
                                        str2 = "pyc";
                                        break;
                                    default:
                                        str2 = "7z";
                                        break;
                                }
                                if (str2.equalsIgnoreCase(extensionFromMimeType)) {
                                    C273418w.A0G(this.A02);
                                    c23061AwOA0U = AbstractC22361AkM.A0U(context, this.A09);
                                    c23061AwOA0U.A0M(2132019780);
                                    c23061AwOA0U.A05(2132019779);
                                } else {
                                    i++;
                                }
                            } else {
                                if (AbstractC93734aB.A0r(immutableList, 0).A0s != null) {
                                    C273418w.A0G(this.A0B);
                                }
                                C34377GKq c34377GKq = (C34377GKq) C273418w.A0D(this.A04);
                                boolean zA19 = threadKey.A19();
                                if (c34377GKq.A00(zA19) != -1 && AbstractC93734aB.A0r(immutableList, 0).A07 >= ((C34377GKq) C273418w.A0D(this.A04)).A00(zA19) * 1048576) {
                                    C273418w.A0G(this.A02);
                                    c23061AwOA0U = AbstractC22361AkM.A0U(context, this.A09);
                                    c23061AwOA0U.A0M(2132022773);
                                    c23061AwOA0U.A0J(C18O.A0f(context, Long.valueOf(((C34377GKq) C273418w.A0D(this.A04)).A00(zA19)), 2132022772));
                                }
                            }
                        }
                        c23061AwOA0U.A09(null);
                        c23061AwOA0U.A0K(false);
                        c23061AwOA0U.A03();
                        return;
                    }
                    return;
                }
            }
        }
        if ((broadcastFlowIntentModelA00 instanceof TextShareIntentModel) && (textShareIntentModel = (TextShareIntentModel) broadcastFlowIntentModelA00) != null && textShareIntentModel.A02 != null) {
            C273418w.A0G(this.A0B);
        }
        if (broadcastFlowIntentModelA00 instanceof InviteLinkShareIntentModel) {
            GroupInviteLinkData groupInviteLinkData = ((InviteLinkShareIntentModel) broadcastFlowIntentModelA00).A00;
            AbstractC22357AkI.A0S(this.A08).A03(new CommunityMessagingLoggerModel(null, null, groupInviteLinkData.A07, groupInviteLinkData.A0D, null, AbstractC93734aB.A15(threadKey), AbstractC76793hO.A00(91), "community_invite_sheet", "send_community_invite", groupInviteLinkData.A0F, null, null));
        }
        Context context2 = this.A0G.getContext();
        FbUserSession fbUserSession = this.A01;
        C32850FdK c32850FdK = (C32850FdK) AbstractC29061Hl.A06(fbUserSession, 99987);
        if (context2 != null && broadcastFlowIntentModelA00 != null && c32850FdK.A00(broadcastFlowIntentModelA00)) {
            if (C18N.A1V(C1DO.A0A, C1CO.A08(), 36320876270273465L)) {
                C33963Fyw c33963Fyw = (C33963Fyw) AbstractC29061Hl.A04(context2, fbUserSession, 83157);
                C32941FfZ c32941FfZ = (C32941FfZ) C273418w.A0D(this.A07);
                c32941FfZ.A00(fbUserSession, broadcastFlowIntentModelA00);
                String str5 = c32941FfZ.A05;
                C24750yX.A0G(str5, 1);
                C25731CAv c25731CAv = c33963Fyw.A00;
                int iA00 = C33963Fyw.A00(str5);
                InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c25731CAv, 0);
                MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
                C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rA0P, new C28285DTf(iA00, 3, c25731CAv, mailboxFutureImplA04), false);
            }
        }
        GJE gje = this.A0L;
        InterfaceC36404HRe interfaceC36404HRe = this.A0I;
        interfaceC36404HRe.B0k();
        String str6 = interfaceC36404HRe.B0k().A0U;
        C24750yX.A0B(str6);
        boolean zA1T = C18O.A1T(str6.length());
        C24750yX.A0G(fbUserSession, 0);
        C33937FyR c33937FyR = gje.A0B;
        SendState sendState2 = SendState.CALL;
        if (c33937FyR.A00.A01(threadKey, sendState == sendState2 ? SendState.CANCEL : SendState.UNDO)) {
            if (view != null) {
                AbstractC272018e.A05(164159);
                FY5 fy5 = new FY5();
                fy5.A01 = view;
                fy5.A02 = sendState;
                Context contextA0B = AbstractC93734aB.A0B(view);
                fy5.A00 = contextA0B;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                gje.A0A = fy5;
                AbstractC49542Gf.A07(fy5.A01, contextA0B.getString(fy5.A02 == sendState2 ? 2132019626 : 2132032846));
            }
            UserKey userKeyA0R = ThreadKey.A0R(threadKey);
            if (c1cr == null && userKeyA0R != null && user == null) {
                AbstractC165617oR.A0L(gje.A09).A00(gje.A00, fbUserSession, userKeyA0R).A02(new C35091GkR(fbUserSession, threadKey, threadSummary, broadcastFlowIntentModelA00, broadcastFlowMnetItem, sendState, gje, str, z, zA1T));
            } else {
                GJE.A00(gje.A00, fbUserSession, c1cr, threadKey, threadSummary, broadcastFlowIntentModelA00, broadcastFlowMnetItem, sendState, gje, user, str, z, zA1T);
            }
        }
    }

    @Override // p000X.HR3
    public void DGU(ThreadKey threadKey) {
        C4XH c4xh;
        BroadcastFlowIntentModel broadcastFlowIntentModelA00 = AbstractC33345Fo0.A00(this.A0H.Au4(), "undoMessageSend");
        if (broadcastFlowIntentModelA00 instanceof SpeakeasyRoomShareIntentModel) {
            ((C185128nE) C273418w.A0D(this.A0D)).A04(A00((SpeakeasyRoomShareIntentModel) broadcastFlowIntentModelA00));
        }
        C33930FyJ c33930FyJ = (C33930FyJ) C273418w.A0D(this.A06);
        FbUserSession fbUserSession = this.A01;
        Context context = this.A0G.getContext();
        if (context == null) {
            throw AnonymousClass001.A0O();
        }
        C24750yX.A0G(fbUserSession, 0);
        if (GR4.A02(broadcastFlowIntentModelA00)) {
            if (broadcastFlowIntentModelA00 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            C32990Fgo c32990FgoA00 = GR4.A00(FON.A03, broadcastFlowIntentModelA00, null);
            Share share = ((FacebookStoryIntentModel) broadcastFlowIntentModelA00).A00;
            C32679FVv c32679FVvA00 = C34353GJo.A00(context, c33930FyJ, c32990FgoA00);
            String str = share.A0E;
            if (str == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), "fb_sharing_event");
            if (c62112rgA0A.isSampled()) {
                ImmutableList.Builder builder = ImmutableList.builder();
                ImmutableList.builder();
                C32990Fgo c32990Fgo = c32679FVvA00.A01;
                Context context2 = c32679FVvA00.A00;
                C44877L9r c44877L9r = (C44877L9r) AbstractC29061Hl.A04(context2, fbUserSession, 132867);
                builder.add((Object) c32990Fgo.A07);
                String str2 = c32990Fgo.A04;
                if (str2 == null) {
                    str2 = "";
                }
                AbstractC29061Hl.A04(context2, fbUserSession, 147587);
                C1C7.A02(null, fbUserSession, 148321);
                c62112rgA0A.A7f("event_type", "tap");
                c62112rgA0A.A7f("navigation_chain", str);
                c62112rgA0A.A7f("sharing_session_id", c32990Fgo.A05);
                c62112rgA0A.A5q(c32990Fgo.A01, "sharing_component_name");
                c62112rgA0A.A5q(c32990Fgo.A00, "shareable_entity_audience");
                c62112rgA0A.A7u("sharing_component_names_displayed", C1C4.A01(AbstractC93734aB.A0x()));
                c62112rgA0A.A7u("feed_tracking", builder.build());
                c62112rgA0A.A5N("is_link_sharing_url_used", null);
                c62112rgA0A.A7f("shareable_entity_fbid", str2);
                c62112rgA0A.A7f("receiver_account_fbid", null);
                c62112rgA0A.A6X("receiver_absolute_index", null);
                AbstractC93734aB.A1M(c62112rgA0A, "");
                c62112rgA0A.A5q(null, "sharing_component_variant");
                c62112rgA0A.A5q(null, "product_type");
                c62112rgA0A.A6X("receiver_count", null);
                c62112rgA0A.A7u("receiver_types", null);
                c62112rgA0A.A5q(null, "sharing_component_variant_id");
                c62112rgA0A.A7f("offplatform_package_name", null);
                c62112rgA0A.A5N("is_deselect", null);
                c62112rgA0A.A6X("off_platform_bounceback_start", null);
                c62112rgA0A.A6X("off_platform_bounceback_end", null);
                c62112rgA0A.A7f("downstream_share_session_id", null);
                c62112rgA0A.A7f("downstream_share_session_origin_uri", null);
                c62112rgA0A.A6X("downstream_share_session_start_time", null);
                c62112rgA0A.A6Z("downstream_share_navigation_events_count", c44877L9r.A01());
                c62112rgA0A.A5N("is_share_of_original_user_content", null);
                c62112rgA0A.A7f("creation_session_id", null);
                c62112rgA0A.A7f("creation_entry_point", null);
                c62112rgA0A.A7f("whatsapp_status_entrypoint_eligibility_state", null);
                c62112rgA0A.A7f("consumption_language_code", null);
                c62112rgA0A.Beo();
            }
        }
        GJE gje = this.A0L;
        if (!gje.A0B.A00.A01(threadKey, SendState.SEND) || (c4xh = (C4XH) gje.A04.get(threadKey)) == null) {
            return;
        }
        c4xh.cancel(true);
    }

    @Override // p000X.HR3
    public void DIZ(ThreadKey threadKey, SendState sendState, String str) {
        C24750yX.A0G(sendState, 1);
        InterfaceC36404HRe interfaceC36404HRe = this.A0I;
        SendButtonStates sendButtonStates = interfaceC36404HRe.B0k().A0I;
        G6B g6bB0n = interfaceC36404HRe.B0n();
        g6bB0n.A0I = SendButtonStates.A00(threadKey, sendButtonStates, sendState);
        HashMap mapA0w = AnonymousClass001.A0w();
        ImmutableMap immutableMap = this.A0I.B0k().A0Q;
        if (immutableMap != null) {
            mapA0w.putAll(immutableMap);
        }
        ImmutableMap.Builder builderA15 = ECF.A15();
        if (mapA0w.containsKey(threadKey) && sendState != SendState.CHECKED) {
            mapA0w.remove(threadKey);
        } else if (sendState == SendState.CHECKED) {
            mapA0w.put(threadKey, str);
        }
        builderA15.putAll(mapA0w);
        g6bB0n.A0Q = AbstractC93744aC.A0R(builderA15);
        InterfaceC36404HRe.A00(g6bB0n, interfaceC36404HRe);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.HR3
    public void DJ5(GsO gsO, GsP gsP) {
        if (gsO == null && gsP == 0) {
            return;
        }
        InterfaceC36404HRe interfaceC36404HRe = this.A0I;
        ImmutableList immutableList = interfaceC36404HRe.B0k().A0M;
        ImmutableList.Builder builder = ImmutableList.builder();
        if (immutableList != null) {
            builder.addAll(immutableList);
        }
        if (gsO == null) {
            gsO = gsP;
            if (gsP == 0) {
                throw AnonymousClass001.A0O();
            }
        }
        builder.add((Object) gsO);
        G6B g6bB0n = interfaceC36404HRe.B0n();
        g6bB0n.A0M = builder.build();
        InterfaceC36404HRe.A00(g6bB0n, interfaceC36404HRe);
    }
}
