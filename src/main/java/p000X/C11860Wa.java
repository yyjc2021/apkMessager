package p000X;

import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* renamed from: X.0Wa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C11860Wa extends C0WJ {
    public Object A00;
    public final C06A A01;
    public final C0XI A02;
    public final List A03;
    public final C06A A04;
    public final C06A A05;
    public final C0TY A06 = new C0TY();
    public final C07590Bm A07;
    public final C07590Bm A08;
    public final Object A09;
    public final ArrayList A0A;
    public final ArrayList A0B;
    public final ArrayList A0C;
    public final ArrayList A0D;

    private final void A02(ViewGroup viewGroup, ArrayList arrayList, Function0 function0) {
        C0XC.A00(arrayList, 4);
        final C0XI c0xi = this.A02;
        final ArrayList arrayList2 = this.A0D;
        final ArrayList arrayListA0t = AnonymousClass001.A0t();
        int size = arrayList2.size();
        for (int i = 0; i < size; i++) {
            View view = (View) arrayList2.get(i);
            arrayListA0t.add(view.getTransitionName());
            view.setTransitionName(null);
        }
        if (C0X0.A0N(2)) {
            Iterator it = this.A0C.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                C24750yX.A0C(next);
                ((View) next).getTransitionName();
            }
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                Object next2 = it2.next();
                C24750yX.A0C(next2);
                ((View) next2).getTransitionName();
            }
        }
        function0.invoke();
        final ArrayList arrayList3 = this.A0C;
        C06A c06a = this.A05;
        final int size2 = arrayList2.size();
        final ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        for (int i2 = 0; i2 < size2; i2++) {
            View view2 = (View) arrayList3.get(i2);
            String transitionName = view2.getTransitionName();
            arrayListA0t2.add(transitionName);
            if (transitionName != null) {
                view2.setTransitionName(null);
                String strA0c = AnonymousClass001.A0c(transitionName, c06a);
                int i3 = 0;
                while (true) {
                    if (i3 >= size2) {
                        break;
                    }
                    if (strA0c.equals(arrayListA0t.get(i3))) {
                        ((View) arrayList2.get(i3)).setTransitionName(transitionName);
                        break;
                    }
                    i3++;
                }
            }
        }
        ViewTreeObserverOnPreDrawListenerC11420Ug.A00(viewGroup, new Runnable() { // from class: X.0XK
            public static final String __redex_internal_original_name = "FragmentTransitionImpl$1";

            @Override // java.lang.Runnable
            public void run() {
                for (int i4 = 0; i4 < size2; i4++) {
                    ((View) arrayList2.get(i4)).setTransitionName((String) arrayListA0t.get(i4));
                    ((View) arrayList3.get(i4)).setTransitionName((String) arrayListA0t2.get(i4));
                }
            }
        });
        C0XC.A00(arrayList, 0);
        c0xi.A0L(this.A09, arrayList3, arrayList2);
    }

    private final C03R A00(ViewGroup viewGroup, final C07590Bm c07590Bm, final C07590Bm c07590Bm2) {
        Object obj;
        View view = new View(viewGroup.getContext());
        final Rect rect = new Rect();
        List<C08500Fq> list = this.A03;
        Iterator it = list.iterator();
        View view2 = null;
        boolean z = false;
        while (it.hasNext()) {
            if (((C08500Fq) it.next()).A00 != null && c07590Bm2 != null && c07590Bm != null && !this.A05.isEmpty() && (obj = this.A09) != null) {
                C06A c06a = this.A04;
                C0XI c0xi = C0XC.A01;
                C24750yX.A0G(c06a, 3);
                ViewTreeObserverOnPreDrawListenerC11420Ug.A00(viewGroup, new Runnable(this) { // from class: X.0WP
                    public static final String __redex_internal_original_name = "DefaultSpecialEffectsController$TransitionEffect$$ExternalSyntheticLambda0";
                    public final /* synthetic */ C11860Wa A00;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C06A c06a2 = this.A00.A01;
                        C0XI c0xi2 = C0XC.A01;
                        C24750yX.A0G(c06a2, 3);
                    }

                    {
                        this.A00 = this;
                    }
                });
                ArrayList arrayList = this.A0C;
                arrayList.addAll(c06a.values());
                ArrayList arrayList2 = this.A0B;
                if (!arrayList2.isEmpty()) {
                    Object obj2 = arrayList2.get(0);
                    C24750yX.A0C(obj2);
                    view2 = (View) c06a.get(obj2);
                    this.A02.A0E(view2, obj);
                }
                ArrayList arrayList3 = this.A0D;
                C06A c06a2 = this.A01;
                arrayList3.addAll(c06a2.values());
                ArrayList arrayList4 = this.A0A;
                if (!arrayList4.isEmpty()) {
                    Object obj3 = arrayList4.get(0);
                    C24750yX.A0C(obj3);
                    final View view3 = (View) c06a2.get(obj3);
                    if (view3 != null) {
                        final C0XI c0xi2 = this.A02;
                        ViewTreeObserverOnPreDrawListenerC11420Ug.A00(viewGroup, new Runnable() { // from class: X.0WQ
                            public static final String __redex_internal_original_name = "DefaultSpecialEffectsController$TransitionEffect$$ExternalSyntheticLambda1";

                            @Override // java.lang.Runnable
                            public final void run() {
                                C0XI c0xi3 = c0xi2;
                                View view4 = view3;
                                Rect rect2 = rect;
                                C24750yX.A0H(c0xi3, 0, rect2);
                                C0XI.A00(view4, rect2);
                            }
                        });
                        z = true;
                    }
                }
                C0XI c0xi3 = this.A02;
                c0xi3.A0G(view, obj, arrayList);
                c0xi3.A0J(obj, null, obj, null, arrayList3);
            }
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Object objA0A = null;
        Object objA0A2 = null;
        for (C08500Fq c08500Fq : list) {
            C07590Bm c07590Bm3 = ((C0WK) c08500Fq).A00;
            C0XI c0xi4 = this.A02;
            Object objA08 = c0xi4.A08(c08500Fq.A01);
            if (objA08 != null) {
                final ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                Fragment fragmentA00 = c07590Bm3.A00();
                View view4 = fragmentA00.mView;
                C24750yX.A0B(view4);
                A01(view4, arrayListA0t2);
                if (this.A09 != null && (c07590Bm3 == c07590Bm2 || c07590Bm3 == c07590Bm)) {
                    arrayListA0t2.removeAll(AbstractC12100Xa.A0x(c07590Bm3 == c07590Bm2 ? this.A0C : this.A0D));
                }
                if (arrayListA0t2.isEmpty()) {
                    c0xi4.A0D(view, objA08);
                } else {
                    c0xi4.A0K(objA08, arrayListA0t2);
                    c0xi4.A0J(objA08, objA08, null, arrayListA0t2, null);
                    if (c07590Bm3.A00 == C0RG.A0C) {
                        c07590Bm3.A02 = false;
                        ArrayList arrayListA0v = AnonymousClass001.A0v(arrayListA0t2);
                        arrayListA0v.remove(fragmentA00.mView);
                        c0xi4.A0F(fragmentA00.mView, objA08, arrayListA0v);
                        ViewTreeObserverOnPreDrawListenerC11420Ug.A00(viewGroup, new Runnable() { // from class: X.0WR
                            public static final String __redex_internal_original_name = "DefaultSpecialEffectsController$TransitionEffect$$ExternalSyntheticLambda2";

                            @Override // java.lang.Runnable
                            public final void run() {
                                C0XC.A00(arrayListA0t2, 4);
                            }
                        });
                    }
                }
                if (c07590Bm3.A00 == C0RG.A01) {
                    arrayListA0t.addAll(arrayListA0t2);
                    if (z) {
                        c0xi4.A0C(rect, objA08);
                    }
                    if (C0X0.A0N(2)) {
                        Iterator it2 = arrayListA0t2.iterator();
                        while (it2.hasNext()) {
                            C24750yX.A0C(it2.next());
                        }
                    }
                } else {
                    c0xi4.A0E(view2, objA08);
                    if (C0X0.A0N(2)) {
                        Iterator it3 = arrayListA0t2.iterator();
                        while (it3.hasNext()) {
                            C24750yX.A0C(it3.next());
                        }
                    }
                }
                if (c08500Fq.A02) {
                    objA0A = c0xi4.A0A(objA0A, objA08);
                } else {
                    objA0A2 = c0xi4.A0A(objA0A2, objA08);
                }
            }
        }
        return new C03R(arrayListA0t, this.A02.A0B(objA0A, objA0A2, this.A09));
    }

    private final void A01(View view, ArrayList arrayList) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (!viewGroup.isTransitionGroup()) {
                int childCount = viewGroup.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = viewGroup.getChildAt(i);
                    if (childAt.getVisibility() == 0) {
                        A01(childAt, arrayList);
                    }
                }
                return;
            }
        }
        if (arrayList.contains(view)) {
            return;
        }
        arrayList.add(view);
    }

    private final boolean A03() {
        List list = this.A03;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (!((C0WK) it.next()).A00.A00().mTransitioning) {
                    return false;
                }
            }
        }
        return true;
    }

    @Override // p000X.C0WJ
    public void A05(ViewGroup viewGroup) throws Throwable {
        this.A06.A00();
    }

    @Override // p000X.C0WJ
    public void A07(C0RH c0rh) {
        Object obj = this.A00;
        if (obj != null) {
            this.A02.A06(obj, c0rh.A00);
        }
    }

    @Override // p000X.C0WJ
    public boolean A08() {
        Object obj;
        C0XI c0xi = this.A02;
        if (!c0xi.A0M()) {
            return false;
        }
        List<C08500Fq> list = this.A03;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            for (C08500Fq c08500Fq : list) {
                if (Build.VERSION.SDK_INT < 34 || (obj = c08500Fq.A01) == null || !c0xi.A0O(obj)) {
                    return false;
                }
            }
        }
        Object obj2 = this.A09;
        return obj2 == null || c0xi.A0O(obj2);
    }

    public C11860Wa(C06A c06a, C06A c06a2, C06A c06a3, C0XI c0xi, C07590Bm c07590Bm, C07590Bm c07590Bm2, Object obj, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, List list) {
        this.A03 = list;
        this.A07 = c07590Bm;
        this.A08 = c07590Bm2;
        this.A02 = c0xi;
        this.A09 = obj;
        this.A0C = arrayList;
        this.A0D = arrayList2;
        this.A05 = c06a;
        this.A0A = arrayList3;
        this.A0B = arrayList4;
        this.A04 = c06a2;
        this.A01 = c06a3;
    }

    @Override // p000X.C0WJ
    public void A04(ViewGroup viewGroup) {
        if (!viewGroup.isLaidOut()) {
            Iterator it = this.A03.iterator();
            while (it.hasNext()) {
                it.next();
            }
            return;
        }
        if (A03() && this.A09 != null) {
            A08();
        }
        if (A08() && A03()) {
            final C03G c03g = new C03G();
            C03R c03rA00 = A00(viewGroup, this.A08, this.A07);
            ArrayList arrayList = (ArrayList) c03rA00.first;
            Object obj = c03rA00.second;
            List list = this.A03;
            ArrayList<C07590Bm> arrayListA1R = AnonymousClass177.A1R(list);
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                arrayListA1R.add(((C0WK) it2.next()).A00);
            }
            for (final C07590Bm c07590Bm : arrayListA1R) {
                this.A02.A04(this.A06, obj, new Runnable() { // from class: X.0WS
                    public static final String __redex_internal_original_name = "DefaultSpecialEffectsController$TransitionEffect$$ExternalSyntheticLambda3";

                    @Override // java.lang.Runnable
                    public final void run() {
                        C03G c03g2 = c03g;
                        C24750yX.A0G(c03g2, 0);
                        Function0 function0 = (Function0) c03g2.element;
                        if (function0 != null) {
                            function0.invoke();
                        }
                    }
                }, new Runnable(this) { // from class: X.0WT
                    public static final String __redex_internal_original_name = "DefaultSpecialEffectsController$TransitionEffect$$ExternalSyntheticLambda4";
                    public final /* synthetic */ C11860Wa A00;

                    @Override // java.lang.Runnable
                    public final void run() {
                        c07590Bm.A04(this.A00);
                    }

                    {
                        this.A00 = this;
                    }
                });
            }
            A02(viewGroup, arrayList, new C0WZ(viewGroup, this, obj, c03g));
        }
    }

    @Override // p000X.C0WJ
    public void A06(ViewGroup viewGroup) {
        if (!viewGroup.isLaidOut()) {
            Iterator it = this.A03.iterator();
            while (it.hasNext()) {
                ((C0WK) it.next()).A00.A04(this);
            }
            return;
        }
        Object obj = this.A00;
        if (obj != null) {
            this.A02.A05(obj);
            return;
        }
        C03R c03rA00 = A00(viewGroup, this.A08, this.A07);
        ArrayList arrayList = (ArrayList) c03rA00.first;
        Object obj2 = c03rA00.second;
        List list = this.A03;
        ArrayList<C07590Bm> arrayListA1R = AnonymousClass177.A1R(list);
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            arrayListA1R.add(((C0WK) it2.next()).A00);
        }
        for (final C07590Bm c07590Bm : arrayListA1R) {
            this.A02.A0I(this.A06, obj2, new Runnable(this) { // from class: X.0WU
                public static final String __redex_internal_original_name = "DefaultSpecialEffectsController$TransitionEffect$$ExternalSyntheticLambda5";
                public final /* synthetic */ C11860Wa A00;

                @Override // java.lang.Runnable
                public final void run() {
                    c07590Bm.A04(this.A00);
                }

                {
                    this.A00 = this;
                }
            });
        }
        A02(viewGroup, arrayList, new C0WV(viewGroup, this, obj2));
    }
}
