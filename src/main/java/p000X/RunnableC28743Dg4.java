package p000X;

import android.widget.FrameLayout;

/* renamed from: X.Dg4, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28743Dg4 implements Runnable {
    public static final String __redex_internal_original_name = "AiBotNullStateView$updateContainerHeight$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ C23065AwW A01;

    public RunnableC28743Dg4(C23065AwW c23065AwW, int i) {
        this.A01 = c23065AwW;
        this.A00 = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A01.A05.setLayoutParams(new FrameLayout.LayoutParams(-1, this.A00));
    }
}
