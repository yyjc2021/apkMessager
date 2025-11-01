package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.sharing.broadcastflow.intent.model.BroadcastFlowIntentModel;
import com.facebook.messaging.sharing.broadcastflow.logging.BroadcastFlowMnetItem;
import com.facebook.messaging.sharing.broadcastflow.model.SendState;
import com.facebook.user.model.User;

/* renamed from: X.GkR */
/* loaded from: classes7.dex */
public final class C35091GkR implements InterfaceC75793dd {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ ThreadKey A01;
    public final /* synthetic */ ThreadSummary A02;
    public final /* synthetic */ BroadcastFlowIntentModel A03;
    public final /* synthetic */ BroadcastFlowMnetItem A04;
    public final /* synthetic */ SendState A05;
    public final /* synthetic */ GJE A06;
    public final /* synthetic */ String A07;
    public final /* synthetic */ boolean A08;
    public final /* synthetic */ boolean A09;

    public C35091GkR(FbUserSession fbUserSession, ThreadKey threadKey, ThreadSummary threadSummary, BroadcastFlowIntentModel broadcastFlowIntentModel, BroadcastFlowMnetItem broadcastFlowMnetItem, SendState sendState, GJE gje, String str, boolean z, boolean z2) {
        this.A06 = gje;
        this.A01 = threadKey;
        this.A05 = sendState;
        this.A07 = str;
        this.A09 = z;
        this.A04 = broadcastFlowMnetItem;
        this.A03 = broadcastFlowIntentModel;
        this.A02 = threadSummary;
        this.A08 = z2;
        this.A00 = fbUserSession;
    }

    @Override // p000X.InterfaceC75793dd
    public final void CQL(User user) {
        GJE gje = this.A06;
        Context context = gje.A00;
        ThreadKey threadKey = this.A01;
        SendState sendState = this.A05;
        String str = this.A07;
        boolean z = this.A09;
        BroadcastFlowMnetItem broadcastFlowMnetItem = this.A04;
        C1CR c1cr = user != null ? user.A0X : null;
        GJE.A00(context, this.A00, c1cr, threadKey, this.A02, this.A03, broadcastFlowMnetItem, sendState, gje, user, str, z, this.A08);
    }
}
