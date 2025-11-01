package p000X;

import android.view.View;
import android.view.ViewTreeObserver;

/* loaded from: classes8.dex */
public final class K15 implements ViewTreeObserver.OnScrollChangedListener {
    public final /* synthetic */ View A00;
    public final /* synthetic */ View A01;
    public final /* synthetic */ C41642Jky A02;

    public K15(View view, View view2, C41642Jky c41642Jky) {
        this.A02 = c41642Jky;
        this.A01 = view;
        this.A00 = view2;
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public void onScrollChanged() {
        C41642Jky.A00(this.A02.A0M, this.A01, this.A00);
    }
}
