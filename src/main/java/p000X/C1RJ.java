package p000X;

import android.os.Process;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.1RJ, reason: invalid class name */
/* loaded from: classes2.dex */
public abstract class C1RJ {
    public static final AtomicInteger A01 = new AtomicInteger(Integer.MIN_VALUE);
    public static final Map A00 = new HashMap<Integer, List<Integer>>() { // from class: X.1RK
        {
            put(1, Collections.synchronizedList(new ArrayList(1)));
            put(2, Collections.synchronizedList(new ArrayList(3)));
            put(3, Collections.synchronizedList(new ArrayList(1)));
            put(4, Collections.synchronizedList(new ArrayList(1)));
            put(5, Collections.synchronizedList(new ArrayList(1)));
            put(6, Collections.synchronizedList(new ArrayList(3)));
            put(7, Collections.synchronizedList(new ArrayList(1)));
        }
    };

    public static int A00(int i) {
        int threadPriority;
        List list = (List) A00.get(Integer.valueOf(i));
        if (list == null) {
            return Integer.MIN_VALUE;
        }
        synchronized (list) {
            threadPriority = list.isEmpty() ? Integer.MIN_VALUE : Process.getThreadPriority(((Integer) list.get(0)).intValue());
        }
        return threadPriority;
    }

    public static void A01(int i) {
        A01.set(i);
        for (List list : A00.values()) {
            synchronized (list) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    AbstractC13400bm.A01(((Integer) it.next()).intValue(), i, -84297317);
                }
            }
        }
    }
}
