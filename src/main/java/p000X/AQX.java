package p000X;

import com.facebook.widget.FacebookProgressCircleView;
import java.util.concurrent.Future;

/* loaded from: classes5.dex */
public final class AQX implements Runnable {
    public static final String __redex_internal_original_name = "ThreadViewAnimatedPhotoUploadingProgressView$scheduleHideProgressCircleFuture$1";
    public final /* synthetic */ C197929Vo A00;

    public AQX(C197929Vo c197929Vo) {
        this.A00 = c197929Vo;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C197929Vo c197929Vo = this.A00;
        FacebookProgressCircleView facebookProgressCircleView = c197929Vo.A04;
        if (facebookProgressCircleView == null) {
            C24750yX.A0O("progressCircleView");
            throw C0RU.createAndThrow();
        }
        facebookProgressCircleView.setVisibility(8);
        Future future = c197929Vo.A05;
        if (future != null) {
            future.cancel(false);
            c197929Vo.A05 = null;
        }
    }
}
