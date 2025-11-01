package p000X;

import android.os.Build;
import android.text.Layout;
import java.util.concurrent.Callable;

/* loaded from: classes11.dex */
public final class Txg implements Callable {
    public final /* synthetic */ SMC A00;

    public Txg(SMC smc) {
        this.A00 = smc;
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Object call() {
        Layout layout = this.A00.A00.A09;
        if (layout == null || Build.VERSION.SDK_INT < 29 || layout.getPaint().getShadowLayerRadius() == 0.0f) {
            return null;
        }
        return Integer.valueOf(layout.getPaint().getShadowLayerColor());
    }
}
