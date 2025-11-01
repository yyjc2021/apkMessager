package p000X;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* renamed from: X.Jz3, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public class MenuItemC42184Jz3 implements MenuItem {
    public Drawable A00;
    public Drawable A01;
    public SpannableString A02;
    public Menu A03;
    public MenuItem.OnMenuItemClickListener A04;
    public SubMenu A05;
    public InterfaceC44226Kt8 A06;
    public CharSequence A07;
    public CharSequence A08;
    public Integer A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;
    public boolean A0E;
    public int A0F;
    public int A0G;
    public Drawable A0H;
    public CharSequence A0I;
    public boolean A0J;

    public MenuItemC42184Jz3(Menu menu, int i, int i2, int i3) {
        C24750yX.A0G(menu, 1);
        this.A0E = true;
        this.A0J = true;
        this.A0D = true;
        this.A03 = menu;
        this.A0F = i;
        this.A0G = i2;
        A01(this, i3, false);
    }

    public static final Context A00(MenuItemC42184Jz3 menuItemC42184Jz3) {
        Menu menu = menuItemC42184Jz3.A03;
        if (menu instanceof MenuC37281HmM) {
            C24750yX.A0K(menu, "null cannot be cast to non-null type com.facebook.fbui.menu.PopoverMenu");
            return ((MenuC37281HmM) menu).A00;
        }
        C24750yX.A0K(menu, "null cannot be cast to non-null type com.facebook.fbui.menu.BottomSheetMenu");
        return ((AbstractMenuC37525HsK) menu).A03;
    }

    public static final void A01(MenuItemC42184Jz3 menuItemC42184Jz3, int i, boolean z) {
        String strA0v = ECG.A0v(A00(menuItemC42184Jz3), i);
        C24750yX.A0C(strA0v);
        menuItemC42184Jz3.A08 = strA0v;
        if (z) {
            Menu menu = menuItemC42184Jz3.A03;
            if (menu instanceof InterfaceC44227Kt9) {
                C24750yX.A0K(menu, "null cannot be cast to non-null type com.facebook.fbui.menu.MenuItemImpl.OnItemChangedListener");
                ((InterfaceC44227Kt9) menu).CAH(menuItemC42184Jz3);
            }
        }
    }

    public void A02(int i) {
        if (i != 0) {
            this.A0H = A00(this).getDrawable(i);
        }
    }

    public void A03(Drawable drawable) {
        this.A0H = drawable;
        Menu menu = this.A03;
        C24750yX.A0K(menu, "null cannot be cast to non-null type com.facebook.fbui.menu.MenuItemImpl.OnItemChangedListener");
        ((InterfaceC44227Kt9) menu).CAH(this);
    }

    public void A04(CharSequence charSequence) {
        InterfaceC44227Kt9 interfaceC44227Kt9;
        this.A0I = charSequence;
        Menu menu = this.A03;
        if (!(menu instanceof InterfaceC44227Kt9) || (interfaceC44227Kt9 = (InterfaceC44227Kt9) menu) == null) {
            return;
        }
        interfaceC44227Kt9.CAH(this);
    }

    public void A05(CharSequence charSequence) {
        if (charSequence == null) {
            charSequence = "";
        }
        this.A08 = charSequence;
        Menu menu = this.A03;
        if (menu instanceof InterfaceC44227Kt9) {
            C24750yX.A0K(menu, "null cannot be cast to non-null type com.facebook.fbui.menu.MenuItemImpl.OnItemChangedListener");
            ((InterfaceC44227Kt9) menu).CAH(this);
        }
    }

    public final void A06(CharSequence charSequence) {
        InterfaceC44227Kt9 interfaceC44227Kt9;
        this.A07 = charSequence;
        Menu menu = this.A03;
        if (!(menu instanceof InterfaceC44227Kt9) || (interfaceC44227Kt9 = (InterfaceC44227Kt9) menu) == null) {
            return;
        }
        interfaceC44227Kt9.CAH(this);
    }

    public void A07(boolean z) {
        InterfaceC44227Kt9 interfaceC44227Kt9;
        if (this.A0J != z) {
            this.A0J = z;
            Menu menu = this.A03;
            if (!(menu instanceof InterfaceC44227Kt9) || (interfaceC44227Kt9 = (InterfaceC44227Kt9) menu) == null) {
                return;
            }
            interfaceC44227Kt9.CAH(this);
        }
    }

    @Override // android.view.MenuItem
    public boolean collapseActionView() {
        return false;
    }

    @Override // android.view.MenuItem
    public boolean expandActionView() {
        return false;
    }

    @Override // android.view.MenuItem
    public ActionProvider getActionProvider() {
        return null;
    }

    @Override // android.view.MenuItem
    public View getActionView() {
        return null;
    }

    @Override // android.view.MenuItem
    public char getAlphabeticShortcut() {
        return (char) 0;
    }

    @Override // android.view.MenuItem
    public CharSequence getContentDescription() {
        return this.A0I;
    }

    @Override // android.view.MenuItem
    public int getGroupId() {
        return 0;
    }

    @Override // android.view.MenuItem
    public Drawable getIcon() {
        return this.A0H;
    }

    @Override // android.view.MenuItem
    public Intent getIntent() {
        return null;
    }

    @Override // android.view.MenuItem
    public int getItemId() {
        return this.A0F;
    }

    @Override // android.view.MenuItem
    public ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    @Override // android.view.MenuItem
    public char getNumericShortcut() {
        return (char) 0;
    }

    @Override // android.view.MenuItem
    public int getOrder() {
        return this.A0G;
    }

    @Override // android.view.MenuItem
    public SubMenu getSubMenu() {
        return this.A05;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitle() {
        CharSequence charSequence = this.A08;
        if (charSequence != null) {
            return charSequence;
        }
        C24750yX.A0O("title");
        throw C0RU.createAndThrow();
    }

    @Override // android.view.MenuItem
    public CharSequence getTitleCondensed() {
        return null;
    }

    @Override // android.view.MenuItem
    public boolean hasSubMenu() {
        return this.A05 != null;
    }

    @Override // android.view.MenuItem
    public boolean isActionViewExpanded() {
        return false;
    }

    @Override // android.view.MenuItem
    public boolean isCheckable() {
        return this.A0B;
    }

    @Override // android.view.MenuItem
    public boolean isChecked() {
        return this.A0C;
    }

    @Override // android.view.MenuItem
    public boolean isEnabled() {
        return this.A0J;
    }

    @Override // android.view.MenuItem
    public boolean isVisible() {
        SubMenu subMenu;
        return hasSubMenu() ? this.A0E && (subMenu = this.A05) != null && subMenu.hasVisibleItems() : this.A0E;
    }

    @Override // android.view.MenuItem
    public MenuItem setActionProvider(ActionProvider actionProvider) {
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setActionView(int i) {
        return this;
    }

    @Override // android.view.MenuItem
    public /* bridge */ /* synthetic */ MenuItem setAlphabeticShortcut(char c) {
        return this;
    }

    @Override // android.view.MenuItem
    public /* bridge */ /* synthetic */ MenuItem setCheckable(boolean z) {
        InterfaceC44227Kt9 interfaceC44227Kt9;
        if (this.A0B != z) {
            this.A0B = z;
            Menu menu = this.A03;
            if ((menu instanceof InterfaceC44227Kt9) && (interfaceC44227Kt9 = (InterfaceC44227Kt9) menu) != null) {
                interfaceC44227Kt9.CAH(this);
            }
        }
        return this;
    }

    @Override // android.view.MenuItem
    public /* bridge */ /* synthetic */ MenuItem setChecked(boolean z) {
        InterfaceC44227Kt9 interfaceC44227Kt9;
        if (this.A0C != z) {
            this.A0C = z;
            Menu menu = this.A03;
            if ((menu instanceof InterfaceC44227Kt9) && (interfaceC44227Kt9 = (InterfaceC44227Kt9) menu) != null) {
                interfaceC44227Kt9.CAH(this);
            }
        }
        return this;
    }

    @Override // android.view.MenuItem
    public /* bridge */ /* synthetic */ MenuItem setContentDescription(CharSequence charSequence) {
        A04(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public /* bridge */ /* synthetic */ MenuItem setEnabled(boolean z) {
        A07(z);
        return this;
    }

    @Override // android.view.MenuItem
    public /* bridge */ /* synthetic */ MenuItem setIcon(int i) {
        A02(i);
        return this;
    }

    @Override // android.view.MenuItem
    public /* bridge */ /* synthetic */ MenuItem setIntent(Intent intent) {
        return this;
    }

    @Override // android.view.MenuItem
    public /* bridge */ /* synthetic */ MenuItem setNumericShortcut(char c) {
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        return this;
    }

    @Override // android.view.MenuItem
    public /* bridge */ /* synthetic */ MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.A04 = onMenuItemClickListener;
        return this;
    }

    @Override // android.view.MenuItem
    public /* bridge */ /* synthetic */ MenuItem setShortcut(char c, char c2) {
        return this;
    }

    @Override // android.view.MenuItem
    public void setShowAsAction(int i) {
    }

    @Override // android.view.MenuItem
    public MenuItem setShowAsActionFlags(int i) {
        return this;
    }

    @Override // android.view.MenuItem
    public /* bridge */ /* synthetic */ MenuItem setTitle(int i) {
        A01(this, i, true);
        return this;
    }

    @Override // android.view.MenuItem
    public /* bridge */ /* synthetic */ MenuItem setTitleCondensed(CharSequence charSequence) {
        return this;
    }

    @Override // android.view.MenuItem
    public /* bridge */ /* synthetic */ MenuItem setVisible(boolean z) {
        InterfaceC44227Kt9 interfaceC44227Kt9;
        if (this.A0E != z) {
            this.A0E = z;
            Menu menu = this.A03;
            if ((menu instanceof InterfaceC44227Kt9) && (interfaceC44227Kt9 = (InterfaceC44227Kt9) menu) != null) {
                interfaceC44227Kt9.CAH(this);
            }
        }
        return this;
    }

    public MenuItemC42184Jz3(Menu menu, CharSequence charSequence, int i, int i2) {
        C24750yX.A0G(menu, 1);
        this.A0E = true;
        this.A0J = true;
        this.A0D = true;
        this.A03 = menu;
        this.A0F = i;
        this.A0G = i2;
        if (charSequence != null) {
            this.A08 = charSequence;
        }
    }

    @Override // android.view.MenuItem
    public /* bridge */ /* synthetic */ MenuItem setIcon(Drawable drawable) {
        A03(drawable);
        return this;
    }

    @Override // android.view.MenuItem
    public /* bridge */ /* synthetic */ MenuItem setTitle(CharSequence charSequence) {
        A05(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setActionView(View view) {
        return this;
    }
}
