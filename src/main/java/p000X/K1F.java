package p000X;

import android.widget.AbsListView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.widget.listview.BetterListView;

/* loaded from: classes8.dex */
public final class K1F implements AbsListView.OnScrollListener {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ BetterListView A01;

    public K1F(FbUserSession fbUserSession, BetterListView betterListView) {
        this.A01 = betterListView;
        this.A00 = fbUserSession;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView absListView, int i, int i2, int i3) {
        C24750yX.A0G(absListView, 0);
        BetterListView betterListView = this.A01;
        C0Js c0Js = betterListView.A04;
        if (c0Js != null) {
            betterListView.A02 = c0Js.now();
        }
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView absListView, int i) {
        BetterListView betterListView = this.A01;
        if (i != betterListView.A01) {
            betterListView.A01 = i;
            C27951Br c27951Br = (C27951Br) C273418w.A0D(betterListView.A0G);
            if (i == 0) {
                c27951Br.A01(betterListView);
            } else {
                c27951Br.A02(betterListView, C0RG.A0j);
                betterListView.postDelayed(betterListView.A07, 3000L);
            }
        }
    }
}
