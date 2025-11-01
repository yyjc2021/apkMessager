package p000X;

import com.airbnb.lottie.LottieAnimationView;
import java.lang.ref.WeakReference;

/* loaded from: classes8.dex */
public final class K3C implements InterfaceC161917ht {
    public WeakReference A00;

    @Override // p000X.InterfaceC161917ht
    public /* bridge */ /* synthetic */ void onResult(Object obj) {
        C111875Me c111875Me = (C111875Me) obj;
        LottieAnimationView lottieAnimationView = (LottieAnimationView) this.A00.get();
        if (lottieAnimationView != null) {
            lottieAnimationView.A08(c111875Me);
        }
    }
}
