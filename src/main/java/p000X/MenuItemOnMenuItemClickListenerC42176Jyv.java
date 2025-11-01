package p000X;

import android.view.MenuItem;

/* renamed from: X.Jyv, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class MenuItemOnMenuItemClickListenerC42176Jyv implements MenuItem.OnMenuItemClickListener {
    public final MenuItem.OnMenuItemClickListener A00;
    public final /* synthetic */ MenuItemC37367Hoq A01;

    public MenuItemOnMenuItemClickListenerC42176Jyv(MenuItem.OnMenuItemClickListener onMenuItemClickListener, MenuItemC37367Hoq menuItemC37367Hoq) {
        this.A01 = menuItemC37367Hoq;
        this.A00 = onMenuItemClickListener;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        return this.A00.onMenuItemClick(this.A01.A00(menuItem));
    }
}
