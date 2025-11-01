package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;

/* renamed from: X.0Bl */
/* loaded from: classes.dex */
public final class C07580Bl extends AbstractC07570Bk {
    /* JADX WARN: Removed duplicated region for block: B:237:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x02df A[LOOP:15: B:313:0x02d9->B:315:0x02df, LOOP_END] */
    @Override // p000X.AbstractC07570Bk
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0D(List list, boolean z) throws Resources.NotFoundException {
        Object obj;
        Object next;
        Object objA09;
        Iterator it;
        Iterator it2 = list.iterator();
        while (true) {
            obj = null;
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
            C07590Bm c07590Bm = (C07590Bm) next;
            C07600Bn c07600Bn = AbstractC07630Bq.A00;
            View view = c07590Bm.A00().mView;
            C24750yX.A0B(view);
            Integer numA01 = c07600Bn.A01(view);
            Integer num = C0RG.A01;
            if (numA01 == num && c07590Bm.A00 != num) {
                break;
            }
        }
        C07590Bm c07590Bm2 = (C07590Bm) next;
        ListIterator listIterator = list.listIterator(list.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                break;
            }
            Object objPrevious = listIterator.previous();
            C07590Bm c07590Bm3 = (C07590Bm) objPrevious;
            C07600Bn c07600Bn2 = AbstractC07630Bq.A00;
            View view2 = c07590Bm3.A00().mView;
            C24750yX.A0B(view2);
            Integer numA012 = c07600Bn2.A01(view2);
            Integer num2 = C0RG.A01;
            if (numA012 != num2 && c07590Bm3.A00 == num2) {
                obj = objPrevious;
                break;
            }
        }
        C07590Bm c07590Bm4 = (C07590Bm) obj;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Fragment fragmentA00 = ((C07590Bm) AbstractC12100Xa.A0W(list)).A00();
        Iterator it3 = list.iterator();
        while (it3.hasNext()) {
            C07560Bj c07560Bj = ((C07590Bm) it3.next()).A00().mAnimationInfo;
            C07560Bj c07560Bj2 = fragmentA00.mAnimationInfo;
            c07560Bj.A01 = c07560Bj2.A01;
            c07560Bj.A02 = c07560Bj2.A02;
            c07560Bj.A04 = c07560Bj2.A04;
            c07560Bj.A05 = c07560Bj2.A05;
        }
        Iterator it4 = list.iterator();
        while (it4.hasNext()) {
            final C07590Bm c07590Bm5 = (C07590Bm) it4.next();
            arrayList.add(new C08490Fp(c07590Bm5, z));
            boolean z2 = true;
            if (z) {
                if (c07590Bm5 != c07590Bm2) {
                    z2 = false;
                }
            } else if (c07590Bm5 == c07590Bm4) {
            }
            arrayList2.add(new C08500Fq(c07590Bm5, z, z2));
            c07590Bm5.A09.add(new Runnable() { // from class: X.0Fr
                public static final String __redex_internal_original_name = "DefaultSpecialEffectsController$$ExternalSyntheticLambda0";

                @Override // java.lang.Runnable
                public final void run() {
                    C07580Bl c07580Bl = this.A00;
                    C07590Bm c07590Bm6 = c07590Bm5;
                    C24750yX.A0G(c07590Bm6, 1);
                    c07580Bl.A0C(c07590Bm6);
                }
            });
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it5 = arrayList2.iterator();
        while (it5.hasNext()) {
            Object next2 = it5.next();
            if (!((C0WK) next2).A01()) {
                arrayList3.add(next2);
            }
        }
        ArrayList<C08500Fq> arrayList4 = new ArrayList();
        for (Object obj2 : arrayList3) {
            if (((C08500Fq) obj2).A02() != null) {
                arrayList4.add(obj2);
            }
        }
        C0XI c0xi = null;
        for (C08500Fq c08500Fq : arrayList4) {
            C0XI c0xiA02 = c08500Fq.A02();
            if (c0xi != null && c0xiA02 != c0xi) {
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("Mixing framework transitions and AndroidX transitions is not allowed. Fragment ");
                sbA0k.append(((C0WK) c08500Fq).A00.A00());
                sbA0k.append(" returned Transition ");
                sbA0k.append(c08500Fq.A01);
                throw AnonymousClass001.A0M(" which uses a different Transition type than other Fragments.", sbA0k);
            }
            c0xi = c0xiA02;
        }
        if (c0xi != null) {
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            ArrayList arrayListA0t2 = AnonymousClass001.A0t();
            C06A c06a = new C06A(0);
            ArrayList arrayListA0t3 = AnonymousClass001.A0t();
            ArrayList arrayListA0t4 = AnonymousClass001.A0t();
            C06A c06a2 = new C06A(0);
            C06A c06a3 = new C06A(0);
            Iterator it6 = arrayList4.iterator();
            loop7: while (true) {
                objA09 = null;
                while (it6.hasNext()) {
                    Object obj3 = ((C08500Fq) it6.next()).A00;
                    if (obj3 != null && c07590Bm2 != null && c07590Bm4 != null) {
                        objA09 = c0xi.A09(c0xi.A08(obj3));
                        Fragment fragmentA002 = c07590Bm4.A00();
                        arrayListA0t4 = fragmentA002.getSharedElementSourceNames();
                        Fragment fragmentA003 = c07590Bm2.A00();
                        ArrayList sharedElementSourceNames = fragmentA003.getSharedElementSourceNames();
                        ArrayList sharedElementTargetNames = fragmentA003.getSharedElementTargetNames();
                        int size = sharedElementTargetNames.size();
                        for (int i = 0; i < size; i++) {
                            int iIndexOf = arrayListA0t4.indexOf(sharedElementTargetNames.get(i));
                            if (iIndexOf != -1) {
                                arrayListA0t4.set(iIndexOf, sharedElementSourceNames.get(i));
                            }
                        }
                        arrayListA0t3 = fragmentA002.getSharedElementTargetNames();
                        int size2 = arrayListA0t4.size();
                        for (int i2 = 0; i2 < size2; i2++) {
                            Object obj4 = arrayListA0t4.get(i2);
                            C24750yX.A0C(obj4);
                            Object obj5 = arrayListA0t3.get(i2);
                            C24750yX.A0C(obj5);
                            c06a.put(obj4, obj5);
                        }
                        if (C0X0.A0N(2)) {
                            Iterator it7 = arrayListA0t3.iterator();
                            while (it7.hasNext()) {
                                it7.next();
                            }
                            Iterator it8 = arrayListA0t4.iterator();
                            while (it8.hasNext()) {
                                it8.next();
                            }
                        }
                        View view3 = fragmentA003.mView;
                        C24750yX.A0B(view3);
                        A00(view3, c06a2);
                        c06a2.A0A(arrayListA0t4);
                        c06a.A0A(c06a2.keySet());
                        View view4 = fragmentA002.mView;
                        C24750yX.A0B(view4);
                        A00(view4, c06a3);
                        c06a3.A0A(arrayListA0t3);
                        c06a3.A0A(c06a.values());
                        C0XI c0xi2 = C0XC.A01;
                        int size3 = c06a.size();
                        while (true) {
                            size3--;
                            if (-1 >= size3) {
                                break;
                            } else if (!c06a3.containsKey(c06a.A06(size3))) {
                                c06a.A05(size3);
                            }
                        }
                        AbstractC11850Vz.A07(c06a2.entrySet(), new C0Wb(c06a.keySet()), false);
                        AbstractC11850Vz.A07(c06a3.entrySet(), new C0Wb(c06a.values()), false);
                        if (c06a.isEmpty()) {
                            break;
                        }
                    }
                }
                arrayListA0t.clear();
                arrayListA0t2.clear();
            }
            if (objA09 != null) {
                C11860Wa c11860Wa = new C11860Wa(c06a, c06a2, c06a3, c0xi, c07590Bm2, c07590Bm4, objA09, arrayListA0t, arrayListA0t2, arrayListA0t3, arrayListA0t4, arrayList4);
                it = arrayList4.iterator();
                while (it.hasNext()) {
                    ((C0WK) it.next()).A00.A08.add(c11860Wa);
                }
            } else if (!(arrayList4 instanceof Collection) || !arrayList4.isEmpty()) {
                Iterator it9 = arrayList4.iterator();
                while (it9.hasNext()) {
                    if (((C08500Fq) it9.next()).A01 != null) {
                        C11860Wa c11860Wa2 = new C11860Wa(c06a, c06a2, c06a3, c0xi, c07590Bm2, c07590Bm4, objA09, arrayListA0t, arrayListA0t2, arrayListA0t3, arrayListA0t4, arrayList4);
                        it = arrayList4.iterator();
                        while (it.hasNext()) {
                        }
                    }
                }
            }
        }
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        Iterator it10 = arrayList.iterator();
        while (it10.hasNext()) {
            AbstractC11850Vz.A05(((C0WK) it10.next()).A00.A0A, arrayList6);
        }
        boolean zIsEmpty = arrayList6.isEmpty();
        Iterator it11 = arrayList.iterator();
        boolean z3 = false;
        while (it11.hasNext()) {
            C08490Fp c08490Fp = (C08490Fp) it11.next();
            Context context = this.A03.getContext();
            C07590Bm c07590Bm6 = ((C0WK) c08490Fp).A00;
            C24750yX.A0C(context);
            C0JO c0joA02 = c08490Fp.A02(context);
            if (c0joA02 != null) {
                if (c0joA02.A00 == null) {
                    arrayList5.add(c08490Fp);
                } else if (c07590Bm6.A0A.isEmpty()) {
                    if (c07590Bm6.A00 == C0RG.A0C) {
                        c07590Bm6.A02 = false;
                    }
                    c07590Bm6.A08.add(new C0WM(c08490Fp));
                    z3 = true;
                }
            }
        }
        Iterator it12 = arrayList5.iterator();
        while (it12.hasNext()) {
            C08490Fp c08490Fp2 = (C08490Fp) it12.next();
            C07590Bm c07590Bm7 = ((C0WK) c08490Fp2).A00;
            if (zIsEmpty && !z3) {
                c07590Bm7.A08.add(new C09910Nj(c08490Fp2));
            }
        }
    }

    private final void A00(View view, Map map) {
        String transitionName = view.getTransitionName();
        if (transitionName != null) {
            map.put(transitionName, view);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                if (childAt.getVisibility() == 0) {
                    A00(childAt, map);
                }
            }
        }
    }
}
