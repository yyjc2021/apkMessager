package p000X;

import android.content.Context;
import com.facebook.gif.AnimatedImagePlayButtonView;

/* loaded from: classes8.dex */
public final class K5I implements InterfaceC76143eZ {

    /* renamed from: $t */
    public final int f2365$t;
    public final Object A00;

    public K5I(Object obj, int i) {
        this.f2365$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC76143eZ
    public void onAfterDialtoneStateChanged(boolean z, Context context) {
        if (this.f2365$t == 0) {
            AnimatedImagePlayButtonView animatedImagePlayButtonView = (AnimatedImagePlayButtonView) this.A00;
            animatedImagePlayButtonView.A0U(animatedImagePlayButtonView.A08);
        } else {
            C41681s6 c41681s6 = (C41681s6) this.A00;
            if (c41681s6.A02 != null) {
                c41681s6.A0S(AbstractC22359AkK.A0N(), "updateState:CoverImagePluginVitoComponent.updateDialtoneState");
            }
        }
    }

    @Override // p000X.InterfaceC76143eZ
    public void onBeforeDialtoneStateChanged(boolean z) {
    }
}
