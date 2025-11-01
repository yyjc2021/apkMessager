package p000X;

import android.content.Context;
import com.facebook.inject.FbInjector;

/* renamed from: X.6DU, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6DU {
    public final Context A00;

    public C6DU() {
        this.A00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
    }

    public final int A00(EnumC1283562n enumC1283562n) {
        float f = enumC1283562n.config.sizeEndValue;
        if (f <= 0.0f) {
            return 0;
        }
        float f2 = EnumC1283662o.A04.sizeEndValue;
        return (int) (((((f - f2) / (EnumC1283662o.A02.sizeEndValue - f2)) * (EnumC1283662o.A03.sizeEndValue - f2)) + f2) * this.A00.getResources().getDimensionPixelSize(2132344944));
    }

    public final EnumC1283562n A01(int i) {
        float f = EnumC1283662o.A04.sizeEndValue;
        float dimensionPixelSize = ((((i / this.A00.getResources().getDimensionPixelSize(2132344944)) - f) / (EnumC1283662o.A03.sizeEndValue - f)) * (EnumC1283662o.A02.sizeEndValue - f)) + f;
        for (EnumC1283562n enumC1283562n : EnumC1283562n.values()) {
            if (dimensionPixelSize <= enumC1283562n.config.sizeEndValue) {
                return enumC1283562n;
            }
        }
        return EnumC1283562n.A02;
    }
}
