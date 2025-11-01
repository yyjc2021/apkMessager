package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.sharing.broadcastflow.intent.model.BroadcastFlowIntentModel;
import com.google.common.util.concurrent.SettableFuture;
import java.security.InvalidParameterException;
import java.util.concurrent.ExecutorService;

/* loaded from: classes7.dex */
public final class G53 {
    public C1Ae A00;
    public C273418w A01;
    public C32754Fav A02;
    public SettableFuture A03;
    public SettableFuture A04;
    public ExecutorService A05;
    public InterfaceC12750aj A06;

    public static final void A00(FbUserSession fbUserSession, G53 g53, BroadcastFlowIntentModel broadcastFlowIntentModel) {
        C3IP c3ip = (C3IP) g53.A06.get();
        c3ip.A04 = ((C32890FeA) C273418w.A0D(c3ip.A01)).A00(fbUserSession, broadcastFlowIntentModel);
        if (broadcastFlowIntentModel.isValid()) {
            g53.A04.set(broadcastFlowIntentModel);
        } else {
            g53.A04.setException(new InvalidParameterException("Intent model fields are invalid."));
        }
    }
}
