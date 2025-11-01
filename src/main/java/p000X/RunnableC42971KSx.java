package p000X;

import android.content.res.Resources;
import android.os.Handler;
import android.view.animation.Interpolator;
import com.facebook.smartcapture.p109ui.view.FaceDirectionHintView;

/* renamed from: X.KSx, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC42971KSx implements Runnable {
    public static final String __redex_internal_original_name = "FaceDirectionHintView$startRightAnimation$1$1";
    public final /* synthetic */ FaceDirectionHintView A00;

    public RunnableC42971KSx(FaceDirectionHintView faceDirectionHintView) {
        this.A00 = faceDirectionHintView;
    }

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        FaceDirectionHintView faceDirectionHintView = this.A00;
        Interpolator interpolator = FaceDirectionHintView.A08;
        Handler handler = faceDirectionHintView.A07;
        handler.removeCallbacksAndMessages(null);
        FaceDirectionHintView.A03(EnumC39886IwV.A03, faceDirectionHintView);
        handler.postDelayed(new RunnableC42970KSw(faceDirectionHintView), 4500L);
    }
}
