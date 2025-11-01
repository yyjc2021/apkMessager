package p000X;

import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import java.util.ArrayList;
import java.util.Iterator;

@Deprecated
/* renamed from: X.0X8, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class C0X8 extends C0X5 {
    public C0A7 A00;
    public Fragment A01;
    public C0X0 A02;
    public ArrayList A03;
    public ArrayList A04;
    public boolean A05;

    public abstract Fragment A0J(int i);

    @Override // p000X.C0X5
    public Parcelable A05() {
        Bundle bundle;
        ArrayList arrayList = this.A04;
        if (arrayList.size() > 0) {
            bundle = new Bundle();
            Fragment.SavedState[] savedStateArr = new Fragment.SavedState[arrayList.size()];
            arrayList.toArray(savedStateArr);
            bundle.putParcelableArray("states", savedStateArr);
        } else {
            bundle = null;
        }
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.A03;
            if (i >= arrayList2.size()) {
                return bundle;
            }
            Fragment fragment = (Fragment) arrayList2.get(i);
            if (fragment != null && fragment.isAdded()) {
                if (bundle == null) {
                    bundle = new Bundle();
                }
                this.A02.A0z(bundle, fragment, AbstractC10760Rg.A0V("f", i));
            }
            i++;
        }
    }

    @Override // p000X.C0X5
    public void A09(Parcelable parcelable, ClassLoader classLoader) throws NumberFormatException {
        if (parcelable != null) {
            Bundle bundle = (Bundle) parcelable;
            bundle.setClassLoader(classLoader);
            Parcelable[] parcelableArray = bundle.getParcelableArray("states");
            ArrayList arrayList = this.A04;
            arrayList.clear();
            ArrayList arrayList2 = this.A03;
            arrayList2.clear();
            if (parcelableArray != null) {
                for (Parcelable parcelable2 : parcelableArray) {
                    arrayList.add(parcelable2);
                }
            }
            Iterator itA0z = AnonymousClass001.A0z(bundle);
            while (itA0z.hasNext()) {
                String strA0h = AnonymousClass001.A0h(itA0z);
                if (strA0h.startsWith("f")) {
                    int i = Integer.parseInt(strA0h.substring(1));
                    Fragment fragmentA0Y = this.A02.A0Y(bundle, strA0h);
                    if (fragmentA0Y == null) {
                        Log.w("FragmentStatePagerAdapt", AbstractC10760Rg.A0Z("Bad fragment at key ", strA0h));
                    } else {
                        while (arrayList2.size() <= i) {
                            arrayList2.add(null);
                        }
                        fragmentA0Y.setMenuVisibility(false);
                        arrayList2.set(i, fragmentA0Y);
                    }
                }
            }
        }
    }

    @Override // p000X.C0X5
    public void A0A(ViewGroup viewGroup) {
        C0A7 c0a7 = this.A00;
        if (c0a7 != null) {
            if (!this.A05) {
                try {
                    this.A05 = true;
                    c0a7.A09();
                } finally {
                    this.A05 = false;
                }
            }
            this.A00 = null;
        }
    }

    @Override // p000X.C0X5
    public Object A0F(ViewGroup viewGroup, int i) {
        Fragment.SavedState savedState;
        Object obj;
        ArrayList arrayList = this.A03;
        if (arrayList.size() > i && (obj = arrayList.get(i)) != null) {
            return obj;
        }
        if (this.A00 == null) {
            this.A00 = new C0A7(this.A02);
        }
        Fragment fragmentA0J = A0J(i);
        ArrayList arrayList2 = this.A04;
        if (arrayList2.size() > i && (savedState = (Fragment.SavedState) arrayList2.get(i)) != null) {
            fragmentA0J.setInitialSavedState(savedState);
        }
        while (arrayList.size() <= i) {
            arrayList.add(null);
        }
        fragmentA0J.setMenuVisibility(false);
        fragmentA0J.setUserVisibleHint(false);
        arrayList.set(i, fragmentA0J);
        this.A00.A0O(fragmentA0J, viewGroup.getId());
        return fragmentA0J;
    }

    @Override // p000X.C0X5
    public void A0G(ViewGroup viewGroup, Object obj, int i) {
        Fragment fragment = (Fragment) obj;
        Fragment fragment2 = this.A01;
        if (fragment != fragment2) {
            if (fragment2 != null) {
                fragment2.setMenuVisibility(false);
                this.A01.setUserVisibleHint(false);
            }
            fragment.setMenuVisibility(true);
            fragment.setUserVisibleHint(true);
            this.A01 = fragment;
        }
    }

    @Override // p000X.C0X5
    public void A0H(ViewGroup viewGroup, Object obj, int i) {
        ArrayList arrayList;
        Fragment fragment = (Fragment) obj;
        if (this.A00 == null) {
            this.A00 = new C0A7(this.A02);
        }
        while (true) {
            arrayList = this.A04;
            if (arrayList.size() > i) {
                break;
            } else {
                arrayList.add(null);
            }
        }
        arrayList.set(i, fragment.isAdded() ? this.A02.A0V(fragment) : null);
        this.A03.set(i, null);
        this.A00.A0L(fragment);
        if (fragment.equals(this.A01)) {
            this.A01 = null;
        }
    }

    @Override // p000X.C0X5
    public boolean A0I(View view, Object obj) {
        return ((Fragment) obj).getView() == view;
    }

    @Override // p000X.C0X5
    public void A0B(ViewGroup viewGroup) {
        if (viewGroup.getId() != -1) {
            return;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ViewPager with adapter ");
        sbA0k.append(this);
        throw AnonymousClass001.A0Q(" requires a view id", sbA0k);
    }
}
