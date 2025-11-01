package p000X;

import android.content.res.Resources;

/* renamed from: X.HWu, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC36517HWu {
    public static C36518HWv A00(Resources resources, HXE hxe, int i, int i2) {
        int iA03 = C0CS.A03(resources, hxe.A03);
        int iA032 = C0CS.A03(resources, hxe.A04);
        C0CS.A03(resources, hxe.A05);
        C0CS.A03(resources, hxe.A02);
        int iA033 = C0CS.A03(resources, hxe.A08);
        int iA034 = i2 - C0CS.A03(resources, hxe.A01);
        int iMax = Math.max(1, i / iA033);
        int i3 = hxe.A06;
        if (iMax > i3) {
            iMax = Math.max(i3, iMax - 2);
        }
        int iA07 = iA034 / iA033;
        if (iA07 <= 0) {
            iA07 = AbstractC36435HSq.A07(iA034 / iA033);
        }
        float f = iA07;
        float f2 = hxe.A07;
        if (f > f2) {
            f = f2;
        }
        float fCeil = ((float) Math.ceil(f * 4.0d)) / 4.0f;
        double d = fCeil;
        if (Math.floor(d) == d) {
            fCeil += 0.25f;
        }
        float fMax = Math.max(fCeil, hxe.A00);
        int i4 = i / iMax;
        if (i4 > iA033) {
            int i5 = i4 - iA033;
            int i6 = i5 / 2;
            iA03 += (i5 % 2) + i6;
            iA032 += i6;
        } else {
            i4 = iA033;
        }
        int i7 = (int) (iA034 / fMax);
        if (i7 > iA033) {
            iA033 = i7;
        }
        return new C36518HWv(iMax, iA03, iA032, i4, iA033);
    }
}
