package p000X;

import android.view.View;
import com.facebook.messaging.rtc.incall.activity.InCallActivity;

/* renamed from: X.OBi, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class RunnableC50070OBi implements Runnable {
    public static final String __redex_internal_original_name = "InCallActivity$onPictureInPictureModeChanged$1";
    public final /* synthetic */ View A00;
    public final /* synthetic */ InCallActivity A01;

    public RunnableC50070OBi(View view, InCallActivity inCallActivity) {
        this.A00 = view;
        this.A01 = inCallActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view = this.A00;
        if (view.isAttachedToWindow()) {
            this.A01.getWindowManager().updateViewLayout(view, view.getLayoutParams());
        }
    }
}
