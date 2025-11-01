package p000X;

import androidx.room.util.DBUtil__DBUtil_androidKt;
import androidx.work.impl.WorkDatabase;

/* renamed from: X.4t4, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C4t4 {
    public static final int A00(WorkDatabase workDatabase, String str) {
        int iLongValue;
        Number number = (Number) DBUtil__DBUtil_androidKt.A02(((C103304sH) workDatabase.A0I()).A01, new L7X(str, 2), true, false);
        int i = 0;
        if (number != null) {
            iLongValue = (int) number.longValue();
            if (iLongValue != Integer.MAX_VALUE) {
            }
            workDatabase.A0I().BUI(new C103704t5(str, Long.valueOf(i)));
            return iLongValue;
        }
        iLongValue = 0;
        i = iLongValue + 1;
        workDatabase.A0I().BUI(new C103704t5(str, Long.valueOf(i)));
        return iLongValue;
    }
}
