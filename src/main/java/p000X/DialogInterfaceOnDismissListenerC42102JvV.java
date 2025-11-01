package p000X;

import android.content.DialogInterface;
import com.airbnb.lottie.LottieAnimationView;

/* renamed from: X.JvV */
/* loaded from: classes8.dex */
public final class DialogInterfaceOnDismissListenerC42102JvV implements DialogInterface.OnDismissListener {

    /* renamed from: $t */
    public final int f2292$t;
    public final Object A00;

    public DialogInterfaceOnDismissListenerC42102JvV(Object obj, int i) {
        this.f2292$t = i;
        this.A00 = obj;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        switch (this.f2292$t) {
            case 0:
                C146306sM c146306sM = (C146306sM) this.A00;
                c146306sM.A00().A03();
                InterfaceC44541KyN interfaceC44541KyN = c146306sM.A01;
                if (interfaceC44541KyN != null) {
                    interfaceC44541KyN.BSV();
                    return;
                } else {
                    C24750yX.A0O("composerCallback");
                    throw C0RU.createAndThrow();
                }
            case 1:
                ((C6Y4) this.A00).A00 = null;
                return;
            case 2:
                LottieAnimationView lottieAnimationView = ((C146246sF) this.A00).A03;
                if (lottieAnimationView != null) {
                    lottieAnimationView.A02 = false;
                    lottieAnimationView.A08.A06();
                    return;
                }
                return;
            default:
                C6Hx c6Hx = (C6Hx) this.A00;
                C6Hx.A01(c6Hx);
                c6Hx.A04 = null;
                c6Hx.A05 = null;
                c6Hx.A07 = null;
                return;
        }
    }
}
