package p000X;

import android.content.Context;
import android.widget.EdgeEffect;
import com.facebook.privacy.e2ee.KeyPairVersion;

/* loaded from: classes11.dex */
public final class TNH {
    public int A00;
    public long A01;
    public Context A02;
    public EdgeEffect A03;
    public EdgeEffect A04;
    public EdgeEffect A05;
    public EdgeEffect A06;
    public EdgeEffect A07;
    public EdgeEffect A08;
    public EdgeEffect A09;
    public EdgeEffect A0A;

    public static final EdgeEffect A00(TNH tnh, EnumC56735STs enumC56735STs) {
        int i;
        long j;
        EdgeEffect edgeEffectA02 = TV2.A02(tnh.A02);
        edgeEffectA02.setColor(tnh.A00);
        long j2 = tnh.A01;
        if (j2 != 0) {
            if (enumC56735STs == EnumC56735STs.A03) {
                i = (int) (j2 >> 32);
                j = j2 & KeyPairVersion.UINT32MAX;
            } else {
                i = (int) (KeyPairVersion.UINT32MAX & j2);
                j = j2 >> 32;
            }
            edgeEffectA02.setSize(i, (int) j);
        }
        return edgeEffectA02;
    }

    public static final boolean A01(EdgeEffect edgeEffect) {
        if (edgeEffect == null) {
            return false;
        }
        return !(TV2.A00(edgeEffect) == 0.0f);
    }

    public final EdgeEffect A02() {
        EdgeEffect edgeEffect = this.A03;
        if (edgeEffect != null) {
            return edgeEffect;
        }
        EdgeEffect edgeEffectA00 = A00(this, EnumC56735STs.A03);
        this.A03 = edgeEffectA00;
        return edgeEffectA00;
    }

    public final EdgeEffect A03() {
        EdgeEffect edgeEffect = this.A05;
        if (edgeEffect != null) {
            return edgeEffect;
        }
        EdgeEffect edgeEffectA00 = A00(this, EnumC56735STs.A02);
        this.A05 = edgeEffectA00;
        return edgeEffectA00;
    }

    public final EdgeEffect A04() {
        EdgeEffect edgeEffect = this.A07;
        if (edgeEffect != null) {
            return edgeEffect;
        }
        EdgeEffect edgeEffectA00 = A00(this, EnumC56735STs.A02);
        this.A07 = edgeEffectA00;
        return edgeEffectA00;
    }

    public final EdgeEffect A05() {
        EdgeEffect edgeEffect = this.A09;
        if (edgeEffect != null) {
            return edgeEffect;
        }
        EdgeEffect edgeEffectA00 = A00(this, EnumC56735STs.A03);
        this.A09 = edgeEffectA00;
        return edgeEffectA00;
    }
}
