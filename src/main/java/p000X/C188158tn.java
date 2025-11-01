package p000X;

import android.view.View;

/* renamed from: X.8tn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C188158tn implements InterfaceC22177Ah5 {
    public final C273418w A00 = C273518x.A00(69200);
    public final int A01;
    public final int A02;

    public C188158tn(int i, int i2) {
        this.A02 = i;
        this.A01 = i2;
    }

    public static final C188358uM A00(C188158tn c188158tn, int i) {
        int i2 = c188158tn.A02;
        int i3 = c188158tn.A01;
        C0M4 c0m4 = c188158tn.A00.A00;
        C189158vg c189158vg = (C189158vg) c0m4.get();
        int iA01 = AnonymousClass001.A01((i2 > i3 ? c189158vg.A03 : c189158vg.A05).getValue());
        double d = iA01;
        int i4 = (int) (d * (i2 / i3));
        int iMin = Math.min(i, AnonymousClass001.A01(((C189158vg) c0m4.get()).A04.getValue()));
        if (i4 > iMin) {
            iA01 = (int) (d * (iMin / i4));
            i4 = iMin;
        } else if (i4 < 0) {
            iA01 = (int) (d * (0.0d / i4));
            i4 = 0;
        }
        return new C188358uM(iA01, i4);
    }

    @Override // p000X.InterfaceC22177Ah5
    public C188358uM BBp() {
        return A00(this, Integer.MAX_VALUE);
    }

    @Override // p000X.InterfaceC22177Ah5
    public void CDq(C44301x5 c44301x5, int i, int i2) {
        C188358uM c188358uMA00 = A00(this, View.MeasureSpec.getSize(i));
        AbstractC53732aN.A05(c44301x5, i, i2, c188358uMA00.A01, c188358uMA00.A00);
    }

    @Override // p000X.InterfaceC22177Ah5
    public float getAspectRatio() {
        int i = this.A01;
        if (i == 0) {
            return 0.0f;
        }
        return this.A02 / i;
    }
}
