package p000X;

import android.os.Handler;
import android.widget.AbsListView;
import android.widget.PopupWindow;

/* loaded from: classes8.dex */
public final class K1D implements AbsListView.OnScrollListener {
    public final /* synthetic */ K24 A00;

    public K1D(K24 k24) {
        this.A00 = k24;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView absListView, int i, int i2, int i3) {
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView absListView, int i) {
        if (i == 1) {
            K24 k24 = this.A00;
            PopupWindow popupWindow = k24.A09;
            if (popupWindow.getInputMethodMode() == 2 || popupWindow.getContentView() == null) {
                return;
            }
            Handler handler = k24.A0I;
            KQS kqs = k24.A0K;
            handler.removeCallbacks(kqs);
            kqs.run();
        }
    }
}
