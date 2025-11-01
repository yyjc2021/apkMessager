package p000X;

import com.google.common.collect.ImmutableList;

/* renamed from: X.5mB */
/* loaded from: classes4.dex */
public abstract class AbstractC120545mB {
    /* JADX WARN: Multi-variable type inference failed */
    public static final int A00(ImmutableList immutableList, ImmutableList immutableList2, int i) {
        int iMax = (int) Math.max(immutableList.size(), immutableList2.size());
        int i2 = 0;
        int i3 = 0;
        while (i2 <= i && i2 < iMax) {
            C2SJ c2sj = immutableList.size() > i2 ? (C2SJ) immutableList.get(i2) : null;
            C2SJ c2sj2 = immutableList2.size() > i2 ? (C2SJ) immutableList2.get(i2) : null;
            if ((c2sj == null) != (c2sj2 == null) || (c2sj != null && c2sj2 != null && !C52022Sg.A01(c2sj, c2sj2))) {
                i3++;
            }
            i2++;
        }
        return i3;
    }
}
