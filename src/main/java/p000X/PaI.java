package p000X;

import android.graphics.PointF;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes10.dex */
public final class PaI extends PaN {
    public static final Set A03;
    public float A00;
    public float A01;
    public float A02;

    static {
        HashSet hashSetA0x = AnonymousClass001.A0x();
        A03 = hashSetA0x;
        AnonymousClass001.A1J(hashSetA0x, 2);
    }

    @Override // p000X.PaO, p000X.QQ6
    public boolean A04(int i) {
        return Math.abs(this.A02) >= this.A00 && super.A04(i);
    }

    @Override // p000X.PaN
    public void A09() {
        super.A09();
        float f = this.A01;
        if (f == 0.0f) {
            ((PaN) this).A00 = 0.0f;
            ((PaN) this).A01 = 0.0f;
        }
        float f2 = ((PaN) this).A00;
        float f3 = ((PaN) this).A01;
        PointF pointF = ((PaO) this).A01;
        float fAbs = Math.abs((float) (((r2 * f3) + (r12 * f2)) / (Math.pow(pointF.x, 2.0d) + Math.pow(pointF.y, 2.0d))));
        if (f < 0.0f) {
            fAbs = -fAbs;
        }
        ((InterfaceC55887Rri) this.A06).onRotateEnd(this, f2, f3, fAbs);
    }
}
