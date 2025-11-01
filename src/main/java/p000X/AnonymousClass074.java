package p000X;

import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.074, reason: invalid class name */
/* loaded from: classes.dex */
public final class AnonymousClass074 {
    public final Runnable A00;
    public final CopyOnWriteArrayList A02 = new CopyOnWriteArrayList();
    public final Map A01 = new HashMap();

    public void A00(Menu menu) {
        Iterator it = this.A02.iterator();
        while (it.hasNext()) {
            ((C07O) ((C0KC) it.next())).A00.A1U(menu);
        }
    }

    public void A01(Menu menu, MenuInflater menuInflater) {
        Iterator it = this.A02.iterator();
        while (it.hasNext()) {
            ((C07O) ((C0KC) it.next())).A00.A1V(menu, menuInflater);
        }
    }

    public boolean A02(MenuItem menuItem) {
        Iterator it = this.A02.iterator();
        while (it.hasNext()) {
            if (((C07O) ((C0KC) it.next())).A00.A1X(menuItem)) {
                return true;
            }
        }
        return false;
    }

    public AnonymousClass074(Runnable runnable) {
        this.A00 = runnable;
    }
}
