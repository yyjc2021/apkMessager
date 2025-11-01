package p000X;

import android.view.View;
import android.view.ViewParent;

/* renamed from: X.KXx, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC43101KXx implements Runnable {
    public static final String __redex_internal_original_name = "StoryViewerFeedbackTooltipUtil$expandTouchTarget$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ View A02;
    public final /* synthetic */ ViewParent A03;

    public RunnableC43101KXx(View view, ViewParent viewParent, int i, int i2) {
        this.A03 = viewParent;
        this.A02 = view;
        this.A00 = i;
        this.A01 = i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        ViewParent viewParent = this.A03;
        C24750yX.A0K(viewParent, "null cannot be cast to non-null type android.view.View");
        ((View) viewParent).setTouchDelegate(AbstractC41118JcT.A01(this.A02, viewParent, this.A00, 12, this.A01, 12));
    }
}
