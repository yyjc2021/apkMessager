package p000X;

import android.os.Handler;
import android.view.View;
import android.view.animation.Interpolator;
import com.facebook.orca.R;
import com.facebook.proxygen.LigerSamplePolicy;
import com.facebook.smartcapture.view.HelpButton;

/* renamed from: X.KSs, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC42966KSs implements Runnable {
    public static final String __redex_internal_original_name = "DefaultSelfieCaptureOverlayFragment$onCameraInit$1";
    public final /* synthetic */ C39024Iew A00;

    public RunnableC42966KSs(C39024Iew c39024Iew) {
        this.A00 = c39024Iew;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        C39024Iew c39024Iew = this.A00;
        Interpolator interpolator = C39024Iew.A0N;
        HelpButton helpButton = c39024Iew.A0C;
        if (helpButton == null) {
            str = "helpButton";
        } else {
            Handler handler = helpButton.A04;
            Runnable runnable = helpButton.A05;
            handler.removeCallbacks(runnable);
            handler.postDelayed(runnable, LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT);
            View view = c39024Iew.A00;
            if (view != null) {
                View viewA0M = AbstractC36436HSr.A0M(view, R.id._name_removed__res_0x7f0b1195);
                AbstractC165627oS.A0I(viewA0M).setDuration(300L).setListener(new C36896Hf6(viewA0M, 20));
                return;
            }
            str = "rootView";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
