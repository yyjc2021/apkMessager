package p000X;

import android.view.MenuItem;

/* renamed from: X.Jyt, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class MenuItemOnActionExpandListenerC42174Jyt implements MenuItem.OnActionExpandListener {
    public final MenuItem.OnActionExpandListener A00;
    public final /* synthetic */ MenuItemC37367Hoq A01;

    public MenuItemOnActionExpandListenerC42174Jyt(MenuItem.OnActionExpandListener onActionExpandListener, MenuItemC37367Hoq menuItemC37367Hoq) {
        this.A01 = menuItemC37367Hoq;
        this.A00 = onActionExpandListener;
    }

    @Override // android.view.MenuItem.OnActionExpandListener
    public boolean onMenuItemActionCollapse(MenuItem menuItem) {
        return this.A00.onMenuItemActionCollapse(this.A01.A00(menuItem));
    }

    @Override // android.view.MenuItem.OnActionExpandListener
    public boolean onMenuItemActionExpand(MenuItem menuItem) {
        return this.A00.onMenuItemActionExpand(this.A01.A00(menuItem));
    }
}
