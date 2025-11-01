package p000X;

import android.os.HandlerThread;
import android.os.Process;
import android.util.Pair;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.5ef */
/* loaded from: classes4.dex */
public final class RunnableC117025ef implements Runnable {
    public static final Comparator A03 = new C50877OgE(3);
    public static final Comparator A04 = new C187398ri(2);
    public static final String __redex_internal_original_name = "LogThreadNames";
    public final C0M4 A00 = C271818c.A00(16431);
    public final C0M4 A02 = C271818c.A00(16518);
    public final C0M4 A01 = C271818c.A00(65725);

    @Override // java.lang.Runnable
    public void run() {
        HashMap mapA00;
        int i;
        Thread thread;
        int iCompareTo;
        C62112rg c62112rgA0A = C18O.A0A(AbstractC93734aB.A0J(this.A02), C18M.A00(939));
        if (!c62112rgA0A.isSampled() || (mapA00 = C10100Og.A00()) == null) {
            return;
        }
        Thread[] threadArr = new Thread[Thread.activeCount() + 20];
        int iEnumerate = Thread.enumerate(threadArr);
        ArrayList arrayListA0u = AnonymousClass001.A0u(iEnumerate);
        for (int i2 = 0; i2 < iEnumerate; i2++) {
            arrayListA0u.add(threadArr[i2]);
        }
        ArrayList arrayListA0v = AnonymousClass001.A0v(mapA00.values());
        Collections.sort(arrayListA0u, A03);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = arrayListA0v.iterator();
        while (it.hasNext()) {
            String strA0h = AnonymousClass001.A0h(it);
            int size = arrayListA0u.size() - 1;
            int i3 = 0;
            while (true) {
                if (i3 > size) {
                    i = -(i3 + 1);
                    break;
                }
                i = (i3 + size) >>> 1;
                String name = ((Thread) arrayListA0u.get(i)).getName();
                if (name.length() < 15 || strA0h.length() < 15) {
                    iCompareTo = name.compareTo(strA0h);
                } else {
                    int i4 = 0;
                    while (name.charAt(i4) == strA0h.charAt(i4)) {
                        i4++;
                        if (i4 >= 15) {
                            break;
                        }
                    }
                    iCompareTo = name.charAt(i4) - strA0h.charAt(i4);
                }
                if (iCompareTo < 0) {
                    i3 = i + 1;
                } else if (iCompareTo <= 0) {
                    break;
                } else {
                    size = i - 1;
                }
            }
            if (i >= 0) {
                thread = (Thread) arrayListA0u.get(i);
                arrayListA0u.remove(i);
                if (thread != null) {
                    strA0h = thread.getName();
                }
            } else {
                thread = null;
            }
            C2L6 c2l6A0v = AbstractC93734aB.A0v();
            c2l6A0v.A0r("name", strA0h);
            c2l6A0v.A0r("thread_type", thread == null ? "native" : thread instanceof HandlerThread ? "looper" : XplatRemoteAsset.UNKNOWN);
            arrayListA0t.add(Pair.create(strA0h, c2l6A0v.toString()));
        }
        Collections.sort(arrayListA0t, A04);
        ArrayList arrayListA0u2 = AnonymousClass001.A0u(arrayListA0t.size());
        ArrayList arrayListA0u3 = AnonymousClass001.A0u(arrayListA0t.size());
        Iterator it2 = arrayListA0t.iterator();
        while (it2.hasNext()) {
            Pair pair = (Pair) it2.next();
            arrayListA0u2.add(pair.first);
            arrayListA0u3.add(pair.second);
        }
        Pair pairCreate = Pair.create(arrayListA0u2, arrayListA0u3);
        if (pairCreate != null) {
            c62112rgA0A.A5N("is_background", Boolean.valueOf(AbstractC93734aB.A0O(this.A01).A0I()));
            c62112rgA0A.A69("java_thread_count", Integer.valueOf(Thread.activeCount()));
            c62112rgA0A.A7u("threads", (List) pairCreate.first);
            c62112rgA0A.A69("total_thread_count", Integer.valueOf(((List) pairCreate.first).size()));
            c62112rgA0A.A69("uptime_s", Integer.valueOf((int) AbstractC93734aB.A07(Process.getElapsedCpuTime())));
            c62112rgA0A.A7u("thread_datas", (List) pairCreate.second);
            c62112rgA0A.Beo();
        }
    }
}
