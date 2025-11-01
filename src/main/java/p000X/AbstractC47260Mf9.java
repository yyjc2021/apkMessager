package p000X;

import java.util.Collections;
import java.util.List;

/* renamed from: X.Mf9, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47260Mf9 {
    public static int A00(int i, int i2, List list) {
        if (list.size() % i2 == 0) {
            Collections.sort(list);
            int iFloor = (int) Math.floor((list.indexOf(Integer.valueOf(i)) * 1.0d) / i2);
            if (iFloor < list.size() / i2) {
                return iFloor;
            }
        }
        return -1;
    }
}
