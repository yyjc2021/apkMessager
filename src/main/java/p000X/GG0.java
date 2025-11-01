package p000X;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

/* loaded from: classes7.dex */
public abstract class GG0 {
    public static int A00(List list, float f) {
        if (f <= 0.0f) {
            throw AnonymousClass001.A0L("pageSize must be a positive number greater than 0");
        }
        if (list == null || list.isEmpty()) {
            return 1;
        }
        return (int) Math.ceil(list.size() / f);
    }

    public static List A01(List list, int i, int i2) {
        if (i2 <= 0) {
            throw AnonymousClass001.A0L("pageSize must be a positive number greater than 0");
        }
        if (i < 0) {
            throw AnonymousClass001.A0L("pageNumber must be greater than or equal to 0");
        }
        if (!list.isEmpty()) {
            int i3 = i * i2;
            int iMin = Math.min(i2, list.size() - i3);
            if (iMin > 0) {
                return (List) list.stream().skip(i3).limit(iMin).collect(Collectors.toList());
            }
        }
        return Collections.emptyList();
    }
}
