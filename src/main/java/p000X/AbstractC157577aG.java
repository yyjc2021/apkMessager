package p000X;

import java.util.List;

/* renamed from: X.7aG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC157577aG {
    public static C132756Mc[] A00(List list) {
        C132756Mc[] c132756McArr = new C132756Mc[list.size()];
        for (int i = 0; i < list.size(); i++) {
            c132756McArr[i] = ((AbstractC54000QlN) list.get(i)).A03;
        }
        return c132756McArr;
    }

    public static C132756Mc[] A01(List list) {
        if (list == null || list.isEmpty()) {
            return new C132756Mc[0];
        }
        C132756Mc[] c132756McArr = new C132756Mc[list.size()];
        for (int i = 0; i < list.size(); i++) {
            c132756McArr[i] = ((AbstractC54000QlN) list.get(i)).A03;
        }
        return c132756McArr;
    }
}
