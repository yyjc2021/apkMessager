package p000X;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import java.util.BitSet;

/* renamed from: X.2Fh */
/* loaded from: classes2.dex */
public final class C49312Fh extends AbstractC88894Cm {
    public C41681s6 A00;
    public C49302Fg A01;
    public final BitSet A02;
    public final String[] A03;

    public C49312Fh(C41681s6 c41681s6, C49302Fg c49302Fg, int i) {
        super(c49302Fg, c41681s6, 0, i);
        this.A03 = new String[]{"drawable"};
        BitSet bitSet = new BitSet(1);
        this.A02 = bitSet;
        this.A01 = c49302Fg;
        this.A00 = c41681s6;
        bitSet.clear();
    }

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2O */
    public C49302Fg A2N() {
        AbstractC88894Cm.A05(this.A02, this.A03, 1);
        if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
            A0D();
        }
        return this.A01;
    }

    public void A2P() {
        this.A01.A02 = true;
    }

    public final void A2Q() {
        A2T(ImageView.ScaleType.FIT_CENTER);
    }

    public void A2R(int i) {
        this.A01.A00 = super.A02.A0A(i);
        this.A02.set(0);
    }

    public void A2S(Drawable drawable) {
        this.A01.A00 = drawable;
        this.A02.set(0);
    }

    public void A2T(ImageView.ScaleType scaleType) {
        this.A01.A01 = scaleType;
    }
}
