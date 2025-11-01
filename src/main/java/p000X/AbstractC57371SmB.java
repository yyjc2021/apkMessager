package p000X;

import java.util.List;

/* renamed from: X.SmB, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC57371SmB {
    public static final boolean A00(C59557TsM c59557TsM) {
        int length = c59557TsM.length();
        List list = c59557TsM.A01;
        if (list == null) {
            return false;
        }
        int size = list.size();
        for (int i = 0; i < size; i++) {
            TSL tslA0a = AbstractC56225RyY.A0a(list, i);
            if ((tslA0a.A02 instanceof AbstractC58737Tbo) && TSL.A01(tslA0a, 0, length)) {
                return true;
            }
        }
        return false;
    }
}
