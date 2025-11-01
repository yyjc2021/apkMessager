package p000X;

import android.graphics.Bitmap;
import com.google.common.util.concurrent.SettableFuture;

/* loaded from: classes8.dex */
public final class KDO implements InterfaceC44449Kwr {

    /* renamed from: $t */
    public final int f2395$t;
    public final Object A00;

    public KDO(SettableFuture settableFuture, int i) {
        this.f2395$t = i;
        this.A00 = settableFuture;
    }

    @Override // p000X.InterfaceC44449Kwr
    public void Bru() {
        ((AbstractC62992t9) this.A00).set(null);
    }

    @Override // p000X.InterfaceC44449Kwr
    public void Bw2(C2D2 c2d2) {
        try {
            if (this.f2395$t != 0) {
                C24750yX.A0G(c2d2, 0);
                C4LQ c4lq = (C4LQ) c2d2.A09();
                if (c4lq instanceof C2D5) {
                    Bitmap bitmap = ((C2D5) c4lq).A04;
                    C24750yX.A0C(bitmap);
                    Bitmap.Config config = bitmap.getConfig();
                    C24750yX.A0F(config);
                    ((SettableFuture) this.A00).set(bitmap.copy(config, bitmap.isMutable()));
                }
            } else {
                C24750yX.A0G(c2d2, 0);
                C4LQ c4lq2 = (C4LQ) c2d2.A09();
                if (c4lq2 instanceof C2D5) {
                    Bitmap bitmap2 = ((C2D5) c4lq2).A04;
                    C24750yX.A0C(bitmap2);
                    Bitmap.Config config2 = bitmap2.getConfig();
                    if (config2 == null) {
                        config2 = Bitmap.Config.ARGB_8888;
                    }
                    Bitmap bitmapCopy = bitmap2.copy(config2, bitmap2.isMutable());
                    int iMin = Math.min(bitmapCopy.getWidth(), bitmapCopy.getHeight());
                    int iMax = Math.max((bitmapCopy.getWidth() / 2) - (bitmapCopy.getHeight() / 2), 0);
                    int iMax2 = Math.max((bitmapCopy.getHeight() / 2) - (bitmapCopy.getWidth() / 2), 0);
                    AbstractC11090Sv.A00(bitmapCopy);
                    ((SettableFuture) this.A00).set(Bitmap.createBitmap(bitmapCopy, iMax, iMax2, iMin, iMin));
                }
            }
        } finally {
            c2d2.close();
        }
    }
}
