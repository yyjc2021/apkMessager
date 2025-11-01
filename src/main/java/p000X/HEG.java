package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.sharing.broadcastflow.intent.model.BroadcastFlowIntentModel;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;

/* loaded from: classes7.dex */
public final class HEG implements Runnable {
    public static final String __redex_internal_original_name = "BroadcastFlowPreviewLoader$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C32829Fcw A01;
    public final /* synthetic */ ListenableFuture A02;

    public HEG(FbUserSession fbUserSession, C32829Fcw c32829Fcw, ListenableFuture listenableFuture) {
        this.A02 = listenableFuture;
        this.A01 = c32829Fcw;
        this.A00 = fbUserSession;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SettableFuture settableFuture;
        C34320GIa c34320GIa;
        BroadcastFlowIntentModel broadcastFlowIntentModel;
        Exception e = null;
        try {
            broadcastFlowIntentModel = (BroadcastFlowIntentModel) this.A02.get();
        } catch (Exception e2) {
            e = e2;
        }
        if (broadcastFlowIntentModel != null) {
            C32829Fcw c32829Fcw = this.A01;
            if (((GE0) C273418w.A0D(c32829Fcw.A07)).A03(broadcastFlowIntentModel)) {
                C4GG c4ggA0e = C18N.A0e(c32829Fcw.A0G);
                while (c4ggA0e.hasNext()) {
                    HPS hps = (HPS) c4ggA0e.next();
                    if (C24750yX.areEqual(hps.BH7(), broadcastFlowIntentModel.getClass())) {
                        settableFuture = c32829Fcw.A0H;
                        c34320GIa = hps.Bdp(broadcastFlowIntentModel);
                    }
                }
                return;
            }
            settableFuture = c32829Fcw.A0H;
            c34320GIa = new C34320GIa(null);
        } else {
            settableFuture = this.A01.A0H;
            c34320GIa = new C34320GIa(C0RG.A01, e);
        }
        settableFuture.set(c34320GIa);
    }
}
