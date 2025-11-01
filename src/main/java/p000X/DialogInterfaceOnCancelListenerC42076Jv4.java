package p000X;

import android.content.DialogInterface;
import com.airbnb.lottie.LottieAnimationView;

/* renamed from: X.Jv4 */
/* loaded from: classes8.dex */
public final class DialogInterfaceOnCancelListenerC42076Jv4 implements DialogInterface.OnCancelListener {

    /* renamed from: $t */
    public final int f2282$t;
    public final Object A00;

    public DialogInterfaceOnCancelListenerC42076Jv4(Object obj, int i) {
        this.f2282$t = i;
        this.A00 = obj;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        switch (this.f2282$t) {
            case 0:
                C145066pr c145066pr = ((C185018n1) this.A00).A03;
                if (c145066pr != null) {
                    C145056pq c145056pq = c145066pr.A00;
                    c145056pq.A02 = true;
                    c145056pq.A03 = false;
                    break;
                }
                break;
            case 1:
                ((CwM) this.A00).A00();
                break;
            case 2:
                LottieAnimationView lottieAnimationView = ((C146246sF) this.A00).A03;
                if (lottieAnimationView != null) {
                    lottieAnimationView.A02 = false;
                    lottieAnimationView.A08.A06();
                    break;
                }
                break;
            default:
                C6Hx c6Hx = (C6Hx) this.A00;
                C6Hx.A01(c6Hx);
                c6Hx.A04 = null;
                c6Hx.A05 = null;
                c6Hx.A07 = null;
                break;
        }
    }
}
