package p000X;

import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;

/* renamed from: X.GbK */
/* loaded from: classes7.dex */
public final class C34547GbK implements C0NN {

    /* renamed from: $t */
    public final int f1811$t;
    public final Object A00;
    public final Object A01;

    public C34547GbK(Object obj, Object obj2, int i) {
        this.f1811$t = i;
        this.A00 = obj;
        this.A01 = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00a5  */
    @Override // p000X.C0NN
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void Bqx(Fragment fragment, boolean z) {
        Object obj;
        Object objPrevious;
        boolean z2;
        boolean z3;
        if (this.f1811$t == 0) {
            C24750yX.A0G(fragment, 0);
            C53942QjS c53942QjS = (C53942QjS) this.A00;
            ArrayList arrayListA0e = AbstractC12100Xa.A0e((Iterable) c53942QjS.A06.getValue(), (Collection) c53942QjS.A05.getValue());
            ListIterator listIterator = arrayListA0e.listIterator(arrayListA0e.size());
            while (true) {
                obj = null;
                if (!listIterator.hasPrevious()) {
                    objPrevious = null;
                    break;
                } else {
                    objPrevious = listIterator.previous();
                    if (C24750yX.areEqual(((C54193Qy1) objPrevious).A07, fragment.mTag)) {
                        break;
                    }
                }
            }
            C54193Qy1 c54193Qy1 = (C54193Qy1) objPrevious;
            if (z && ((C51529Ouo) this.A01).A04.isEmpty()) {
                z2 = true;
                if (!fragment.mRemoving) {
                }
            } else {
                z2 = false;
            }
            C51529Ouo c51529Ouo = (C51529Ouo) this.A01;
            List list = c51529Ouo.A04;
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (C24750yX.areEqual(((C03R) next).first, fragment.mTag)) {
                    obj = next;
                    break;
                }
            }
            C03R c03r = (C03R) obj;
            if (c03r != null) {
                list.remove(c03r);
                z3 = AnonymousClass001.A1U(c03r.second);
            }
            if (z || z3) {
                if (c54193Qy1 == null) {
                    return;
                }
            } else if (c54193Qy1 == null) {
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("The fragment ");
                sbA0k.append(fragment);
                throw AnonymousClass001.A0L(AnonymousClass001.A0e(" is unknown to the FragmentNavigator. Please use the navigate() function to add fragments to the FragmentNavigator managed FragmentManager.", sbA0k));
            }
            c51529Ouo.A08(fragment, c54193Qy1, c53942QjS);
            if (z2) {
                c53942QjS.A07(c54193Qy1, false);
            }
        }
    }

    @Override // p000X.C0NN
    public void Bqy(Fragment fragment, boolean z) {
        Object objPrevious;
        if (this.f1811$t == 0) {
            C24750yX.A0G(fragment, 0);
            if (z) {
                C53942QjS c53942QjS = (C53942QjS) this.A00;
                ListIterator listIteratorA0z = AbstractC93744aC.A0z((List) c53942QjS.A05.getValue());
                while (true) {
                    if (!listIteratorA0z.hasPrevious()) {
                        objPrevious = null;
                        break;
                    } else {
                        objPrevious = listIteratorA0z.previous();
                        if (C24750yX.areEqual(((C54193Qy1) objPrevious).A07, fragment.mTag)) {
                            break;
                        }
                    }
                }
                C54193Qy1 c54193Qy1 = (C54193Qy1) objPrevious;
                if (c54193Qy1 != null) {
                    C0WC c0wc = c53942QjS.A04;
                    c0wc.D60(AbstractC061104s.A01(c54193Qy1, (Set) c0wc.getValue()));
                    if (!c53942QjS.A07.A04.A0G.contains(c54193Qy1)) {
                        throw AnonymousClass001.A0P("Cannot transition entry that is not in the back stack");
                    }
                    c54193Qy1.A00(Lifecycle.State.STARTED);
                }
            }
        }
    }

    @Override // p000X.C0NN
    public void onBackStackChanged() {
        switch (this.f1811$t) {
            case 0:
                return;
            case 1:
                if (((Fragment) this.A00).isAdded()) {
                    return;
                }
                ((Fragment) this.A01).mFragmentManager.A0A.remove(this);
                return;
            default:
                int i = 0;
                boolean z = false;
                if (((C0X0) this.A00).A0T() != 0) {
                    z = true;
                    i = 4;
                }
                F05 f05 = (F05) this.A01;
                Fragment fragment = f05.A00;
                if (fragment == null && (fragment = f05.A03) == null && (fragment = f05.A04) == null) {
                    fragment = f05.A0J;
                    if (fragment.isHidden()) {
                        throw C18N.A0k();
                    }
                }
                View view = fragment.mView;
                fragment.setUserVisibleHint(!z);
                if (view != null) {
                    view.setImportantForAccessibility(i);
                    return;
                }
                return;
        }
    }
}
