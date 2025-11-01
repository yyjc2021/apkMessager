package p000X;

import android.graphics.drawable.Drawable;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;

/* renamed from: X.3lw */
/* loaded from: classes3.dex */
public final class C79083lw extends AbstractC88894Cm {
    public C41681s6 A00;
    public C79073lv A01;
    public final BitSet A02;
    public final String[] A03;

    public C79083lw(C41681s6 c41681s6, C79073lv c79073lv) {
        super(c79073lv, c41681s6, 0, 0);
        this.A03 = new String[]{"accessibilityLabel", "colorScheme", "icon"};
        BitSet bitSet = new BitSet(3);
        this.A02 = bitSet;
        this.A01 = c79073lv;
        this.A00 = c41681s6;
        bitSet.clear();
    }

    public C79073lv A2O() {
        AbstractC88894Cm.A05(this.A02, this.A03, 3);
        if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
            A0D();
        }
        return this.A01;
    }

    public void A2P(float f) {
        this.A01.A01 = super.A02.A01(f);
    }

    public void A2Q(int i) {
        this.A01.A07 = super.A02.A0C(i);
        this.A02.set(0);
    }

    public void A2R(int i) {
        this.A01.A02 = super.A02.A0A(i);
        this.A02.set(2);
    }

    public void A2S(Drawable drawable) {
        this.A01.A02 = drawable;
        this.A02.set(2);
    }

    public void A2T(MigColorScheme migColorScheme) {
        this.A01.A06 = migColorScheme;
        this.A02.set(1);
    }

    public void A2U(String str) {
        this.A01.A07 = str;
        this.A02.set(0);
    }

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2V */
    public void A2M(boolean z) {
        super.A2M(z);
        this.A01.A08 = z;
    }
}
