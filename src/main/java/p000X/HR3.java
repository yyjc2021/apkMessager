package p000X;

import android.view.View;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.sharing.broadcastflow.logging.BroadcastFlowMnetItem;
import com.facebook.messaging.sharing.broadcastflow.model.SendState;
import com.facebook.user.model.User;

/* loaded from: classes7.dex */
public interface HR3 {
    void AEF(ThreadKey threadKey);

    void CgC(ThreadKey threadKey, User user);

    void CpY(C33934FyO c33934FyO);

    void Cu0(View view, C1CR c1cr, ThreadKey threadKey, ThreadSummary threadSummary, BroadcastFlowMnetItem broadcastFlowMnetItem, SendState sendState, User user, String str, boolean z);

    void DGU(ThreadKey threadKey);

    void DIZ(ThreadKey threadKey, SendState sendState, String str);

    void DJ5(GsO gsO, GsP gsP);
}
