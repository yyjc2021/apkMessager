package p000X;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.view.ViewPropertyAnimator;
import com.facebook.smartcapture.logging.SelfieCaptureLogger;
import com.facebook.smartcapture.logging.SelfieCaptureLoggerActivity;
import com.facebook.smartcapture.p109ui.view.ArrowHintView;
import com.facebook.smartcapture.p109ui.view.FaceCaptureProgressView;

/* renamed from: X.Ieq */
/* loaded from: classes8.dex */
public abstract class AbstractC39018Ieq extends AbstractC39022Ieu {
    public static final String __redex_internal_original_name = "SelfieCaptureOverlayFragment";
    public SelfieCaptureLogger A00;

    /* JADX WARN: Removed duplicated region for block: B:45:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A00(Integer num) {
        String str;
        float f;
        ObjectAnimator objectAnimator;
        ArrowHintView arrowHintView;
        ViewPropertyAnimator viewPropertyAnimatorAlpha;
        ViewPropertyAnimator duration;
        C39024Iew c39024Iew = (C39024Iew) this;
        if (num != c39024Iew.A0D) {
            c39024Iew.A0D = num;
            FaceCaptureProgressView faceCaptureProgressView = c39024Iew.A0A;
            if (faceCaptureProgressView != null) {
                faceCaptureProgressView.A03();
                C39024Iew.A02(c39024Iew.A07, c39024Iew, num);
                Integer num2 = C0RG.A0Y;
                FaceCaptureProgressView faceCaptureProgressView2 = c39024Iew.A0A;
                if (num == num2) {
                    if (faceCaptureProgressView2 != null) {
                        f = 1.0f;
                        objectAnimator = faceCaptureProgressView2.A01;
                        if (objectAnimator != null) {
                            objectAnimator.cancel();
                        }
                        ObjectAnimator duration2 = ObjectAnimator.ofFloat(faceCaptureProgressView2, (Property<FaceCaptureProgressView, Float>) FaceCaptureProgressView.A0J, AbstractC36436HSr.A1a(f, 1)).setDuration(250L);
                        C36896Hf6.A00(duration2, faceCaptureProgressView2, 23);
                        C0ID.A00(duration2);
                        faceCaptureProgressView2.A01 = duration2;
                        arrowHintView = c39024Iew.A09;
                        if (arrowHintView == null) {
                            ViewPropertyAnimator viewPropertyAnimatorAnimate = arrowHintView.animate();
                            if (viewPropertyAnimatorAnimate == null || (viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate.alpha(f)) == null || (duration = viewPropertyAnimatorAlpha.setDuration(250L)) == null) {
                                return;
                            }
                            duration.start();
                            return;
                        }
                        str = "arrowHintView";
                    }
                    str = "captureProgressView";
                } else {
                    if (faceCaptureProgressView2 != null) {
                        f = 0.0f;
                        objectAnimator = faceCaptureProgressView2.A01;
                        if (objectAnimator != null) {
                        }
                        ObjectAnimator duration22 = ObjectAnimator.ofFloat(faceCaptureProgressView2, (Property<FaceCaptureProgressView, Float>) FaceCaptureProgressView.A0J, AbstractC36436HSr.A1a(f, 1)).setDuration(250L);
                        C36896Hf6.A00(duration22, faceCaptureProgressView2, 23);
                        C0ID.A00(duration22);
                        faceCaptureProgressView2.A01 = duration22;
                        arrowHintView = c39024Iew.A09;
                        if (arrowHintView == null) {
                        }
                    }
                    str = "captureProgressView";
                }
            } else {
                str = "captureProgressView";
            }
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.AbstractC39022Ieu, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        C24750yX.A0G(context, 0);
        super.onAttach(context);
        if (context instanceof SelfieCaptureLoggerActivity) {
            this.A00 = ((SelfieCaptureLoggerActivity) context).getLogger();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(1549287516);
        super.onDestroy();
        this.A00 = null;
        C0DX.A08(1400291696, iA02);
    }
}
