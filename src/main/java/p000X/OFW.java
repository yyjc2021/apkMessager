package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.google.common.util.concurrent.ListenableFuture;

/* loaded from: classes9.dex */
public final class OFW implements Runnable {
    public static final String __redex_internal_original_name = "GameInfoFetcher$loadGame$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C45I A01;
    public final /* synthetic */ C48377N0v A02;
    public final /* synthetic */ ListenableFuture A03;
    public final /* synthetic */ boolean A04;

    public OFW(FbUserSession fbUserSession, C45I c45i, C48377N0v c48377N0v, ListenableFuture listenableFuture, boolean z) {
        this.A02 = c48377N0v;
        this.A03 = listenableFuture;
        this.A01 = c45i;
        this.A04 = z;
        this.A00 = fbUserSession;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C48377N0v c48377N0v = this.A02;
        ECH.A0d(c48377N0v.A05).A04(this.A01, this.A03, "quicksilver_game_info_query");
        if (this.A04) {
            c48377N0v.A01.get();
        }
    }
}
