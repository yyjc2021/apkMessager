package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.util.concurrent.ListenableFuture;

/* loaded from: classes7.dex */
public final class HFG implements Runnable {
    public static final String __redex_internal_original_name = "SenderTileRendererConfigKt$resolveThreadKeyAndStartRtcCall$1$1$1";
    public final /* synthetic */ long A00;
    public final /* synthetic */ Context A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ C125125um A03;
    public final /* synthetic */ ListenableFuture A04;
    public final /* synthetic */ boolean A05;

    public HFG(Context context, FbUserSession fbUserSession, C125125um c125125um, ListenableFuture listenableFuture, long j, boolean z) {
        this.A04 = listenableFuture;
        this.A03 = c125125um;
        this.A01 = context;
        this.A02 = fbUserSession;
        this.A00 = j;
        this.A05 = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A03.A05(this.A01, this.A02, (ThreadKey) this.A04.get(), "sender_tile", this.A00, this.A05);
    }
}
