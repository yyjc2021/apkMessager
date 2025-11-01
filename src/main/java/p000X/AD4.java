package p000X;

import android.net.Uri;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;

/* loaded from: classes5.dex */
public final class AD4 implements InterfaceC22267Ain {
    public Uri A00;
    public Integer A01;
    public final long A02;
    public final C207979u1 A03;
    public final C0K4 A04;

    public AD4(C207979u1 c207979u1) {
        C24750yX.A0G(c207979u1, 1);
        this.A03 = c207979u1;
        this.A02 = c207979u1.A03;
        this.A01 = C0RG.A00;
        this.A04 = C187138rF.A00(C0RG.A0C, this, 3);
    }

    public void A00(InterfaceC22108Afq interfaceC22108Afq, Executor executor) {
        ListenableFuture listenableFutureA00;
        C24750yX.A0G(executor, 0);
        Uri uri = this.A00;
        Uri uri2 = Uri.EMPTY;
        if ((C24750yX.areEqual(uri, uri2) ? C0RG.A0C : this.A01) == C0RG.A00) {
            C207979u1 c207979u1 = this.A03;
            int i = c207979u1.A01;
            if (i <= 0) {
                listenableFutureA00 = C1E6.A09(uri2);
                C24750yX.A0F(listenableFutureA00);
            } else {
                listenableFutureA00 = C21053A0f.A00(c207979u1.A05, AbstractC10760Rg.A0K(c207979u1.A03, ".png"), i);
            }
            C1E6.A0E(new C90X(interfaceC22108Afq, this, 7), listenableFutureA00, executor);
        }
    }
}
