package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.util.Log;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.IntentSenderRequest;
import androidx.fragment.app.BackStackRecordState;
import androidx.fragment.app.BackStackState;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentContainerView;
import androidx.fragment.app.FragmentManager$LaunchedFragmentInfo;
import androidx.fragment.app.FragmentManagerState;
import androidx.fragment.app.FragmentState;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.savedstate.SavedStateRegistry;
import com.facebook.orca.R;
import com.facebook.secure.strictmodedi.StrictModeDI;
import dalvik.annotation.optimization.NeverInline;
import java.io.FileDescriptor;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.0X0 */
/* loaded from: classes.dex */
public abstract class C0X0 {
    public Fragment A02;
    public AbstractC09160Jf A03;
    public AbstractC11930Wj A05;
    public C08M A06;
    public boolean A0B;
    public C08B A0D;
    public AbstractC10740Re A0E;
    public AbstractC10740Re A0F;
    public AbstractC10740Re A0G;
    public Fragment A0H;
    public ArrayList A0K;
    public ArrayList A0L;
    public ArrayList A0M;
    public ArrayList A0N;
    public boolean A0O;
    public boolean A0P;
    public boolean A0Q;
    public boolean A0R;
    public final C0U1 A0c;
    public final C0U1 A0d;
    public final C0U1 A0e;
    public final C0U1 A0f;
    public boolean mExecutingActions;
    public final ArrayList A0V = AnonymousClass001.A0t();
    public final C07L A0U = new C07L();
    public ArrayList A09 = AnonymousClass001.A0t();
    public final C07M A0S = new C07M(this);
    public C0A7 A01 = null;
    public boolean A0C = false;
    public final C0RY A0b = new C17Q(this);
    public final AtomicInteger A0a = new AtomicInteger();
    public final Map A0W = Collections.synchronizedMap(AnonymousClass001.A0w());
    public final Map A0Y = Collections.synchronizedMap(AnonymousClass001.A0w());
    public final Map A0X = Collections.synchronizedMap(AnonymousClass001.A0w());
    public ArrayList A0A = AnonymousClass001.A0t();
    public final C07N A0T = new C07N(this);
    public final CopyOnWriteArrayList A0Z = new CopyOnWriteArrayList();
    public final C0KC A0g = new C07O(this);
    public int A00 = -1;
    public AbstractC11970Wn A04 = null;
    public AbstractC11970Wn A0I = new AbstractC11970Wn() { // from class: X.07P
        public C07P() {
        }

        @Override // p000X.AbstractC11970Wn
        public Fragment A02(ClassLoader classLoader, String str) {
            return AbstractC09160Jf.A00(this.A00.A05.A01, str);
        }
    };
    public C0KL A0J = new C0KL() { // from class: X.07Q
        public C07Q() {
        }
    };
    public ArrayDeque A08 = new ArrayDeque();
    public Runnable A07 = new Runnable() { // from class: X.07R
        public static final String __redex_internal_original_name = "FragmentManager$5";

        public C07R() {
        }

        @Override // java.lang.Runnable
        public void run() {
            this.A00.A1R(true);
        }
    };

    public static Fragment A03(View view) {
        while (view != null) {
            Fragment fragmentA04 = A04(view);
            if (fragmentA04 != null) {
                return fragmentA04;
            }
            Object parent = view.getParent();
            view = parent instanceof View ? (View) parent : null;
        }
        return null;
    }

    private void A07() {
        this.mExecutingActions = false;
        this.A0M.clear();
        this.A0N.clear();
    }

    public static void A0I(C0X0 c0x0, int i) {
        try {
            c0x0.mExecutingActions = true;
            for (C069408q c069408q : c0x0.A0U.A01.values()) {
                if (c069408q != null) {
                    c069408q.A00 = i;
                }
            }
            c0x0.A0B(i, false);
            Iterator it = c0x0.A05().iterator();
            while (it.hasNext()) {
                ((AbstractC07570Bk) it.next()).A0A();
            }
            c0x0.mExecutingActions = false;
            c0x0.A1R(true);
        } catch (Throwable th) {
            c0x0.mExecutingActions = false;
            throw th;
        }
    }

    public static boolean A0S(C0X0 c0x0, String str, int i, int i2) {
        c0x0.A1R(false);
        c0x0.A0M(true);
        Fragment fragment = c0x0.A02;
        if (fragment != null && i < 0 && str == null && fragment.getChildFragmentManager().A1T()) {
            return true;
        }
        ArrayList arrayList = c0x0.A0N;
        ArrayList arrayList2 = c0x0.A0M;
        boolean zA1b = c0x0.A1b(str, arrayList, arrayList2, i, i2);
        if (zA1b) {
            c0x0.mExecutingActions = true;
            try {
                c0x0.A0K(arrayList, arrayList2);
            } finally {
                c0x0.A07();
            }
        }
        c0x0.A0A();
        c0x0.A08();
        c0x0.A0U.A01.values().removeAll(Collections.singleton(null));
        return zA1b;
    }

    public void A0j() {
        this.A0Q = false;
        this.A0R = false;
        this.A06.A0A(false);
        A0I(this, 4);
    }

    public void A0k() {
        this.A0Q = false;
        this.A0R = false;
        this.A06.A0A(false);
        A0I(this, 0);
    }

    public void A0l() {
        this.A0Q = false;
        this.A0R = false;
        this.A06.A0A(false);
        A0I(this, 1);
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:143:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0m() {
        boolean zA0B;
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        AbstractC10740Re abstractC10740Re;
        Iterator it;
        this.A0B = true;
        A1R(true);
        A0H(this);
        AbstractC11930Wj abstractC11930Wj = this.A05;
        if (!(abstractC11930Wj instanceof ViewModelStoreOwner)) {
            Context context = abstractC11930Wj.A01;
            if (context instanceof Activity) {
                zA0B = !((Activity) context).isChangingConfigurations();
            }
            it = this.A0W.values().iterator();
            while (it.hasNext()) {
                Iterator it2 = ((BackStackState) it.next()).A00.iterator();
                while (it2.hasNext()) {
                    this.A0U.A06().A09(AnonymousClass001.A0h(it2));
                }
            }
            A0I(this, -1);
            obj = this.A05;
            if (obj instanceof C4Dy) {
                ((C4Dy) obj).CpI(this.A0f);
            }
            obj2 = this.A05;
            if (obj2 instanceof AnonymousClass479) {
                ((AnonymousClass479) obj2).Cp9(this.A0c);
            }
            obj3 = this.A05;
            if (obj3 instanceof C49A) {
                ((C49A) obj3).CpD(this.A0d);
            }
            obj4 = this.A05;
            if (obj4 instanceof C4FE) {
                ((C4FE) obj4).CpE(this.A0e);
            }
            obj5 = this.A05;
            if ((obj5 instanceof InterfaceC09340Ke) && this.A0H == null) {
                ((InterfaceC09340Ke) obj5).Cp5(this.A0g);
            }
            this.A05 = null;
            this.A03 = null;
            this.A0H = null;
            if (this.A0D != null) {
                Iterator it3 = this.A0b.A02.iterator();
                while (it3.hasNext()) {
                    ((C0LT) it3.next()).cancel();
                }
                this.A0D = null;
            }
            abstractC10740Re = this.A0F;
            if (abstractC10740Re == null) {
                abstractC10740Re.A00();
                this.A0G.A00();
                this.A0E.A00();
                return;
            }
            return;
        }
        zA0B = this.A0U.A06().A0B();
        if (zA0B) {
            it = this.A0W.values().iterator();
            while (it.hasNext()) {
            }
        }
        A0I(this, -1);
        obj = this.A05;
        if (obj instanceof C4Dy) {
        }
        obj2 = this.A05;
        if (obj2 instanceof AnonymousClass479) {
        }
        obj3 = this.A05;
        if (obj3 instanceof C49A) {
        }
        obj4 = this.A05;
        if (obj4 instanceof C4FE) {
        }
        obj5 = this.A05;
        if (obj5 instanceof InterfaceC09340Ke) {
            ((InterfaceC09340Ke) obj5).Cp5(this.A0g);
        }
        this.A05 = null;
        this.A03 = null;
        this.A0H = null;
        if (this.A0D != null) {
        }
        abstractC10740Re = this.A0F;
        if (abstractC10740Re == null) {
        }
    }

    public void A0p() {
        this.A0Q = false;
        this.A0R = false;
        this.A06.A0A(false);
        A0I(this, 7);
    }

    public void A0q() {
        this.A0Q = false;
        this.A0R = false;
        this.A06.A0A(false);
        A0I(this, 5);
    }

    public void A0r() {
        this.A0R = true;
        this.A06.A0A(true);
        A0I(this, 4);
    }

    public void A0s() {
        A1R(true);
        A09();
    }

    public void A0t() {
        this.A0C = true;
        A1R(true);
        this.A0C = false;
        C0A7 c0a7 = this.A01;
        if (c0a7 == null) {
            if (this.A0b.A01) {
                A1T();
                return;
            } else {
                this.A0D.A03();
                return;
            }
        }
        ArrayList arrayList = this.A0A;
        if (!arrayList.isEmpty()) {
            LinkedHashSet linkedHashSet = new LinkedHashSet(A06(c0a7));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                C0NN c0nn = (C0NN) it.next();
                Iterator it2 = linkedHashSet.iterator();
                while (it2.hasNext()) {
                    c0nn.Bqx((Fragment) it2.next(), true);
                }
            }
        }
        Iterator it3 = this.A01.A0C.iterator();
        while (it3.hasNext()) {
            Fragment fragment = ((C08050Dk) it3.next()).A05;
            if (fragment != null) {
                fragment.mTransitioning = false;
            }
        }
        Iterator it4 = A0i(AnonymousClass001.A0v(Collections.singletonList(this.A01)), 0, 1).iterator();
        while (it4.hasNext()) {
            AbstractC07570Bk abstractC07570Bk = (AbstractC07570Bk) it4.next();
            List list = abstractC07570Bk.A05;
            AbstractC07570Bk.A07(abstractC07570Bk, list);
            AbstractC07570Bk.A06(abstractC07570Bk, list);
        }
        Iterator it5 = this.A01.A0C.iterator();
        while (it5.hasNext()) {
            Fragment fragment2 = ((C08050Dk) it5.next()).A05;
            if (fragment2 != null && fragment2.mContainer == null) {
                A0f(fragment2).A07();
            }
        }
        this.A01 = null;
        A0A();
    }

    public void A0v() {
        A1K(new C12050Wv(this, null, -1, 0), false);
    }

    public void A0w(int i, boolean z) {
        if (i < 0) {
            throw AbstractC10760Rg.A03("Bad id: ", i);
        }
        A1K(new C12050Wv(this, null, i, 1), z);
    }

    public void A0x(Intent intent, IntentSender intentSender, Bundle bundle, Fragment fragment, int i, int i2, int i3, int i4) throws IntentSender.SendIntentException {
        Intent intent2 = intent;
        if (this.A0G == null) {
            AbstractC11930Wj abstractC11930Wj = this.A05;
            C24750yX.A0G(intentSender, 1);
            if (i != -1) {
                throw AnonymousClass001.A0P("Starting intent sender with a requestCode requires a FragmentActivity host");
            }
            Activity activity = abstractC11930Wj.A00;
            if (activity == null) {
                throw AnonymousClass001.A0P("Starting intent sender with a requestCode requires a FragmentActivity host");
            }
            activity.startIntentSenderForResult(intentSender, -1, intent2, i2, i3, i4, bundle);
            return;
        }
        if (bundle != null) {
            if (intent == null) {
                intent2 = new Intent();
                intent2.putExtra("androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE", true);
            }
            intent2.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundle);
        }
        C24750yX.A0G(intentSender, 1);
        IntentSenderRequest intentSenderRequest = new IntentSenderRequest(intent2, intentSender, i2, i3);
        String str = fragment.mWho;
        FragmentManager$LaunchedFragmentInfo fragmentManager$LaunchedFragmentInfo = new FragmentManager$LaunchedFragmentInfo();
        fragmentManager$LaunchedFragmentInfo.A01 = str;
        fragmentManager$LaunchedFragmentInfo.A00 = i;
        this.A08.addLast(fragmentManager$LaunchedFragmentInfo);
        this.A0G.A02(intentSenderRequest);
    }

    public void A1O(String str, int i) {
        A1K(new C12050Wv(this, str, -1, i), false);
    }

    public boolean A1T() {
        return A0S(this, null, -1, 0);
    }

    public boolean A1Y(Fragment fragment) {
        if (fragment != null) {
            C0X0 c0x0 = fragment.mFragmentManager;
            if (!fragment.equals(c0x0.A02) || !A1Y(c0x0.A0H)) {
                return false;
            }
        }
        return true;
    }

    public boolean A1a(String str, ArrayList arrayList, ArrayList arrayList2) {
        IllegalArgumentException illegalArgumentExceptionA05;
        Object next;
        int i;
        int iA00 = A00(str, -1, true);
        if (iA00 < 0) {
            return false;
        }
        int i2 = iA00;
        while (true) {
            ArrayList arrayList3 = this.A09;
            if (i2 < arrayList3.size()) {
                C0A7 c0a7 = (C0A7) arrayList3.get(i2);
                if (!c0a7.A0G) {
                    StringBuilder sbA0n = AnonymousClass001.A0n("saveBackStack(\"");
                    sbA0n.append(str);
                    sbA0n.append("\") included FragmentTransactions must use setReorderingAllowed(true) to ensure that the back stack can be restored as an atomic operation. Found ");
                    sbA0n.append(c0a7);
                    illegalArgumentExceptionA05 = AnonymousClass001.A0M(" that did not use setReorderingAllowed(true).", sbA0n);
                    break;
                }
                i2++;
            } else {
                HashSet hashSetA0x = AnonymousClass001.A0x();
                int i3 = iA00;
                while (true) {
                    ArrayList arrayList4 = this.A09;
                    if (i3 >= arrayList4.size()) {
                        ArrayDeque arrayDeque = new ArrayDeque(hashSetA0x);
                        while (!arrayDeque.isEmpty()) {
                            Fragment fragment = (Fragment) arrayDeque.removeFirst();
                            if (fragment.mRetainInstance) {
                                StringBuilder sbA0n2 = AnonymousClass001.A0n("saveBackStack(\"");
                                sbA0n2.append(str);
                                sbA0n2.append("\") must not contain retained fragments. Found ");
                                sbA0n2.append(hashSetA0x.contains(fragment) ? "direct reference to retained " : "retained child ");
                                illegalArgumentExceptionA05 = AnonymousClass002.A05(fragment, "fragment ", sbA0n2);
                            } else {
                                Iterator it = fragment.mChildFragmentManager.A0U.A08().iterator();
                                while (it.hasNext()) {
                                    Object next2 = it.next();
                                    if (next2 != null) {
                                        arrayDeque.addLast(next2);
                                    }
                                }
                            }
                        }
                        ArrayList arrayListA0t = AnonymousClass001.A0t();
                        Iterator it2 = hashSetA0x.iterator();
                        while (it2.hasNext()) {
                            arrayListA0t.add(((Fragment) it2.next()).mWho);
                        }
                        ArrayList arrayList5 = this.A09;
                        ArrayList arrayListA0u = AnonymousClass001.A0u(arrayList5.size() - iA00);
                        for (int i4 = iA00; i4 < arrayList5.size(); i4++) {
                            arrayListA0u.add(null);
                        }
                        BackStackState backStackState = new BackStackState();
                        backStackState.A00 = arrayListA0t;
                        backStackState.A01 = arrayListA0u;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        for (int size = arrayList5.size() - 1; size >= iA00; size--) {
                            C0A7 c0a72 = (C0A7) this.A09.remove(size);
                            C0A7 c0a73 = new C0A7(c0a72);
                            c0a73.A05();
                            arrayListA0u.set(size - iA00, new BackStackRecordState(c0a73));
                            c0a72.A0I = true;
                            arrayList.add(c0a72);
                            arrayList2.add(true);
                        }
                        this.A0W.put(str, backStackState);
                        return true;
                    }
                    C0A7 c0a74 = (C0A7) arrayList4.get(i3);
                    HashSet hashSetA0x2 = AnonymousClass001.A0x();
                    HashSet hashSetA0x3 = AnonymousClass001.A0x();
                    Iterator it3 = c0a74.A0C.iterator();
                    while (it3.hasNext()) {
                        C08050Dk c08050Dk = (C08050Dk) it3.next();
                        Fragment fragment2 = c08050Dk.A05;
                        if (fragment2 != null) {
                            if (!c08050Dk.A08 || (i = c08050Dk.A00) == 1 || i == 2 || i == 8) {
                                hashSetA0x.add(fragment2);
                                hashSetA0x2.add(fragment2);
                            }
                            int i5 = c08050Dk.A00;
                            if (i5 == 1 || i5 == 2) {
                                hashSetA0x3.add(fragment2);
                            }
                        }
                    }
                    hashSetA0x2.removeAll(hashSetA0x3);
                    if (hashSetA0x2.isEmpty()) {
                        i3++;
                    } else {
                        StringBuilder sbA0n3 = AnonymousClass001.A0n("saveBackStack(\"");
                        sbA0n3.append(str);
                        sbA0n3.append("\") must be self contained and not reference fragments from non-saved FragmentTransactions. Found reference to fragment");
                        int size2 = hashSetA0x2.size();
                        StringBuilder sbA0k = AnonymousClass001.A0k();
                        if (size2 == 1) {
                            sbA0k.append(" ");
                            next = hashSetA0x2.iterator().next();
                        } else {
                            sbA0k.append("s ");
                            next = hashSetA0x2;
                        }
                        sbA0n3.append(AnonymousClass001.A0b(next, sbA0k));
                        sbA0n3.append(" in ");
                        sbA0n3.append(c0a74);
                        illegalArgumentExceptionA05 = AnonymousClass001.A0M(" that were previously added to the FragmentManager through a separate FragmentTransaction.", sbA0n3);
                    }
                }
            }
        }
        A0J(this, illegalArgumentExceptionA05);
        throw C0RU.createAndThrow();
    }

    public boolean A1b(String str, ArrayList arrayList, ArrayList arrayList2, int i, int i2) {
        int iA00 = A00(str, i, AnonymousClass001.A1N(i2 & 1));
        if (iA00 < 0) {
            return false;
        }
        ArrayList arrayList3 = this.A09;
        for (int size = arrayList3.size() - 1; size >= iA00; size--) {
            arrayList.add(arrayList3.remove(size));
            arrayList2.add(true);
        }
        return true;
    }

    public boolean A1c(ArrayList arrayList, ArrayList arrayList2) {
        ArrayList arrayList3 = this.A09;
        if (arrayList3.isEmpty()) {
            return false;
        }
        C0A7 c0a7 = (C0A7) arrayList3.get(arrayList3.size() - 1);
        this.A01 = c0a7;
        Iterator it = c0a7.A0C.iterator();
        while (it.hasNext()) {
            Fragment fragment = ((C08050Dk) it.next()).A05;
            if (fragment != null) {
                fragment.mTransitioning = true;
            }
        }
        return A1b(null, arrayList, arrayList2, -1, 0);
    }

    private int A00(String str, int i, boolean z) {
        ArrayList arrayList = this.A09;
        if (arrayList.isEmpty()) {
            return -1;
        }
        if (str == null && i < 0) {
            if (z) {
                return 0;
            }
            return arrayList.size() - 1;
        }
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            C0A7 c0a7 = (C0A7) arrayList.get(size);
            if ((str != null && str.equals(c0a7.A0A)) || (i >= 0 && i == c0a7.A07)) {
                break;
            }
        }
        if (!z) {
            if (size != arrayList.size() - 1) {
                return size + 1;
            }
            return -1;
        }
        while (size > 0) {
            int i2 = size - 1;
            C0A7 c0a72 = (C0A7) arrayList.get(i2);
            if ((str == null || !str.equals(c0a72.A0A)) && (i < 0 || i != c0a72.A07)) {
                break;
            }
            size = i2;
        }
        return size;
    }

    private ViewGroup A01(Fragment fragment) {
        ViewGroup viewGroup = fragment.mContainer;
        if (viewGroup != null) {
            return viewGroup;
        }
        if (fragment.mContainerId <= 0 || !this.A03.A02()) {
            return null;
        }
        View viewA01 = this.A03.A01(fragment.mContainerId);
        if (viewA01 instanceof ViewGroup) {
            return (ViewGroup) viewA01;
        }
        return null;
    }

    private HashSet A05() {
        HashSet hashSet = new HashSet();
        Iterator it = this.A0U.A07().iterator();
        while (it.hasNext()) {
            ViewGroup viewGroup = ((C069408q) it.next()).A04().mContainer;
            if (viewGroup != null) {
                C24750yX.A0G(A0g(), 1);
                Object tag = viewGroup.getTag(R.id._name_removed__res_0x7f0b14fe);
                if (!(tag instanceof AbstractC07570Bk)) {
                    tag = new C07580Bl(viewGroup);
                    viewGroup.setTag(R.id._name_removed__res_0x7f0b14fe, tag);
                }
                hashSet.add(tag);
            }
        }
        return hashSet;
    }

    private void A08() {
        if (this.A0O) {
            this.A0O = false;
            Iterator it = this.A0U.A07().iterator();
            while (it.hasNext()) {
                A1N((C069408q) it.next());
            }
        }
    }

    private void A0A() {
        ArrayList arrayList = this.A0V;
        synchronized (arrayList) {
            if (arrayList.isEmpty()) {
                this.A0b.A04(A0T() > 0 && A1Y(this.A0H));
            } else {
                this.A0b.A04(true);
            }
        }
    }

    private void A0B(int i, boolean z) {
        AbstractC11930Wj abstractC11930Wj;
        if (this.A05 == null && i != -1) {
            throw AnonymousClass001.A0P("No activity");
        }
        if (z || i != this.A00) {
            this.A00 = i;
            C07L c07l = this.A0U;
            c07l.A0C();
            Iterator it = c07l.A07().iterator();
            while (it.hasNext()) {
                A1N((C069408q) it.next());
            }
            if (this.A0P && (abstractC11930Wj = this.A05) != null && this.A00 == 7) {
                abstractC11930Wj.A05();
                this.A0P = false;
            }
        }
    }

    @NeverInline
    private void A0D(Fragment fragment) {
        if (fragment != null) {
            if (fragment.equals(this.A0U.A03(fragment.mWho))) {
                fragment.performPrimaryNavigationFragmentChanged();
            }
        }
    }

    public static void A0F(Fragment fragment) {
        if (fragment.mHidden) {
            fragment.mHidden = false;
            fragment.mHiddenChanged = !fragment.mHiddenChanged;
        }
    }

    private void A0M(boolean z) {
        if (this.mExecutingActions) {
            throw AnonymousClass001.A0P("FragmentManager is already executing transactions");
        }
        if (this.A05 == null) {
            if (!this.A0B) {
                throw AnonymousClass001.A0P("FragmentManager has not been attached to a host.");
            }
            throw AnonymousClass001.A0P("FragmentManager has been destroyed");
        }
        if (Looper.myLooper() != this.A05.A02.getLooper()) {
            throw AnonymousClass001.A0P("Must be called from main thread of fragment host");
        }
        if (!z && A1S()) {
            throw AnonymousClass001.A0P("Can not perform this action after onSaveInstanceState");
        }
        if (this.A0N == null) {
            this.A0N = new ArrayList();
            this.A0M = new ArrayList();
        }
    }

    public static boolean A0N(int i) {
        return Log.isLoggable("FragmentManager", i);
    }

    public static boolean A0O(Fragment fragment) {
        if (fragment == null) {
            return false;
        }
        return fragment.isHidden();
    }

    public static boolean A0P(Fragment fragment) {
        if (fragment == null) {
            return true;
        }
        return fragment.isMenuVisible();
    }

    public static boolean A0Q(Fragment fragment) {
        if (fragment.mHasMenu && fragment.mMenuVisible) {
            return true;
        }
        Iterator it = fragment.mChildFragmentManager.A0U.A08().iterator();
        while (it.hasNext()) {
            Fragment fragment2 = (Fragment) it.next();
            if (fragment2 != null && A0Q(fragment2)) {
                return true;
            }
        }
        return false;
    }

    public static boolean A0R(C0X0 c0x0) {
        Fragment fragment = c0x0.A0H;
        return fragment == null || (fragment.isAdded() && A0R(fragment.getParentFragmentManager()));
    }

    public int A0T() {
        return this.A09.size() + (this.A01 != null ? 1 : 0);
    }

    public Bundle A0U() {
        BackStackRecordState[] backStackRecordStateArr;
        Bundle bundle = new Bundle();
        A09();
        A0H(this);
        A1R(true);
        this.A0Q = true;
        this.A06.A0A(true);
        C07L c07l = this.A0U;
        ArrayList arrayListA09 = c07l.A09();
        HashMap map = c07l.A02;
        if (!map.isEmpty()) {
            ArrayList arrayListA0A = c07l.A0A();
            ArrayList arrayList = this.A09;
            int size = arrayList.size();
            if (size > 0) {
                backStackRecordStateArr = new BackStackRecordState[size];
                int i = 0;
                do {
                    backStackRecordStateArr[i] = new BackStackRecordState((C0A7) arrayList.get(i));
                    if (A0N(2)) {
                        arrayList.get(i);
                    }
                    i++;
                } while (i < size);
            } else {
                backStackRecordStateArr = null;
            }
            FragmentManagerState fragmentManagerState = new FragmentManagerState();
            fragmentManagerState.A02 = arrayListA09;
            fragmentManagerState.A03 = arrayListA0A;
            fragmentManagerState.A07 = backStackRecordStateArr;
            fragmentManagerState.A00 = this.A0a.get();
            Fragment fragment = this.A02;
            if (fragment != null) {
                fragmentManagerState.A01 = fragment.mWho;
            }
            ArrayList arrayList2 = fragmentManagerState.A04;
            Map map2 = this.A0W;
            arrayList2.addAll(map2.keySet());
            fragmentManagerState.A05.addAll(map2.values());
            fragmentManagerState.A06 = AnonymousClass001.A0v(this.A08);
            bundle.putParcelable("state", fragmentManagerState);
            Map map3 = this.A0Y;
            Iterator it = map3.keySet().iterator();
            while (it.hasNext()) {
                String strA0h = AnonymousClass001.A0h(it);
                bundle.putBundle(AbstractC10760Rg.A0Z("result_", strA0h), (Bundle) map3.get(strA0h));
            }
            for (String str : map.keySet()) {
                bundle.putBundle(AbstractC10760Rg.A0Z("fragment_", str), (Bundle) map.get(str));
            }
        }
        return bundle;
    }

    public Fragment.SavedState A0V(Fragment fragment) {
        C07L c07l = this.A0U;
        C069408q c069408q = (C069408q) c07l.A01.get(fragment.mWho);
        if (c069408q != null && c069408q.A04().equals(fragment)) {
            return c069408q.A03();
        }
        A0J(this, AnonymousClass001.A0Q(" is not currently in the FragmentManager", AnonymousClass001.A0m(fragment)));
        throw C0RU.createAndThrow();
    }

    public Fragment A0W() {
        return this.A0H;
    }

    public Fragment A0X(int i) {
        return this.A0U.A02(i);
    }

    public Fragment A0Z(String str) {
        return this.A0U.A03(str);
    }

    public Fragment A0a(String str) {
        return this.A0U.A04(str);
    }

    public Fragment A0b(String str) {
        return this.A0U.A05(str);
    }

    public AbstractC11970Wn A0c() {
        AbstractC11970Wn abstractC11970Wn = this.A04;
        if (abstractC11970Wn != null) {
            return abstractC11970Wn;
        }
        Fragment fragment = this.A0H;
        return fragment != null ? fragment.mFragmentManager.A0c() : this.A0I;
    }

    public C0WG A0d(int i) {
        ArrayList arrayList = this.A09;
        if (i != arrayList.size()) {
            return (C0WG) arrayList.get(i);
        }
        C0A7 c0a7 = this.A01;
        if (c0a7 == null) {
            throw new IndexOutOfBoundsException();
        }
        return c0a7;
    }

    public C069408q A0e(Fragment fragment) {
        String str = fragment.mPreviousWho;
        if (str != null) {
            C09V.A09(fragment, str);
        }
        C069408q c069408qA0f = A0f(fragment);
        fragment.mFragmentManager = this;
        C07L c07l = this.A0U;
        c07l.A0G(c069408qA0f);
        if (!fragment.mDetached) {
            c07l.A0D(fragment);
            fragment.mRemoving = false;
            if (fragment.mView == null) {
                fragment.mHiddenChanged = false;
            }
            if (A0Q(fragment)) {
                this.A0P = true;
            }
        }
        return c069408qA0f;
    }

    public C069408q A0f(Fragment fragment) {
        C07L c07l = this.A0U;
        C069408q c069408q = (C069408q) c07l.A01.get(fragment.mWho);
        if (c069408q != null) {
            return c069408q;
        }
        C069408q c069408q2 = new C069408q(fragment, this.A0T, c07l);
        c069408q2.A08(this.A05.A01.getClassLoader());
        c069408q2.A00 = this.A00;
        return c069408q2;
    }

    public C0KL A0g() {
        Fragment fragment = this.A0H;
        return fragment != null ? fragment.mFragmentManager.A0g() : this.A0J;
    }

    public ViewModelStore A0h(Fragment fragment) {
        return this.A06.A04(fragment);
    }

    public void A0n() {
        Iterator it = this.A0U.A08().iterator();
        while (it.hasNext()) {
            Fragment fragment = (Fragment) it.next();
            if (fragment != null) {
                fragment.onHiddenChanged(fragment.isHidden());
                fragment.mChildFragmentManager.A0n();
            }
        }
    }

    public void A0u() {
        if (this.A05 != null) {
            this.A0Q = false;
            this.A0R = false;
            this.A06.A0A(false);
            for (Fragment fragment : this.A0U.A0B()) {
                if (fragment != null) {
                    fragment.noteStateNotSaved();
                }
            }
        }
    }

    public void A0y(Intent intent, Bundle bundle, Fragment fragment, int i) {
        if (this.A0F == null) {
            this.A05.A06(intent, i, bundle);
            return;
        }
        String str = fragment.mWho;
        FragmentManager$LaunchedFragmentInfo fragmentManager$LaunchedFragmentInfo = new FragmentManager$LaunchedFragmentInfo();
        fragmentManager$LaunchedFragmentInfo.A01 = str;
        fragmentManager$LaunchedFragmentInfo.A00 = i;
        this.A08.addLast(fragmentManager$LaunchedFragmentInfo);
        if (bundle != null) {
            intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundle);
        }
        this.A0F.A02(intent);
    }

    public void A0z(Bundle bundle, Fragment fragment, String str) {
        if (fragment.mFragmentManager != this) {
            A0J(this, AnonymousClass001.A0Q(" is not currently in the FragmentManager", AnonymousClass001.A0m(fragment)));
            throw C0RU.createAndThrow();
        }
        bundle.putString(str, fragment.mWho);
    }

    public void A10(Parcelable parcelable) throws IOException {
        Bundle bundle;
        Bundle bundle2;
        if (parcelable != null) {
            Bundle bundle3 = (Bundle) parcelable;
            Iterator itA0z = AnonymousClass001.A0z(bundle3);
            while (itA0z.hasNext()) {
                String str = (String) itA0z.next();
                if (str.startsWith("result_") && (bundle2 = bundle3.getBundle(str)) != null) {
                    bundle2.setClassLoader(this.A05.A01.getClassLoader());
                    this.A0Y.put(str.substring(7), bundle2);
                }
            }
            HashMap mapA0w = AnonymousClass001.A0w();
            Iterator itA0z2 = AnonymousClass001.A0z(bundle3);
            while (itA0z2.hasNext()) {
                String str2 = (String) itA0z2.next();
                if (str2.startsWith("fragment_") && (bundle = bundle3.getBundle(str2)) != null) {
                    bundle.setClassLoader(this.A05.A01.getClassLoader());
                    mapA0w.put(str2.substring(9), bundle);
                }
            }
            C07L c07l = this.A0U;
            HashMap map = c07l.A02;
            map.clear();
            map.putAll(mapA0w);
            FragmentManagerState fragmentManagerState = (FragmentManagerState) bundle3.getParcelable("state");
            if (fragmentManagerState != null) {
                HashMap map2 = c07l.A01;
                map2.clear();
                Iterator it = fragmentManagerState.A02.iterator();
                while (it.hasNext()) {
                    Bundle bundle4 = (Bundle) map.remove(it.next());
                    if (bundle4 != null) {
                        Fragment fragmentA02 = this.A06.A02(((FragmentState) bundle4.getParcelable("state")).mWho);
                        C069408q c069408q = fragmentA02 != null ? new C069408q(bundle4, fragmentA02, this.A0T, c07l) : new C069408q(bundle4, A0c(), this.A0T, c07l, this.A05.A01.getClassLoader());
                        Fragment fragmentA04 = c069408q.A04();
                        fragmentA04.mSavedFragmentState = bundle4;
                        fragmentA04.mFragmentManager = this;
                        c069408q.A08(this.A05.A01.getClassLoader());
                        c07l.A0G(c069408q);
                        c069408q.A00 = this.A00;
                    }
                }
                Iterator it2 = this.A06.A05().iterator();
                while (it2.hasNext()) {
                    Fragment fragment = (Fragment) it2.next();
                    if (map2.get(fragment.mWho) == null) {
                        this.A06.A07(fragment);
                        fragment.mFragmentManager = this;
                        C069408q c069408q2 = new C069408q(fragment, this.A0T, c07l);
                        c069408q2.A00 = 1;
                        c069408q2.A07();
                        fragment.mRemoving = true;
                        c069408q2.A07();
                    }
                }
                c07l.A0J(fragmentManagerState.A03);
                BackStackRecordState[] backStackRecordStateArr = fragmentManagerState.A07;
                if (backStackRecordStateArr != null) {
                    this.A09 = AnonymousClass001.A0u(backStackRecordStateArr.length);
                    int i = 0;
                    while (true) {
                        BackStackRecordState[] backStackRecordStateArr2 = fragmentManagerState.A07;
                        if (i >= backStackRecordStateArr2.length) {
                            break;
                        }
                        C0A7 c0a7A01 = backStackRecordStateArr2[i].A01(this);
                        if (A0N(2)) {
                            PrintWriter printWriter = new PrintWriter(new C0XZ());
                            c0a7A01.A0W(printWriter, "  ", false);
                            printWriter.close();
                        }
                        this.A09.add(c0a7A01);
                        i++;
                    }
                } else {
                    this.A09 = AnonymousClass001.A0t();
                }
                this.A0a.set(fragmentManagerState.A00);
                String str3 = fragmentManagerState.A01;
                if (str3 != null) {
                    Fragment fragmentA03 = c07l.A03(str3);
                    this.A02 = fragmentA03;
                    A0D(fragmentA03);
                }
                ArrayList arrayList = fragmentManagerState.A04;
                if (arrayList != null) {
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        this.A0W.put(arrayList.get(i2), fragmentManagerState.A05.get(i2));
                    }
                }
                this.A08 = new ArrayDeque(fragmentManagerState.A06);
            }
        }
    }

    public void A11(Menu menu) {
        if (this.A00 >= 1) {
            Iterator itA00 = C07L.A00(this);
            while (itA00.hasNext()) {
                Fragment fragment = (Fragment) itA00.next();
                if (fragment != null) {
                    fragment.performOptionsMenuClosed(menu);
                }
            }
        }
    }

    public void A13(Fragment fragment) {
        this.A06.A06(fragment);
    }

    public void A14(Fragment fragment) {
        if (fragment.mDetached) {
            fragment.mDetached = false;
            if (fragment.mAdded) {
                return;
            }
            this.A0U.A0D(fragment);
            if (A0Q(fragment)) {
                this.A0P = true;
            }
        }
    }

    public void A15(Fragment fragment) {
        if (fragment.mDetached) {
            return;
        }
        fragment.mDetached = true;
        if (fragment.mAdded) {
            this.A0U.A0E(fragment);
            if (A0Q(fragment)) {
                this.A0P = true;
            }
            A0E(fragment);
        }
    }

    public void A16(Fragment fragment) {
        Iterator it = this.A0Z.iterator();
        while (it.hasNext()) {
            ((C0KA) it.next()).Bpj(fragment, this);
        }
    }

    public void A17(Fragment fragment) {
        if (fragment.mHidden) {
            return;
        }
        fragment.mHidden = true;
        fragment.mHiddenChanged = !fragment.mHiddenChanged;
        A0E(fragment);
    }

    public void A18(Fragment fragment) {
        if (fragment.mAdded && A0Q(fragment)) {
            this.A0P = true;
        }
    }

    public void A1A(Fragment fragment) {
        this.A06.A07(fragment);
    }

    public void A1B(Fragment fragment) {
        if (fragment != null) {
            if (!fragment.equals(this.A0U.A03(fragment.mWho)) || (fragment.mHost != null && fragment.mFragmentManager != this)) {
                throw AnonymousClass002.A05(this, " is not an active fragment of FragmentManager ", AnonymousClass001.A0m(fragment));
            }
        }
        Fragment fragment2 = this.A02;
        this.A02 = fragment;
        A0D(fragment2);
        A0D(this.A02);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:130:0x001a  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0114  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A1C(Fragment fragment, AbstractC09160Jf abstractC09160Jf, AbstractC11930Wj abstractC11930Wj) throws IOException {
        AnonymousClass097 anonymousClass097;
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        Object obj7;
        Bundle bundleA00;
        if (this.A05 != null) {
            throw AnonymousClass001.A0P("Already attached");
        }
        this.A05 = abstractC11930Wj;
        this.A03 = abstractC09160Jf;
        this.A0H = fragment;
        if (fragment == null) {
            if (abstractC11930Wj instanceof C0KA) {
                anonymousClass097 = abstractC11930Wj;
            }
            if (this.A0H != null) {
                A0A();
            }
            if (abstractC11930Wj instanceof InterfaceC09440Ks) {
                InterfaceC09440Ks interfaceC09440Ks = (InterfaceC09440Ks) abstractC11930Wj;
                C08B c08bB3B = interfaceC09440Ks.B3B();
                this.A0D = c08bB3B;
                LifecycleOwner lifecycleOwner = interfaceC09440Ks;
                if (fragment != null) {
                    lifecycleOwner = fragment;
                }
                c08bB3B.A06(this.A0b, lifecycleOwner);
            }
            C08M c08mA03 = fragment == null ? fragment.mFragmentManager.A06.A03(fragment) : abstractC11930Wj instanceof ViewModelStoreOwner ? C08M.A00(((ViewModelStoreOwner) abstractC11930Wj).getViewModelStore()) : new C08M(false);
            this.A06 = c08mA03;
            c08mA03.A0A(A1S());
            this.A0U.A0F(c08mA03);
            obj = this.A05;
            if ((obj instanceof InterfaceC09720Mh) && fragment == null) {
                SavedStateRegistry savedStateRegistry = ((InterfaceC09720Mh) obj).getSavedStateRegistry();
                savedStateRegistry.A01(new C0RI() { // from class: X.0Wr
                    @Override // p000X.C0RI
                    public final Bundle saveState() {
                        return this.A00.A0U();
                    }
                }, "android:support:fragments");
                bundleA00 = savedStateRegistry.A00("android:support:fragments");
                if (bundleA00 != null) {
                    A10(bundleA00);
                }
            }
            obj2 = this.A05;
            if (obj2 instanceof C0NW) {
                C0RN c0rnAXZ = ((C0NW) obj2).AXZ();
                String strA0Z = AbstractC10760Rg.A0Z("FragmentManager:", fragment != null ? AbstractC10760Rg.A0Z(fragment.mWho, ":") : "");
                final int i = 1;
                this.A0F = c0rnAXZ.A02(new C0NP(this, i) { // from class: X.0nc

                    /* renamed from: $t */
                    public final int f12$t;
                    public final Object A00;

                    {
                        this.f12$t = i;
                        this.A00 = this;
                    }

                    @Override // p000X.C0NP
                    public /* bridge */ /* synthetic */ void Bnz(Object obj8) {
                        String str;
                        String str2;
                        StringBuilder sbA0k;
                        String str3;
                        String str4;
                        ActivityResult activityResult;
                        int i2;
                        Fragment fragmentA05;
                        switch (this.f12$t) {
                            case 0:
                                Map map = (Map) obj8;
                                map.keySet().toArray(new String[0]);
                                ArrayList arrayListA0v = AnonymousClass001.A0v(map.values());
                                arrayListA0v.size();
                                for (int i3 = 0; i3 < arrayListA0v.size(); i3++) {
                                    arrayListA0v.get(i3);
                                }
                                C0X0 c0x0 = (C0X0) this.A00;
                                FragmentManager$LaunchedFragmentInfo fragmentManager$LaunchedFragmentInfo = (FragmentManager$LaunchedFragmentInfo) c0x0.A08.pollFirst();
                                str = "FragmentManager";
                                if (fragmentManager$LaunchedFragmentInfo == null) {
                                    sbA0k = AnonymousClass001.A0k();
                                    str4 = "No permissions were requested for ";
                                    sbA0k.append(str4);
                                    sbA0k.append(this);
                                    Log.w(str, sbA0k.toString());
                                    break;
                                } else {
                                    str2 = fragmentManager$LaunchedFragmentInfo.A01;
                                    if (c0x0.A0U.A05(str2) == null) {
                                        sbA0k = AnonymousClass001.A0k();
                                        str3 = "Permission request result delivered for unknown Fragment ";
                                        sbA0k.append(str3);
                                        sbA0k.append(str2);
                                        Log.w(str, sbA0k.toString());
                                    }
                                }
                                break;
                            case 1:
                                activityResult = (ActivityResult) obj8;
                                C0X0 c0x02 = (C0X0) this.A00;
                                FragmentManager$LaunchedFragmentInfo fragmentManager$LaunchedFragmentInfo2 = (FragmentManager$LaunchedFragmentInfo) c0x02.A08.pollLast();
                                str = "FragmentManager";
                                if (fragmentManager$LaunchedFragmentInfo2 == null) {
                                    sbA0k = AnonymousClass001.A0k();
                                    str4 = "No Activities were started for result for ";
                                    sbA0k.append(str4);
                                    sbA0k.append(this);
                                    Log.w(str, sbA0k.toString());
                                    break;
                                } else {
                                    str2 = fragmentManager$LaunchedFragmentInfo2.A01;
                                    i2 = fragmentManager$LaunchedFragmentInfo2.A00;
                                    fragmentA05 = c0x02.A0U.A05(str2);
                                    if (fragmentA05 == null) {
                                        sbA0k = AnonymousClass001.A0k();
                                        str3 = "Activity result delivered for unknown Fragment ";
                                        sbA0k.append(str3);
                                        sbA0k.append(str2);
                                        Log.w(str, sbA0k.toString());
                                    }
                                    fragmentA05.onActivityResult(i2, activityResult.A00, activityResult.A01);
                                    break;
                                }
                            default:
                                activityResult = (ActivityResult) obj8;
                                C0X0 c0x03 = (C0X0) this.A00;
                                FragmentManager$LaunchedFragmentInfo fragmentManager$LaunchedFragmentInfo3 = (FragmentManager$LaunchedFragmentInfo) c0x03.A08.pollFirst();
                                str = "FragmentManager";
                                if (fragmentManager$LaunchedFragmentInfo3 == null) {
                                    sbA0k = AnonymousClass001.A0k();
                                    str4 = "No IntentSenders were started for ";
                                    sbA0k.append(str4);
                                    sbA0k.append(this);
                                    Log.w(str, sbA0k.toString());
                                    break;
                                } else {
                                    str2 = fragmentManager$LaunchedFragmentInfo3.A01;
                                    i2 = fragmentManager$LaunchedFragmentInfo3.A00;
                                    fragmentA05 = c0x03.A0U.A05(str2);
                                    if (fragmentA05 == null) {
                                        sbA0k = AnonymousClass001.A0k();
                                        str3 = "Intent Sender result delivered for unknown Fragment ";
                                        sbA0k.append(str3);
                                        sbA0k.append(str2);
                                        Log.w(str, sbA0k.toString());
                                    }
                                    fragmentA05.onActivityResult(i2, activityResult.A00, activityResult.A01);
                                    break;
                                }
                        }
                    }
                }, new C069708t(), AbstractC10760Rg.A0Z(strA0Z, "StartActivityForResult"));
                final int i2 = 2;
                this.A0G = c0rnAXZ.A02(new C0NP(this, i2) { // from class: X.0nc

                    /* renamed from: $t */
                    public final int f12$t;
                    public final Object A00;

                    {
                        this.f12$t = i2;
                        this.A00 = this;
                    }

                    @Override // p000X.C0NP
                    public /* bridge */ /* synthetic */ void Bnz(Object obj8) {
                        String str;
                        String str2;
                        StringBuilder sbA0k;
                        String str3;
                        String str4;
                        ActivityResult activityResult;
                        int i22;
                        Fragment fragmentA05;
                        switch (this.f12$t) {
                            case 0:
                                Map map = (Map) obj8;
                                map.keySet().toArray(new String[0]);
                                ArrayList arrayListA0v = AnonymousClass001.A0v(map.values());
                                arrayListA0v.size();
                                for (int i3 = 0; i3 < arrayListA0v.size(); i3++) {
                                    arrayListA0v.get(i3);
                                }
                                C0X0 c0x0 = (C0X0) this.A00;
                                FragmentManager$LaunchedFragmentInfo fragmentManager$LaunchedFragmentInfo = (FragmentManager$LaunchedFragmentInfo) c0x0.A08.pollFirst();
                                str = "FragmentManager";
                                if (fragmentManager$LaunchedFragmentInfo == null) {
                                    sbA0k = AnonymousClass001.A0k();
                                    str4 = "No permissions were requested for ";
                                    sbA0k.append(str4);
                                    sbA0k.append(this);
                                    Log.w(str, sbA0k.toString());
                                    break;
                                } else {
                                    str2 = fragmentManager$LaunchedFragmentInfo.A01;
                                    if (c0x0.A0U.A05(str2) == null) {
                                        sbA0k = AnonymousClass001.A0k();
                                        str3 = "Permission request result delivered for unknown Fragment ";
                                        sbA0k.append(str3);
                                        sbA0k.append(str2);
                                        Log.w(str, sbA0k.toString());
                                    }
                                }
                                break;
                            case 1:
                                activityResult = (ActivityResult) obj8;
                                C0X0 c0x02 = (C0X0) this.A00;
                                FragmentManager$LaunchedFragmentInfo fragmentManager$LaunchedFragmentInfo2 = (FragmentManager$LaunchedFragmentInfo) c0x02.A08.pollLast();
                                str = "FragmentManager";
                                if (fragmentManager$LaunchedFragmentInfo2 == null) {
                                    sbA0k = AnonymousClass001.A0k();
                                    str4 = "No Activities were started for result for ";
                                    sbA0k.append(str4);
                                    sbA0k.append(this);
                                    Log.w(str, sbA0k.toString());
                                    break;
                                } else {
                                    str2 = fragmentManager$LaunchedFragmentInfo2.A01;
                                    i22 = fragmentManager$LaunchedFragmentInfo2.A00;
                                    fragmentA05 = c0x02.A0U.A05(str2);
                                    if (fragmentA05 == null) {
                                        sbA0k = AnonymousClass001.A0k();
                                        str3 = "Activity result delivered for unknown Fragment ";
                                        sbA0k.append(str3);
                                        sbA0k.append(str2);
                                        Log.w(str, sbA0k.toString());
                                    }
                                    fragmentA05.onActivityResult(i22, activityResult.A00, activityResult.A01);
                                    break;
                                }
                            default:
                                activityResult = (ActivityResult) obj8;
                                C0X0 c0x03 = (C0X0) this.A00;
                                FragmentManager$LaunchedFragmentInfo fragmentManager$LaunchedFragmentInfo3 = (FragmentManager$LaunchedFragmentInfo) c0x03.A08.pollFirst();
                                str = "FragmentManager";
                                if (fragmentManager$LaunchedFragmentInfo3 == null) {
                                    sbA0k = AnonymousClass001.A0k();
                                    str4 = "No IntentSenders were started for ";
                                    sbA0k.append(str4);
                                    sbA0k.append(this);
                                    Log.w(str, sbA0k.toString());
                                    break;
                                } else {
                                    str2 = fragmentManager$LaunchedFragmentInfo3.A01;
                                    i22 = fragmentManager$LaunchedFragmentInfo3.A00;
                                    fragmentA05 = c0x03.A0U.A05(str2);
                                    if (fragmentA05 == null) {
                                        sbA0k = AnonymousClass001.A0k();
                                        str3 = "Intent Sender result delivered for unknown Fragment ";
                                        sbA0k.append(str3);
                                        sbA0k.append(str2);
                                        Log.w(str, sbA0k.toString());
                                    }
                                    fragmentA05.onActivityResult(i22, activityResult.A00, activityResult.A01);
                                    break;
                                }
                        }
                    }
                }, new C070208z(), AbstractC10760Rg.A0Z(strA0Z, "StartIntentSenderForResult"));
                final int i3 = 0;
                this.A0E = c0rnAXZ.A02(new C0NP(this, i3) { // from class: X.0nc

                    /* renamed from: $t */
                    public final int f12$t;
                    public final Object A00;

                    {
                        this.f12$t = i3;
                        this.A00 = this;
                    }

                    @Override // p000X.C0NP
                    public /* bridge */ /* synthetic */ void Bnz(Object obj8) {
                        String str;
                        String str2;
                        StringBuilder sbA0k;
                        String str3;
                        String str4;
                        ActivityResult activityResult;
                        int i22;
                        Fragment fragmentA05;
                        switch (this.f12$t) {
                            case 0:
                                Map map = (Map) obj8;
                                map.keySet().toArray(new String[0]);
                                ArrayList arrayListA0v = AnonymousClass001.A0v(map.values());
                                arrayListA0v.size();
                                for (int i32 = 0; i32 < arrayListA0v.size(); i32++) {
                                    arrayListA0v.get(i32);
                                }
                                C0X0 c0x0 = (C0X0) this.A00;
                                FragmentManager$LaunchedFragmentInfo fragmentManager$LaunchedFragmentInfo = (FragmentManager$LaunchedFragmentInfo) c0x0.A08.pollFirst();
                                str = "FragmentManager";
                                if (fragmentManager$LaunchedFragmentInfo == null) {
                                    sbA0k = AnonymousClass001.A0k();
                                    str4 = "No permissions were requested for ";
                                    sbA0k.append(str4);
                                    sbA0k.append(this);
                                    Log.w(str, sbA0k.toString());
                                    break;
                                } else {
                                    str2 = fragmentManager$LaunchedFragmentInfo.A01;
                                    if (c0x0.A0U.A05(str2) == null) {
                                        sbA0k = AnonymousClass001.A0k();
                                        str3 = "Permission request result delivered for unknown Fragment ";
                                        sbA0k.append(str3);
                                        sbA0k.append(str2);
                                        Log.w(str, sbA0k.toString());
                                    }
                                }
                                break;
                            case 1:
                                activityResult = (ActivityResult) obj8;
                                C0X0 c0x02 = (C0X0) this.A00;
                                FragmentManager$LaunchedFragmentInfo fragmentManager$LaunchedFragmentInfo2 = (FragmentManager$LaunchedFragmentInfo) c0x02.A08.pollLast();
                                str = "FragmentManager";
                                if (fragmentManager$LaunchedFragmentInfo2 == null) {
                                    sbA0k = AnonymousClass001.A0k();
                                    str4 = "No Activities were started for result for ";
                                    sbA0k.append(str4);
                                    sbA0k.append(this);
                                    Log.w(str, sbA0k.toString());
                                    break;
                                } else {
                                    str2 = fragmentManager$LaunchedFragmentInfo2.A01;
                                    i22 = fragmentManager$LaunchedFragmentInfo2.A00;
                                    fragmentA05 = c0x02.A0U.A05(str2);
                                    if (fragmentA05 == null) {
                                        sbA0k = AnonymousClass001.A0k();
                                        str3 = "Activity result delivered for unknown Fragment ";
                                        sbA0k.append(str3);
                                        sbA0k.append(str2);
                                        Log.w(str, sbA0k.toString());
                                    }
                                    fragmentA05.onActivityResult(i22, activityResult.A00, activityResult.A01);
                                    break;
                                }
                            default:
                                activityResult = (ActivityResult) obj8;
                                C0X0 c0x03 = (C0X0) this.A00;
                                FragmentManager$LaunchedFragmentInfo fragmentManager$LaunchedFragmentInfo3 = (FragmentManager$LaunchedFragmentInfo) c0x03.A08.pollFirst();
                                str = "FragmentManager";
                                if (fragmentManager$LaunchedFragmentInfo3 == null) {
                                    sbA0k = AnonymousClass001.A0k();
                                    str4 = "No IntentSenders were started for ";
                                    sbA0k.append(str4);
                                    sbA0k.append(this);
                                    Log.w(str, sbA0k.toString());
                                    break;
                                } else {
                                    str2 = fragmentManager$LaunchedFragmentInfo3.A01;
                                    i22 = fragmentManager$LaunchedFragmentInfo3.A00;
                                    fragmentA05 = c0x03.A0U.A05(str2);
                                    if (fragmentA05 == null) {
                                        sbA0k = AnonymousClass001.A0k();
                                        str3 = "Intent Sender result delivered for unknown Fragment ";
                                        sbA0k.append(str3);
                                        sbA0k.append(str2);
                                        Log.w(str, sbA0k.toString());
                                    }
                                    fragmentA05.onActivityResult(i22, activityResult.A00, activityResult.A01);
                                    break;
                                }
                        }
                    }
                }, new AnonymousClass090(), AbstractC10760Rg.A0Z(strA0Z, "RequestPermissions"));
            }
            obj3 = this.A05;
            if (obj3 instanceof AnonymousClass479) {
                ((AnonymousClass479) obj3).A6t(this.A0c);
            }
            obj4 = this.A05;
            if (obj4 instanceof C4Dy) {
                ((C4Dy) obj4).A79(this.A0f);
            }
            obj5 = this.A05;
            if (obj5 instanceof C49A) {
                ((C49A) obj5).A72(this.A0d);
            }
            obj6 = this.A05;
            if (obj6 instanceof C4FE) {
                ((C4FE) obj6).A73(this.A0e);
            }
            obj7 = this.A05;
            if ((obj7 instanceof InterfaceC09340Ke) || fragment != null) {
            }
            ((InterfaceC09340Ke) obj7).A6i(this.A0g);
            return;
        }
        anonymousClass097 = new C0KA() { // from class: X.097
            public final /* synthetic */ Fragment A00;
            public final /* synthetic */ C0X0 A01;

            public AnonymousClass097(Fragment fragment2, final C0X0 this) {
                c0x0 = this;
                fragment = fragment2;
            }

            @Override // p000X.C0KA
            public void Bpj(Fragment fragment2, C0X0 c0x0) {
                fragment.onAttachFragment(fragment2);
            }
        };
        this.A0Z.add(anonymousClass097);
        if (this.A0H != null) {
        }
        if (abstractC11930Wj instanceof InterfaceC09440Ks) {
        }
        if (fragment2 == null) {
        }
        this.A06 = c08mA03;
        c08mA03.A0A(A1S());
        this.A0U.A0F(c08mA03);
        obj = this.A05;
        if (obj instanceof InterfaceC09720Mh) {
            SavedStateRegistry savedStateRegistry2 = ((InterfaceC09720Mh) obj).getSavedStateRegistry();
            savedStateRegistry2.A01(new C0RI() { // from class: X.0Wr
                @Override // p000X.C0RI
                public final Bundle saveState() {
                    return this.A00.A0U();
                }
            }, "android:support:fragments");
            bundleA00 = savedStateRegistry2.A00("android:support:fragments");
            if (bundleA00 != null) {
            }
        }
        obj2 = this.A05;
        if (obj2 instanceof C0NW) {
        }
        obj3 = this.A05;
        if (obj3 instanceof AnonymousClass479) {
        }
        obj4 = this.A05;
        if (obj4 instanceof C4Dy) {
        }
        obj5 = this.A05;
        if (obj5 instanceof C49A) {
        }
        obj6 = this.A05;
        if (obj6 instanceof C4FE) {
        }
        obj7 = this.A05;
        if (obj7 instanceof InterfaceC09340Ke) {
        }
    }

    public void A1D(Fragment fragment, Lifecycle.State state) {
        if (!fragment.equals(this.A0U.A03(fragment.mWho)) || (fragment.mHost != null && fragment.mFragmentManager != this)) {
            throw AnonymousClass002.A05(this, " is not an active fragment of FragmentManager ", AnonymousClass001.A0m(fragment));
        }
        fragment.mMaxState = state;
    }

    public void A1F(Fragment fragment, String[] strArr, int i) {
        if (this.A0E != null) {
            String str = fragment.mWho;
            FragmentManager$LaunchedFragmentInfo fragmentManager$LaunchedFragmentInfo = new FragmentManager$LaunchedFragmentInfo();
            fragmentManager$LaunchedFragmentInfo.A01 = str;
            fragmentManager$LaunchedFragmentInfo.A00 = i;
            this.A08.addLast(fragmentManager$LaunchedFragmentInfo);
            this.A0E.A02(strArr);
        }
    }

    public final void A1G(FragmentContainerView fragmentContainerView) {
        View view;
        Iterator it = this.A0U.A07().iterator();
        while (it.hasNext()) {
            C069408q c069408q = (C069408q) it.next();
            Fragment fragmentA04 = c069408q.A04();
            if (fragmentA04.mContainerId == fragmentContainerView.getId() && (view = fragmentA04.mView) != null && view.getParent() == null) {
                fragmentA04.mContainer = fragmentContainerView;
                c069408q.A05();
                c069408q.A07();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x001a, code lost:
    
        r3.remove(r1);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A1H(AbstractC12040Wu abstractC12040Wu) {
        C07N c07n = this.A0T;
        C24750yX.A0G(abstractC12040Wu, 0);
        CopyOnWriteArrayList copyOnWriteArrayList = c07n.A00;
        synchronized (copyOnWriteArrayList) {
            int size = copyOnWriteArrayList.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    break;
                } else if (((C08320Er) copyOnWriteArrayList.get(i)).A00 == abstractC12040Wu) {
                    break;
                } else {
                    i++;
                }
            }
        }
    }

    public void A1I(AbstractC12040Wu abstractC12040Wu, boolean z) {
        C07N c07n = this.A0T;
        C24750yX.A0G(abstractC12040Wu, 0);
        c07n.A00.add(new C08320Er(abstractC12040Wu, z));
    }

    public void A1J(C0NN c0nn) {
        this.A0A.add(c0nn);
    }

    public void A1K(C0M8 c0m8, boolean z) {
        if (!z) {
            if (this.A05 == null) {
                if (!this.A0B) {
                    throw AnonymousClass001.A0P("FragmentManager has not been attached to a host.");
                }
                throw AnonymousClass001.A0P("FragmentManager has been destroyed");
            }
            if (A1S()) {
                throw AnonymousClass001.A0P("Can not perform this action after onSaveInstanceState");
            }
        }
        ArrayList arrayList = this.A0V;
        synchronized (arrayList) {
            if (this.A05 != null) {
                arrayList.add(c0m8);
                try {
                    if (arrayList.size() == 1) {
                        Handler handler = this.A05.A02;
                        Runnable runnable = this.A07;
                        handler.removeCallbacks(runnable);
                        this.A05.A02.post(runnable);
                        A0A();
                    }
                } catch (Throwable th) {
                }
            } else if (!z) {
                throw AnonymousClass001.A0P("Activity has been destroyed");
            }
        }
    }

    public void A1L(C0M8 c0m8, boolean z) {
        if (z && (this.A05 == null || this.A0B)) {
            return;
        }
        A0M(z);
        C0A7 c0a7 = this.A01;
        boolean z2 = false;
        if (c0a7 != null) {
            c0a7.A0J = false;
            c0a7.A05();
            c0a7.A02(false, false);
            C0A7 c0a72 = this.A01;
            c0a72.AVj(this.A0N, this.A0M);
            Iterator it = c0a72.A0C.iterator();
            while (it.hasNext()) {
                Fragment fragment = ((C08050Dk) it.next()).A05;
                if (fragment != null) {
                    fragment.mTransitioning = false;
                }
            }
            this.A01 = null;
            z2 = true;
        }
        boolean zAVj = c0m8.AVj(this.A0N, this.A0M);
        if (z2 || zAVj) {
            this.mExecutingActions = true;
            try {
                A0K(this.A0N, this.A0M);
            } finally {
                A07();
            }
        }
        A0A();
        A08();
        this.A0U.A01.values().removeAll(Collections.singleton(null));
    }

    @NeverInline
    public final void A1P(String str, Bundle bundle) {
        C0LP c0lp = (C0LP) this.A0X.get(str);
        if (c0lp != null) {
            if (c0lp.A00.getCurrentState().isAtLeast(Lifecycle.State.STARTED)) {
                c0lp.C6n(str, bundle);
                return;
            }
        }
        this.A0Y.put(str, bundle);
    }

    public void A1Q(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int size;
        String strA0Z = AbstractC10760Rg.A0Z(str, "    ");
        this.A0U.A0I(str, fileDescriptor, printWriter, strArr);
        ArrayList arrayList = this.A0K;
        int i = 0;
        if (arrayList != null && (size = arrayList.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Fragments Created Menus:");
            int i2 = 0;
            do {
                Object obj = this.A0K.get(i2);
                AnonymousClass002.A0G(printWriter, str, i2);
                printWriter.println(obj.toString());
                i2++;
            } while (i2 < size);
        }
        int size2 = this.A09.size();
        if (size2 > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            int i3 = 0;
            do {
                C0A7 c0a7 = (C0A7) this.A09.get(i3);
                AnonymousClass002.A0G(printWriter, str, i3);
                printWriter.println(c0a7.toString());
                c0a7.A0W(printWriter, strA0Z, true);
                i3++;
            } while (i3 < size2);
        }
        printWriter.print(str);
        printWriter.println(AbstractC10760Rg.A0V("Back Stack Index: ", this.A0a.get()));
        ArrayList arrayList2 = this.A0V;
        synchronized (arrayList2) {
            int size3 = arrayList2.size();
            if (size3 > 0) {
                printWriter.print(str);
                printWriter.println("Pending Actions:");
                do {
                    C0M8 c0m8 = (C0M8) arrayList2.get(i);
                    AnonymousClass002.A0G(printWriter, str, i);
                    printWriter.println(c0m8);
                    i++;
                } while (i < size3);
            }
        }
        printWriter.print(str);
        printWriter.println("FragmentManager misc state:");
        printWriter.print(str);
        printWriter.print("  mHost=");
        printWriter.println(this.A05);
        printWriter.print(str);
        printWriter.print("  mContainer=");
        printWriter.println(this.A03);
        if (this.A0H != null) {
            printWriter.print(str);
            printWriter.print("  mParent=");
            printWriter.println(this.A0H);
        }
        printWriter.print(str);
        printWriter.print("  mCurState=");
        printWriter.print(this.A00);
        printWriter.print(" mStateSaved=");
        printWriter.print(this.A0Q);
        printWriter.print(" mStopped=");
        printWriter.print(this.A0R);
        printWriter.print(" mDestroyed=");
        printWriter.println(this.A0B);
        if (this.A0P) {
            printWriter.print(str);
            printWriter.print("  mNeedMenuInvalidate=");
            printWriter.println(this.A0P);
        }
    }

    public boolean A1S() {
        return this.A0Q || this.A0R;
    }

    public boolean A1U(Menu menu) {
        boolean z = false;
        if (this.A00 >= 1) {
            Iterator itA00 = C07L.A00(this);
            while (itA00.hasNext()) {
                Fragment fragment = (Fragment) itA00.next();
                if (fragment != null && fragment.isMenuVisible() && fragment.performPrepareOptionsMenu(menu)) {
                    z = true;
                }
            }
        }
        return z;
    }

    public boolean A1V(Menu menu, MenuInflater menuInflater) {
        int i = 0;
        if (this.A00 < 1) {
            return false;
        }
        Iterator itA00 = C07L.A00(this);
        ArrayList arrayListA0t = null;
        boolean z = false;
        while (itA00.hasNext()) {
            Fragment fragment = (Fragment) itA00.next();
            if (fragment != null && fragment.isMenuVisible() && fragment.performCreateOptionsMenu(menu, menuInflater)) {
                if (arrayListA0t == null) {
                    arrayListA0t = AnonymousClass001.A0t();
                }
                arrayListA0t.add(fragment);
                z = true;
            }
        }
        if (this.A0K != null) {
            while (true) {
                ArrayList arrayList = this.A0K;
                if (i >= arrayList.size()) {
                    break;
                }
                Object obj = arrayList.get(i);
                if (arrayListA0t != null) {
                    arrayListA0t.contains(obj);
                }
                i++;
            }
        }
        this.A0K = arrayListA0t;
        return z;
    }

    public boolean A1W(MenuItem menuItem) {
        if (this.A00 >= 1) {
            Iterator itA00 = C07L.A00(this);
            while (itA00.hasNext()) {
                Fragment fragment = (Fragment) itA00.next();
                if (fragment != null && fragment.performContextItemSelected(menuItem)) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean A1X(MenuItem menuItem) {
        if (this.A00 >= 1) {
            Iterator itA00 = C07L.A00(this);
            while (itA00.hasNext()) {
                Fragment fragment = (Fragment) itA00.next();
                if (fragment != null && fragment.performOptionsItemSelected(menuItem)) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean A1Z(String str, ArrayList arrayList, ArrayList arrayList2) {
        BackStackState backStackState = (BackStackState) this.A0W.remove(str);
        if (backStackState == null) {
            return false;
        }
        HashMap mapA0w = AnonymousClass001.A0w();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C0A7 c0a7 = (C0A7) it.next();
            if (c0a7.A0I) {
                Iterator it2 = c0a7.A0C.iterator();
                while (it2.hasNext()) {
                    Fragment fragment = ((C08050Dk) it2.next()).A05;
                    if (fragment != null) {
                        mapA0w.put(fragment.mWho, fragment);
                    }
                }
            }
        }
        Iterator it3 = backStackState.A00(this, mapA0w).iterator();
        boolean z = false;
        while (it3.hasNext()) {
            ((C0A7) it3.next()).AVj(arrayList, arrayList2);
            z = true;
        }
        return z;
    }

    public String toString() {
        StringBuilder sbA0l = AnonymousClass001.A0l(128);
        AnonymousClass001.A1C(this, "FragmentManager{", sbA0l);
        sbA0l.append(" in ");
        Object obj = this.A0H;
        String str = "}";
        if (obj == null && (obj = this.A05) == null) {
            str = StrictModeDI.empty;
        } else {
            sbA0l.append(AnonymousClass001.A0X(obj));
            AnonymousClass001.A1C(obj, "{", sbA0l);
        }
        sbA0l.append(str);
        return AnonymousClass001.A0e("}}", sbA0l);
    }

    public C0X0() {
        final int i = 0;
        final int i2 = 1;
        this.A0c = new C0U1(this, i) { // from class: X.17s

            /* renamed from: $t */
            public final int f58$t;
            public final Object A00;

            {
                this.f58$t = i;
                this.A00 = this;
            }

            @Override // p000X.C0U1
            public final void accept(Object obj) {
                switch (this.f58$t) {
                    case 0:
                        C0X0 c0x0 = (C0X0) this.A00;
                        Configuration configuration = (Configuration) obj;
                        if (C0X0.A0R(c0x0)) {
                            C0X0.A0C(configuration, c0x0);
                            break;
                        }
                        break;
                    case 1:
                        C0X0 c0x02 = (C0X0) this.A00;
                        Number number = (Number) obj;
                        if (C0X0.A0R(c0x02) && number.intValue() == 80) {
                            C0X0.A0G(c0x02);
                            break;
                        }
                        break;
                    case 2:
                        C0X0 c0x03 = (C0X0) this.A00;
                        if (C0X0.A0R(c0x03)) {
                            Iterator itA00 = C07L.A00(c0x03);
                            while (itA00.hasNext()) {
                                itA00.next();
                            }
                            break;
                        }
                        break;
                    default:
                        ((C0X0) this.A00).A12((C21072A1i) obj);
                        break;
                }
            }
        };
        this.A0f = new C0U1(this, i2) { // from class: X.17s

            /* renamed from: $t */
            public final int f58$t;
            public final Object A00;

            {
                this.f58$t = i2;
                this.A00 = this;
            }

            @Override // p000X.C0U1
            public final void accept(Object obj) {
                switch (this.f58$t) {
                    case 0:
                        C0X0 c0x0 = (C0X0) this.A00;
                        Configuration configuration = (Configuration) obj;
                        if (C0X0.A0R(c0x0)) {
                            C0X0.A0C(configuration, c0x0);
                            break;
                        }
                        break;
                    case 1:
                        C0X0 c0x02 = (C0X0) this.A00;
                        Number number = (Number) obj;
                        if (C0X0.A0R(c0x02) && number.intValue() == 80) {
                            C0X0.A0G(c0x02);
                            break;
                        }
                        break;
                    case 2:
                        C0X0 c0x03 = (C0X0) this.A00;
                        if (C0X0.A0R(c0x03)) {
                            Iterator itA00 = C07L.A00(c0x03);
                            while (itA00.hasNext()) {
                                itA00.next();
                            }
                            break;
                        }
                        break;
                    default:
                        ((C0X0) this.A00).A12((C21072A1i) obj);
                        break;
                }
            }
        };
        final int i3 = 2;
        this.A0d = new C0U1(this, i3) { // from class: X.17s

            /* renamed from: $t */
            public final int f58$t;
            public final Object A00;

            {
                this.f58$t = i3;
                this.A00 = this;
            }

            @Override // p000X.C0U1
            public final void accept(Object obj) {
                switch (this.f58$t) {
                    case 0:
                        C0X0 c0x0 = (C0X0) this.A00;
                        Configuration configuration = (Configuration) obj;
                        if (C0X0.A0R(c0x0)) {
                            C0X0.A0C(configuration, c0x0);
                            break;
                        }
                        break;
                    case 1:
                        C0X0 c0x02 = (C0X0) this.A00;
                        Number number = (Number) obj;
                        if (C0X0.A0R(c0x02) && number.intValue() == 80) {
                            C0X0.A0G(c0x02);
                            break;
                        }
                        break;
                    case 2:
                        C0X0 c0x03 = (C0X0) this.A00;
                        if (C0X0.A0R(c0x03)) {
                            Iterator itA00 = C07L.A00(c0x03);
                            while (itA00.hasNext()) {
                                itA00.next();
                            }
                            break;
                        }
                        break;
                    default:
                        ((C0X0) this.A00).A12((C21072A1i) obj);
                        break;
                }
            }
        };
        final int i4 = 3;
        this.A0e = new C0U1(this, i4) { // from class: X.17s

            /* renamed from: $t */
            public final int f58$t;
            public final Object A00;

            {
                this.f58$t = i4;
                this.A00 = this;
            }

            @Override // p000X.C0U1
            public final void accept(Object obj) {
                switch (this.f58$t) {
                    case 0:
                        C0X0 c0x0 = (C0X0) this.A00;
                        Configuration configuration = (Configuration) obj;
                        if (C0X0.A0R(c0x0)) {
                            C0X0.A0C(configuration, c0x0);
                            break;
                        }
                        break;
                    case 1:
                        C0X0 c0x02 = (C0X0) this.A00;
                        Number number = (Number) obj;
                        if (C0X0.A0R(c0x02) && number.intValue() == 80) {
                            C0X0.A0G(c0x02);
                            break;
                        }
                        break;
                    case 2:
                        C0X0 c0x03 = (C0X0) this.A00;
                        if (C0X0.A0R(c0x03)) {
                            Iterator itA00 = C07L.A00(c0x03);
                            while (itA00.hasNext()) {
                                itA00.next();
                            }
                            break;
                        }
                        break;
                    default:
                        ((C0X0) this.A00).A12((C21072A1i) obj);
                        break;
                }
            }
        };
    }

    @NeverInline
    public static Fragment A02(View view) {
        Fragment fragmentA03 = A03(view);
        if (fragmentA03 != null) {
            return fragmentA03;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("View ");
        sbA0k.append(view);
        throw AnonymousClass001.A0Q(" does not have a Fragment set", sbA0k);
    }

    public static Fragment A04(View view) {
        Object tag = view.getTag(R.id._name_removed__res_0x7f0b08f8);
        if (tag instanceof Fragment) {
            return (Fragment) tag;
        }
        return null;
    }

    @NeverInline
    public static HashSet A06(C0A7 c0a7) {
        HashSet hashSetA0x = AnonymousClass001.A0x();
        int i = 0;
        while (true) {
            ArrayList arrayList = c0a7.A0C;
            if (i >= arrayList.size()) {
                return hashSetA0x;
            }
            Fragment fragment = ((C08050Dk) arrayList.get(i)).A05;
            if (fragment != null && c0a7.A0F) {
                hashSetA0x.add(fragment);
            }
            i++;
        }
    }

    private void A09() {
        Iterator it = A05().iterator();
        while (it.hasNext()) {
            AbstractC07570Bk abstractC07570Bk = (AbstractC07570Bk) it.next();
            if (abstractC07570Bk.A00) {
                abstractC07570Bk.A00 = false;
                abstractC07570Bk.A09();
            }
        }
    }

    public static void A0C(Configuration configuration, C0X0 c0x0) {
        Iterator itA00 = C07L.A00(c0x0);
        while (itA00.hasNext()) {
            Fragment fragment = (Fragment) itA00.next();
            if (fragment != null) {
                fragment.performConfigurationChanged(configuration);
            }
        }
    }

    private void A0E(Fragment fragment) {
        ViewGroup viewGroupA01 = A01(fragment);
        if (viewGroupA01 == null || fragment.getEnterAnim() + fragment.getExitAnim() + fragment.getPopEnterAnim() + fragment.getPopExitAnim() <= 0) {
            return;
        }
        if (viewGroupA01.getTag(R.id._name_removed__res_0x7f0b187b) == null) {
            viewGroupA01.setTag(R.id._name_removed__res_0x7f0b187b, fragment);
        }
        ((Fragment) viewGroupA01.getTag(R.id._name_removed__res_0x7f0b187b)).setPopDirection(fragment.getPopDirection());
    }

    public static void A0G(C0X0 c0x0) {
        Iterator itA00 = C07L.A00(c0x0);
        while (itA00.hasNext()) {
            Fragment fragment = (Fragment) itA00.next();
            if (fragment != null) {
                fragment.performLowMemory();
            }
        }
    }

    public static void A0H(C0X0 c0x0) {
        Iterator it = c0x0.A05().iterator();
        while (it.hasNext()) {
            ((AbstractC07570Bk) it.next()).A0A();
        }
    }

    public static void A0J(C0X0 c0x0, RuntimeException runtimeException) {
        Log.e("FragmentManager", runtimeException.getMessage());
        Log.e("FragmentManager", "Activity state:");
        PrintWriter printWriter = new PrintWriter(new C0XZ());
        AbstractC11930Wj abstractC11930Wj = c0x0.A05;
        try {
            if (abstractC11930Wj != null) {
                abstractC11930Wj.A07(printWriter, new String[0]);
                throw runtimeException;
            }
            c0x0.A1Q("  ", null, printWriter, new String[0]);
            throw runtimeException;
        } catch (Exception e) {
            Log.e("FragmentManager", "Failed dumping state", e);
            throw runtimeException;
        }
    }

    private void A0K(ArrayList arrayList, ArrayList arrayList2) {
        if (arrayList.isEmpty()) {
            return;
        }
        if (arrayList.size() != arrayList2.size()) {
            throw AnonymousClass001.A0P("Internal error with the back stack records");
        }
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i < size) {
            if (!((C0A7) arrayList.get(i)).A0G) {
                if (i2 != i) {
                    A0L(arrayList, arrayList2, i2, i);
                }
                i2 = i + 1;
                if (((Boolean) arrayList2.get(i)).booleanValue()) {
                    while (i2 < size && AnonymousClass001.A1U(arrayList2.get(i2)) && !((C0A7) arrayList.get(i2)).A0G) {
                        i2++;
                    }
                }
                A0L(arrayList, arrayList2, i, i2);
                i = i2 - 1;
            }
            i++;
        }
        if (i2 != size) {
            A0L(arrayList, arrayList2, i2, size);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:292:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A0L(ArrayList arrayList, ArrayList arrayList2, int i, int i2) {
        boolean z = ((C0A7) arrayList.get(i)).A0G;
        ArrayList arrayListA0t = this.A0L;
        if (arrayListA0t == null) {
            arrayListA0t = AnonymousClass001.A0t();
            this.A0L = arrayListA0t;
        } else {
            arrayListA0t.clear();
        }
        C07L c07l = this.A0U;
        arrayListA0t.addAll(c07l.A0B());
        Fragment fragmentA03 = this.A02;
        boolean z2 = false;
        for (int i3 = i; i3 < i2; i3++) {
            C0A7 c0a7 = (C0A7) arrayList.get(i3);
            boolean zBooleanValue = ((Boolean) arrayList2.get(i3)).booleanValue();
            ArrayList arrayList3 = this.A0L;
            fragmentA03 = !zBooleanValue ? c0a7.A03(fragmentA03, arrayList3) : c0a7.A04(fragmentA03, arrayList3);
            if (!z2) {
                z2 = false;
                if (c0a7.A0F) {
                    z2 = true;
                }
            }
        }
        this.A0L.clear();
        if (!z) {
            if (this.A00 >= 1) {
                for (int i4 = i; i4 < i2; i4++) {
                    Iterator it = ((C0A7) arrayList.get(i4)).A0C.iterator();
                    while (it.hasNext()) {
                        Fragment fragment = ((C08050Dk) it.next()).A05;
                        if (fragment != null && fragment.mFragmentManager != null) {
                            c07l.A0G(A0f(fragment));
                        }
                    }
                }
            }
        }
        for (int i5 = i; i5 < i2; i5++) {
            C0A7 c0a72 = (C0A7) arrayList.get(i5);
            if (((Boolean) arrayList2.get(i5)).booleanValue()) {
                c0a72.A0D(-1);
                c0a72.A0C();
            } else {
                c0a72.A0D(1);
                c0a72.A0B();
            }
        }
        boolean zA1U = AnonymousClass001.A1U(arrayList2.get(i2 - 1));
        if (z2) {
            ArrayList arrayList4 = this.A0A;
            if (!arrayList4.isEmpty()) {
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    linkedHashSet.addAll(A06((C0A7) it2.next()));
                }
                if (this.A01 == null) {
                    Iterator it3 = arrayList4.iterator();
                    while (it3.hasNext()) {
                        C0NN c0nn = (C0NN) it3.next();
                        Iterator it4 = linkedHashSet.iterator();
                        while (it4.hasNext()) {
                            c0nn.Bqy((Fragment) it4.next(), zA1U);
                        }
                    }
                    Iterator it5 = arrayList4.iterator();
                    while (it5.hasNext()) {
                        C0NN c0nn2 = (C0NN) it5.next();
                        Iterator it6 = linkedHashSet.iterator();
                        while (it6.hasNext()) {
                            c0nn2.Bqx((Fragment) it6.next(), zA1U);
                        }
                    }
                }
            }
        }
        for (int i6 = i; i6 < i2; i6++) {
            C0A7 c0a73 = (C0A7) arrayList.get(i6);
            ArrayList arrayList5 = c0a73.A0C;
            if (zA1U) {
                for (int size = arrayList5.size() - 1; size >= 0; size--) {
                    Fragment fragment2 = ((C08050Dk) c0a73.A0C.get(size)).A05;
                    if (fragment2 != null) {
                        A0f(fragment2).A07();
                    }
                }
            } else {
                Iterator it7 = arrayList5.iterator();
                while (it7.hasNext()) {
                    Fragment fragment3 = ((C08050Dk) it7.next()).A05;
                    if (fragment3 != null) {
                        A0f(fragment3).A07();
                    }
                }
            }
        }
        A0B(this.A00, true);
        Iterator it8 = A0i(arrayList, i, i2).iterator();
        while (it8.hasNext()) {
            AbstractC07570Bk abstractC07570Bk = (AbstractC07570Bk) it8.next();
            abstractC07570Bk.A01 = zA1U;
            abstractC07570Bk.A0B();
            abstractC07570Bk.A09();
        }
        while (i < i2) {
            C0A7 c0a74 = (C0A7) arrayList.get(i);
            if (((Boolean) arrayList2.get(i)).booleanValue() && c0a74.A07 >= 0) {
                c0a74.A07 = -1;
            }
            if (c0a74.A0B != null) {
                int i7 = 0;
                while (true) {
                    ArrayList arrayList6 = c0a74.A0B;
                    if (i7 >= arrayList6.size()) {
                        break;
                    }
                    ((Runnable) arrayList6.get(i7)).run();
                    i7++;
                }
                c0a74.A0B = null;
            }
            i++;
        }
        if (!z2) {
            return;
        }
        int i8 = 0;
        while (true) {
            ArrayList arrayList7 = this.A0A;
            if (i8 >= arrayList7.size()) {
                return;
            }
            ((C0NN) arrayList7.get(i8)).onBackStackChanged();
            i8++;
        }
    }

    public Fragment A0Y(Bundle bundle, String str) {
        String string = bundle.getString(str);
        if (string == null) {
            return null;
        }
        Fragment fragmentA03 = this.A0U.A03(string);
        if (fragmentA03 != null) {
            return fragmentA03;
        }
        A0J(this, AnonymousClass001.A0P(AbstractC10760Rg.A0x("Fragment no longer exists for key ", str, ": unique id ", string)));
        throw C0RU.createAndThrow();
    }

    public HashSet A0i(ArrayList arrayList, int i, int i2) {
        ViewGroup viewGroup;
        HashSet hashSetA0x = AnonymousClass001.A0x();
        while (i < i2) {
            Iterator it = ((C0A7) arrayList.get(i)).A0C.iterator();
            while (it.hasNext()) {
                Fragment fragment = ((C08050Dk) it.next()).A05;
                if (fragment != null && (viewGroup = fragment.mContainer) != null) {
                    hashSetA0x.add(AbstractC07570Bk.A02(viewGroup, this));
                }
            }
            i++;
        }
        return hashSetA0x;
    }

    public void A0o() {
        A0A();
        A0D(this.A02);
    }

    public /* synthetic */ void A12(C21072A1i c21072A1i) {
        if (A0R(this)) {
            boolean zA00 = c21072A1i.A00();
            Iterator itA00 = C07L.A00(this);
            while (itA00.hasNext()) {
                Fragment fragment = (Fragment) itA00.next();
                if (fragment != null) {
                    fragment.performPictureInPictureModeChanged(zA00);
                }
            }
        }
    }

    public void A19(Fragment fragment) {
        boolean zIsInBackStack = fragment.isInBackStack();
        if (fragment.mDetached && zIsInBackStack) {
            return;
        }
        this.A0U.A0E(fragment);
        if (A0Q(fragment)) {
            this.A0P = true;
        }
        fragment.mRemoving = true;
        A0E(fragment);
    }

    public void A1E(Fragment fragment, boolean z) {
        ViewGroup viewGroupA01 = A01(fragment);
        if (viewGroupA01 == null || !(viewGroupA01 instanceof FragmentContainerView)) {
            return;
        }
        ((FragmentContainerView) viewGroupA01).A00 = !z;
    }

    public final void A1M(InterfaceC11980Wo interfaceC11980Wo, LifecycleOwner lifecycleOwner, String str) {
        Lifecycle lifecycle = lifecycleOwner.getLifecycle();
        if (lifecycle.getCurrentState() != Lifecycle.State.DESTROYED) {
            C22990uM c22990uM = new C22990uM(lifecycle, this, interfaceC11980Wo, str, 1);
            C0LP c0lp = (C0LP) this.A0X.put(str, new C0LP(interfaceC11980Wo, lifecycle, c22990uM));
            if (c0lp != null) {
                c0lp.A00.removeObserver(c0lp.A01);
            }
            lifecycle.addObserver(c22990uM);
        }
    }

    public void A1N(C069408q c069408q) {
        Fragment fragmentA04 = c069408q.A04();
        if (fragmentA04.mDeferStart) {
            if (this.mExecutingActions) {
                this.A0O = true;
            } else {
                fragmentA04.mDeferStart = false;
                c069408q.A07();
            }
        }
    }

    public void A1R(boolean z) {
        C0A7 c0a7;
        A0M(z);
        if (!this.A0C && (c0a7 = this.A01) != null) {
            c0a7.A0J = false;
            c0a7.A05();
            c0a7.A02(false, false);
            ArrayList arrayList = this.A0V;
            C0A7 c0a72 = this.A01;
            arrayList.add(0, c0a72);
            Iterator it = c0a72.A0C.iterator();
            while (it.hasNext()) {
                Fragment fragment = ((C08050Dk) it.next()).A05;
                if (fragment != null) {
                    fragment.mTransitioning = false;
                }
            }
            this.A01 = null;
        }
        while (true) {
            ArrayList arrayList2 = this.A0N;
            ArrayList arrayList3 = this.A0M;
            ArrayList arrayList4 = this.A0V;
            synchronized (arrayList4) {
                if (arrayList4.isEmpty()) {
                    break;
                }
                try {
                    int size = arrayList4.size();
                    boolean zAVj = false;
                    for (int i = 0; i < size; i++) {
                        zAVj |= ((C0M8) arrayList4.get(i)).AVj(arrayList2, arrayList3);
                    }
                    if (!zAVj) {
                        break;
                    }
                    this.mExecutingActions = true;
                    try {
                        A0K(this.A0N, this.A0M);
                    } finally {
                        A07();
                    }
                } finally {
                    arrayList4.clear();
                    this.A05.A02.removeCallbacks(this.A07);
                }
            }
        }
        A0A();
        A08();
        this.A0U.A01.values().removeAll(Collections.singleton(null));
    }
}
