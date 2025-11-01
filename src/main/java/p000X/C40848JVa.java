package p000X;

import android.view.Window;
import androidx.fragment.app.FragmentActivity;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.montage.composer.capturebutton.CaptureButton;

/* renamed from: X.JVa, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C40848JVa {
    public final /* synthetic */ C41793Jng A00;

    public C40848JVa(C41793Jng c41793Jng) {
        this.A00 = c41793Jng;
    }

    public void A00() {
        JND jnd;
        Window window;
        JNE jne = this.A00.A0U;
        if (jne == null || (jnd = jne.A00.A01) == null) {
            return;
        }
        IYw iYw = jnd.A00;
        if (((AbstractC37789HxV) iYw).A02 != null) {
            FragmentActivity activity = iYw.getActivity();
            if (activity != null && (window = activity.getWindow()) != null) {
                window.clearFlags(128);
            }
            C41976Jt4 c41976Jt4 = ((AbstractC37789HxV) iYw).A02;
            if (c41976Jt4 != null) {
                C42349K4c c42349K4c = c41976Jt4.A00;
                CallerContext callerContext = C42349K4c.A1j;
                C7Sr c7Sr = c42349K4c.A1L.A0B;
                c7Sr.A0F = false;
                c7Sr.A0B.D6B(C0RG.A00);
                C42349K4c.A0P(c7Sr.A09.A00);
                IZN izn = c42349K4c.A18.A03;
                if (izn != null) {
                    IZN.A00(((AbstractC41979JtA) izn).A04, izn.A01, izn);
                    CaptureButton captureButton = izn.A0B;
                    if (captureButton == null || !captureButton.A06()) {
                        return;
                    }
                    AbstractC36439HSu.A19(captureButton);
                    CaptureButton.A02(captureButton);
                }
            }
        }
    }
}
