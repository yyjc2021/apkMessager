package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.share.Share;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.sharing.broadcastflow.intent.model.BroadcastFlowIntentModel;
import com.facebook.messaging.sharing.broadcastflow.intent.model.FacebookStoryIntentModel;
import com.facebook.messaging.sharing.broadcastflow.logging.BroadcastFlowMnetItem;
import com.facebook.messaging.sharing.broadcastflow.model.SendState;
import com.facebook.user.model.User;
import java.util.concurrent.TimeUnit;

/* loaded from: classes7.dex */
public final class GJE {
    public Context A00;
    public FbUserSession A01;
    public C51192Og A02;
    public C51192Og A03;
    public C51192Og A04;
    public C51192Og A05;
    public C51192Og A06;
    public C51192Og A07;
    public C273418w A08;
    public C273418w A09;
    public FY5 A0A;
    public C33937FyR A0B;
    public AnonymousClass451 A0C;

    public static final void A00(Context context, FbUserSession fbUserSession, C1CR c1cr, ThreadKey threadKey, ThreadSummary threadSummary, BroadcastFlowIntentModel broadcastFlowIntentModel, BroadcastFlowMnetItem broadcastFlowMnetItem, SendState sendState, GJE gje, User user, String str, boolean z, boolean z2) {
        C32679FVv c32679FVvA00;
        String str2;
        InterfaceScheduledFutureC90124Ik interfaceScheduledFutureC90124IkSchedule = gje.A0C.schedule(new RunnableC36110HFa(fbUserSession, c1cr, threadKey, threadSummary, broadcastFlowMnetItem, sendState, gje, user, str, z), TimeUnit.MILLISECONDS, 3000L);
        C24750yX.A0K(interfaceScheduledFutureC90124IkSchedule, "null cannot be cast to non-null type com.facebook.common.executors.DelayedListenableScheduledFuture<*>");
        gje.A04.put(threadKey, interfaceScheduledFutureC90124IkSchedule);
        gje.A05.put(threadKey, str);
        gje.A03.put(threadKey, broadcastFlowMnetItem);
        gje.A02.put(threadKey, c1cr);
        gje.A06.put(threadKey, threadSummary);
        gje.A07.put(threadKey, user);
        C33930FyJ c33930FyJ = (C33930FyJ) C273418w.A0D(gje.A08);
        C24750yX.A0G(context, 1);
        if (GR4.A02(broadcastFlowIntentModel)) {
            if (broadcastFlowIntentModel == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            C32990Fgo c32990FgoA00 = GR4.A00(FON.A01, broadcastFlowIntentModel, Boolean.valueOf(z2));
            Share share = ((FacebookStoryIntentModel) broadcastFlowIntentModel).A00;
            c32679FVvA00 = C34353GJo.A00(context, c33930FyJ, c32990FgoA00);
            str2 = share.A0E;
            if (str2 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
        } else {
            if (!C18N.A1X(C1CO.A08(), 36317397358293450L) || !GR4.A03(broadcastFlowIntentModel)) {
                return;
            }
            c32679FVvA00 = C34353GJo.A00(context, c33930FyJ, GR4.A01(FON.A01, Boolean.valueOf(z2)));
            str2 = "";
        }
        String str3 = 4 - C0RG.A0u.intValue() != 0 ? "share_as_message_attempt" : "share_as_message_successful";
        C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), "fb_sharing_send");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f("event_type", str3);
            c62112rgA0A.A7f("navigation_chain", str2);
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
    }

    public static final void A01(C1CR c1cr, ThreadKey threadKey, ThreadSummary threadSummary, BroadcastFlowMnetItem broadcastFlowMnetItem, GJE gje, User user, String str) {
        C272118f.A01(68201);
        SendState sendState = C18N.A1X(C1CO.A0B(gje.A01, 0), 36323002279349968L) ? SendState.OPEN : SendState.SENT;
        C33937FyR c33937FyR = gje.A0B;
        C24750yX.A0G(threadKey, 0);
        C35496GtL c35496GtL = c33937FyR.A00;
        if (c35496GtL.A01(threadKey, sendState)) {
            FY5 fy5 = gje.A0A;
            if (fy5 != null) {
                AbstractC49542Gf.A07(fy5.A01, fy5.A00.getString(fy5.A02 == SendState.CALL ? 2132019729 : 2132034823));
            }
            c35496GtL.A0J.CvG(c1cr, threadKey, threadSummary, broadcastFlowMnetItem, user, str);
        }
    }
}
