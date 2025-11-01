package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.sharing.broadcastflow.logging.BroadcastFlowMnetItem;
import com.facebook.messaging.sharing.broadcastflow.model.SendState;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;

/* renamed from: X.HFa, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class RunnableC36110HFa implements Runnable {
    public static final String __redex_internal_original_name = "SendButtonStateScheduler$scheduleMessageSend$delayedSendFuture$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C1CR A01;
    public final /* synthetic */ ThreadKey A02;
    public final /* synthetic */ ThreadSummary A03;
    public final /* synthetic */ BroadcastFlowMnetItem A04;
    public final /* synthetic */ SendState A05;
    public final /* synthetic */ GJE A06;
    public final /* synthetic */ User A07;
    public final /* synthetic */ String A08;
    public final /* synthetic */ boolean A09;

    public RunnableC36110HFa(FbUserSession fbUserSession, C1CR c1cr, ThreadKey threadKey, ThreadSummary threadSummary, BroadcastFlowMnetItem broadcastFlowMnetItem, SendState sendState, GJE gje, User user, String str, boolean z) {
        this.A05 = sendState;
        this.A06 = gje;
        this.A02 = threadKey;
        this.A08 = str;
        this.A04 = broadcastFlowMnetItem;
        this.A01 = c1cr;
        this.A03 = threadSummary;
        this.A07 = user;
        this.A09 = z;
        this.A00 = fbUserSession;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.A05 == SendState.SEND) {
            GJE gje = this.A06;
            GJE.A01(this.A01, this.A02, this.A03, this.A04, gje, this.A07, this.A08);
            return;
        }
        GJE gje2 = this.A06;
        ThreadKey threadKey = this.A02;
        String str = this.A08;
        BroadcastFlowMnetItem broadcastFlowMnetItem = this.A04;
        C1CR c1cr = this.A01;
        boolean z = this.A09;
        FbUserSession fbUserSession = this.A00;
        C33937FyR c33937FyR = gje2.A0B;
        SendState sendState = SendState.CALLED;
        C35496GtL c35496GtL = c33937FyR.A00;
        if (c35496GtL.A01(threadKey, sendState)) {
            FY5 fy5 = gje2.A0A;
            if (fy5 != null) {
                AbstractC49542Gf.A07(fy5.A01, fy5.A00.getString(fy5.A02 == SendState.CALL ? 2132019729 : 2132034823));
            }
            Context context = gje2.A00;
            C8JM c8jm = (C8JM) AbstractC29061Hl.A04(context, fbUserSession, 68187);
            String strA0g = C18O.A0g(threadKey);
            if (!C8JM.A0B(c8jm)) {
                C56332fO c56332fOA00 = C8JM.A00(c8jm, "rooms_ring_and_add_people_tap");
                if (c56332fOA00 != null) {
                    c56332fOA00.A0C("links_surface", "incall_invitation_broadcast_flow");
                    c56332fOA00.A0D("targeted_user_ids", ImmutableList.m411of((Object) strA0g));
                    c56332fOA00.Beo();
                }
                C78343kV.A03.A05("VideoChatLinksAnalyticsLogger", AbstractC165597oP.A00(318), "rooms_ring_and_add_people_tap", "incall_invitation_broadcast_flow", strA0g);
            }
            ((C8BY) AbstractC29061Hl.A04(c35496GtL.A00, c35496GtL.A01, 66419)).A0l(strA0g);
            c35496GtL.A01(threadKey, sendState);
            if (((C40611px) AbstractC29061Hl.A04(context, fbUserSession, 66479)).A0F() && z) {
                c35496GtL.A0J.CvG(c1cr, threadKey, null, broadcastFlowMnetItem, null, str);
            }
        }
    }
}
