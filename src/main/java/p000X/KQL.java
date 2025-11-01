package p000X;

import androidx.appcompat.widget.ActionBarOverlayLayout;

/* loaded from: classes8.dex */
public final class KQL implements Runnable {
    public static final String __redex_internal_original_name = "ActionBarOverlayLayout$2";
    public final /* synthetic */ ActionBarOverlayLayout A00;

    public KQL(ActionBarOverlayLayout actionBarOverlayLayout) {
        this.A00 = actionBarOverlayLayout;
    }

    @Override // java.lang.Runnable
    public void run() {
        ActionBarOverlayLayout actionBarOverlayLayout = this.A00;
        actionBarOverlayLayout.A02();
        actionBarOverlayLayout.A02 = actionBarOverlayLayout.A04.animate().translationY(0.0f).setListener(actionBarOverlayLayout.A0I);
    }
}
