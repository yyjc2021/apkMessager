package p000X;

import android.graphics.drawable.Drawable;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* renamed from: X.Hzu, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class SubMenuC37904Hzu extends AbstractMenuC37525HsK implements SubMenu {
    public MenuItem A00;
    public MenuItem A01;
    public AbstractMenuC37525HsK A02;

    @Override // p000X.AbstractMenuC37525HsK
    public int A0J() {
        int iA0J = super.A0J();
        return this.A00 != null ? iA0J + 1 : iA0J;
    }

    @Override // p000X.AbstractMenuC37525HsK, android.view.Menu
    public void clear() {
        clearHeader();
        super.clear();
    }

    @Override // android.view.SubMenu
    public void clearHeader() {
        this.A00 = null;
    }

    @Override // p000X.AbstractMenuC37525HsK, android.view.Menu
    public MenuItem getItem(int i) {
        MenuItem menuItem = this.A00;
        if (menuItem != null) {
            if (i == 0) {
                return menuItem;
            }
            i--;
        }
        return super.getItem(i);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderIcon(Drawable drawable) {
        C24750yX.A0G(drawable, 0);
        MenuItem menuItemC42184Jz3 = this.A00;
        if (menuItemC42184Jz3 == null) {
            menuItemC42184Jz3 = new MenuItemC42184Jz3(this, (CharSequence) null, 0, 0);
            this.A00 = menuItemC42184Jz3;
        }
        menuItemC42184Jz3.setIcon(drawable);
        A07();
        return this;
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderTitle(CharSequence charSequence) {
        C24750yX.A0G(charSequence, 0);
        MenuItem menuItemC42184Jz3 = this.A00;
        if (menuItemC42184Jz3 == null) {
            menuItemC42184Jz3 = new MenuItemC42184Jz3(this, charSequence, 0, 0);
            this.A00 = menuItemC42184Jz3;
        }
        menuItemC42184Jz3.setTitle(charSequence);
        A07();
        return this;
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderView(View view) {
        return this;
    }

    @Override // android.view.SubMenu
    public SubMenu setIcon(int i) {
        return this;
    }

    @Override // p000X.AbstractMenuC37525HsK, android.view.Menu
    public int size() {
        int size = super.size();
        return this.A00 != null ? size + 1 : size;
    }

    @Override // android.view.SubMenu
    public MenuItem getItem() {
        return this.A01;
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderIcon(int i) {
        Drawable drawable = this.A03.getDrawable(i);
        if (drawable != null) {
            setHeaderIcon(drawable);
        }
        return this;
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderTitle(int i) {
        setHeaderTitle(C18N.A0t(this.A03, i));
        return this;
    }

    @Override // android.view.SubMenu
    public SubMenu setIcon(Drawable drawable) {
        return this;
    }
}
