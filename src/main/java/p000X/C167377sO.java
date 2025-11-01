package p000X;

import android.content.Context;
import com.facebook.orca.R$dimen.C01882;

/* renamed from: X.7sO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C167377sO implements InterfaceC22279Aiz {
    public final float A00;
    public final float A01;
    public final boolean A02;
    public final float[][] A03;

    public C167377sO(Context context) {
        C24750yX.A0G(context, 1);
        float dimensionPixelSize = context.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19000a);
        float dimensionPixelSize2 = context.getResources().getDimensionPixelSize(2132344832);
        boolean z = false;
        if ((context.getApplicationInfo().flags & 4194304) != 0 && context.getResources().getConfiguration().getLayoutDirection() == 1) {
            z = true;
        }
        this.A02 = z;
        this.A01 = dimensionPixelSize;
        this.A00 = dimensionPixelSize2;
        this.A03 = new float[16][];
    }

    public float[] A00(int i) {
        if (i >= 16) {
            throw C18N.A0k();
        }
        float[][] fArr = this.A03;
        float[] fArr2 = fArr[i];
        if (fArr2 != null) {
            return fArr2;
        }
        float[] fArr3 = new float[8];
        int i2 = 0;
        int i3 = 0;
        do {
            fArr3[i3] = this.A00;
            i3++;
        } while (i3 < 8);
        for (int i4 = i; i4 > 0; i4 /= 2) {
            if (i4 % 2 == 1) {
                int i5 = i2 * 2;
                float f = this.A01;
                fArr3[i5] = f;
                fArr3[i5 + 1] = f;
            }
            i2++;
        }
        fArr[i] = fArr3;
        return fArr3;
    }

    @Override // p000X.InterfaceC22279Aiz
    public float[] Agk(C6ER c6er, boolean z) {
        C24750yX.A0G(c6er, 1);
        boolean z2 = z != this.A02;
        boolean z3 = c6er == C6ER.A02;
        boolean z4 = c6er == C6ER.A03;
        boolean z5 = c6er == C6ER.A04;
        int i = 15;
        if (z3 || z5) {
            i = 15 & (z2 ? -5 : -9);
        }
        if (z4 || z5) {
            i &= z2 ? -3 : -2;
        }
        return A00(i);
    }
}
