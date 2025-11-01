package p000X;

import android.widget.FrameLayout;
import androidx.core.widget.NestedScrollView;

/* renamed from: X.Dg3, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28742Dg3 implements Runnable {
    public static final String __redex_internal_original_name = "AiBotConversationStarterView$onSizeChanged$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ C23064AwU A01;

    public RunnableC28742Dg3(C23064AwU c23064AwU, int i) {
        this.A01 = c23064AwU;
        this.A00 = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C23064AwU c23064AwU = this.A01;
        int i = this.A00;
        float f = NestedScrollView.A0T;
        c23064AwU.A00.setLayoutParams(new FrameLayout.LayoutParams(-1, i));
        if (c23064AwU.A0D) {
            return;
        }
        C23064AwU.A00(c23064AwU);
        c23064AwU.A0D = true;
    }
}
