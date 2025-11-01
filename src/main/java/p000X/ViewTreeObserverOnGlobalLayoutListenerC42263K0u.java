package p000X;

import android.view.ViewTreeObserver;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.composer.capturebutton.CaptureButton;
import java.lang.ref.WeakReference;
import redex.C$StoreFenceHelper;

/* renamed from: X.K0u, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class ViewTreeObserverOnGlobalLayoutListenerC42263K0u implements ViewTreeObserver.OnGlobalLayoutListener {
    public WeakReference A00;
    public boolean A01;

    public void A00() {
        CaptureButton captureButton;
        IZN izn = (IZN) this.A00.get();
        if (this.A01 || izn == null || (captureButton = izn.A0B) == null) {
            return;
        }
        captureButton.getViewTreeObserver().addOnGlobalLayoutListener(this);
        this.A01 = true;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        CaptureButton captureButton;
        IZN izn = (IZN) this.A00.get();
        if (izn == null || (captureButton = izn.A0B) == null) {
            return;
        }
        int visibility = captureButton.getVisibility();
        Number number = (Number) izn.A0B.getTag();
        if (number == null || visibility != number.intValue()) {
            izn.A0B.setVisibility(visibility);
            if (!izn.A0R(izn.A06(), KD2.A00(((AbstractC41979JtA) izn).A05))) {
                izn.A09();
                return;
            }
            izn.A0C();
            JQA jqa = izn.A09;
            CaptureButton captureButton2 = izn.A0B;
            JXU jxu = jqa.A00;
            C42041JuR c42041JuR = jxu.A0a;
            jxu.A0X.get();
            FbUserSession fbUserSession = jxu.A01;
            C18P.A1I(fbUserSession, captureButton2);
            C42562KCi c42562KCi = new C42562KCi();
            c42562KCi.A00 = fbUserSession;
            c42562KCi.A01 = captureButton2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            if (c42041JuR.A11 || !C42041JuR.A0N(c42041JuR)) {
                return;
            }
            C42041JuR.A0B(c42041JuR.A0a, c42041JuR);
            c42041JuR.A0V.A0X(c42041JuR.A0G, c42562KCi);
            c42041JuR.A11 = true;
            C42041JuR.A0D(c42041JuR);
        }
    }
}
