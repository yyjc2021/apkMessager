package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.widget.listview.BetterListView;

/* loaded from: classes8.dex */
public final class KVQ implements Runnable {
    public static final String __redex_internal_original_name = "BetterListView$init$2";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ BetterListView A01;

    public KVQ(FbUserSession fbUserSession, BetterListView betterListView) {
        this.A01 = betterListView;
        this.A00 = fbUserSession;
    }

    @Override // java.lang.Runnable
    public final void run() {
        BetterListView betterListView = this.A01;
        C0Js c0Js = betterListView.A04;
        if (c0Js != null) {
            long jNow = c0Js.now();
            if (betterListView.A01 != 0) {
                long j = betterListView.A02 + 3000;
                if (jNow >= j) {
                    betterListView.A01 = 0;
                    ((C27951Br) C273418w.A0D(betterListView.A0G)).A01(betterListView);
                } else {
                    betterListView.postDelayed(betterListView.A07, j - jNow);
                }
            }
        }
    }
}
