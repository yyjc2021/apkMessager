package p000X;

import android.view.View;
import android.widget.AbsListView;

/* loaded from: classes8.dex */
public final class K1G implements AbsListView.OnScrollListener {
    public final /* synthetic */ View A00;
    public final /* synthetic */ View A01;
    public final /* synthetic */ C41642Jky A02;

    public K1G(View view, View view2, C41642Jky c41642Jky) {
        this.A02 = c41642Jky;
        this.A01 = view;
        this.A00 = view2;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView absListView, int i, int i2, int i3) {
        C41642Jky.A00(absListView, this.A01, this.A00);
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView absListView, int i) {
    }
}
