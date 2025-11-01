package p000X;

import android.view.ViewGroup;

/* renamed from: X.KTl, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC42985KTl implements Runnable {
    public static final String __redex_internal_original_name = "ReboundViewPagerAccessibilityDelegate$onRequestSendAccessibilityEvent$1";
    public final /* synthetic */ ViewGroup A00;

    public RunnableC42985KTl(ViewGroup viewGroup) {
        this.A00 = viewGroup;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ViewGroup viewGroup = this.A00;
        viewGroup.announceForAccessibility(viewGroup.getResources().getString(2132030060));
    }
}
