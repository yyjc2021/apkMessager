package p000X;

import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.facebook.orca.R;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* renamed from: X.0Bk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC07570Bk {
    public boolean A00;
    public boolean A01;
    public boolean A02;
    public final ViewGroup A03;
    public final List A04 = new ArrayList();
    public final List A05 = new ArrayList();

    public static final AbstractC07570Bk A02(ViewGroup viewGroup, C0X0 c0x0) {
        C24750yX.A0G(viewGroup, 0);
        C24750yX.A0C(c0x0.A0g());
        Object tag = viewGroup.getTag(R.id._name_removed__res_0x7f0b14fe);
        if (tag instanceof AbstractC07570Bk) {
            return (AbstractC07570Bk) tag;
        }
        C07580Bl c07580Bl = new C07580Bl(viewGroup);
        viewGroup.setTag(R.id._name_removed__res_0x7f0b14fe, c07580Bl);
        return c07580Bl;
    }

    public static final void A05(C07590Bm c07590Bm, AbstractC07570Bk abstractC07570Bk) {
        C24750yX.A0G(c07590Bm, 1);
        if (abstractC07570Bk.A04.contains(c07590Bm)) {
            Integer num = c07590Bm.A00;
            View view = c07590Bm.A00().mView;
            C24750yX.A0B(view);
            AbstractC07630Bq.A00(view, abstractC07570Bk.A03, num);
        }
    }

    public static void A06(AbstractC07570Bk abstractC07570Bk, List list) {
        C24750yX.A0G(list, 0);
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AbstractC11850Vz.A05(((C07590Bm) it.next()).A0A, arrayList);
        }
        List listA0m = AbstractC12100Xa.A0m(AbstractC12100Xa.A0x(arrayList));
        int size = listA0m.size();
        for (int i = 0; i < size; i++) {
            ((C0WJ) listA0m.get(i)).A06(abstractC07570Bk.A03);
        }
        int size2 = list.size();
        for (int i2 = 0; i2 < size2; i2++) {
            abstractC07570Bk.A0C((C07590Bm) list.get(i2));
        }
        List listA0m2 = AbstractC12100Xa.A0m(list);
        int size3 = listA0m2.size();
        for (int i3 = 0; i3 < size3; i3++) {
            C07590Bm c07590Bm = (C07590Bm) listA0m2.get(i3);
            if (c07590Bm.A0A.isEmpty()) {
                c07590Bm.A01();
            }
        }
    }

    public final void A0C(C07590Bm c07590Bm) {
        C24750yX.A0G(c07590Bm, 0);
        if (c07590Bm.A02) {
            AbstractC07630Bq.A00(c07590Bm.A00().requireView(), this.A03, c07590Bm.A00);
            c07590Bm.A02 = false;
        }
    }

    public abstract void A0D(List list, boolean z);

    private final C07590Bm A00(Fragment fragment) {
        Object next;
        Iterator it = this.A04.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            C07590Bm c07590Bm = (C07590Bm) next;
            if (C24750yX.areEqual(c07590Bm.A00(), fragment) && !c07590Bm.A03) {
                break;
            }
        }
        return (C07590Bm) next;
    }

    private final C07590Bm A01(Fragment fragment) {
        Object next;
        Iterator it = this.A05.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            C07590Bm c07590Bm = (C07590Bm) next;
            if (C24750yX.areEqual(c07590Bm.A00(), fragment) && !c07590Bm.A03) {
                break;
            }
        }
        return (C07590Bm) next;
    }

    private final void A03() {
        for (C07590Bm c07590Bm : this.A04) {
            if (c07590Bm.A01 == C0RG.A01) {
                c07590Bm.A05(C07600Bn.A00(c07590Bm.A00().requireView().getVisibility()), C0RG.A00);
            }
        }
    }

    public static final void A04(C069408q c069408q, final AbstractC07570Bk abstractC07570Bk, Integer num, Integer num2) {
        List list = abstractC07570Bk.A04;
        synchronized (list) {
            Fragment fragmentA04 = c069408q.A04();
            C07590Bm c07590BmA00 = abstractC07570Bk.A00(fragmentA04);
            if (c07590BmA00 != null || (fragmentA04.mTransitioning && (c07590BmA00 = abstractC07570Bk.A01(fragmentA04)) != null)) {
                c07590BmA00.A05(num, num2);
            } else {
                final C07590Bm c07590Bm = new C07590Bm(c069408q, num, num2);
                list.add(c07590Bm);
                Runnable runnable = new Runnable() { // from class: X.0Bo
                    public static final String __redex_internal_original_name = "SpecialEffectsController$$ExternalSyntheticLambda0";

                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC07570Bk.A05(c07590Bm, abstractC07570Bk);
                    }
                };
                List list2 = c07590Bm.A09;
                list2.add(runnable);
                list2.add(new Runnable() { // from class: X.0Bp
                    public static final String __redex_internal_original_name = "SpecialEffectsController$$ExternalSyntheticLambda1";

                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC07570Bk abstractC07570Bk2 = abstractC07570Bk;
                        C07590Bm c07590Bm2 = c07590Bm;
                        C24750yX.A0G(c07590Bm2, 1);
                        abstractC07570Bk2.A04.remove(c07590Bm2);
                        abstractC07570Bk2.A05.remove(c07590Bm2);
                    }
                });
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x00f3 A[Catch: all -> 0x0130, TryCatch #0 {, blocks: (B:10:0x0016, B:11:0x0023, B:13:0x002a, B:15:0x0036, B:17:0x003e, B:19:0x0043, B:20:0x0047, B:22:0x004d, B:24:0x0057, B:25:0x005a, B:27:0x0060, B:28:0x0064, B:29:0x0068, B:31:0x006e, B:33:0x007c, B:35:0x008d, B:37:0x0093, B:39:0x00a1, B:41:0x00a5, B:44:0x00ac, B:45:0x00b0, B:47:0x00b6, B:51:0x00c6, B:52:0x00ce, B:54:0x00d4, B:56:0x00e2, B:58:0x00e8, B:59:0x00ed, B:61:0x00f3, B:68:0x0109, B:75:0x0126, B:76:0x012c, B:72:0x0110, B:74:0x011a), top: B:82:0x0016 }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x010e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A09() {
        boolean z;
        boolean z2;
        Iterator it;
        boolean z3;
        if (this.A00) {
            return;
        }
        ViewGroup viewGroup = this.A03;
        if (!viewGroup.isAttachedToWindow()) {
            A0A();
            this.A01 = false;
            return;
        }
        List list = this.A04;
        synchronized (list) {
            List list2 = this.A05;
            ArrayList arrayListA0g = AbstractC12100Xa.A0g(list2);
            list2.clear();
            Iterator it2 = arrayListA0g.iterator();
            while (true) {
                z = true;
                if (!it2.hasNext()) {
                    break;
                }
                C07590Bm c07590Bm = (C07590Bm) it2.next();
                if (list.isEmpty() || !c07590Bm.A00().mTransitioning) {
                    z = false;
                }
                c07590Bm.A05 = z;
            }
            Iterator it3 = arrayListA0g.iterator();
            while (it3.hasNext()) {
                C07590Bm c07590Bm2 = (C07590Bm) it3.next();
                if (this.A02) {
                    c07590Bm2.A01();
                } else {
                    c07590Bm2.A03(viewGroup);
                }
                this.A02 = false;
                if (!c07590Bm2.A04) {
                    list2.add(c07590Bm2);
                }
            }
            if (!list.isEmpty()) {
                A03();
                ArrayList arrayList = new ArrayList(list);
                if (!arrayList.isEmpty()) {
                    list.clear();
                    list2.addAll(arrayList);
                    A0D(arrayList, this.A01);
                    Iterator it4 = arrayList.iterator();
                    boolean z4 = true;
                    loop2: while (true) {
                        z2 = true;
                        while (it4.hasNext()) {
                            List list3 = ((C07590Bm) it4.next()).A0A;
                            if (!list3.isEmpty()) {
                                if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                                    Iterator it5 = list3.iterator();
                                    while (it5.hasNext()) {
                                        if (!((C0WJ) it5.next()).A08()) {
                                            break;
                                        }
                                    }
                                }
                            }
                            z2 = false;
                        }
                        break loop2;
                    }
                    if (z2) {
                        ArrayList arrayListA0t = AnonymousClass001.A0t();
                        Iterator it6 = arrayList.iterator();
                        while (it6.hasNext()) {
                            AbstractC11850Vz.A05(((C07590Bm) it6.next()).A0A, arrayListA0t);
                        }
                        if (arrayListA0t.isEmpty()) {
                        }
                        it = arrayList.iterator();
                        z3 = true;
                        while (it.hasNext()) {
                            if (!((C07590Bm) it.next()).A00().mTransitioning) {
                                z3 = false;
                            }
                        }
                        if (z3 || z4) {
                            z = false;
                        }
                        this.A02 = z;
                        if (z3) {
                            A07(this, arrayList);
                            A06(this, arrayList);
                        } else if (z4) {
                            A07(this, arrayList);
                            int size = arrayList.size();
                            for (int i = 0; i < size; i++) {
                                A0C((C07590Bm) arrayList.get(i));
                            }
                        }
                        this.A01 = false;
                    }
                    z4 = false;
                    it = arrayList.iterator();
                    z3 = true;
                    while (it.hasNext()) {
                    }
                    if (z3) {
                    }
                    z = false;
                    this.A02 = z;
                    if (z3) {
                    }
                    this.A01 = false;
                }
            }
        }
    }

    public final void A0A() {
        ViewGroup viewGroup = this.A03;
        viewGroup.isAttachedToWindow();
        List list = this.A04;
        synchronized (list) {
            A03();
            A07(this, list);
            ArrayList arrayListA0g = AbstractC12100Xa.A0g(this.A05);
            Iterator it = arrayListA0g.iterator();
            while (it.hasNext()) {
                ((C07590Bm) it.next()).A05 = false;
            }
            Iterator it2 = arrayListA0g.iterator();
            while (it2.hasNext()) {
                ((C07590Bm) it2.next()).A03(viewGroup);
            }
            ArrayList arrayList = new ArrayList(list);
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                ((C07590Bm) it3.next()).A05 = false;
            }
            Iterator it4 = arrayList.iterator();
            while (it4.hasNext()) {
                ((C07590Bm) it4.next()).A03(viewGroup);
            }
        }
    }

    public final void A0B() {
        Object objPrevious;
        List list = this.A04;
        synchronized (list) {
            A03();
            ListIterator listIterator = list.listIterator(list.size());
            while (true) {
                objPrevious = null;
                if (!listIterator.hasPrevious()) {
                    break;
                }
                objPrevious = listIterator.previous();
                C07590Bm c07590Bm = (C07590Bm) objPrevious;
                C07600Bn c07600Bn = AbstractC07630Bq.A00;
                View view = c07590Bm.A00().mView;
                C24750yX.A0B(view);
                Integer numA01 = c07600Bn.A01(view);
                Integer num = c07590Bm.A00;
                Integer num2 = C0RG.A01;
                if (num == num2 && numA01 != num2) {
                    break;
                }
            }
            C07590Bm c07590Bm2 = (C07590Bm) objPrevious;
            this.A00 = c07590Bm2 != null ? c07590Bm2.A00().isPostponed() : false;
        }
    }

    public AbstractC07570Bk(ViewGroup viewGroup) {
        this.A03 = viewGroup;
    }

    public static final void A07(AbstractC07570Bk abstractC07570Bk, List list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            ((C07590Bm) list.get(i)).A02();
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AbstractC11850Vz.A05(((C07590Bm) it.next()).A0A, arrayList);
        }
        List listA0m = AbstractC12100Xa.A0m(AbstractC12100Xa.A0x(arrayList));
        int size2 = listA0m.size();
        for (int i2 = 0; i2 < size2; i2++) {
            C0WJ c0wj = (C0WJ) listA0m.get(i2);
            ViewGroup viewGroup = abstractC07570Bk.A03;
            if (!c0wj.A01) {
                c0wj.A04(viewGroup);
            }
            c0wj.A01 = true;
        }
    }

    public final Integer A08(C069408q c069408q) {
        int iIntValue;
        Fragment fragmentA04 = c069408q.A04();
        C07590Bm c07590BmA00 = A00(fragmentA04);
        Integer num = c07590BmA00 != null ? c07590BmA00.A01 : null;
        C07590Bm c07590BmA01 = A01(fragmentA04);
        return (num == null || (iIntValue = num.intValue()) == -1 || iIntValue == 0) ? c07590BmA01 != null ? c07590BmA01.A01 : null : num;
    }
}
