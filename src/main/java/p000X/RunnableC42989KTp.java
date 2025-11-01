package p000X;

import android.widget.FrameLayout;

/* renamed from: X.KTp, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC42989KTp implements Runnable {
    public static final String __redex_internal_original_name = "ThreadPreviewView$fadeInIntroVideo$2";
    public final /* synthetic */ C37307Hn3 A00;

    public RunnableC42989KTp(C37307Hn3 c37307Hn3) {
        this.A00 = c37307Hn3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FrameLayout frameLayout = this.A00.A01;
        frameLayout.setVisibility(0);
        frameLayout.setAlpha(1.0f);
    }
}
