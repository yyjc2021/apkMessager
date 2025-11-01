package p000X;

import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ComponentInfo;
import android.content.pm.PackageItemInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewConfiguration;
import java.lang.ref.Reference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public class K2O implements C0TS {
    public static final int[] A0O = {1, 4, 5, 3, 2, 0};
    public Drawable A01;
    public View A02;
    public InterfaceC44405Kw9 A03;
    public K2Q A04;
    public CharSequence A05;
    public ArrayList A06;
    public ArrayList A07;
    public ArrayList A08;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0E;
    public ArrayList A0G;
    public boolean A0K;
    public final Context A0M;
    public final Resources A0N;
    public int A00 = 0;
    public boolean A0D = false;
    public boolean A0J = false;
    public boolean A0L = false;
    public boolean A0I = false;
    public ArrayList A0F = AnonymousClass001.A0t();
    public CopyOnWriteArrayList A09 = new CopyOnWriteArrayList();
    public boolean A0H = false;

    public K2O(Context context) {
        this.A0M = context;
        Resources resources = context.getResources();
        this.A0N = resources;
        this.A07 = AnonymousClass001.A0t();
        this.A0G = AnonymousClass001.A0t();
        this.A0B = true;
        this.A06 = AnonymousClass001.A0t();
        this.A08 = AnonymousClass001.A0t();
        this.A0A = true;
        this.A0E = resources.getConfiguration().keyboard != 1 && ViewConfiguration.get(this.A0M).shouldShowMenuShortcutsWhenKeyboardPresent();
    }

    private K2Q A00(KeyEvent keyEvent, int i) {
        ArrayList arrayList = this.A0F;
        arrayList.clear();
        A02(keyEvent, arrayList, i);
        if (arrayList.isEmpty()) {
            return null;
        }
        int metaState = keyEvent.getMetaState();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        keyEvent.getKeyData(keyData);
        int size = arrayList.size();
        if (size == 1) {
            return AbstractC36435HSq.A0n(arrayList, 0);
        }
        boolean zA0F = A0F();
        for (int i2 = 0; i2 < size; i2++) {
            K2Q k2qA0n = AbstractC36435HSq.A0n(arrayList, i2);
            char alphabeticShortcut = zA0F ? k2qA0n.getAlphabeticShortcut() : k2qA0n.getNumericShortcut();
            char[] cArr = keyData.meta;
            if ((alphabeticShortcut == cArr[0] && (metaState & 2) == 0) || ((alphabeticShortcut == cArr[2] && (metaState & 2) != 0) || (zA0F && alphabeticShortcut == '\b' && i == 67))) {
                return k2qA0n;
            }
        }
        return null;
    }

    private K2Q A01(CharSequence charSequence, int i, int i2, int i3) {
        int i4;
        int i5 = ((-65536) & i3) >> 16;
        if (i5 >= 0) {
            int[] iArr = A0O;
            if (i5 < 6) {
                int i6 = (i3 & 65535) | (iArr[i5] << 16);
                int i7 = this.A00;
                K2Q k2q = new K2Q();
                k2q.A09 = 4096;
                k2q.A08 = 4096;
                k2q.A05 = 0;
                k2q.A0C = null;
                k2q.A0D = null;
                k2q.A0K = false;
                k2q.A0L = false;
                k2q.A0N = false;
                k2q.A03 = 16;
                k2q.A0M = false;
                k2q.A0G = this;
                k2q.A06 = i2;
                k2q.A04 = i;
                k2q.A02 = i3;
                k2q.A07 = i6;
                k2q.A0J = charSequence;
                k2q.A0A = i7;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                ArrayList arrayList = this.A07;
                int size = arrayList.size();
                while (true) {
                    size--;
                    if (size < 0) {
                        i4 = 0;
                        break;
                    }
                    if (AbstractC36435HSq.A0n(arrayList, size).A07 <= i6) {
                        i4 = size + 1;
                        break;
                    }
                }
                arrayList.add(i4, k2q);
                A0C(true);
                return k2q;
            }
        }
        throw AnonymousClass001.A0L("order does not contain a valid category.");
    }

    private void A02(KeyEvent keyEvent, List list, int i) {
        char numericShortcut;
        int numericModifiers;
        boolean zA0F = A0F();
        int modifiers = keyEvent.getModifiers();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        if (keyEvent.getKeyData(keyData) || i == 67) {
            ArrayList arrayList = this.A07;
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                K2Q k2qA0n = AbstractC36435HSq.A0n(arrayList, i2);
                if (k2qA0n.hasSubMenu()) {
                    ((K2O) k2qA0n.getSubMenu()).A02(keyEvent, list, i);
                }
                if (zA0F) {
                    numericShortcut = k2qA0n.getAlphabeticShortcut();
                    numericModifiers = k2qA0n.getAlphabeticModifiers();
                } else {
                    numericShortcut = k2qA0n.getNumericShortcut();
                    numericModifiers = k2qA0n.getNumericModifiers();
                }
                if ((modifiers & 69647) == (numericModifiers & 69647) && numericShortcut != 0) {
                    char[] cArr = keyData.meta;
                    if ((numericShortcut == cArr[0] || numericShortcut == cArr[2] || (zA0F && numericShortcut == '\b' && i == 67)) && k2qA0n.isEnabled()) {
                        list.add(k2qA0n);
                    }
                }
            }
        }
    }

    public K2O A03() {
        return this instanceof SubMenuC37368Hor ? ((SubMenuC37368Hor) this).A00.A03() : this;
    }

    public ArrayList A04() {
        if (this.A0B) {
            ArrayList arrayList = this.A0G;
            arrayList.clear();
            ArrayList arrayList2 = this.A07;
            int size = arrayList2.size();
            for (int i = 0; i < size; i++) {
                K2Q k2qA0n = AbstractC36435HSq.A0n(arrayList2, i);
                if (k2qA0n.isVisible()) {
                    arrayList.add(k2qA0n);
                }
            }
            this.A0B = false;
            this.A0A = true;
        }
        return this.A0G;
    }

    public void A05() {
        ArrayList arrayListA04 = A04();
        if (this.A0A) {
            CopyOnWriteArrayList copyOnWriteArrayList = this.A09;
            Iterator it = copyOnWriteArrayList.iterator();
            boolean zAUu = false;
            while (it.hasNext()) {
                Reference reference = (Reference) it.next();
                InterfaceC44602KzM interfaceC44602KzM = (InterfaceC44602KzM) reference.get();
                if (interfaceC44602KzM == null) {
                    copyOnWriteArrayList.remove(reference);
                } else {
                    zAUu |= interfaceC44602KzM.AUu();
                }
            }
            ArrayList arrayList = this.A06;
            arrayList.clear();
            if (zAUu) {
                ArrayList arrayList2 = this.A08;
                arrayList2.clear();
                int size = arrayListA04.size();
                for (int i = 0; i < size; i++) {
                    K2Q k2qA0n = AbstractC36435HSq.A0n(arrayListA04, i);
                    ArrayList arrayList3 = arrayList2;
                    if ((k2qA0n.A03 & 32) == 32) {
                        arrayList3 = arrayList;
                    }
                    arrayList3.add(k2qA0n);
                }
            } else {
                ArrayList arrayList4 = this.A08;
                arrayList4.clear();
                arrayList4.addAll(A04());
            }
            this.A0A = false;
        }
    }

    public void A06() {
        this.A0D = false;
        if (this.A0J) {
            this.A0J = false;
            A0C(this.A0L);
        }
    }

    public void A07() {
        if (this.A0D) {
            return;
        }
        this.A0D = true;
        this.A0J = false;
        this.A0L = false;
    }

    public void A08(Context context, InterfaceC44602KzM interfaceC44602KzM) {
        this.A09.add(AbstractC93734aB.A1C(interfaceC44602KzM));
        interfaceC44602KzM.BTd(context, this);
        this.A0A = true;
    }

    public void A09(Bundle bundle) {
        String strA0h;
        MenuItem menuItemFindItem;
        int itemId;
        if (this instanceof SubMenuC37368Hor) {
            K2Q k2q = ((SubMenuC37368Hor) this).A01;
            strA0h = (k2q == null || (itemId = k2q.getItemId()) == 0) ? null : AbstractC10760Rg.A0h("android:menu:actionviewstates", ":", itemId);
        } else {
            strA0h = "android:menu:actionviewstates";
        }
        SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray(strA0h);
        int size = size();
        for (int i = 0; i < size; i++) {
            MenuItem item = getItem(i);
            View actionView = item.getActionView();
            if (actionView != null && actionView.getId() != -1) {
                actionView.restoreHierarchyState(sparseParcelableArray);
            }
            if (item.hasSubMenu()) {
                ((K2O) item.getSubMenu()).A09(bundle);
            }
        }
        int i2 = bundle.getInt("android:menu:expandedactionview");
        if (i2 <= 0 || (menuItemFindItem = findItem(i2)) == null) {
            return;
        }
        menuItemFindItem.expandActionView();
    }

    public void A0A(Bundle bundle) {
        String strA0h;
        int itemId;
        int size = size();
        SparseArray<? extends Parcelable> sparseArrayA0f = null;
        for (int i = 0; i < size; i++) {
            MenuItem item = getItem(i);
            View actionView = item.getActionView();
            if (actionView != null && actionView.getId() != -1) {
                if (sparseArrayA0f == null) {
                    sparseArrayA0f = AbstractC36435HSq.A0f();
                }
                actionView.saveHierarchyState(sparseArrayA0f);
                if (item.isActionViewExpanded()) {
                    bundle.putInt("android:menu:expandedactionview", item.getItemId());
                }
            }
            if (item.hasSubMenu()) {
                ((K2O) item.getSubMenu()).A0A(bundle);
            }
        }
        if (sparseArrayA0f != null) {
            if (this instanceof SubMenuC37368Hor) {
                K2Q k2q = ((SubMenuC37368Hor) this).A01;
                strA0h = (k2q == null || (itemId = k2q.getItemId()) == 0) ? null : AbstractC10760Rg.A0h("android:menu:actionviewstates", ":", itemId);
            } else {
                strA0h = "android:menu:actionviewstates";
            }
            bundle.putSparseParcelableArray(strA0h, sparseArrayA0f);
        }
    }

    public void A0B(InterfaceC44602KzM interfaceC44602KzM) {
        CopyOnWriteArrayList copyOnWriteArrayList = this.A09;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            Reference reference = (Reference) it.next();
            Object obj = reference.get();
            if (obj == null || obj == interfaceC44602KzM) {
                copyOnWriteArrayList.remove(reference);
            }
        }
    }

    public void A0C(boolean z) {
        if (this.A0D) {
            this.A0J = true;
            if (z) {
                this.A0L = true;
                return;
            }
            return;
        }
        if (z) {
            this.A0B = true;
            this.A0A = true;
        }
        CopyOnWriteArrayList copyOnWriteArrayList = this.A09;
        if (copyOnWriteArrayList.isEmpty()) {
            return;
        }
        A07();
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            Reference reference = (Reference) it.next();
            InterfaceC44602KzM interfaceC44602KzM = (InterfaceC44602KzM) reference.get();
            if (interfaceC44602KzM == null) {
                copyOnWriteArrayList.remove(reference);
            } else {
                interfaceC44602KzM.DIW();
            }
        }
        A06();
    }

    public final void A0D(boolean z) {
        if (this.A0I) {
            return;
        }
        this.A0I = true;
        CopyOnWriteArrayList copyOnWriteArrayList = this.A09;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            Reference reference = (Reference) it.next();
            InterfaceC44602KzM interfaceC44602KzM = (InterfaceC44602KzM) reference.get();
            if (interfaceC44602KzM == null) {
                copyOnWriteArrayList.remove(reference);
            } else {
                interfaceC44602KzM.Bvy(this, z);
            }
        }
        this.A0I = false;
    }

    public boolean A0E() {
        return this instanceof SubMenuC37368Hor ? ((SubMenuC37368Hor) this).A00.A0E() : this.A0H;
    }

    public boolean A0F() {
        return this instanceof SubMenuC37368Hor ? ((SubMenuC37368Hor) this).A00.A0F() : this.A0K;
    }

    public boolean A0G() {
        return this instanceof SubMenuC37368Hor ? ((SubMenuC37368Hor) this).A00.A0G() : this.A0E;
    }

    public boolean A0H(MenuItem menuItem, K2O k2o) {
        InterfaceC44405Kw9 interfaceC44405Kw9 = this.A03;
        return interfaceC44405Kw9 != null && interfaceC44405Kw9.CEm(menuItem, k2o);
    }

    /* JADX WARN: Removed duplicated region for block: B:89:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0035 A[PHI: r7
      0x0035: PHI (r7v5 boolean) = (r7v3 boolean), (r7v2 boolean), (r7v6 boolean) binds: [B:124:0x00a9, B:100:0x0043, B:93:0x0033] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A0I(MenuItem menuItem, InterfaceC44602KzM interfaceC44602KzM, int i) {
        boolean z;
        K2Q k2q = (K2Q) menuItem;
        if (k2q == null || !k2q.isEnabled()) {
            return false;
        }
        MenuItem.OnMenuItemClickListener onMenuItemClickListener = k2q.A0E;
        boolean zExpandActionView = true;
        if (onMenuItemClickListener == null || !onMenuItemClickListener.onMenuItemClick(k2q)) {
            K2O k2o = k2q.A0G;
            if (!k2o.A0H(k2q, k2o)) {
                Intent intent = k2q.A0B;
                if (intent != null) {
                    try {
                        k2o.A0M.startActivity(intent);
                    } catch (ActivityNotFoundException e) {
                        Log.e("MenuItemImpl", "Can't find activity to handle intent; ignoring", e);
                    }
                } else {
                    C0U8 c0u8 = k2q.A0I;
                    if (c0u8 == null || !((ActionProviderVisibilityListenerC37409Hq1) c0u8).A01.onPerformDefaultAction()) {
                        zExpandActionView = false;
                    }
                }
            }
        }
        C0U8 c0u82 = k2q.A0I;
        if (c0u82 != null) {
            z = ((ActionProviderVisibilityListenerC37409Hq1) c0u82).A01.hasSubMenu();
        }
        if (k2q.A01()) {
            zExpandActionView |= k2q.expandActionView();
            if (zExpandActionView) {
                A0D(true);
            }
        } else if (k2q.hasSubMenu() || z) {
            if ((i & 4) == 0) {
                A0D(false);
            }
            if (!k2q.hasSubMenu()) {
                SubMenuC37368Hor subMenuC37368Hor = new SubMenuC37368Hor(this.A0M);
                subMenuC37368Hor.A00 = this;
                subMenuC37368Hor.A01 = k2q;
                k2q.A0H = subMenuC37368Hor;
                subMenuC37368Hor.setHeaderTitle(k2q.getTitle());
            }
            SubMenuC37368Hor subMenuC37368Hor2 = (SubMenuC37368Hor) k2q.getSubMenu();
            if (z) {
                ((ActionProviderVisibilityListenerC37409Hq1) c0u82).A01.onPrepareSubMenu(subMenuC37368Hor2);
            }
            CopyOnWriteArrayList copyOnWriteArrayList = this.A09;
            if (!copyOnWriteArrayList.isEmpty()) {
                zCXQ = interfaceC44602KzM != null ? interfaceC44602KzM.CXQ(subMenuC37368Hor2) : false;
                Iterator it = copyOnWriteArrayList.iterator();
                while (it.hasNext()) {
                    Reference reference = (Reference) it.next();
                    InterfaceC44602KzM interfaceC44602KzM2 = (InterfaceC44602KzM) reference.get();
                    if (interfaceC44602KzM2 == null) {
                        copyOnWriteArrayList.remove(reference);
                    } else if (!zCXQ) {
                        zCXQ = interfaceC44602KzM2.CXQ(subMenuC37368Hor2);
                    }
                }
            }
            zExpandActionView |= zCXQ;
            if (!zExpandActionView) {
            }
        } else if ((i & 1) == 0) {
        }
        return zExpandActionView;
    }

    public boolean A0J(K2Q k2q) {
        if (this instanceof SubMenuC37368Hor) {
            return ((SubMenuC37368Hor) this).A00.A0J(k2q);
        }
        CopyOnWriteArrayList copyOnWriteArrayList = this.A09;
        boolean zAGl = false;
        if (copyOnWriteArrayList.isEmpty() || this.A04 != k2q) {
            return false;
        }
        A07();
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            Reference reference = (Reference) it.next();
            InterfaceC44602KzM interfaceC44602KzM = (InterfaceC44602KzM) reference.get();
            if (interfaceC44602KzM == null) {
                copyOnWriteArrayList.remove(reference);
            } else {
                zAGl = interfaceC44602KzM.AGl(k2q);
                if (zAGl) {
                    break;
                }
            }
        }
        A06();
        if (!zAGl) {
            return zAGl;
        }
        this.A04 = null;
        return zAGl;
    }

    public boolean A0K(K2Q k2q) {
        if (this instanceof SubMenuC37368Hor) {
            return ((SubMenuC37368Hor) this).A00.A0K(k2q);
        }
        CopyOnWriteArrayList copyOnWriteArrayList = this.A09;
        boolean zASq = false;
        if (copyOnWriteArrayList.isEmpty()) {
            return false;
        }
        A07();
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            Reference reference = (Reference) it.next();
            InterfaceC44602KzM interfaceC44602KzM = (InterfaceC44602KzM) reference.get();
            if (interfaceC44602KzM == null) {
                copyOnWriteArrayList.remove(reference);
            } else {
                zASq = interfaceC44602KzM.ASq(k2q);
                if (zASq) {
                    break;
                }
            }
        }
        A06();
        if (!zASq) {
            return zASq;
        }
        this.A04 = k2q;
        return zASq;
    }

    @Override // android.view.Menu
    public MenuItem add(int i) {
        return A01(this.A0N.getString(i), 0, 0, 0);
    }

    @Override // android.view.Menu
    public int addIntentOptions(int i, int i2, int i3, ComponentName componentName, Intent[] intentArr, Intent intent, int i4, MenuItem[] menuItemArr) {
        PackageManager packageManager = this.A0M.getPackageManager();
        List<ResolveInfo> listQueryIntentActivityOptions = packageManager.queryIntentActivityOptions(componentName, intentArr, intent, 0);
        int iA05 = AbstractC22359AkK.A05(listQueryIntentActivityOptions);
        if ((i4 & 1) == 0) {
            removeGroup(i);
        }
        for (int i5 = 0; i5 < iA05; i5++) {
            ResolveInfo resolveInfo = listQueryIntentActivityOptions.get(i5);
            Intent intent2 = new Intent(resolveInfo.specificIndex < 0 ? intent : intentArr[resolveInfo.specificIndex]);
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            intent2.setComponent(new ComponentName(((PackageItemInfo) ((ComponentInfo) activityInfo).applicationInfo).packageName, ((PackageItemInfo) activityInfo).name));
            MenuItem intent3 = add(i, i2, i3, resolveInfo.loadLabel(packageManager)).setIcon(resolveInfo.loadIcon(packageManager)).setIntent(intent2);
            if (menuItemArr != null && resolveInfo.specificIndex >= 0) {
                menuItemArr[resolveInfo.specificIndex] = intent3;
            }
        }
        return iA05;
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i) {
        return addSubMenu(0, 0, 0, this.A0N.getString(i));
    }

    @Override // android.view.Menu
    public void clear() {
        K2Q k2q = this.A04;
        if (k2q != null) {
            A0J(k2q);
        }
        this.A07.clear();
        A0C(true);
    }

    public void clearHeader() {
        this.A01 = null;
        this.A05 = null;
        this.A02 = null;
        A0C(false);
    }

    @Override // android.view.Menu
    public void close() {
        A0D(true);
    }

    @Override // android.view.Menu
    public MenuItem findItem(int i) {
        int size = size();
        for (int i2 = 0; i2 < size; i2++) {
            MenuItem menuItemA0n = AbstractC36435HSq.A0n(this.A07, i2);
            if (menuItemA0n.getItemId() == i || (menuItemA0n.hasSubMenu() && (menuItemA0n = menuItemA0n.getSubMenu().findItem(i)) != null)) {
                return menuItemA0n;
            }
        }
        return null;
    }

    @Override // android.view.Menu
    public MenuItem getItem(int i) {
        return (MenuItem) this.A07.get(i);
    }

    @Override // android.view.Menu
    public boolean hasVisibleItems() {
        if (!this.A0C) {
            int size = size();
            for (int i = 0; i < size; i++) {
                if (!AbstractC36435HSq.A0n(this.A07, i).isVisible()) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // android.view.Menu
    public boolean isShortcutKey(int i, KeyEvent keyEvent) {
        return A00(keyEvent, i) != null;
    }

    @Override // android.view.Menu
    public boolean performIdentifierAction(int i, int i2) {
        return A0I(findItem(i), null, i2);
    }

    @Override // android.view.Menu
    public boolean performShortcut(int i, KeyEvent keyEvent, int i2) {
        K2Q k2qA00 = A00(keyEvent, i);
        boolean zA0I = k2qA00 != null ? A0I(k2qA00, null, i2) : false;
        if ((i2 & 2) != 0) {
            A0D(true);
        }
        return zA0I;
    }

    @Override // android.view.Menu
    public void removeGroup(int i) {
        int size = size();
        for (int i2 = 0; i2 < size; i2++) {
            ArrayList arrayList = this.A07;
            if (AbstractC36435HSq.A0n(arrayList, i2).getGroupId() == i) {
                if (i2 >= 0) {
                    int size2 = arrayList.size() - i2;
                    int i3 = 0;
                    while (true) {
                        int i4 = i3 + 1;
                        if (i3 >= size2 || AbstractC36435HSq.A0n(arrayList, i2).getGroupId() != i) {
                            break;
                        }
                        if (i2 < arrayList.size()) {
                            arrayList.remove(i2);
                        }
                        i3 = i4;
                    }
                    A0C(true);
                    return;
                }
                return;
            }
        }
    }

    @Override // android.view.Menu
    public void removeItem(int i) {
        int size = size();
        for (int i2 = 0; i2 < size; i2++) {
            ArrayList arrayList = this.A07;
            if (AbstractC36435HSq.A0n(arrayList, i2).getItemId() == i) {
                if (i2 < 0 || i2 >= arrayList.size()) {
                    return;
                }
                arrayList.remove(i2);
                A0C(true);
                return;
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupCheckable(int i, boolean z, boolean z2) {
        ArrayList arrayList = this.A07;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            K2Q k2qA0n = AbstractC36435HSq.A0n(arrayList, i2);
            if (k2qA0n.getGroupId() == i) {
                k2qA0n.A03 = AbstractC36437HSs.A03(z2 ? 1 : 0) | (k2qA0n.A03 & (-5));
                k2qA0n.setCheckable(z);
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupDividerEnabled(boolean z) {
        if (this instanceof SubMenuC37368Hor) {
            ((SubMenuC37368Hor) this).A00.setGroupDividerEnabled(z);
        } else {
            this.A0H = z;
        }
    }

    @Override // android.view.Menu
    public void setGroupEnabled(int i, boolean z) {
        ArrayList arrayList = this.A07;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            K2Q k2qA0n = AbstractC36435HSq.A0n(arrayList, i2);
            if (k2qA0n.getGroupId() == i) {
                k2qA0n.setEnabled(z);
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupVisible(int i, boolean z) {
        ArrayList arrayList = this.A07;
        int size = arrayList.size();
        boolean z2 = false;
        for (int i2 = 0; i2 < size; i2++) {
            K2Q k2qA0n = AbstractC36435HSq.A0n(arrayList, i2);
            if (k2qA0n.getGroupId() == i) {
                int i3 = k2qA0n.A03;
                int iA01 = AbstractC165627oS.A01(z ? 1 : 0) | (i3 & (-9));
                k2qA0n.A03 = iA01;
                if (i3 != iA01) {
                    z2 = true;
                }
            }
        }
        if (z2) {
            A0C(true);
        }
    }

    @Override // android.view.Menu
    public void setQwertyMode(boolean z) {
        if (this instanceof SubMenuC37368Hor) {
            ((SubMenuC37368Hor) this).A00.setQwertyMode(z);
        } else {
            this.A0K = z;
            A0C(false);
        }
    }

    @Override // android.view.Menu
    public int size() {
        return this.A07.size();
    }

    @Override // android.view.Menu
    public MenuItem add(CharSequence charSequence) {
        return A01(charSequence, 0, 0, 0);
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(CharSequence charSequence) {
        return addSubMenu(0, 0, 0, charSequence);
    }

    @Override // android.view.Menu
    public MenuItem add(int i, int i2, int i3, int i4) {
        return A01(this.A0N.getString(i4), i, i2, i3);
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i, int i2, int i3, CharSequence charSequence) {
        K2Q k2qA01 = A01(charSequence, i, i2, i3);
        SubMenuC37368Hor subMenuC37368Hor = new SubMenuC37368Hor(this.A0M);
        subMenuC37368Hor.A00 = this;
        subMenuC37368Hor.A01 = k2qA01;
        k2qA01.A0H = subMenuC37368Hor;
        subMenuC37368Hor.setHeaderTitle(k2qA01.getTitle());
        return subMenuC37368Hor;
    }

    @Override // android.view.Menu
    public MenuItem add(int i, int i2, int i3, CharSequence charSequence) {
        return A01(charSequence, i, i2, i3);
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i, int i2, int i3, int i4) {
        return addSubMenu(i, i2, i3, this.A0N.getString(i4));
    }
}
