package p000X;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.util.Base64;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.quicksilver.common.sharing.GameAsyncShareExtras;
import com.facebook.quicksilver.common.sharing.GameEntityShareExtras;
import com.facebook.quicksilver.common.sharing.GameShareExtras;
import com.facebook.quicksilver.common.sharing.InstantGameImageShareMedia;
import com.facebook.quicksilver.common.sharing.InstantGameShareMedia;
import com.facebook.resources.p103ui.FbTextView;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.HmM */
/* loaded from: classes8.dex */
public class MenuC37281HmM extends BaseAdapter implements Menu, InterfaceC44227Kt9, AdapterView.OnItemClickListener {
    public Context A00;
    public I03 A01;
    public I03 A02;
    public C273418w A03;
    public List A04;
    public boolean A05;

    private final SubMenuC37908Hzy A00(MenuItem menuItem) {
        Context context = this.A00;
        C24750yX.A0G(context, 1);
        SubMenuC37908Hzy subMenuC37908Hzy = new SubMenuC37908Hzy();
        ((MenuC37281HmM) subMenuC37908Hzy).A00 = context;
        ((MenuC37281HmM) subMenuC37908Hzy).A03 = AbstractC36436HSr.A0f(context);
        subMenuC37908Hzy.A04 = AnonymousClass001.A0t();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        subMenuC37908Hzy.A03 = AbstractC36436HSr.A0f(context);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        subMenuC37908Hzy.A02 = this;
        subMenuC37908Hzy.A01 = menuItem;
        subMenuC37908Hzy.A02(this.A01);
        subMenuC37908Hzy.A03(this.A02);
        ((MenuItemC42184Jz3) menuItem).A05 = subMenuC37908Hzy;
        return subMenuC37908Hzy;
    }

    public final void A01(MenuItemC42184Jz3 menuItemC42184Jz3) {
        int i;
        List list = this.A04;
        if (list.contains(menuItemC42184Jz3)) {
            return;
        }
        Iterator it = list.iterator();
        int i2 = 0;
        while (true) {
            if (!it.hasNext()) {
                list.add(menuItemC42184Jz3);
                i = -1785285878;
                break;
            } else {
                if (((MenuItemC42184Jz3) it.next()).getOrder() > menuItemC42184Jz3.getOrder()) {
                    list.add(i2, menuItemC42184Jz3);
                    i = -217046141;
                    break;
                }
                i2++;
            }
        }
        AbstractC17590kg.A00(this, i);
    }

    public final void A02(I03 i03) {
        if (this.A01 != i03) {
            this.A01 = i03;
            for (MenuItemC42184Jz3 menuItemC42184Jz3 : this.A04) {
                if (menuItemC42184Jz3.hasSubMenu()) {
                    Menu subMenu = menuItemC42184Jz3.getSubMenu();
                    C24750yX.A0K(subMenu, "null cannot be cast to non-null type com.facebook.fbui.menu.PopoverSubMenu");
                    ((MenuC37281HmM) subMenu).A02(i03);
                }
            }
        }
    }

    public final void A03(I03 i03) {
        if (this.A02 != i03) {
            this.A02 = i03;
            for (MenuItemC42184Jz3 menuItemC42184Jz3 : this.A04) {
                if (menuItemC42184Jz3.hasSubMenu()) {
                    Menu subMenu = menuItemC42184Jz3.getSubMenu();
                    C24750yX.A0K(subMenu, "null cannot be cast to non-null type com.facebook.fbui.menu.PopoverSubMenu");
                    ((MenuC37281HmM) subMenu).A03(i03);
                }
            }
        }
    }

    @Override // p000X.InterfaceC44227Kt9
    public void CAH(MenuItem menuItem) {
        AbstractC17590kg.A00(this, 183210099);
    }

    @Override // android.view.Menu
    public /* bridge */ /* synthetic */ MenuItem add(CharSequence charSequence) {
        C24750yX.A0G(charSequence, 0);
        MenuItemC42184Jz3 menuItemC42184Jz3 = new MenuItemC42184Jz3(this, charSequence, 0, 0);
        A01(menuItemC42184Jz3);
        return menuItemC42184Jz3;
    }

    @Override // android.view.Menu
    public int addIntentOptions(int i, int i2, int i3, ComponentName componentName, Intent[] intentArr, Intent intent, int i4, MenuItem[] menuItemArr) {
        return 0;
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(CharSequence charSequence) {
        C24750yX.A0G(charSequence, 0);
        MenuItemC42184Jz3 menuItemC42184Jz3 = new MenuItemC42184Jz3(this, charSequence, 0, 0);
        A01(menuItemC42184Jz3);
        return A00(menuItemC42184Jz3);
    }

    @Override // android.widget.BaseAdapter, android.widget.ListAdapter
    public boolean areAllItemsEnabled() {
        return true;
    }

    @Override // android.view.Menu
    public void clear() {
        this.A04.clear();
        AbstractC17590kg.A00(this, 488129259);
    }

    @Override // android.view.Menu
    public void close() {
        FbUserSession fbUserSession = C19p.A07;
        AbstractC93754aD.A1E(this.A03);
        I03 i03 = this.A02;
        if (i03 != null) {
            i03.A07();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x002c, code lost:
    
        return r0;
     */
    @Override // android.view.Menu
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public MenuItem findItem(int i) {
        SubMenu subMenu;
        Iterator it = this.A04.iterator();
        while (true) {
            MenuItem menuItemFindItem = null;
            if (!it.hasNext()) {
                break;
            }
            MenuItemC42184Jz3 menuItemC42184Jz3 = (MenuItemC42184Jz3) it.next();
            if (menuItemC42184Jz3.getItemId() != i) {
                if (menuItemC42184Jz3.hasSubMenu() && (subMenu = menuItemC42184Jz3.getSubMenu()) != null && (menuItemFindItem = subMenu.findItem(i)) != null) {
                    break;
                }
            } else {
                return menuItemC42184Jz3;
            }
        }
    }

    @Override // android.widget.Adapter
    public int getCount() {
        Iterator it = this.A04.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (((MenuItemC42184Jz3) it.next()).isVisible()) {
                i++;
            }
        }
        return i;
    }

    @Override // android.widget.Adapter, android.view.Menu
    public MenuItem getItem(int i) {
        for (MenuItemC42184Jz3 menuItemC42184Jz3 : this.A04) {
            if (menuItemC42184Jz3.isVisible()) {
                i--;
            }
            if (i < 0) {
                return menuItemC42184Jz3;
            }
        }
        return null;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        if (getItem(i) != null) {
            return r0.getItemId();
        }
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        C24750yX.A0G(viewGroup, 2);
        I0C i0c = view == null ? new I0C(AbstractC93734aB.A0B(viewGroup)) : (I0C) view;
        MenuItem item = getItem(i);
        if (item != null) {
            i0c.A0I(item);
        }
        boolean z = this.A05;
        if (i0c.A05 != z) {
            i0c.A05 = z;
            FbTextView fbTextView = i0c.A03;
            if (fbTextView == null) {
                C24750yX.A0O("description");
                throw C0RU.createAndThrow();
            }
            fbTextView.setSingleLine(!z);
            i0c.requestLayout();
            i0c.invalidate();
        }
        return i0c;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public boolean hasStableIds() {
        return false;
    }

    @Override // android.view.Menu
    public boolean hasVisibleItems() {
        List list = this.A04;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((MenuItemC42184Jz3) it.next()).isVisible()) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.widget.BaseAdapter, android.widget.ListAdapter
    public boolean isEnabled(int i) {
        MenuItem item = getItem(i);
        if (item != null) {
            return item.isEnabled();
        }
        return false;
    }

    @Override // android.view.Menu
    public boolean isShortcutKey(int i, KeyEvent keyEvent) {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01ba  */
    @Override // android.widget.AdapterView.OnItemClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onItemClick(AdapterView adapterView, View view, int i, long j) {
        I03 i03;
        JTS jts;
        int itemId;
        Integer numA01;
        C48286Myd c48286Myd;
        int i2 = i;
        C24750yX.A0G(adapterView, 0);
        if (this.A01 != null) {
            if (adapterView.getAdapter() != this) {
                i2 = i - 1;
            }
            MenuItem item = getItem(i2);
            if (item != null) {
                FbUserSession fbUserSession = C19p.A07;
                AbstractC93754aD.A1E(this.A03);
                if (item instanceof MenuItemC42184Jz3) {
                    MenuItemC42184Jz3 menuItemC42184Jz3 = (MenuItemC42184Jz3) item;
                    if (!menuItemC42184Jz3.isEnabled()) {
                        return;
                    }
                    MenuItem.OnMenuItemClickListener onMenuItemClickListener = menuItemC42184Jz3.A04;
                    if (onMenuItemClickListener == null || !onMenuItemClickListener.onMenuItemClick(menuItemC42184Jz3)) {
                        if (menuItemC42184Jz3.hasSubMenu()) {
                            Menu subMenu = menuItemC42184Jz3.getSubMenu();
                            C24750yX.A0K(subMenu, "null cannot be cast to non-null type com.facebook.fbui.menu.PopoverSubMenu");
                            MenuC37281HmM menuC37281HmM = (MenuC37281HmM) subMenu;
                            I03 i032 = this.A02;
                            if (i032 != null) {
                                i032.A01 = menuC37281HmM;
                                menuC37281HmM.A02(i032);
                                i032.A01.A03(i032);
                                i032.A08();
                                return;
                            }
                            return;
                        }
                        i03 = this.A01;
                        if (i03 != null && (jts = i03.A02) != null) {
                            itemId = item.getItemId();
                            LT8 lt8 = jts.A00;
                            AbstractC40275J7u abstractC40275J7u = lt8.A0I;
                            if (itemId != 120609) {
                                if (abstractC40275J7u != null) {
                                    String str = jts.A03;
                                    String str2 = jts.A04;
                                    InstantGameShareMedia instantGameShareMedia = jts.A01;
                                    String str3 = jts.A02;
                                    C38984Idi c38984Idi = (C38984Idi) abstractC40275J7u;
                                    if (!((C34190GBr) C273418w.A0D(c38984Idi.A03)).A00()) {
                                        ((NP2) AbstractC165627oS.A12(c38984Idi.A00, 132782)).A0J("async_share_failure", "Shouldnt give users an option to share to FB if they cant");
                                        numA01 = C0RG.A0N;
                                    } else if (instantGameShareMedia instanceof InstantGameImageShareMedia) {
                                        NH0 nh0 = c38984Idi.A04;
                                        C48215Mw4 c48215Mw4 = nh0.A09;
                                        if (c48215Mw4 != null) {
                                            String str4 = ((InstantGameImageShareMedia) instantGameShareMedia).A00;
                                            C0M4 c0m4 = c38984Idi.A01;
                                            C1BN.A06((InterfaceC90234Iy) C273318u.A05((Context) ECG.A0s(c0m4), 65552));
                                            Context context = c38984Idi.A00;
                                            C41679Jle c41679Jle = (C41679Jle) AbstractC93744aC.A0c(context, 1, 115642);
                                            Context context2 = (Context) ECG.A0s(c0m4);
                                            C24750yX.A0G(str4, 0);
                                            byte[] bArrDecode = Base64.decode(AbstractC93734aB.A18(str4, AbstractC18130li.A04(str4, ',', 0) + 1), 1);
                                            Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length);
                                            C24750yX.A0C(bitmapDecodeByteArray);
                                            String strA01 = c41679Jle.A01(context2, bitmapDecodeByteArray);
                                            String str5 = c48215Mw4.A0f;
                                            String str6 = c48215Mw4.A0g;
                                            N36 n36 = nh0.A0B;
                                            String strValueOf = String.valueOf(n36 != null ? n36.A00() : null);
                                            N36 n362 = nh0.A0B;
                                            String str7 = n362 != null ? n362.A00 : null;
                                            GameAsyncShareExtras gameAsyncShareExtras = new GameAsyncShareExtras();
                                            ((GameShareExtras) gameAsyncShareExtras).A01 = str5;
                                            ((GameShareExtras) gameAsyncShareExtras).A02 = str6;
                                            ((GameShareExtras) gameAsyncShareExtras).A03 = strValueOf;
                                            ((GameShareExtras) gameAsyncShareExtras).A00 = str7;
                                            numA01 = C0RG.A00;
                                            gameAsyncShareExtras.A01 = numA01;
                                            gameAsyncShareExtras.A06 = str2;
                                            gameAsyncShareExtras.A03 = null;
                                            gameAsyncShareExtras.A04 = strA01;
                                            gameAsyncShareExtras.A05 = str3;
                                            gameAsyncShareExtras.A02 = null;
                                            gameAsyncShareExtras.A00 = null;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            MI7 mi7 = MI7.A04;
                                            nh0.A0O.put(mi7, str);
                                            LT8 lt8A00 = ((C48285Myc) AbstractC93744aC.A0c(context, 1, 132790)).A00();
                                            if (lt8A00 != null) {
                                                C0FM c0fmA0D = C09a.A00().A0D();
                                                Intent intent = new Intent(AnonymousClass000.A00(23));
                                                intent.setExtrasClassLoader(GameEntityShareExtras.class.getClassLoader());
                                                intent.addFlags(1).setPackage("com.facebook.katana").putExtra("extras_game_share_extras", gameAsyncShareExtras);
                                                String str8 = gameAsyncShareExtras.A04;
                                                if (str8 != null) {
                                                    Uri uriA04 = null;
                                                    try {
                                                        uriA04 = C0C4.A04(str8);
                                                    } catch (SecurityException | UnsupportedOperationException unused) {
                                                    }
                                                    intent.setDataAndType(uriA04, "application/instant-games");
                                                }
                                                c0fmA0D.A0D(intent, lt8A00, mi7.code);
                                            } else {
                                                numA01 = C0RG.A1O;
                                            }
                                        }
                                    } else {
                                        ((NP2) AbstractC165627oS.A12(c38984Idi.A00, 132782)).A0J("async_share_failure", "Can't perform custom Video shares on Messenger yet");
                                        numA01 = C0RG.A0C;
                                    }
                                    c48286Myd = lt8.A04;
                                    if (c48286Myd != null) {
                                        C24750yX.A0O("bannerMessageUtil");
                                        throw C0RU.createAndThrow();
                                    }
                                    c48286Myd.A00(numA01);
                                }
                            } else if (abstractC40275J7u != null) {
                                numA01 = abstractC40275J7u.A01(jts.A01, jts.A03, jts.A04, jts.A02);
                                c48286Myd = lt8.A04;
                                if (c48286Myd != null) {
                                }
                            }
                        }
                    }
                } else {
                    i03 = this.A01;
                    if (i03 != null) {
                        itemId = item.getItemId();
                        LT8 lt82 = jts.A00;
                        AbstractC40275J7u abstractC40275J7u2 = lt82.A0I;
                        if (itemId != 120609) {
                        }
                    }
                }
                close();
            }
        }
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
        SubMenu subMenu;
        List<MenuItemC42184Jz3> list = this.A04;
        MenuItemC42184Jz3 menuItemC42184Jz3 = null;
        for (MenuItemC42184Jz3 menuItemC42184Jz32 : list) {
            if (menuItemC42184Jz32.getItemId() == i) {
                menuItemC42184Jz3 = menuItemC42184Jz32;
            } else if (menuItemC42184Jz32.hasSubMenu() && (subMenu = menuItemC42184Jz32.getSubMenu()) != null) {
                subMenu.removeItem(i);
            }
        }
        if (menuItemC42184Jz3 != null) {
            list.remove(menuItemC42184Jz3);
        }
        AbstractC17590kg.A00(this, -1392451349);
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
    public /* bridge */ /* synthetic */ MenuItem add(int i) {
        MenuItemC42184Jz3 menuItemC42184Jz3 = new MenuItemC42184Jz3(this, 0, 0, i);
        A01(menuItemC42184Jz3);
        return menuItemC42184Jz3;
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i) {
        MenuItemC42184Jz3 menuItemC42184Jz3 = new MenuItemC42184Jz3(this, 0, 0, i);
        A01(menuItemC42184Jz3);
        return A00(menuItemC42184Jz3);
    }

    @Override // android.view.Menu
    public /* bridge */ /* synthetic */ MenuItem add(int i, int i2, int i3, CharSequence charSequence) {
        C24750yX.A0G(charSequence, 3);
        MenuItemC42184Jz3 menuItemC42184Jz3 = new MenuItemC42184Jz3(this, charSequence, i2, i3);
        A01(menuItemC42184Jz3);
        return menuItemC42184Jz3;
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i, int i2, int i3, CharSequence charSequence) {
        C24750yX.A0G(charSequence, 3);
        MenuItemC42184Jz3 menuItemC42184Jz3 = new MenuItemC42184Jz3(this, charSequence, i2, i3);
        A01(menuItemC42184Jz3);
        return A00(menuItemC42184Jz3);
    }

    @Override // android.view.Menu
    public /* bridge */ /* synthetic */ MenuItem add(int i, int i2, int i3, int i4) {
        MenuItemC42184Jz3 menuItemC42184Jz3 = new MenuItemC42184Jz3(this, i2, i3, i4);
        A01(menuItemC42184Jz3);
        return menuItemC42184Jz3;
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i, int i2, int i3, int i4) {
        MenuItemC42184Jz3 menuItemC42184Jz3 = new MenuItemC42184Jz3(this, i2, i3, i4);
        A01(menuItemC42184Jz3);
        return A00(menuItemC42184Jz3);
    }
}
