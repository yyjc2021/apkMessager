package p000X;

import android.graphics.Bitmap;
import android.view.PixelCopy;

/* renamed from: X.QxB, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class PixelCopyOnPixelCopyFinishedListenerC54149QxB implements PixelCopy.OnPixelCopyFinishedListener {

    /* renamed from: $t */
    public final int f3139$t;
    public final Object A00;
    public final Object A01;

    public PixelCopyOnPixelCopyFinishedListenerC54149QxB(Bitmap bitmap, R2P r2p, int i) {
        this.f3139$t = i;
        if (1 - i != 0) {
            this.A00 = bitmap;
            this.A01 = r2p;
        } else {
            this.A00 = bitmap;
            this.A01 = r2p;
        }
    }

    @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
    public final void onPixelCopyFinished(int i) {
        switch (this.f3139$t) {
            case 0:
                if (i != 0) {
                    ((C0BN) this.A01).element = true;
                    ((Bitmap) this.A00).recycle();
                    break;
                }
                break;
            case 1:
                Bitmap bitmap = (Bitmap) this.A00;
                R2P r2p = (R2P) this.A01;
                if (i != 0) {
                    bitmap.eraseColor(-12303292);
                }
                r2p.A01(bitmap, null);
                break;
            case 2:
                if (i != 0) {
                    ((Bitmap) this.A00).eraseColor(-12303292);
                }
                ((R2P) this.A01).A01((Bitmap) this.A00, null);
                break;
            default:
                Bitmap bitmap2 = (Bitmap) this.A00;
                QQJ qqj = (QQJ) this.A01;
                if (i != 0) {
                    bitmap2.eraseColor(-12303292);
                }
                qqj.A04(bitmap2);
                break;
        }
    }

    public PixelCopyOnPixelCopyFinishedListenerC54149QxB(Object obj, Object obj2, int i) {
        this.f3139$t = i;
        this.A00 = obj;
        this.A01 = obj2;
    }
}
