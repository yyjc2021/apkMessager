package p000X;

import java.util.List;

/* renamed from: X.Smx, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC57419Smx {
    public static final int A00(List list, int i) {
        int size = list.size() - 1;
        int i2 = 0;
        while (i2 <= size) {
            int i3 = (i2 + size) >>> 1;
            C57323SlM c57323SlM = (C57323SlM) list.get(i3);
            if (c57323SlM.A05 > i) {
                size = i3 - 1;
            } else {
                if (c57323SlM.A03 > i) {
                    return i3;
                }
                i2 = i3 + 1;
            }
        }
        return -(i2 + 1);
    }
}
