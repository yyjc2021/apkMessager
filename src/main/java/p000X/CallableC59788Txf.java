package p000X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.os.Build;
import android.text.Layout;
import java.util.List;
import java.util.concurrent.Callable;

/* renamed from: X.Txf, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class CallableC59788Txf implements Callable {
    public final /* synthetic */ SMC A00;

    public CallableC59788Txf(SMC smc) {
        this.A00 = smc;
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Object call() {
        SMC smc = this.A00;
        C2KV c2kv = smc.A00;
        Layout layout = c2kv.A09;
        if (layout != null && Build.VERSION.SDK_INT >= 29) {
            List listA0q = smc.A0q();
            int color = layout.getPaint().getColor();
            float fA05 = AbstractC36438HSt.A05(((NMM) ((NMM) smc)).A00.getContext());
            if (Color.alpha(color) != 255 || layout.getPaint().getShadowLayerRadius() != 0.0f || c2kv.A01 != 0.0f || fA05 < 2.0f || !listA0q.isEmpty()) {
                int shadowLayerColor = layout.getPaint().getShadowLayerColor();
                float shadowLayerDx = layout.getPaint().getShadowLayerDx();
                float shadowLayerDy = layout.getPaint().getShadowLayerDy();
                float shadowLayerRadius = layout.getPaint().getShadowLayerRadius();
                layout.getPaint().clearShadowLayer();
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(layout.getWidth(), layout.getHeight(), Bitmap.Config.ARGB_8888);
                layout.draw(new Canvas(bitmapCreateBitmap));
                layout.getPaint().setShadowLayer(shadowLayerRadius, shadowLayerDx, shadowLayerDy, shadowLayerColor);
                return bitmapCreateBitmap;
            }
        }
        return null;
    }
}
