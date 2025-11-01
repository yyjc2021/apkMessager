package p000X;

import android.view.View;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.sharing.broadcastflow.logging.BroadcastFlowMnetItem;
import com.facebook.messaging.sharing.broadcastflow.model.SendState;
import com.facebook.user.model.User;

/* loaded from: classes7.dex */
public final class GwF implements S2B {
    public final /* synthetic */ C1CR A00;
    public final /* synthetic */ ThreadKey A01;
    public final /* synthetic */ ThreadSummary A02;
    public final /* synthetic */ BroadcastFlowMnetItem A03;
    public final /* synthetic */ SendState A04;
    public final /* synthetic */ HR3 A05;
    public final /* synthetic */ User A06;
    public final /* synthetic */ String A07;

    public GwF(C1CR c1cr, ThreadKey threadKey, ThreadSummary threadSummary, BroadcastFlowMnetItem broadcastFlowMnetItem, SendState sendState, HR3 hr3, User user, String str) {
        this.A05 = hr3;
        this.A01 = threadKey;
        this.A04 = sendState;
        this.A07 = str;
        this.A03 = broadcastFlowMnetItem;
        this.A00 = c1cr;
        this.A02 = threadSummary;
        this.A06 = user;
    }

    @Override // p000X.S2B
    public final void onClick(View view) {
        G4D g4d = (G4D) C272118f.A01(99797);
        g4d.A01++;
        C273418w.A0C(g4d.A04).markerPoint(908402127, g4d.A00, "send_click");
        this.A05.Cu0(view, this.A00, this.A01, this.A02, this.A03, this.A04, this.A06, this.A07, true);
    }
}
