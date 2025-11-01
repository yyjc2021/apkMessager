package p000X;

import android.text.Layout;
import java.util.concurrent.Callable;

/* renamed from: X.Txh, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class CallableC59789Txh implements Callable {
    public final /* synthetic */ SMU A00;

    public CallableC59789Txh(SMU smu) {
        this.A00 = smu;
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Object call() {
        Layout layout = this.A00.A00.A0B;
        if (layout.getPaint().getShadowLayerRadius() != 0.0f) {
            return Integer.valueOf(layout.getPaint().getShadowLayerColor());
        }
        return null;
    }
}
