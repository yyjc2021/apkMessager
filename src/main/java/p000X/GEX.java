package p000X;

import com.google.common.base.Objects;

/* loaded from: classes7.dex */
public abstract class GEX {
    public static Integer A00(String str) {
        for (Integer num : C0RG.A00(2)) {
            if (Objects.equal(A01(num), str)) {
                return num;
            }
        }
        return C0RG.A00;
    }

    public static String A01(Integer num) {
        return 1 - num.intValue() != 0 ? "DEFAULT" : "OPEN_GRAPH";
    }
}
