package p000X;

import android.os.Build;
import com.facebook.common.activitycleaner.ActivityStackManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;

/* renamed from: X.3MJ, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C3MJ {
    public static final C3MJ A00 = new C3MJ();

    public static final void A00() {
        ArrayList arrayListA0v;
        LinkedList linkedList = ((ActivityStackManager) C272118f.A01(16698)).A04;
        synchronized (linkedList) {
            arrayListA0v = AnonymousClass001.A0v(linkedList);
        }
        Iterator it = arrayListA0v.iterator();
        while (it.hasNext()) {
            ((C461220v) it.next()).A01.get();
        }
    }

    public final void A01() {
        if (Build.VERSION.SDK_INT >= 31) {
            A00();
        }
    }

    public final void A02() {
        if (Build.VERSION.SDK_INT >= 31) {
            A00();
        }
    }
}
