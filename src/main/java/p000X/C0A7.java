package p000X;

import android.os.Bundle;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import dalvik.annotation.optimization.NeverInline;
import java.io.PrintWriter;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.0A7 */
/* loaded from: classes.dex */
public final class C0A7 implements C0M8, C0WG {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public CharSequence A08;
    public CharSequence A09;
    public String A0A;
    public ArrayList A0B;
    public ArrayList A0C;
    public ArrayList A0D;
    public ArrayList A0E;
    public boolean A0F;
    public boolean A0G;
    public boolean A0H;
    public boolean A0I;
    public boolean A0J;
    public final AbstractC11970Wn A0K;
    public final C0X0 A0L;
    public final ClassLoader A0M;

    public void A06() {
        A02(false, true);
    }

    public void A07() {
        A02(true, true);
    }

    public void A0E(int i, int i2) {
        A0F(i, i2, 0, 0);
    }

    public final void A0G(Bundle bundle, Class cls, int i) {
        A0T(A00(bundle, this, cls), null, i);
    }

    public void A0I(Fragment fragment) {
        A0V(new C08050Dk(fragment, 7));
    }

    public void A0O(Fragment fragment, int i) {
        A0U(fragment, null, i, 1);
    }

    public void A0P(Fragment fragment, int i) {
        A0T(fragment, null, i);
    }

    public void A0R(Fragment fragment, String str) {
        A0U(fragment, str, 0, 1);
    }

    public void A0S(Fragment fragment, String str, int i) {
        A0U(fragment, str, i, 1);
    }

    public C0A7(C0A7 c0a7) {
        C0X0 c0x0 = c0a7.A0L;
        AbstractC11970Wn abstractC11970WnA0c = c0x0.A0c();
        AbstractC11930Wj abstractC11930Wj = c0x0.A05;
        ClassLoader classLoader = abstractC11930Wj != null ? abstractC11930Wj.A01.getClassLoader() : null;
        this.A0C = AnonymousClass001.A0t();
        this.A0H = true;
        this.A0G = false;
        this.A0K = abstractC11970WnA0c;
        this.A0M = classLoader;
        Iterator it = c0a7.A0C.iterator();
        while (it.hasNext()) {
            this.A0C.add(new C08050Dk((C08050Dk) it.next()));
        }
        this.A02 = c0a7.A02;
        this.A03 = c0a7.A03;
        this.A04 = c0a7.A04;
        this.A05 = c0a7.A05;
        this.A06 = c0a7.A06;
        this.A0F = c0a7.A0F;
        this.A0H = c0a7.A0H;
        this.A0A = c0a7.A0A;
        this.A00 = c0a7.A00;
        this.A08 = c0a7.A08;
        this.A01 = c0a7.A01;
        this.A09 = c0a7.A09;
        if (c0a7.A0D != null) {
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            this.A0D = arrayListA0t;
            arrayListA0t.addAll(c0a7.A0D);
        }
        if (c0a7.A0E != null) {
            ArrayList arrayListA0t2 = AnonymousClass001.A0t();
            this.A0E = arrayListA0t2;
            arrayListA0t2.addAll(c0a7.A0E);
        }
        this.A0G = c0a7.A0G;
        this.A07 = -1;
        this.A0I = false;
        this.A0L = c0a7.A0L;
        this.A0J = c0a7.A0J;
        this.A07 = c0a7.A07;
        this.A0I = c0a7.A0I;
    }

    public static Fragment A00(Bundle bundle, C0A7 c0a7, Class cls) {
        AbstractC11970Wn abstractC11970Wn = c0a7.A0K;
        if (abstractC11970Wn == null) {
            throw AnonymousClass001.A0P("Creating a Fragment requires that this FragmentTransaction was built with FragmentManager.beginTransaction()");
        }
        ClassLoader classLoader = c0a7.A0M;
        if (classLoader == null) {
            throw AnonymousClass001.A0P("The FragmentManager must be attached to itshost to create a Fragment");
        }
        Fragment fragmentA02 = abstractC11970Wn.A02(classLoader, cls.getName());
        if (bundle != null) {
            fragmentA02.setArguments(bundle);
        }
        return fragmentA02;
    }

    private void A0U(Fragment fragment, String str, int i, int i2) {
        String str2 = fragment.mPreviousWho;
        if (str2 != null) {
            C09V.A09(fragment, str2);
        }
        Class<?> cls = fragment.getClass();
        int modifiers = cls.getModifiers();
        if (cls.isAnonymousClass() || !Modifier.isPublic(modifiers) || (cls.isMemberClass() && !Modifier.isStatic(modifiers))) {
            throw AnonymousClass001.A0P(AbstractC10760Rg.A0k("Fragment ", cls.getCanonicalName(), " must be a public static class to be  properly recreated from instance state."));
        }
        if (str != null) {
            String str3 = fragment.mTag;
            if (str3 != null && !str.equals(str3)) {
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("Can't change tag of fragment ");
                sbA0k.append(fragment);
                sbA0k.append(": was ");
                sbA0k.append(fragment.mTag);
                sbA0k.append(" now ");
                throw AnonymousClass001.A0Q(str, sbA0k);
            }
            fragment.mTag = str;
        }
        if (i != 0) {
            if (i == -1) {
                StringBuilder sbA0k2 = AnonymousClass001.A0k();
                sbA0k2.append("Can't add fragment ");
                sbA0k2.append(fragment);
                sbA0k2.append(" with tag ");
                sbA0k2.append(str);
                throw AnonymousClass001.A0M(" to container view with no id", sbA0k2);
            }
            int i3 = fragment.mFragmentId;
            if (i3 != 0 && i3 != i) {
                StringBuilder sbA0k3 = AnonymousClass001.A0k();
                sbA0k3.append("Can't change container ID of fragment ");
                sbA0k3.append(fragment);
                sbA0k3.append(": was ");
                sbA0k3.append(fragment.mFragmentId);
                sbA0k3.append(" now ");
                sbA0k3.append(i);
                throw AnonymousClass001.A0P(sbA0k3.toString());
            }
            fragment.mFragmentId = i;
            fragment.mContainerId = i;
        }
        A0V(new C08050Dk(fragment, i2));
        fragment.mFragmentManager = this.A0L;
    }

    public int A02(boolean z, boolean z2) {
        if (this.A0J) {
            throw AnonymousClass001.A0P("commit already called");
        }
        if (C0X0.A0N(2)) {
            PrintWriter printWriter = new PrintWriter(new C0XZ());
            A0W(printWriter, "  ", true);
            printWriter.close();
        }
        this.A0J = true;
        this.A07 = this.A0F ? this.A0L.A0a.getAndIncrement() : -1;
        if (z2) {
            this.A0L.A1K(this, z);
        }
        return this.A07;
    }

    public Fragment A03(Fragment fragment, ArrayList arrayList) {
        Fragment fragment2;
        Fragment fragment3 = fragment;
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.A0C;
            if (i >= arrayList2.size()) {
                return fragment3;
            }
            C08050Dk c08050Dk = (C08050Dk) arrayList2.get(i);
            int i2 = c08050Dk.A00;
            if (i2 == 1) {
                fragment2 = c08050Dk.A05;
                arrayList.add(fragment2);
            } else if (i2 == 2) {
                fragment2 = c08050Dk.A05;
                int i3 = fragment2.mContainerId;
                boolean z = false;
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    Fragment fragment4 = (Fragment) arrayList.get(size);
                    if (fragment4.mContainerId == i3) {
                        if (fragment4 == fragment2) {
                            z = true;
                        } else {
                            if (fragment4 == fragment3) {
                                arrayList2.add(i, new C08050Dk(fragment4, 9, true));
                                i++;
                                fragment3 = null;
                            }
                            C08050Dk c08050Dk2 = new C08050Dk(fragment4, 3, true);
                            c08050Dk2.A01 = c08050Dk.A01;
                            c08050Dk2.A03 = c08050Dk.A03;
                            c08050Dk2.A02 = c08050Dk.A02;
                            c08050Dk2.A04 = c08050Dk.A04;
                            arrayList2.add(i, c08050Dk2);
                            arrayList.remove(fragment4);
                            i++;
                        }
                    }
                }
                if (z) {
                    arrayList2.remove(i);
                    i--;
                } else {
                    c08050Dk.A00 = 1;
                    c08050Dk.A08 = true;
                    arrayList.add(fragment2);
                }
            } else if (i2 == 3 || i2 == 6) {
                arrayList.remove(c08050Dk.A05);
                Fragment fragment5 = c08050Dk.A05;
                if (fragment5 == fragment3) {
                    arrayList2.add(i, new C08050Dk(fragment5, 9));
                    i++;
                    fragment3 = null;
                }
            } else {
                if (i2 != 7) {
                    if (i2 == 8) {
                        arrayList2.add(i, new C08050Dk(fragment3, 9, true));
                        c08050Dk.A08 = true;
                        i++;
                        fragment3 = c08050Dk.A05;
                    }
                }
                fragment2 = c08050Dk.A05;
                arrayList.add(fragment2);
            }
            i++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Fragment A04(Fragment fragment, ArrayList arrayList) {
        ArrayList arrayList2 = this.A0C;
        for (int size = arrayList2.size() - 1; size >= 0; size--) {
            C08050Dk c08050Dk = (C08050Dk) arrayList2.get(size);
            int i = c08050Dk.A00;
            if (i == 1) {
                arrayList.remove(c08050Dk.A05);
            } else if (i != 3) {
                switch (i) {
                    case 6:
                        arrayList.add(c08050Dk.A05);
                        break;
                    case 8:
                        fragment = null;
                        break;
                    case 9:
                        fragment = c08050Dk.A05;
                        break;
                    case 10:
                        c08050Dk.A06 = c08050Dk.A07;
                        break;
                }
            }
        }
        return fragment;
    }

    public void A05() {
        ArrayList arrayList = this.A0C;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                return;
            }
            C08050Dk c08050Dk = (C08050Dk) arrayList.get(size);
            if (c08050Dk.A08) {
                if (c08050Dk.A00 == 8) {
                    c08050Dk.A08 = false;
                    size--;
                    arrayList.remove(size);
                } else {
                    int i = c08050Dk.A05.mContainerId;
                    c08050Dk.A00 = 2;
                    c08050Dk.A08 = false;
                    for (int i2 = size - 1; i2 >= 0; i2--) {
                        C08050Dk c08050Dk2 = (C08050Dk) arrayList.get(i2);
                        if (c08050Dk2.A08 && c08050Dk2.A05.mContainerId == i) {
                            arrayList.remove(i2);
                            size--;
                        }
                    }
                }
            }
        }
    }

    public void A0A() {
        if (this.A0F) {
            throw AnonymousClass001.A0P("This transaction is already being added to the back stack");
        }
        this.A0H = false;
    }

    public void A0B() {
        C0X0 c0x0;
        ArrayList arrayList = this.A0C;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            C08050Dk c08050Dk = (C08050Dk) arrayList.get(i);
            Fragment fragment = c08050Dk.A05;
            if (fragment != null) {
                fragment.mBeingSaved = this.A0I;
                fragment.setPopDirection(false);
                fragment.setNextTransition(this.A06);
                fragment.setSharedElementNames(this.A0D, this.A0E);
            }
            int i2 = c08050Dk.A00;
            switch (i2) {
                case 1:
                    fragment.setAnimations(c08050Dk.A01, c08050Dk.A02, c08050Dk.A03, c08050Dk.A04);
                    C0X0 c0x02 = this.A0L;
                    c0x02.A1E(fragment, false);
                    c0x02.A0e(fragment);
                    continue;
                case 2:
                default:
                    throw AbstractC10760Rg.A03("Unknown cmd: ", i2);
                case 3:
                    fragment.setAnimations(c08050Dk.A01, c08050Dk.A02, c08050Dk.A03, c08050Dk.A04);
                    this.A0L.A19(fragment);
                    continue;
                case 4:
                    fragment.setAnimations(c08050Dk.A01, c08050Dk.A02, c08050Dk.A03, c08050Dk.A04);
                    this.A0L.A17(fragment);
                    continue;
                case 5:
                    fragment.setAnimations(c08050Dk.A01, c08050Dk.A02, c08050Dk.A03, c08050Dk.A04);
                    this.A0L.A1E(fragment, false);
                    C0X0.A0F(fragment);
                    continue;
                case 6:
                    fragment.setAnimations(c08050Dk.A01, c08050Dk.A02, c08050Dk.A03, c08050Dk.A04);
                    this.A0L.A15(fragment);
                    continue;
                case 7:
                    fragment.setAnimations(c08050Dk.A01, c08050Dk.A02, c08050Dk.A03, c08050Dk.A04);
                    C0X0 c0x03 = this.A0L;
                    c0x03.A1E(fragment, false);
                    c0x03.A14(fragment);
                    continue;
                case 8:
                    c0x0 = this.A0L;
                    break;
                case 9:
                    c0x0 = this.A0L;
                    fragment = null;
                    break;
                case 10:
                    this.A0L.A1D(fragment, c08050Dk.A06);
                    continue;
            }
            c0x0.A1B(fragment);
        }
    }

    public void A0C() {
        C0X0 c0x0;
        ArrayList arrayList = this.A0C;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            C08050Dk c08050Dk = (C08050Dk) arrayList.get(size);
            Fragment fragment = c08050Dk.A05;
            if (fragment != null) {
                fragment.mBeingSaved = this.A0I;
                fragment.setPopDirection(true);
                int i = this.A06;
                int i2 = 8194;
                if (i != 4097) {
                    i2 = 4097;
                    if (i != 8194) {
                        i2 = 4100;
                        if (i != 8197) {
                            if (i != 4099) {
                                i2 = 8197;
                                if (i != 4100) {
                                    i2 = 0;
                                }
                            } else {
                                i2 = 4099;
                            }
                        }
                    }
                }
                fragment.setNextTransition(i2);
                fragment.setSharedElementNames(this.A0E, this.A0D);
            }
            int i3 = c08050Dk.A00;
            switch (i3) {
                case 1:
                    fragment.setAnimations(c08050Dk.A01, c08050Dk.A02, c08050Dk.A03, c08050Dk.A04);
                    C0X0 c0x02 = this.A0L;
                    c0x02.A1E(fragment, true);
                    c0x02.A19(fragment);
                    continue;
                case 2:
                default:
                    throw AbstractC10760Rg.A03("Unknown cmd: ", i3);
                case 3:
                    fragment.setAnimations(c08050Dk.A01, c08050Dk.A02, c08050Dk.A03, c08050Dk.A04);
                    this.A0L.A0e(fragment);
                    continue;
                case 4:
                    fragment.setAnimations(c08050Dk.A01, c08050Dk.A02, c08050Dk.A03, c08050Dk.A04);
                    C0X0.A0F(fragment);
                    continue;
                case 5:
                    fragment.setAnimations(c08050Dk.A01, c08050Dk.A02, c08050Dk.A03, c08050Dk.A04);
                    C0X0 c0x03 = this.A0L;
                    c0x03.A1E(fragment, true);
                    c0x03.A17(fragment);
                    continue;
                case 6:
                    fragment.setAnimations(c08050Dk.A01, c08050Dk.A02, c08050Dk.A03, c08050Dk.A04);
                    this.A0L.A14(fragment);
                    continue;
                case 7:
                    fragment.setAnimations(c08050Dk.A01, c08050Dk.A02, c08050Dk.A03, c08050Dk.A04);
                    C0X0 c0x04 = this.A0L;
                    c0x04.A1E(fragment, true);
                    c0x04.A15(fragment);
                    continue;
                case 8:
                    c0x0 = this.A0L;
                    fragment = null;
                    break;
                case 9:
                    c0x0 = this.A0L;
                    break;
                case 10:
                    this.A0L.A1D(fragment, c08050Dk.A07);
                    continue;
            }
            c0x0.A1B(fragment);
        }
    }

    public void A0D(int i) {
        if (this.A0F) {
            ArrayList arrayList = this.A0C;
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                Fragment fragment = ((C08050Dk) arrayList.get(i2)).A05;
                if (fragment != null) {
                    fragment.mBackStackNesting += i;
                }
            }
        }
    }

    public void A0F(int i, int i2, int i3, int i4) {
        this.A02 = i;
        this.A03 = i2;
        this.A04 = i3;
        this.A05 = i4;
    }

    public final void A0H(ViewGroup viewGroup, Fragment fragment, String str) {
        fragment.mContainer = viewGroup;
        fragment.mInDynamicContainer = true;
        A0S(fragment, str, viewGroup.getId());
    }

    public void A0J(Fragment fragment) {
        C0X0 c0x0 = fragment.mFragmentManager;
        if (c0x0 != null && c0x0 != this.A0L) {
            throw A01(fragment, "Cannot detach Fragment attached to a different FragmentManager. Fragment ");
        }
        A0V(new C08050Dk(fragment, 6));
    }

    public void A0K(Fragment fragment) {
        C0X0 c0x0 = fragment.mFragmentManager;
        if (c0x0 != null && c0x0 != this.A0L) {
            throw A01(fragment, "Cannot hide Fragment attached to a different FragmentManager. Fragment ");
        }
        A0V(new C08050Dk(fragment, 4));
    }

    @NeverInline
    public void A0L(Fragment fragment) {
        C0X0 c0x0 = fragment.mFragmentManager;
        if (c0x0 != null && c0x0 != this.A0L) {
            throw A01(fragment, "Cannot remove Fragment attached to a different FragmentManager. Fragment ");
        }
        A0V(new C08050Dk(fragment, 3));
    }

    public void A0M(Fragment fragment) {
        C0X0 c0x0 = fragment.mFragmentManager;
        if (c0x0 != null && c0x0 != this.A0L) {
            throw A01(fragment, "Cannot setPrimaryNavigation for Fragment attached to a different FragmentManager. Fragment ");
        }
        A0V(new C08050Dk(fragment, 8));
    }

    public void A0N(Fragment fragment) {
        C0X0 c0x0 = fragment.mFragmentManager;
        if (c0x0 != null && c0x0 != this.A0L) {
            throw A01(fragment, "Cannot show Fragment attached to a different FragmentManager. Fragment ");
        }
        A0V(new C08050Dk(fragment, 5));
    }

    public void A0Q(Fragment fragment, Lifecycle.State state) {
        C0X0 c0x0 = fragment.mFragmentManager;
        C0X0 c0x02 = this.A0L;
        if (c0x0 != c0x02) {
            throw AnonymousClass002.A05(c0x02, "Cannot setMaxLifecycle for Fragment not attached to FragmentManager ", AnonymousClass001.A0k());
        }
        A0V(new C08050Dk(fragment, state));
    }

    public void A0T(Fragment fragment, String str, int i) {
        if (i == 0) {
            throw AnonymousClass001.A0L("Must use non-zero containerViewId");
        }
        A0U(fragment, str, i, 2);
    }

    public void A0V(C08050Dk c08050Dk) {
        this.A0C.add(c08050Dk);
        c08050Dk.A01 = this.A02;
        c08050Dk.A02 = this.A03;
        c08050Dk.A03 = this.A04;
        c08050Dk.A04 = this.A05;
    }

    public void A0W(PrintWriter printWriter, String str, boolean z) {
        String strA0V;
        if (z) {
            printWriter.print(str);
            printWriter.print("mName=");
            printWriter.print(this.A0A);
            printWriter.print(" mIndex=");
            printWriter.print(this.A07);
            printWriter.print(" mCommitted=");
            printWriter.println(this.A0J);
            if (this.A06 != 0) {
                printWriter.print(str);
                printWriter.print("mTransition=#");
                AnonymousClass001.A19(printWriter, this.A06);
            }
            if (this.A02 != 0 || this.A03 != 0) {
                printWriter.print(str);
                printWriter.print("mEnterAnim=#");
                AnonymousClass001.A19(printWriter, this.A02);
                printWriter.print(" mExitAnim=#");
                printWriter.println(Integer.toHexString(this.A03));
            }
            if (this.A04 != 0 || this.A05 != 0) {
                printWriter.print(str);
                printWriter.print("mPopEnterAnim=#");
                AnonymousClass001.A19(printWriter, this.A04);
                printWriter.print(" mPopExitAnim=#");
                printWriter.println(Integer.toHexString(this.A05));
            }
            if (this.A01 != 0 || this.A09 != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbTitleRes=#");
                AnonymousClass001.A19(printWriter, this.A01);
                printWriter.print(" mBreadCrumbTitleText=");
                printWriter.println(this.A09);
            }
            if (this.A00 != 0 || this.A08 != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbShortTitleRes=#");
                AnonymousClass001.A19(printWriter, this.A00);
                printWriter.print(" mBreadCrumbShortTitleText=");
                printWriter.println(this.A08);
            }
        }
        ArrayList arrayList = this.A0C;
        if (arrayList.isEmpty()) {
            return;
        }
        printWriter.print(str);
        printWriter.println("Operations:");
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            C08050Dk c08050Dk = (C08050Dk) arrayList.get(i);
            int i2 = c08050Dk.A00;
            switch (i2) {
                case 0:
                    strA0V = "NULL";
                    break;
                case 1:
                    strA0V = "ADD";
                    break;
                case 2:
                    strA0V = "REPLACE";
                    break;
                case 3:
                    strA0V = "REMOVE";
                    break;
                case 4:
                    strA0V = "HIDE";
                    break;
                case 5:
                    strA0V = "SHOW";
                    break;
                case 6:
                    strA0V = "DETACH";
                    break;
                case 7:
                    strA0V = "ATTACH";
                    break;
                case 8:
                    strA0V = "SET_PRIMARY_NAV";
                    break;
                case 9:
                    strA0V = "UNSET_PRIMARY_NAV";
                    break;
                case 10:
                    strA0V = "OP_SET_MAX_LIFECYCLE";
                    break;
                default:
                    strA0V = AbstractC10760Rg.A0V("cmd=", i2);
                    break;
            }
            printWriter.print(str);
            printWriter.print("  Op #");
            printWriter.print(i);
            printWriter.print(": ");
            printWriter.print(strA0V);
            printWriter.print(" ");
            printWriter.println(c08050Dk.A05);
            if (z) {
                if (c08050Dk.A01 != 0 || c08050Dk.A02 != 0) {
                    printWriter.print(str);
                    printWriter.print("enterAnim=#");
                    AnonymousClass001.A19(printWriter, c08050Dk.A01);
                    printWriter.print(" exitAnim=#");
                    printWriter.println(Integer.toHexString(c08050Dk.A02));
                }
                if (c08050Dk.A03 != 0 || c08050Dk.A04 != 0) {
                    printWriter.print(str);
                    printWriter.print("popEnterAnim=#");
                    AnonymousClass001.A19(printWriter, c08050Dk.A03);
                    printWriter.print(" popExitAnim=#");
                    printWriter.println(Integer.toHexString(c08050Dk.A04));
                }
            }
        }
    }

    @NeverInline
    public void A0X(String str) {
        if (!this.A0H) {
            throw AnonymousClass001.A0P("This FragmentTransaction is not allowed to be added to the back stack.");
        }
        this.A0F = true;
        this.A0A = str;
    }

    public String toString() {
        StringBuilder sbA0l = AnonymousClass001.A0l(128);
        AnonymousClass001.A1C(this, "BackStackEntry{", sbA0l);
        int i = this.A07;
        if (i >= 0) {
            sbA0l.append(" #");
            sbA0l.append(i);
        }
        String str = this.A0A;
        if (str != null) {
            sbA0l.append(" ");
            sbA0l.append(str);
        }
        return AnonymousClass001.A0e("}", sbA0l);
    }

    public static IllegalStateException A01(Object obj, String str) {
        return new IllegalStateException(AbstractC10760Rg.A0k(str, obj.toString(), " is already attached to a FragmentManager."));
    }

    public void A08() {
        A0A();
        this.A0L.A1L(this, false);
    }

    public void A09() {
        A0A();
        this.A0L.A1L(this, true);
    }

    @Override // p000X.C0M8
    public boolean AVj(ArrayList arrayList, ArrayList arrayList2) {
        arrayList.add(this);
        arrayList2.add(false);
        if (!this.A0F) {
            return true;
        }
        this.A0L.A09.add(this);
        return true;
    }

    public C0A7(C0X0 c0x0) {
        ClassLoader classLoader;
        AbstractC11970Wn abstractC11970WnA0c = c0x0.A0c();
        AbstractC11930Wj abstractC11930Wj = c0x0.A05;
        if (abstractC11930Wj != null) {
            classLoader = abstractC11930Wj.A01.getClassLoader();
        } else {
            classLoader = null;
        }
        this.A0C = new ArrayList();
        this.A0H = true;
        this.A0G = false;
        this.A0K = abstractC11970WnA0c;
        this.A0M = classLoader;
        this.A07 = -1;
        this.A0I = false;
        this.A0L = c0x0;
    }
}
