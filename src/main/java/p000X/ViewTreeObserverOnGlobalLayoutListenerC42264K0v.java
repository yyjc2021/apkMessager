package p000X;

import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.K0v, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class ViewTreeObserverOnGlobalLayoutListenerC42264K0v implements ViewTreeObserver.OnGlobalLayoutListener {
    public FbUserSession A00;
    public final /* synthetic */ C40287J8i A01;

    public ViewTreeObserverOnGlobalLayoutListenerC42264K0v(FbUserSession fbUserSession, C40287J8i c40287J8i) {
        this.A01 = c40287J8i;
        this.A00 = fbUserSession;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        C40287J8i c40287J8i = this.A01;
        GridLayoutManager gridLayoutManager = c40287J8i.A01;
        if (gridLayoutManager == null || gridLayoutManager.A1r() == -1) {
            return;
        }
        c40287J8i.A01(this.A00);
        RecyclerView recyclerView = c40287J8i.A02;
        if (recyclerView == null || recyclerView.getViewTreeObserver() == null) {
            return;
        }
        AbstractC36436HSr.A1B(recyclerView, this);
    }
}
