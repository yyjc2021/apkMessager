package p000X;

import android.app.Dialog;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.facebook.litho.LithoView;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.orca.R$style.C01942;
import com.facebook.resources.p103ui.FbTextView;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;

@Deprecated(message = "Please use FDSBottomSheetMenu instead")
/* renamed from: X.HsK */
/* loaded from: classes8.dex */
public abstract class AbstractMenuC37525HsK extends C4K7 implements Menu, InterfaceC44227Kt9 {
    public boolean A00;
    public InterfaceC44088Kqt A01;
    public InterfaceC44225Kt7 A02;
    public final Context A03;
    public final List A04;

    public AbstractMenuC37525HsK(Context context) {
        C24750yX.A0G(context, 1);
        this.A03 = context;
        this.A04 = AnonymousClass001.A0t();
        this.A00 = true;
    }

    private final SubMenuC37904Hzu A00(MenuItem menuItem) {
        SubMenuC37904Hzu subMenuC37904Hzu = new SubMenuC37904Hzu(this.A03);
        subMenuC37904Hzu.A02 = subMenuC37904Hzu;
        subMenuC37904Hzu.A01 = menuItem;
        subMenuC37904Hzu.A0R(this.A02);
        subMenuC37904Hzu.A0Q(this.A01);
        ((MenuItemC42184Jz3) menuItem).A05 = subMenuC37904Hzu;
        return subMenuC37904Hzu;
    }

    private int A0K(int i) {
        return this instanceof C37905Hzv ? i + (AbstractC93744aC.A1X(((C37905Hzv) this).A05, C0RG.A00) ? 1 : 0) + 1 : i;
    }

    public int A0J() {
        Iterator it = this.A04.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (((MenuItem) it.next()).isVisible()) {
                i++;
            }
        }
        return i;
    }

    @Override // android.view.Menu
    /* renamed from: A0L */
    public MenuItemC42184Jz3 add(int i) {
        MenuItemC42184Jz3 c37906Hzw = this instanceof C37905Hzv ? new C37906Hzw(this, 0, 0, i) : new MenuItemC42184Jz3(this, 0, 0, i);
        A0O(c37906Hzw);
        return c37906Hzw;
    }

    public MenuItemC42184Jz3 A0M(Menu menu, CharSequence charSequence, int i, int i2) {
        return this instanceof C37905Hzv ? new C37906Hzw(menu, charSequence, i, i2) : new MenuItemC42184Jz3(menu, charSequence, i, i2);
    }

    @Override // android.view.Menu
    /* renamed from: A0N */
    public MenuItemC42184Jz3 add(CharSequence charSequence) {
        MenuItemC42184Jz3 menuItemC42184Jz3A0M = A0M(this, charSequence, 0, 0);
        A0O(menuItemC42184Jz3A0M);
        return menuItemC42184Jz3A0M;
    }

    public final void A0O(MenuItem menuItem) {
        List list = this.A04;
        if (list.contains(menuItem)) {
            return;
        }
        Iterator it = list.iterator();
        int iA05 = 0;
        while (true) {
            if (!it.hasNext()) {
                list.add(menuItem);
                iA05 = AnonymousClass001.A05(list);
                break;
            } else {
                int i = iA05 + 1;
                if (((MenuItem) it.next()).getOrder() > menuItem.getOrder()) {
                    list.add(iA05, menuItem);
                    break;
                }
                iA05 = i;
            }
        }
        super.A01.A02(A0K(iA05), 1);
    }

    public final void A0P(MenuItem menuItem) {
        boolean z;
        C24750yX.A0G(menuItem, 0);
        if (menuItem instanceof MenuItemC42184Jz3) {
            MenuItemC42184Jz3 menuItemC42184Jz3 = (MenuItemC42184Jz3) menuItem;
            if (!menuItemC42184Jz3.isEnabled()) {
                return;
            }
            MenuItem.OnMenuItemClickListener onMenuItemClickListener = menuItemC42184Jz3.A04;
            if (onMenuItemClickListener == null || !onMenuItemClickListener.onMenuItemClick(menuItemC42184Jz3)) {
                if (menuItemC42184Jz3.hasSubMenu()) {
                    SubMenu subMenu = menuItemC42184Jz3.getSubMenu();
                    Object obj = this.A01;
                    if (obj == null || subMenu == null) {
                        return;
                    }
                    ((Dialog) obj).show();
                    return;
                }
                InterfaceC44225Kt7 interfaceC44225Kt7 = this.A02;
                if (interfaceC44225Kt7 != null) {
                    interfaceC44225Kt7.CEp(menuItem);
                }
            }
            if (!this.A00) {
                return;
            } else {
                z = menuItemC42184Jz3.A0D;
            }
        } else {
            InterfaceC44225Kt7 interfaceC44225Kt72 = this.A02;
            if (interfaceC44225Kt72 != null) {
                interfaceC44225Kt72.CEp(menuItem);
            }
            z = this.A00;
        }
        if (z) {
            close();
        }
    }

    public final void A0Q(InterfaceC44088Kqt interfaceC44088Kqt) {
        AbstractMenuC37525HsK abstractMenuC37525HsK;
        if (this.A01 != interfaceC44088Kqt) {
            this.A01 = interfaceC44088Kqt;
            for (MenuItem menuItem : this.A04) {
                if (menuItem.hasSubMenu()) {
                    Menu subMenu = menuItem.getSubMenu();
                    if ((subMenu instanceof AbstractMenuC37525HsK) && (abstractMenuC37525HsK = (AbstractMenuC37525HsK) subMenu) != null) {
                        abstractMenuC37525HsK.A0Q(this.A01);
                    }
                }
            }
        }
    }

    public final void A0R(InterfaceC44225Kt7 interfaceC44225Kt7) {
        AbstractMenuC37525HsK abstractMenuC37525HsK;
        if (this.A02 != interfaceC44225Kt7) {
            this.A02 = interfaceC44225Kt7;
            for (MenuItem menuItem : this.A04) {
                if (menuItem.hasSubMenu()) {
                    Menu subMenu = menuItem.getSubMenu();
                    if ((subMenu instanceof AbstractMenuC37525HsK) && (abstractMenuC37525HsK = (AbstractMenuC37525HsK) subMenu) != null) {
                        abstractMenuC37525HsK.A0R(this.A02);
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:197:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:259:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    @Override // p000X.C4K7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void Bro(C44C c44c, int i) {
        CharSequence contentDescription;
        MenuItemC42184Jz3 menuItemC42184Jz3;
        if (this instanceof C37903Hzt) {
            C37903Hzt c37903Hzt = (C37903Hzt) this;
            int itemViewType = c37903Hzt.getItemViewType(i);
            int i2 = i - (c37903Hzt.A04 ? 1 : 0);
            switch (itemViewType) {
                case 1:
                    MenuItemC42184Jz3 menuItemC42184Jz32 = (MenuItemC42184Jz3) c37903Hzt.getItem(i2);
                    if (menuItemC42184Jz32 != null) {
                        C37903Hzt.A00(menuItemC42184Jz32, (C37602Htb) c44c, c37903Hzt);
                    }
                    c37903Hzt.getItem(i2);
                    View view = c44c.A0I;
                    view.setTag(null);
                    if (c37903Hzt.getItem(i) == null && c37903Hzt.getItem(i).getItemId() == 15) {
                        view.setId(R.id._name_removed__res_0x7f0b0966);
                        if (!AbstractC879047q.A00(((AbstractMenuC37525HsK) c37903Hzt).A03) || (menuItemC42184Jz3 = (MenuItemC42184Jz3) c37903Hzt.getItem(i2)) == null) {
                            return;
                        }
                        menuItemC42184Jz3.A0D = false;
                        return;
                    }
                    return;
                case 2:
                case 5:
                    FbTextView fbTextView = ((C37584HtI) c44c).A00;
                    fbTextView.setText(c37903Hzt.A03);
                    int i3 = c37903Hzt.A02;
                    if (i3 != 0) {
                        fbTextView.setTextColor(i3);
                    }
                    if (itemViewType != 2 && itemViewType != 5) {
                        c37903Hzt.getItem(i2);
                    }
                    View view2 = c44c.A0I;
                    view2.setTag(null);
                    if (c37903Hzt.getItem(i) == null) {
                        return;
                    } else {
                        return;
                    }
                case 3:
                    if (c37903Hzt.getItem(i2) != null) {
                        C37903Hzt.A00(null, (C37602Htb) c44c, c37903Hzt);
                        break;
                    }
                    c37903Hzt.getItem(i2);
                    View view22 = c44c.A0I;
                    view22.setTag(null);
                    if (c37903Hzt.getItem(i) == null) {
                    }
                    break;
                case 4:
                default:
                    MenuItemC42184Jz3 menuItemC42184Jz33 = (MenuItemC42184Jz3) c37903Hzt.getItem(i2);
                    if (menuItemC42184Jz33 != null) {
                        C39254IkY c39254IkY = (C39254IkY) c44c;
                        if (!TextUtils.isEmpty(menuItemC42184Jz33.getTitle()) || menuItemC42184Jz33.getIcon() != null) {
                            C37903Hzt.A00(menuItemC42184Jz33, c39254IkY, c37903Hzt);
                        }
                        boolean zIsEmpty = TextUtils.isEmpty(menuItemC42184Jz33.A07);
                        FbTextView fbTextView2 = c39254IkY.A00;
                        if (zIsEmpty) {
                            fbTextView2.setVisibility(8);
                        } else {
                            fbTextView2.setVisibility(0);
                            fbTextView2.setText(menuItemC42184Jz33.A07);
                            fbTextView2.setSingleLine(!menuItemC42184Jz33.A0A);
                        }
                    }
                    if (itemViewType != 2) {
                        c37903Hzt.getItem(i2);
                        break;
                    }
                    View view222 = c44c.A0I;
                    view222.setTag(null);
                    if (c37903Hzt.getItem(i) == null) {
                    }
                    break;
            }
        } else {
            if (this instanceof C37905Hzv) {
                C37905Hzv c37905Hzv = (C37905Hzv) this;
                switch (c37905Hzv.getItemViewType(i)) {
                    case 0:
                        MenuItem item = c37905Hzv.getItem((i - (AbstractC93744aC.A1X(c37905Hzv.A05, C0RG.A00) ? 1 : 0)) - 1);
                        C37942I1m c37942I1m = (C37942I1m) c44c;
                        C37905Hzv.A00(item, c37942I1m, c37905Hzv);
                        if (item instanceof MenuItemC42184Jz3) {
                            MenuItemC42184Jz3 menuItemC42184Jz34 = (MenuItemC42184Jz3) item;
                            View view3 = ((C37603Htc) c37942I1m).A00;
                            Integer num = menuItemC42184Jz34.A09;
                            if (num == null) {
                                num = C0RG.A01;
                            }
                            C2KC.A01(view3, num);
                            if (TextUtils.isEmpty(menuItemC42184Jz34.getContentDescription())) {
                                StringBuilder sbA0k = AnonymousClass001.A0k();
                                if (!TextUtils.isEmpty(menuItemC42184Jz34.getTitle())) {
                                    AbstractC49542Gf.A08(menuItemC42184Jz34.getTitle(), sbA0k, true);
                                }
                                contentDescription = sbA0k;
                                if (!TextUtils.isEmpty(menuItemC42184Jz34.A07)) {
                                    AbstractC49542Gf.A08(menuItemC42184Jz34.A07, sbA0k, true);
                                    contentDescription = sbA0k;
                                }
                            } else {
                                contentDescription = menuItemC42184Jz34.getContentDescription();
                            }
                            view3.setContentDescription(contentDescription);
                            if (!TextUtils.isEmpty(menuItemC42184Jz34.A07)) {
                                FbTextView fbTextView3 = c37942I1m.A00;
                                fbTextView3.setVisibility(0);
                                fbTextView3.setText(menuItemC42184Jz34.A07);
                                boolean zIsEnabled = menuItemC42184Jz34.isEnabled();
                                int i4 = C01942._name_removed__res_0x7f1f0185;
                                if (zIsEnabled) {
                                    i4 = C01942._name_removed__res_0x7f1f0184;
                                }
                                fbTextView3.setTextAppearance(i4);
                                return;
                            }
                        }
                        c37942I1m.A00.setVisibility(8);
                        return;
                    case 1:
                        C37905Hzv.A00(c37905Hzv.getItem((i - (AbstractC93744aC.A1X(c37905Hzv.A05, C0RG.A00) ? 1 : 0)) - 1), (C37603Htc) c44c, c37905Hzv);
                        return;
                    default:
                        return;
                }
            }
            C24750yX.A0G(c44c, 0);
            View view4 = c44c.A0I;
            C24750yX.A0K(view4, "null cannot be cast to non-null type com.facebook.fbui.menu.PopoverListItemView");
            I0C i0c = (I0C) view4;
            MenuItem item2 = getItem(i);
            if (item2 != null) {
                i0c.A0I(item2);
            }
            if (!i0c.A05) {
                return;
            }
            i0c.A05 = false;
            FbTextView fbTextView4 = i0c.A03;
            if (fbTextView4 != null) {
                fbTextView4.setSingleLine(true);
                i0c.requestLayout();
                i0c.invalidate();
                return;
            }
            C24750yX.A0O("description");
        }
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C4K7
    public C44C Byn(ViewGroup viewGroup, int i) {
        int i2;
        int i3;
        if (!(this instanceof C37903Hzt)) {
            if (!(this instanceof C37905Hzv)) {
                C24750yX.A0G(viewGroup, 0);
                return new C37563Hsw(new I0C(AbstractC93734aB.A0B(viewGroup)));
            }
            C37905Hzv c37905Hzv = (C37905Hzv) this;
            Context context = c37905Hzv.A01;
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
            switch (i) {
                case 0:
                case 6:
                    View viewInflate = layoutInflaterFrom.inflate(C01932._name_removed__res_0x7f1e0226, viewGroup, false);
                    C37942I1m c37942I1m = new C37942I1m(viewInflate);
                    c37942I1m.A00 = AbstractC36435HSq.A0z(viewInflate, R.id._name_removed__res_0x7f0b02e1);
                    return c37942I1m;
                case 1:
                case 5:
                    return new C37603Htc(layoutInflaterFrom.inflate(C01932._name_removed__res_0x7f1e0225, viewGroup, false));
                case 2:
                    if (c37905Hzv.A03.getParent() != null) {
                        AbstractC36435HSq.A0j(c37905Hzv.A03).removeView(c37905Hzv.A03);
                    }
                    return new C37566Hsz(c37905Hzv.A03);
                case 3:
                    return new C37564Hsx(c37905Hzv.A03);
                case 4:
                    View view = new View(context);
                    ECG.A1A(view, -1, context.getResources().getDimensionPixelOffset(2132344832));
                    return new C37565Hsy(view);
                default:
                    throw AnonymousClass001.A0L("Invalid view type for creating view holder.");
            }
        }
        LayoutInflater layoutInflaterFrom2 = LayoutInflater.from(this.A03);
        switch (i) {
            case 0:
                i2 = C01932._name_removed__res_0x7f1e00c4;
                View viewInflate2 = layoutInflaterFrom2.inflate(i2, viewGroup, false);
                C39254IkY c39254IkY = new C39254IkY(viewInflate2);
                c39254IkY.A00 = AbstractC36435HSq.A0z(viewInflate2, R.id._name_removed__res_0x7f0b02e1);
                return c39254IkY;
            case 1:
                return new C37602Htb(layoutInflaterFrom2.inflate(C01932._name_removed__res_0x7f1e00c2, viewGroup, false));
            case 2:
                i3 = C01932._name_removed__res_0x7f1e00c8;
                View viewInflate3 = layoutInflaterFrom2.inflate(i3, viewGroup, false);
                C37584HtI c37584HtI = new C37584HtI(viewInflate3);
                FbTextView fbTextViewA0z = AbstractC36435HSq.A0z(viewInflate3, R.id._name_removed__res_0x7f0b02e6);
                c37584HtI.A00 = fbTextViewA0z;
                fbTextViewA0z.setFocusable(true);
                c37584HtI.A00.setAccessibilityHeading(true);
                return c37584HtI;
            case 3:
                View viewInflate4 = layoutInflaterFrom2.inflate(C01932._name_removed__res_0x7f1e00c7, viewGroup, false);
                C39253IkX c39253IkX = new C39253IkX(viewInflate4);
                ((C39254IkY) c39253IkX).A00 = AbstractC36435HSq.A0z(viewInflate4, R.id._name_removed__res_0x7f0b02e1);
                c39253IkX.A00 = (LinearLayout) viewInflate4.findViewById(R.id._name_removed__res_0x7f0b02e4);
                return c39253IkX;
            case 4:
                i2 = C01932._name_removed__res_0x7f1e00c5;
                View viewInflate22 = layoutInflaterFrom2.inflate(i2, viewGroup, false);
                C39254IkY c39254IkY2 = new C39254IkY(viewInflate22);
                c39254IkY2.A00 = AbstractC36435HSq.A0z(viewInflate22, R.id._name_removed__res_0x7f0b02e1);
                return c39254IkY2;
            case 5:
                i3 = C01932._name_removed__res_0x7f1e00c9;
                View viewInflate32 = layoutInflaterFrom2.inflate(i3, viewGroup, false);
                C37584HtI c37584HtI2 = new C37584HtI(viewInflate32);
                FbTextView fbTextViewA0z2 = AbstractC36435HSq.A0z(viewInflate32, R.id._name_removed__res_0x7f0b02e6);
                c37584HtI2.A00 = fbTextViewA0z2;
                fbTextViewA0z2.setFocusable(true);
                c37584HtI2.A00.setAccessibilityHeading(true);
                return c37584HtI2;
            case 6:
                i2 = C01932._name_removed__res_0x7f1e00c3;
                View viewInflate222 = layoutInflaterFrom2.inflate(i2, viewGroup, false);
                C39254IkY c39254IkY22 = new C39254IkY(viewInflate222);
                c39254IkY22.A00 = AbstractC36435HSq.A0z(viewInflate222, R.id._name_removed__res_0x7f0b02e1);
                return c39254IkY22;
            case 7:
                View viewInflate5 = layoutInflaterFrom2.inflate(C01932._name_removed__res_0x7f1e00c6, viewGroup, false);
                C37583HtH c37583HtH = new C37583HtH(viewInflate5);
                c37583HtH.A00 = (LithoView) viewInflate5.requireViewById(R.id._name_removed__res_0x7f0b02e3);
                return c37583HtH;
            default:
                throw AnonymousClass001.A0L("Invalid view type for creating view holder.");
        }
    }

    @Override // p000X.InterfaceC44227Kt9
    public void CAH(MenuItem menuItem) {
        Iterator it = this.A04.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            int i2 = i + 1;
            if (menuItem != it.next()) {
                i = i2;
            } else if (i > -1) {
                A08(A0K(i));
                return;
            }
        }
        A07();
    }

    @Override // android.view.Menu
    public int addIntentOptions(int i, int i2, int i3, ComponentName componentName, Intent[] intentArr, Intent intent, int i4, MenuItem[] menuItemArr) {
        return 0;
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i) {
        return A00(add(i));
    }

    @Override // android.view.Menu
    public void clear() {
        this.A04.clear();
        A07();
    }

    @Override // android.view.Menu
    public void close() {
        Object obj = this.A01;
        if (obj != null) {
            ((Dialog) obj).dismiss();
        }
    }

    @Override // android.view.Menu
    public MenuItem findItem(int i) {
        MenuItem menuItemFindItem;
        SubMenu subMenu;
        Iterator it = this.A04.iterator();
        while (true) {
            menuItemFindItem = null;
            if (!it.hasNext()) {
                break;
            }
            MenuItem menuItem = (MenuItem) it.next();
            if (menuItem.getItemId() != i) {
                if (menuItem.hasSubMenu() && (subMenu = menuItem.getSubMenu()) != null && (menuItemFindItem = subMenu.findItem(i)) != null) {
                    break;
                }
            } else {
                return menuItem;
            }
        }
        return menuItemFindItem;
    }

    @Override // android.view.Menu
    public MenuItem getItem(int i) {
        for (MenuItem menuItem : this.A04) {
            if (menuItem.isVisible()) {
                i--;
            }
            if (i < 0) {
                return menuItem;
            }
        }
        return null;
    }

    @Override // p000X.C4K7
    public int getItemCount() {
        if (this instanceof C37903Hzt) {
            C37903Hzt c37903Hzt = (C37903Hzt) this;
            return c37903Hzt.A0J() + (c37903Hzt.A04 ? 1 : 0);
        }
        if (!(this instanceof C37905Hzv)) {
            return A0J();
        }
        C37905Hzv c37905Hzv = (C37905Hzv) this;
        return c37905Hzv.A0J() + (AbstractC93744aC.A1X(c37905Hzv.A05, C0RG.A00) ? 1 : 0) + 2;
    }

    @Override // p000X.C4K7
    public long getItemId(int i) {
        if (getItem(i) != null) {
            return r0.getItemId();
        }
        return -1L;
    }

    @Override // android.view.Menu
    public boolean hasVisibleItems() {
        List list = this.A04;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((MenuItem) it.next()).isVisible()) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.view.Menu
    public boolean isShortcutKey(int i, KeyEvent keyEvent) {
        return false;
    }

    @Override // android.view.Menu
    public boolean performIdentifierAction(int i, int i2) {
        MenuItemC42184Jz3 menuItemC42184Jz3;
        MenuItem.OnMenuItemClickListener onMenuItemClickListener;
        MenuItem menuItemFindItem = findItem(i);
        if (!(menuItemFindItem instanceof MenuItemC42184Jz3) || (onMenuItemClickListener = (menuItemC42184Jz3 = (MenuItemC42184Jz3) menuItemFindItem).A04) == null) {
            return false;
        }
        return onMenuItemClickListener.onMenuItemClick(menuItemC42184Jz3);
    }

    @Override // android.view.Menu
    public boolean performShortcut(int i, KeyEvent keyEvent, int i2) {
        return false;
    }

    @Override // android.view.Menu
    public void removeGroup(int i) {
    }

    @Override // android.view.Menu
    public void removeItem(int i) {
        Integer numValueOf;
        List<MenuItem> list = this.A04;
        int i2 = 0;
        for (MenuItem menuItem : list) {
            int i3 = i2 + 1;
            if (menuItem.getItemId() == i) {
                list.remove(i2);
                A09(A0K(i2));
                return;
            }
            if (menuItem.hasSubMenu()) {
                SubMenu subMenu = menuItem.getSubMenu();
                Integer numValueOf2 = null;
                if (subMenu != null) {
                    numValueOf = Integer.valueOf(subMenu.size());
                    subMenu.removeItem(i);
                    numValueOf2 = Integer.valueOf(subMenu.size());
                } else {
                    numValueOf = null;
                }
                if (!C24750yX.areEqual(numValueOf, numValueOf2)) {
                    A08(A0K(i2));
                    return;
                }
            }
            i2 = i3;
        }
    }

    @Override // android.view.Menu
    public void setGroupCheckable(int i, boolean z, boolean z2) {
    }

    @Override // android.view.Menu
    public void setGroupEnabled(int i, boolean z) {
    }

    @Override // android.view.Menu
    public void setGroupVisible(int i, boolean z) {
    }

    @Override // android.view.Menu
    public void setQwertyMode(boolean z) {
    }

    @Override // android.view.Menu
    public int size() {
        return this.A04.size();
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(CharSequence charSequence) {
        return A00(add(charSequence));
    }

    @Override // android.view.Menu
    public /* bridge */ /* synthetic */ MenuItem add(int i, int i2, int i3, int i4) {
        MenuItem menuItemC42184Jz3;
        if (this instanceof C37905Hzv) {
            menuItemC42184Jz3 = new C37906Hzw(this, i2, i3, i4);
        } else {
            menuItemC42184Jz3 = new MenuItemC42184Jz3(this, i2, i3, i4);
        }
        A0O(menuItemC42184Jz3);
        return menuItemC42184Jz3;
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i, int i2, int i3, int i4) {
        MenuItem menuItemC42184Jz3;
        if (this instanceof C37905Hzv) {
            menuItemC42184Jz3 = new C37906Hzw(this, i2, i3, i4);
        } else {
            menuItemC42184Jz3 = new MenuItemC42184Jz3(this, i2, i3, i4);
        }
        A0O(menuItemC42184Jz3);
        return A00(menuItemC42184Jz3);
    }

    @Override // android.view.Menu
    public /* bridge */ /* synthetic */ MenuItem add(int i, int i2, int i3, CharSequence charSequence) {
        MenuItemC42184Jz3 menuItemC42184Jz3A0M = A0M(this, charSequence, i2, i3);
        A0O(menuItemC42184Jz3A0M);
        return menuItemC42184Jz3A0M;
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i, int i2, int i3, CharSequence charSequence) {
        MenuItemC42184Jz3 menuItemC42184Jz3A0M = A0M(this, charSequence, i2, i3);
        A0O(menuItemC42184Jz3A0M);
        return A00(menuItemC42184Jz3A0M);
    }
}
