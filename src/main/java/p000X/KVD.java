package p000X;

import android.widget.ImageView;
import com.facebook.smartcapture.p109ui.view.ArrowHintView;
import java.lang.ref.WeakReference;

/* loaded from: classes8.dex */
public final class KVD implements Runnable {
    public static final String __redex_internal_original_name = "DefaultSelfieCaptureOverlayFragment$onStepExit$stateChangeArrowAnimator$1";
    public final /* synthetic */ Runnable A00;
    public final /* synthetic */ WeakReference A01;

    public KVD(Runnable runnable, WeakReference weakReference) {
        this.A00 = runnable;
        this.A01 = weakReference;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A00.run();
        ArrowHintView arrowHintView = (ArrowHintView) this.A01.get();
        if (arrowHintView != null) {
            arrowHintView.A00 = arrowHintView.A04;
            ImageView imageView = arrowHintView.A02;
            String str = "checkView";
            if (imageView != null) {
                imageView.setVisibility(8);
                ImageView imageView2 = arrowHintView.A02;
                if (imageView2 != null) {
                    imageView2.setAlpha(0.0f);
                    ImageView imageView3 = arrowHintView.A01;
                    if (imageView3 != null) {
                        imageView3.setAlpha(1.0f);
                        return;
                    }
                    str = "arrow";
                }
            }
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        }
    }
}
