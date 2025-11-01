package p000X;

import android.graphics.Outline;
import android.graphics.Path;
import android.view.View;
import android.view.ViewOutlineProvider;

/* renamed from: X.Hm3 */
/* loaded from: classes8.dex */
public final class C37262Hm3 extends ViewOutlineProvider {
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;

    public C37262Hm3(int i, int i2, int i3, int i4) {
        this.A02 = i;
        this.A03 = i2;
        this.A00 = i3;
        this.A01 = i4;
    }

    public static C37262Hm3 A00(InterfaceC881248q interfaceC881248q, long j) {
        int iA00 = C2H6.A00(AbstractC480329m.A01(interfaceC881248q), j);
        return new C37262Hm3(iA00, iA00, iA00, iA00);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C37262Hm3) {
                C37262Hm3 c37262Hm3 = (C37262Hm3) obj;
                if (this.A02 != c37262Hm3.A02 || this.A03 != c37262Hm3.A03 || this.A00 != c37262Hm3.A00 || this.A01 != c37262Hm3.A01) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // android.view.ViewOutlineProvider
    public void getOutline(View view, Outline outline) {
        int i;
        int i2;
        boolean zA0Q = C24750yX.A0Q(0, view, outline);
        int i3 = this.A02;
        int i4 = this.A03;
        if (i3 == i4 && i4 == (i = this.A00) && i == (i2 = this.A01)) {
            outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), i2);
            return;
        }
        Path pathA0W = AbstractC36435HSq.A0W();
        float fA04 = AbstractC36435HSq.A04(view);
        float fA05 = AbstractC36435HSq.A05(view);
        float[] fArr = new float[8];
        float f = i3;
        fArr[0] = f;
        fArr[zA0Q ? 1 : 0] = f;
        float f2 = i4;
        fArr[2] = f2;
        fArr[3] = f2;
        float f3 = this.A01;
        fArr[4] = f3;
        fArr[5] = f3;
        float f4 = this.A00;
        fArr[6] = f4;
        fArr[7] = f4;
        pathA0W.addRoundRect(0.0f, 0.0f, fA04, fA05, fArr, Path.Direction.CW);
        outline.setConvexPath(pathA0W);
    }

    public int hashCode() {
        return (((((this.A02 * 31) + this.A03) * 31) + this.A00) * 31) + this.A01;
    }

    public String toString() {
        return AbstractC10760Rg.A0z("RoundedCornerOutlineProvider(topLeftRadiusPx=", ", topRightRadiusPx=", ", bottomLeftRadiusPx=", ", bottomRightRadiusPx=", ')', this.A02, this.A03, this.A00, this.A01);
    }

    public C37262Hm3() {
        this(0, 0, 0, 0);
    }
}
