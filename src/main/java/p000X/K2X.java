package p000X;

import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;

/* loaded from: classes8.dex */
public final class K2X implements C0VH {
    public int A00;
    public boolean A01 = false;
    public final /* synthetic */ ActionBarContextView A02;

    public K2X(ActionBarContextView actionBarContextView) {
        this.A02 = actionBarContextView;
    }

    @Override // p000X.C0VH
    public void onAnimationCancel(View view) {
        this.A01 = true;
    }

    @Override // p000X.C0VH
    public void onAnimationEnd(View view) {
        if (this.A01) {
            return;
        }
        ActionBarContextView actionBarContextView = this.A02;
        actionBarContextView.A05 = null;
        super/*android.view.View*/.setVisibility(this.A00);
    }

    @Override // p000X.C0VH
    public void onAnimationStart(View view) {
        super/*android.view.View*/.setVisibility(0);
        this.A01 = false;
    }
}
