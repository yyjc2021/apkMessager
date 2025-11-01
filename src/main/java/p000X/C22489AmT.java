package p000X;

import android.content.Context;

/* renamed from: X.AmT */
/* loaded from: classes6.dex */
public final class C22489AmT {
    public final C273418w A00 = C273518x.A00(67301);

    public final double A00(Context context, int i, int i2) {
        float f = i / C18O.A08(context).density;
        context.getResources();
        return ((f - 32.0f) - ((6.0d * 2.0d) * (i2 - 1))) / i2;
    }

    public final int A01(int i) {
        return i < AbstractC22360AkL.A04(this.A00.A00) ? 2 : 6;
    }

    public final int A02(Context context, int i) {
        int iA01 = A01(i);
        C0M4 c0m4 = this.A00.A00;
        return ((int) (AbstractC22360AkL.A04(c0m4) / (C0CS.A00(context, (float) A00(context, AbstractC22360AkL.A03(c0m4), iA01)) / 0.75d))) * iA01;
    }
}
