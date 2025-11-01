package p000X;

import com.airbnb.lottie.LottieAnimationView;
import java.lang.ref.WeakReference;

/* loaded from: classes8.dex */
public final class K3B implements InterfaceC161917ht {
    public WeakReference A00;

    @Override // p000X.InterfaceC161917ht
    public /* bridge */ /* synthetic */ void onResult(Object obj) {
        LottieAnimationView lottieAnimationView = (LottieAnimationView) this.A00.get();
        if (lottieAnimationView != null) {
            int i = lottieAnimationView.A00;
            if (i != 0) {
                lottieAnimationView.setImageResource(i);
            }
            InterfaceC161917ht interfaceC161917ht = lottieAnimationView.A01;
            if (interfaceC161917ht == null) {
                interfaceC161917ht = LottieAnimationView.A0D;
            }
            interfaceC161917ht.onResult(obj);
        }
    }
}
