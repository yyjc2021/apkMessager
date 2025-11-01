package p000X;

import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.CollapsibleActionView;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import java.lang.reflect.Method;
import redex.C$StoreFenceHelper;

/* renamed from: X.Hoq */
/* loaded from: classes8.dex */
public final class MenuItemC37367Hoq extends J71 implements MenuItem {
    public C0TU A00;
    public Method A01;

    @Override // android.view.MenuItem
    public boolean collapseActionView() {
        return this.A00.collapseActionView();
    }

    @Override // android.view.MenuItem
    public boolean expandActionView() {
        return this.A00.expandActionView();
    }

    @Override // android.view.MenuItem
    public ActionProvider getActionProvider() {
        C0U8 c0u8BH3 = this.A00.BH3();
        if (c0u8BH3 instanceof ActionProviderVisibilityListenerC37409Hq1) {
            return ((ActionProviderVisibilityListenerC37409Hq1) c0u8BH3).A01;
        }
        return null;
    }

    @Override // android.view.MenuItem
    public View getActionView() {
        View actionView = this.A00.getActionView();
        return actionView instanceof C37309HnC ? (View) ((C37309HnC) actionView).A00 : actionView;
    }

    @Override // android.view.MenuItem
    public int getAlphabeticModifiers() {
        return this.A00.getAlphabeticModifiers();
    }

    @Override // android.view.MenuItem
    public char getAlphabeticShortcut() {
        return this.A00.getAlphabeticShortcut();
    }

    @Override // android.view.MenuItem
    public CharSequence getContentDescription() {
        return this.A00.getContentDescription();
    }

    @Override // android.view.MenuItem
    public int getGroupId() {
        return this.A00.getGroupId();
    }

    @Override // android.view.MenuItem
    public Drawable getIcon() {
        return this.A00.getIcon();
    }

    @Override // android.view.MenuItem
    public ColorStateList getIconTintList() {
        return this.A00.getIconTintList();
    }

    @Override // android.view.MenuItem
    public PorterDuff.Mode getIconTintMode() {
        return this.A00.getIconTintMode();
    }

    @Override // android.view.MenuItem
    public Intent getIntent() {
        return this.A00.getIntent();
    }

    @Override // android.view.MenuItem
    public int getItemId() {
        return this.A00.getItemId();
    }

    @Override // android.view.MenuItem
    public ContextMenu.ContextMenuInfo getMenuInfo() {
        return this.A00.getMenuInfo();
    }

    @Override // android.view.MenuItem
    public int getNumericModifiers() {
        return this.A00.getNumericModifiers();
    }

    @Override // android.view.MenuItem
    public char getNumericShortcut() {
        return this.A00.getNumericShortcut();
    }

    @Override // android.view.MenuItem
    public int getOrder() {
        return this.A00.getOrder();
    }

    @Override // android.view.MenuItem
    public SubMenu getSubMenu() {
        return this.A00.getSubMenu();
    }

    @Override // android.view.MenuItem
    public CharSequence getTitle() {
        return this.A00.getTitle();
    }

    @Override // android.view.MenuItem
    public CharSequence getTitleCondensed() {
        return this.A00.getTitleCondensed();
    }

    @Override // android.view.MenuItem
    public CharSequence getTooltipText() {
        return this.A00.getTooltipText();
    }

    @Override // android.view.MenuItem
    public boolean hasSubMenu() {
        return this.A00.hasSubMenu();
    }

    @Override // android.view.MenuItem
    public boolean isActionViewExpanded() {
        return this.A00.isActionViewExpanded();
    }

    @Override // android.view.MenuItem
    public boolean isCheckable() {
        return this.A00.isCheckable();
    }

    @Override // android.view.MenuItem
    public boolean isChecked() {
        return this.A00.isChecked();
    }

    @Override // android.view.MenuItem
    public boolean isEnabled() {
        return this.A00.isEnabled();
    }

    @Override // android.view.MenuItem
    public boolean isVisible() {
        return this.A00.isVisible();
    }

    @Override // android.view.MenuItem
    public MenuItem setActionProvider(ActionProvider actionProvider) {
        ActionProviderVisibilityListenerC37409Hq1 actionProviderVisibilityListenerC37409Hq1 = new ActionProviderVisibilityListenerC37409Hq1(super.A00, actionProvider, this);
        C0TU c0tu = this.A00;
        if (actionProvider == null) {
            actionProviderVisibilityListenerC37409Hq1 = null;
        }
        c0tu.D54(actionProviderVisibilityListenerC37409Hq1);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.MenuItem
    public MenuItem setActionView(int i) {
        C0TU c0tu = this.A00;
        c0tu.setActionView(i);
        View actionView = c0tu.getActionView();
        if (actionView instanceof CollapsibleActionView) {
            C37309HnC c37309HnC = new C37309HnC(actionView.getContext());
            c37309HnC.A00 = (CollapsibleActionView) actionView;
            c37309HnC.addView(actionView);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c0tu.setActionView(c37309HnC);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c, int i) {
        this.A00.setAlphabeticShortcut(c, i);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setCheckable(boolean z) {
        this.A00.setCheckable(z);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setChecked(boolean z) {
        this.A00.setChecked(z);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setContentDescription(CharSequence charSequence) {
        this.A00.Cxi(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setEnabled(boolean z) {
        this.A00.setEnabled(z);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(int i) {
        this.A00.setIcon(i);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIconTintList(ColorStateList colorStateList) {
        this.A00.setIconTintList(colorStateList);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.A00.setIconTintMode(mode);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIntent(Intent intent) {
        this.A00.setIntent(intent);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c, int i) {
        this.A00.setNumericShortcut(c, i);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        this.A00.setOnActionExpandListener(onActionExpandListener != null ? new MenuItemOnActionExpandListenerC42174Jyt(onActionExpandListener, this) : null);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.A00.setOnMenuItemClickListener(onMenuItemClickListener != null ? new MenuItemOnMenuItemClickListenerC42176Jyv(onMenuItemClickListener, this) : null);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c, char c2) {
        this.A00.setShortcut(c, c2);
        return this;
    }

    @Override // android.view.MenuItem
    public void setShowAsAction(int i) {
        this.A00.setShowAsAction(i);
    }

    @Override // android.view.MenuItem
    public MenuItem setShowAsActionFlags(int i) {
        this.A00.setShowAsActionFlags(i);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(int i) {
        this.A00.setTitle(i);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitleCondensed(CharSequence charSequence) {
        this.A00.setTitleCondensed(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTooltipText(CharSequence charSequence) {
        this.A00.D5e(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setVisible(boolean z) {
        return this.A00.setVisible(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.MenuItem
    public MenuItem setActionView(View view) {
        boolean z = view instanceof CollapsibleActionView;
        C37309HnC c37309HnC = view;
        if (z) {
            C37309HnC c37309HnC2 = new C37309HnC(view.getContext());
            c37309HnC2.A00 = (CollapsibleActionView) view;
            c37309HnC2.addView(view);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c37309HnC = c37309HnC2;
        }
        this.A00.setActionView(c37309HnC);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c) {
        this.A00.setAlphabeticShortcut(c);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(Drawable drawable) {
        this.A00.setIcon(drawable);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c) {
        this.A00.setNumericShortcut(c);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c, char c2, int i, int i2) {
        this.A00.setShortcut(c, c2, i, i2);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(CharSequence charSequence) {
        this.A00.setTitle(charSequence);
        return this;
    }
}
