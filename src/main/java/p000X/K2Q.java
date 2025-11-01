package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewDebug;
import android.widget.LinearLayout;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public final class K2Q implements C0TU {
    public char A00;
    public char A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public int A08;
    public int A09;
    public int A0A;
    public Intent A0B;
    public ColorStateList A0C;
    public PorterDuff.Mode A0D;
    public MenuItem.OnMenuItemClickListener A0E;
    public View A0F;
    public K2O A0G;
    public SubMenuC37368Hor A0H;
    public C0U8 A0I;
    public CharSequence A0J;
    public boolean A0K;
    public boolean A0L;
    public boolean A0M;
    public boolean A0N;
    public Drawable A0O;
    public MenuItem.OnActionExpandListener A0P;
    public CharSequence A0Q;
    public CharSequence A0R;
    public CharSequence A0S;

    public static void A00(K2Q k2q) {
        k2q.A0G.A0C(false);
    }

    public boolean A01() {
        C0U8 c0u8;
        if ((this.A0A & 8) == 0) {
            return false;
        }
        View viewOnCreateActionView = this.A0F;
        if (viewOnCreateActionView == null && (c0u8 = this.A0I) != null) {
            viewOnCreateActionView = ((ActionProviderVisibilityListenerC37409Hq1) c0u8).A01.onCreateActionView(this);
            this.A0F = viewOnCreateActionView;
        }
        return viewOnCreateActionView != null;
    }

    @Override // p000X.C0TU
    public C0U8 BH3() {
        return this.A0I;
    }

    @Override // p000X.C0TU
    public void Cxi(CharSequence charSequence) {
        this.A0Q = charSequence;
        A00(this);
    }

    @Override // p000X.C0TU
    public void D54(C0U8 c0u8) {
        C0U8 c0u82 = this.A0I;
        if (c0u82 != null) {
            c0u82.A01 = null;
        }
        this.A0F = null;
        this.A0I = c0u8;
        this.A0G.A0C(true);
        C0U8 c0u83 = this.A0I;
        if (c0u83 != null) {
            ActionProviderVisibilityListenerC37409Hq1 actionProviderVisibilityListenerC37409Hq1 = (ActionProviderVisibilityListenerC37409Hq1) c0u83;
            actionProviderVisibilityListenerC37409Hq1.A00 = new K2S(this);
            actionProviderVisibilityListenerC37409Hq1.A01.setVisibilityListener(actionProviderVisibilityListenerC37409Hq1);
        }
    }

    @Override // p000X.C0TU
    public void D5e(CharSequence charSequence) {
        this.A0S = charSequence;
        A00(this);
    }

    @Override // p000X.C0TU, android.view.MenuItem
    public boolean collapseActionView() {
        if ((this.A0A & 8) == 0) {
            return false;
        }
        if (this.A0F == null) {
            return true;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.A0P;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionCollapse(this)) {
            return this.A0G.A0J(this);
        }
        return false;
    }

    @Override // p000X.C0TU, android.view.MenuItem
    public boolean expandActionView() {
        if (!A01()) {
            return false;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.A0P;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionExpand(this)) {
            return this.A0G.A0K(this);
        }
        return false;
    }

    @Override // android.view.MenuItem
    public ActionProvider getActionProvider() {
        throw AnonymousClass001.A0q("This is not supported, use MenuItemCompat.getActionProvider()");
    }

    @Override // p000X.C0TU, android.view.MenuItem
    public View getActionView() {
        View view = this.A0F;
        if (view != null) {
            return view;
        }
        C0U8 c0u8 = this.A0I;
        if (c0u8 == null) {
            return null;
        }
        View viewOnCreateActionView = ((ActionProviderVisibilityListenerC37409Hq1) c0u8).A01.onCreateActionView(this);
        this.A0F = viewOnCreateActionView;
        return viewOnCreateActionView;
    }

    @Override // p000X.C0TU, android.view.MenuItem
    public int getAlphabeticModifiers() {
        return this.A08;
    }

    @Override // android.view.MenuItem
    public char getAlphabeticShortcut() {
        return this.A00;
    }

    @Override // p000X.C0TU, android.view.MenuItem
    public CharSequence getContentDescription() {
        return this.A0Q;
    }

    @Override // android.view.MenuItem
    public int getGroupId() {
        return this.A04;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0017 A[PHI: r1
      0x0017: PHI (r1v1 android.graphics.drawable.Drawable) = (r1v0 android.graphics.drawable.Drawable), (r1v6 android.graphics.drawable.Drawable) binds: [B:3:0x0002, B:7:0x0015] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.view.MenuItem
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Drawable getIcon() {
        Drawable drawableMutate = this.A0O;
        if (drawableMutate == null) {
            int i = this.A05;
            if (i == 0) {
                return null;
            }
            drawableMutate = AbstractC36437HSs.A0U(this.A0G.A0M, i);
            this.A05 = 0;
            this.A0O = drawableMutate;
            if (drawableMutate != null) {
            }
        } else if (this.A0N && (this.A0K || this.A0L)) {
            drawableMutate = drawableMutate.mutate();
            if (this.A0K) {
                drawableMutate.setTintList(this.A0C);
            }
            if (this.A0L) {
                drawableMutate.setTintMode(this.A0D);
            }
            this.A0N = false;
        }
        return drawableMutate;
    }

    @Override // p000X.C0TU, android.view.MenuItem
    public ColorStateList getIconTintList() {
        return this.A0C;
    }

    @Override // p000X.C0TU, android.view.MenuItem
    public PorterDuff.Mode getIconTintMode() {
        return this.A0D;
    }

    @Override // android.view.MenuItem
    public Intent getIntent() {
        return this.A0B;
    }

    @Override // android.view.MenuItem
    @ViewDebug.CapturedViewProperty
    public int getItemId() {
        return this.A06;
    }

    @Override // android.view.MenuItem
    public ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    @Override // p000X.C0TU, android.view.MenuItem
    public int getNumericModifiers() {
        return this.A09;
    }

    @Override // android.view.MenuItem
    public char getNumericShortcut() {
        return this.A01;
    }

    @Override // android.view.MenuItem
    public int getOrder() {
        return this.A02;
    }

    @Override // android.view.MenuItem
    public SubMenu getSubMenu() {
        return this.A0H;
    }

    @Override // android.view.MenuItem
    @ViewDebug.CapturedViewProperty
    public CharSequence getTitle() {
        return this.A0J;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitleCondensed() {
        CharSequence charSequence = this.A0R;
        return charSequence == null ? this.A0J : charSequence;
    }

    @Override // p000X.C0TU, android.view.MenuItem
    public CharSequence getTooltipText() {
        return this.A0S;
    }

    @Override // android.view.MenuItem
    public boolean hasSubMenu() {
        return this.A0H != null;
    }

    @Override // p000X.C0TU, android.view.MenuItem
    public boolean isActionViewExpanded() {
        return this.A0M;
    }

    @Override // android.view.MenuItem
    public boolean isCheckable() {
        return (this.A03 & 1) == 1;
    }

    @Override // android.view.MenuItem
    public boolean isChecked() {
        return (this.A03 & 2) == 2;
    }

    @Override // android.view.MenuItem
    public boolean isEnabled() {
        return (this.A03 & 16) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isVisible() {
        C0U8 c0u8 = this.A0I;
        return (c0u8 == null || !((ActionProviderVisibilityListenerC37409Hq1) c0u8).A01.overridesItemVisibility()) ? (this.A03 & 8) == 0 : (this.A03 & 8) == 0 && ((ActionProviderVisibilityListenerC37409Hq1) this.A0I).A01.isVisible();
    }

    @Override // android.view.MenuItem
    public MenuItem setActionProvider(ActionProvider actionProvider) {
        throw AnonymousClass001.A0q("This is not supported, use MenuItemCompat.setActionProvider()");
    }

    @Override // p000X.C0TU, android.view.MenuItem
    public /* bridge */ /* synthetic */ MenuItem setActionView(int i) {
        int i2;
        K2O k2o = this.A0G;
        Context context = k2o.A0M;
        View viewA0C = ECF.A0C(LayoutInflater.from(context), new LinearLayout(context), i);
        this.A0F = viewA0C;
        this.A0I = null;
        if (viewA0C != null && viewA0C.getId() == -1 && (i2 = this.A06) > 0) {
            viewA0C.setId(i2);
        }
        k2o.A0A = true;
        k2o.A0C(true);
        return this;
    }

    @Override // p000X.C0TU, android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c, int i) {
        if (this.A00 == c && this.A08 == i) {
            return this;
        }
        this.A00 = Character.toLowerCase(c);
        this.A08 = KeyEvent.normalizeMetaState(i);
        A00(this);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setCheckable(boolean z) {
        int i = this.A03;
        int i2 = (z ? 1 : 0) | (i & (-2));
        this.A03 = i2;
        if (i != i2) {
            A00(this);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setChecked(boolean z) {
        int i = this.A03;
        if ((i & 4) != 0) {
            K2O k2o = this.A0G;
            int groupId = getGroupId();
            ArrayList arrayList = k2o.A07;
            int size = arrayList.size();
            k2o.A07();
            for (int i2 = 0; i2 < size; i2++) {
                K2Q k2qA0n = AbstractC36435HSq.A0n(arrayList, i2);
                if (k2qA0n.getGroupId() == groupId && (k2qA0n.A03 & 4) != 0 && k2qA0n.isCheckable()) {
                    boolean zA1W = C18O.A1W(k2qA0n, this);
                    int i3 = k2qA0n.A03;
                    int i4 = (zA1W ? 2 : 0) | (i3 & (-3));
                    k2qA0n.A03 = i4;
                    if (i3 != i4) {
                        k2qA0n.A0G.A0C(false);
                    }
                }
            }
            k2o.A06();
        } else {
            int iA02 = AbstractC36437HSs.A02(z ? 1 : 0) | (i & (-3));
            this.A03 = iA02;
            if (i != iA02) {
                this.A0G.A0C(false);
                return this;
            }
        }
        return this;
    }

    @Override // android.view.MenuItem
    public /* bridge */ /* synthetic */ MenuItem setContentDescription(CharSequence charSequence) {
        Cxi(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setEnabled(boolean z) {
        int i = this.A03;
        int i2 = i & (-17);
        if (z) {
            i2 = i | 16;
        }
        this.A03 = i2;
        A00(this);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(Drawable drawable) {
        this.A05 = 0;
        this.A0O = drawable;
        this.A0N = true;
        this.A0G.A0C(false);
        return this;
    }

    @Override // p000X.C0TU, android.view.MenuItem
    public MenuItem setIconTintList(ColorStateList colorStateList) {
        this.A0C = colorStateList;
        this.A0K = true;
        this.A0N = true;
        A00(this);
        return this;
    }

    @Override // p000X.C0TU, android.view.MenuItem
    public MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.A0D = mode;
        this.A0L = true;
        this.A0N = true;
        A00(this);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIntent(Intent intent) {
        this.A0B = intent;
        return this;
    }

    @Override // p000X.C0TU, android.view.MenuItem
    public MenuItem setNumericShortcut(char c, int i) {
        if (this.A01 == c && this.A09 == i) {
            return this;
        }
        this.A01 = c;
        this.A09 = KeyEvent.normalizeMetaState(i);
        A00(this);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        this.A0P = onActionExpandListener;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.A0E = onMenuItemClickListener;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c, char c2) {
        this.A01 = c;
        this.A00 = Character.toLowerCase(c2);
        A00(this);
        return this;
    }

    @Override // p000X.C0TU, android.view.MenuItem
    public void setShowAsAction(int i) {
        int i2 = i & 3;
        if (i2 != 0 && i2 != 1 && i2 != 2) {
            throw AnonymousClass001.A0L("SHOW_AS_ACTION_ALWAYS, SHOW_AS_ACTION_IF_ROOM, and SHOW_AS_ACTION_NEVER are mutually exclusive.");
        }
        this.A0A = i;
        K2O k2o = this.A0G;
        k2o.A0A = true;
        k2o.A0C(true);
    }

    @Override // p000X.C0TU, android.view.MenuItem
    public /* bridge */ /* synthetic */ MenuItem setShowAsActionFlags(int i) {
        setShowAsAction(i);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(CharSequence charSequence) {
        this.A0J = charSequence;
        A00(this);
        SubMenuC37368Hor subMenuC37368Hor = this.A0H;
        if (subMenuC37368Hor != null) {
            subMenuC37368Hor.setHeaderTitle(charSequence);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitleCondensed(CharSequence charSequence) {
        this.A0R = charSequence;
        A00(this);
        return this;
    }

    @Override // android.view.MenuItem
    public /* bridge */ /* synthetic */ MenuItem setTooltipText(CharSequence charSequence) {
        D5e(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setVisible(boolean z) {
        int i = this.A03;
        int iA01 = AbstractC165627oS.A01(z ? 1 : 0) | (i & (-9));
        this.A03 = iA01;
        if (i != iA01) {
            K2O k2o = this.A0G;
            k2o.A0B = true;
            k2o.A0C(true);
        }
        return this;
    }

    public String toString() {
        CharSequence charSequence = this.A0J;
        if (charSequence != null) {
            return charSequence.toString();
        }
        return null;
    }

    @Override // p000X.C0TU, android.view.MenuItem
    public /* bridge */ /* synthetic */ MenuItem setActionView(View view) {
        int i;
        this.A0F = view;
        this.A0I = null;
        if (view != null && view.getId() == -1 && (i = this.A06) > 0) {
            view.setId(i);
        }
        K2O k2o = this.A0G;
        k2o.A0A = true;
        k2o.A0C(true);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c) {
        if (this.A00 != c) {
            this.A00 = Character.toLowerCase(c);
            A00(this);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(int i) {
        this.A0O = null;
        this.A05 = i;
        this.A0N = true;
        A00(this);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c) {
        if (this.A01 != c) {
            this.A01 = c;
            A00(this);
        }
        return this;
    }

    @Override // p000X.C0TU, android.view.MenuItem
    public MenuItem setShortcut(char c, char c2, int i, int i2) {
        this.A01 = c;
        this.A09 = KeyEvent.normalizeMetaState(i);
        this.A00 = Character.toLowerCase(c2);
        this.A08 = KeyEvent.normalizeMetaState(i2);
        A00(this);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(int i) {
        setTitle(this.A0G.A0M.getString(i));
        return this;
    }
}
