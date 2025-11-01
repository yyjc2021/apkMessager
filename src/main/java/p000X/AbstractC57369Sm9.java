package p000X;

import androidx.compose.p002ui.unit.Constraints;

/* renamed from: X.Sm9, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC57369Sm9 {
    public static final long A00(float f, int i, long j, boolean z) {
        int iA01 = ((z || i == 2 || i == 4 || i == 5) && Constraints.A06(j)) ? Constraints.A01(j) : Integer.MAX_VALUE;
        int iA03 = Constraints.A03(j);
        if (iA03 != iA01) {
            iA01 = AbstractC066207a.A02(AbstractC56225RyY.A03(f), iA03, iA01);
        }
        return THp.A01(0, iA01, 0, Constraints.A00(j));
    }
}
