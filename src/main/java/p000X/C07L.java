package p000X;

import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.facebook.secure.strictmodedi.StrictModeDI;
import dalvik.annotation.optimization.NeverInline;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.07L */
/* loaded from: classes.dex */
public final class C07L {
    public C08M A00;
    public final ArrayList A03 = new ArrayList();
    public final HashMap A01 = new HashMap();
    public final HashMap A02 = new HashMap();

    public static Iterator A00(C0X0 c0x0) {
        return c0x0.A0U.A0B().iterator();
    }

    public int A01(Fragment fragment) {
        View view;
        View view2;
        ViewGroup viewGroup = fragment.mContainer;
        if (viewGroup == null) {
            return -1;
        }
        ArrayList arrayList = this.A03;
        int iIndexOf = arrayList.indexOf(fragment);
        for (int i = iIndexOf - 1; i >= 0; i--) {
            Fragment fragment2 = (Fragment) arrayList.get(i);
            if (fragment2.mContainer == viewGroup && (view2 = fragment2.mView) != null) {
                return viewGroup.indexOfChild(view2) + 1;
            }
        }
        while (true) {
            iIndexOf++;
            if (iIndexOf >= arrayList.size()) {
                return -1;
            }
            Fragment fragment3 = (Fragment) arrayList.get(iIndexOf);
            if (fragment3.mContainer == viewGroup && (view = fragment3.mView) != null) {
                return viewGroup.indexOfChild(view);
            }
        }
    }

    public Fragment A02(int i) {
        ArrayList arrayList = this.A03;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                for (C069408q c069408q : this.A01.values()) {
                    if (c069408q != null) {
                        Fragment fragmentA04 = c069408q.A04();
                        if (fragmentA04.mFragmentId == i) {
                            return fragmentA04;
                        }
                    }
                }
                return null;
            }
            Fragment fragment = (Fragment) arrayList.get(size);
            if (fragment != null && fragment.mFragmentId == i) {
                return fragment;
            }
        }
    }

    public Fragment A03(String str) {
        C069408q c069408q = (C069408q) this.A01.get(str);
        if (c069408q != null) {
            return c069408q.A04();
        }
        return null;
    }

    public Fragment A04(String str) {
        if (str == null) {
            return null;
        }
        ArrayList arrayList = this.A03;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                for (C069408q c069408q : this.A01.values()) {
                    if (c069408q != null) {
                        Fragment fragmentA04 = c069408q.A04();
                        if (str.equals(fragmentA04.mTag)) {
                            return fragmentA04;
                        }
                    }
                }
                return null;
            }
            Fragment fragment = (Fragment) arrayList.get(size);
            if (fragment != null && str.equals(fragment.mTag)) {
                return fragment;
            }
        }
    }

    public Fragment A05(String str) {
        Fragment fragmentFindFragmentByWho;
        Iterator itA11 = AnonymousClass001.A11(this.A01);
        while (itA11.hasNext()) {
            C069408q c069408q = (C069408q) itA11.next();
            if (c069408q != null && (fragmentFindFragmentByWho = c069408q.A04().findFragmentByWho(str)) != null) {
                return fragmentFindFragmentByWho;
            }
        }
        return null;
    }

    public C08M A06() {
        return this.A00;
    }

    public ArrayList A07() {
        ArrayList arrayList = new ArrayList();
        for (Object obj : this.A01.values()) {
            if (obj != null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public ArrayList A08() {
        ArrayList arrayList = new ArrayList();
        for (C069408q c069408q : this.A01.values()) {
            arrayList.add(c069408q != null ? c069408q.A04() : null);
        }
        return arrayList;
    }

    public ArrayList A09() {
        HashMap map = this.A01;
        ArrayList arrayList = new ArrayList(map.size());
        for (C069408q c069408q : map.values()) {
            if (c069408q != null) {
                Fragment fragmentA04 = c069408q.A04();
                this.A02.put(fragmentA04.mWho, c069408q.A02());
                arrayList.add(fragmentA04.mWho);
            }
        }
        return arrayList;
    }

    public ArrayList A0A() {
        ArrayList arrayList = this.A03;
        synchronized (arrayList) {
            if (arrayList.isEmpty()) {
                return null;
            }
            ArrayList arrayList2 = new ArrayList(arrayList.size());
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((Fragment) it.next()).mWho);
            }
            return arrayList2;
        }
    }

    public List A0B() {
        ArrayList arrayList;
        ArrayList arrayList2 = this.A03;
        if (arrayList2.isEmpty()) {
            return Collections.emptyList();
        }
        synchronized (arrayList2) {
            arrayList = new ArrayList(arrayList2);
        }
        return arrayList;
    }

    public void A0C() {
        Iterator it = this.A03.iterator();
        while (it.hasNext()) {
            C069408q c069408q = (C069408q) this.A01.get(((Fragment) it.next()).mWho);
            if (c069408q != null) {
                c069408q.A07();
            }
        }
        for (C069408q c069408q2 : this.A01.values()) {
            if (c069408q2 != null) {
                c069408q2.A07();
                Fragment fragmentA04 = c069408q2.A04();
                if (fragmentA04.mRemoving && !fragmentA04.isInBackStack()) {
                    if (fragmentA04.mBeingSaved) {
                        HashMap map = this.A02;
                        if (!map.containsKey(fragmentA04.mWho)) {
                            map.put(fragmentA04.mWho, c069408q2.A02());
                        }
                    }
                    A0H(c069408q2);
                }
            }
        }
    }

    public void A0D(Fragment fragment) {
        ArrayList arrayList = this.A03;
        if (arrayList.contains(fragment)) {
            throw AnonymousClass001.A0P(AnonymousClass001.A0Z(fragment, "Fragment already added: ", AnonymousClass001.A0k()));
        }
        synchronized (arrayList) {
            arrayList.add(fragment);
        }
        fragment.mAdded = true;
    }

    public void A0E(Fragment fragment) {
        ArrayList arrayList = this.A03;
        synchronized (arrayList) {
            arrayList.remove(fragment);
        }
        fragment.mAdded = false;
    }

    public void A0I(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        String strA0Z = AbstractC10760Rg.A0Z(str, "    ");
        HashMap map = this.A01;
        if (!map.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Active Fragments:");
            Iterator itA11 = AnonymousClass001.A11(map);
            while (itA11.hasNext()) {
                C069408q c069408q = (C069408q) itA11.next();
                printWriter.print(str);
                if (c069408q != null) {
                    Fragment fragmentA04 = c069408q.A04();
                    printWriter.println(fragmentA04);
                    fragmentA04.dump(strA0Z, fileDescriptor, printWriter, strArr);
                } else {
                    printWriter.println(StrictModeDI.empty);
                }
            }
        }
        ArrayList arrayList = this.A03;
        int size = arrayList.size();
        if (size > 0) {
            printWriter.print(str);
            printWriter.println("Added Fragments:");
            int i = 0;
            do {
                Object obj = arrayList.get(i);
                AnonymousClass002.A0G(printWriter, str, i);
                printWriter.println(obj.toString());
                i++;
            } while (i < size);
        }
    }

    public void A0J(List list) {
        this.A03.clear();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                Fragment fragmentA03 = A03(str);
                if (fragmentA03 == null) {
                    throw AnonymousClass001.A0P(AbstractC10760Rg.A0k("No instantiated fragment for (", str, ")"));
                }
                A0D(fragmentA03);
            }
        }
    }

    public void A0G(C069408q c069408q) {
        Fragment fragmentA04 = c069408q.A04();
        String str = fragmentA04.mWho;
        HashMap map = this.A01;
        if (map.get(str) == null) {
            map.put(fragmentA04.mWho, c069408q);
            if (fragmentA04.mRetainInstanceChangedWhileDetached) {
                boolean z = fragmentA04.mRetainInstance;
                C08M c08m = this.A00;
                if (z) {
                    c08m.A06(fragmentA04);
                } else {
                    c08m.A07(fragmentA04);
                }
                fragmentA04.mRetainInstanceChangedWhileDetached = false;
            }
        }
    }

    @NeverInline
    public void A0H(C069408q c069408q) {
        Fragment fragmentA04 = c069408q.A04();
        if (fragmentA04.mRetainInstance) {
            this.A00.A07(fragmentA04);
        }
        HashMap map = this.A01;
        if (map.get(fragmentA04.mWho) == c069408q) {
            map.put(fragmentA04.mWho, null);
        }
    }

    public void A0F(C08M c08m) {
        this.A00 = c08m;
    }
}
