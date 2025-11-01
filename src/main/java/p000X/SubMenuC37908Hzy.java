package p000X;

import android.graphics.drawable.Drawable;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.widget.AdapterView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbui.popover.PopoverViewFlipper;

/* renamed from: X.Hzy, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class SubMenuC37908Hzy extends MenuC37281HmM implements SubMenu {
    public MenuItem A00;
    public MenuItem A01;
    public MenuC37281HmM A02;
    public C273418w A03;

    @Override // p000X.MenuC37281HmM, android.view.Menu
    public void clear() {
        clearHeader();
        super.clear();
    }

    @Override // android.view.SubMenu
    public void clearHeader() {
        this.A00 = null;
    }

    @Override // p000X.MenuC37281HmM, android.widget.Adapter
    public int getCount() {
        int count = super.getCount();
        return this.A00 != null ? count + 1 : count;
    }

    @Override // p000X.MenuC37281HmM, android.widget.Adapter, android.view.Menu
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

    @Override // p000X.MenuC37281HmM, android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i, long j) {
        C24750yX.A0I(adapterView, view);
        if (super.A01 != null) {
            I03 i03 = super.A02;
            if (this.A00 == null || i != 0 || i03 == null) {
                super.onItemClick(adapterView, view, i, j);
                return;
            }
            FbUserSession fbUserSession = C19p.A07;
            AbstractC93754aD.A1E(this.A03);
            MenuC37281HmM menuC37281HmM = this.A02;
            if (menuC37281HmM != null) {
                i03.A01 = menuC37281HmM;
                menuC37281HmM.A02(i03);
                i03.A01.A03(i03);
                Integer num = C0RG.A0j;
                PopoverViewFlipper popoverViewFlipper = i03.A0I;
                if (popoverViewFlipper.A07 != num) {
                    popoverViewFlipper.A07 = num;
                }
                int i2 = popoverViewFlipper.A00;
                if (i2 > 0) {
                    View childAt = popoverViewFlipper.getChildAt(i2);
                    View childAt2 = popoverViewFlipper.getChildAt(popoverViewFlipper.A00 - 1);
                    AbstractC36439HSu.A1A(popoverViewFlipper);
                    PopoverViewFlipper.A01(childAt, childAt2, popoverViewFlipper);
                    popoverViewFlipper.A00--;
                }
            }
        }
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
        AbstractC17590kg.A00(this, -1393496040);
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
        AbstractC17590kg.A00(this, -1393496040);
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

    @Override // p000X.MenuC37281HmM, android.view.Menu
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
        Drawable drawable = super.A00.getDrawable(i);
        if (drawable != null) {
            setHeaderIcon(drawable);
        }
        return this;
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderTitle(int i) {
        setHeaderTitle(C18N.A0t(super.A00, i));
        return this;
    }

    @Override // android.view.SubMenu
    public SubMenu setIcon(Drawable drawable) {
        return this;
    }
}
