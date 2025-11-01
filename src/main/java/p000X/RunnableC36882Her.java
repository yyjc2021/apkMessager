package p000X;

import android.view.View;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.Her, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC36882Her implements Runnable {
    public static final String __redex_internal_original_name = "AccessibilityUtils$postFocusOrder$1";
    public final /* synthetic */ C118825ig A00;
    public final /* synthetic */ HTZ A01;
    public final /* synthetic */ List A02;

    public RunnableC36882Her(C118825ig c118825ig, HTZ htz, List list) {
        this.A02 = list;
        this.A01 = htz;
        this.A00 = c118825ig;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Iterator it = this.A02.iterator();
        int id = -1;
        while (it.hasNext()) {
            Object next = it.next();
            HTZ htzA01 = AbstractC36967HgH.A01(this.A01, new C36941Hfr(next == null ? null : next instanceof String ? (String) next : next.toString()), 0);
            if (htzA01 == null) {
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("Component with server id: ");
                sbA0k.append(next);
                AbstractC36971HgL.A00(this.A00, "AccessibilityUtils", AnonymousClass001.A0e(" not found in hierarchy.", sbA0k), null);
            } else {
                View viewA05 = htzA01.A05(this.A00);
                if (viewA05 != null) {
                    C0AH.A0J(viewA05, true);
                    if (viewA05.getId() == -1) {
                        AbstractC36436HSr.A17(viewA05);
                    }
                    if (id != -1) {
                        viewA05.setAccessibilityTraversalAfter(id);
                    }
                    id = viewA05.getId();
                }
            }
        }
    }
}
