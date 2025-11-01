package p000X;

import android.app.Application;
import android.os.Build;
import java.io.IOException;
import java.util.List;
import java.util.ListIterator;

/* renamed from: X.02d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC056202d {
    public static volatile String A00;
    public static volatile boolean A01;

    public static final String A00() {
        String processName;
        if (!A01) {
            try {
                processName = "robolectric";
                if (!"robolectric".equals(Build.FINGERPRINT)) {
                    processName = Application.getProcessName();
                    C24750yX.A0C(processName);
                }
            } catch (IOException unused) {
                processName = null;
            }
            A00 = processName;
            A01 = true;
        }
        return A00;
    }

    public static final String A01() {
        List listA0p;
        String strA00 = A00();
        if (strA00 == null || !AbstractC18130li.A0V(strA00, ":", false)) {
            return null;
        }
        List listA04 = new C03L(":").A04(strA00, 0);
        if (listA04.isEmpty()) {
            listA0p = C17700kr.A00;
        } else {
            ListIterator listIterator = listA04.listIterator(listA04.size());
            while (listIterator.hasPrevious()) {
                if (((String) listIterator.previous()).length() != 0) {
                    listA0p = AbstractC12100Xa.A0p(listA04, listIterator.nextIndex() + 1);
                    break;
                }
            }
            listA0p = C17700kr.A00;
        }
        return ((String[]) listA0p.toArray(new String[0]))[1];
    }
}
