package p000X;

import android.content.Context;
import android.view.MenuItem;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public abstract class J71 {
    public Context A00;
    public C0SJ A01;

    public final MenuItem A00(MenuItem menuItem) {
        if (!(menuItem instanceof C0TU)) {
            return menuItem;
        }
        C0TU c0tu = (C0TU) menuItem;
        C0SJ c0sj = this.A01;
        if (c0sj == null) {
            c0sj = new C0SJ(0);
            this.A01 = c0sj;
        }
        MenuItem menuItem2 = (MenuItem) c0sj.get(c0tu);
        if (menuItem2 != null) {
            return menuItem2;
        }
        Context context = this.A00;
        MenuItemC37367Hoq menuItemC37367Hoq = new MenuItemC37367Hoq();
        ((J71) menuItemC37367Hoq).A00 = context;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (c0tu == null) {
            throw AnonymousClass001.A0L("Wrapped Object can not be null.");
        }
        menuItemC37367Hoq.A00 = c0tu;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A01.put(c0tu, menuItemC37367Hoq);
        return menuItemC37367Hoq;
    }
}
