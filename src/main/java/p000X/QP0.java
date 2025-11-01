package p000X;

import android.graphics.Bitmap;

/* loaded from: classes10.dex */
public final class QP0 {
    public final /* synthetic */ C54352R1z A00;

    public QP0(C54352R1z c54352R1z) {
        this.A00 = c54352R1z;
    }

    public void A00(Bitmap bitmap) {
        C54352R1z c54352R1z = this.A00;
        if (c54352R1z.A0J) {
            return;
        }
        if (c54352R1z.A01 == 0) {
            C54352R1z.A00(bitmap, c54352R1z, null, 0, false, true);
        } else {
            c54352R1z.A0F.execute(new RQ4(bitmap, c54352R1z));
        }
    }

    public void A01(C51784P2p c51784P2p) {
        C54352R1z c54352R1z = this.A00;
        if (c54352R1z.A0J) {
            return;
        }
        if (c54352R1z.A01 == 0) {
            C54352R1z.A00(null, c54352R1z, c51784P2p, 1, false, true);
        } else {
            C54352R1z.A03(c54352R1z, c51784P2p);
        }
    }
}
