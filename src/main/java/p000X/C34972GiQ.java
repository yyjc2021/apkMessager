package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.sharing.broadcastflow.logging.BroadcastFlowMnetItem;

/* renamed from: X.GiQ, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34972GiQ implements HMV {
    public FbUserSession A00;
    public C273418w A01;

    @Override // p000X.HMV
    public void DLp(C34075G3l c34075G3l) throws NumberFormatException {
        BroadcastFlowMnetItem broadcastFlowMnetItem = (BroadcastFlowMnetItem) c34075G3l.A04;
        if (broadcastFlowMnetItem != null) {
            ((C34359GJu) C273418w.A0D(this.A01)).A01(this.A00, broadcastFlowMnetItem);
        }
    }
}
