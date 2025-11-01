package p000X;

import android.widget.AbsListView;

/* loaded from: classes8.dex */
public final class K1E implements AbsListView.OnScrollListener {
    public AbsListView.OnScrollListener A00;
    public final C0SJ A01 = new C0SJ(0);

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView absListView, int i, int i2, int i3) {
        C02M.A05("BetterViewOnScrollListener.onScroll", 1050069699);
        try {
            AbsListView.OnScrollListener onScrollListener = this.A00;
            if (onScrollListener != null) {
                onScrollListener.onScroll(absListView, i, i2, i3);
            }
            C0SJ c0sj = this.A01;
            int size = c0sj.size();
            for (int i4 = 0; i4 < size; i4++) {
                ((AbsListView.OnScrollListener) c0sj.A04(i4)).onScroll(absListView, i, i2, i3);
            }
            C02M.A00(204373056);
        } catch (Throwable th) {
            C02M.A00(1945458128);
            throw th;
        }
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView absListView, int i) {
        AbsListView.OnScrollListener onScrollListener = this.A00;
        if (onScrollListener != null) {
            onScrollListener.onScrollStateChanged(absListView, i);
        }
        C0SJ c0sj = this.A01;
        int size = c0sj.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((AbsListView.OnScrollListener) c0sj.A04(i2)).onScrollStateChanged(absListView, i);
        }
    }
}
