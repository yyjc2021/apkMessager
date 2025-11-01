package p000X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewPropertyAnimator;
import dalvik.annotation.optimization.NeverInline;
import java.util.AbstractCollection;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.1vt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public class C43621vt extends C4Hv {
    public static TimeInterpolator A0B;
    public ArrayList A0A = new ArrayList();
    public ArrayList A07 = new ArrayList();
    public ArrayList A09 = new ArrayList();
    public ArrayList A08 = new ArrayList();
    public ArrayList A01 = new ArrayList();
    public ArrayList A05 = new ArrayList();
    public ArrayList A03 = new ArrayList();
    public ArrayList A00 = new ArrayList();
    public ArrayList A04 = new ArrayList();
    public ArrayList A06 = new ArrayList();
    public ArrayList A02 = new ArrayList();

    private void A00(C44C c44c) {
        if (A0B == null) {
            A0B = new ValueAnimator().getInterpolator();
        }
        c44c.A0I.animate().setInterpolator(A0B);
        A0A(c44c);
    }

    private void A01(C44C c44c, List list) {
        int size = list.size();
        while (true) {
            size--;
            if (size < 0) {
                return;
            }
            C57263Sjv c57263Sjv = (C57263Sjv) list.get(size);
            if (A03(c57263Sjv, c44c) && c57263Sjv.A05 == null && c57263Sjv.A04 == null) {
                list.remove(c57263Sjv);
            }
        }
    }

    @NeverInline
    public static void A02(List list) {
        int size = list.size();
        while (true) {
            size--;
            if (size < 0) {
                return;
            } else {
                ((C44C) list.get(size)).A0I.animate().cancel();
            }
        }
    }

    private boolean A03(C57263Sjv c57263Sjv, C44C c44c) {
        if (c57263Sjv.A04 == c44c) {
            c57263Sjv.A04 = null;
        } else {
            if (c57263Sjv.A05 != c44c) {
                return false;
            }
            c57263Sjv.A05 = null;
        }
        View view = c44c.A0I;
        view.setAlpha(1.0f);
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
        A09(c44c);
        return true;
    }

    @Override // p000X.C4FK
    public void A07() {
        ArrayList arrayList = this.A09;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            C44C c44c = ((C110515Gc) arrayList.get(size)).A04;
            View view = c44c.A0I;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            A0P(c44c);
            arrayList.remove(size);
        }
        ArrayList arrayList2 = this.A0A;
        int size2 = arrayList2.size();
        while (true) {
            size2--;
            if (size2 < 0) {
                break;
            }
            A0Q((C44C) arrayList2.get(size2));
            arrayList2.remove(size2);
        }
        ArrayList arrayList3 = this.A07;
        int size3 = arrayList3.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            C44C c44c2 = (C44C) arrayList3.get(size3);
            c44c2.A0I.setAlpha(1.0f);
            A0O(c44c2);
            arrayList3.remove(size3);
        }
        ArrayList arrayList4 = this.A08;
        int size4 = arrayList4.size();
        while (true) {
            size4--;
            if (size4 < 0) {
                break;
            }
            C57263Sjv c57263Sjv = (C57263Sjv) arrayList4.get(size4);
            C44C c44c3 = c57263Sjv.A05;
            if (c44c3 != null) {
                A03(c57263Sjv, c44c3);
            }
            C44C c44c4 = c57263Sjv.A04;
            if (c44c4 != null) {
                A03(c57263Sjv, c44c4);
            }
        }
        arrayList4.clear();
        if (!A0B()) {
            return;
        }
        ArrayList arrayList5 = this.A05;
        int size5 = arrayList5.size();
        while (true) {
            size5--;
            if (size5 < 0) {
                break;
            }
            AbstractList abstractList = (AbstractList) arrayList5.get(size5);
            int size6 = abstractList.size();
            while (true) {
                size6--;
                if (size6 >= 0) {
                    C44C c44c5 = ((C110515Gc) abstractList.get(size6)).A04;
                    View view2 = c44c5.A0I;
                    view2.setTranslationY(0.0f);
                    view2.setTranslationX(0.0f);
                    A0P(c44c5);
                    abstractList.remove(size6);
                    if (abstractList.isEmpty()) {
                        arrayList5.remove(abstractList);
                    }
                }
            }
        }
        ArrayList arrayList6 = this.A01;
        int size7 = arrayList6.size();
        while (true) {
            size7--;
            if (size7 < 0) {
                break;
            }
            AbstractList abstractList2 = (AbstractList) arrayList6.get(size7);
            int size8 = abstractList2.size();
            while (true) {
                size8--;
                if (size8 >= 0) {
                    C44C c44c6 = (C44C) abstractList2.get(size8);
                    c44c6.A0I.setAlpha(1.0f);
                    A0O(c44c6);
                    abstractList2.remove(size8);
                    if (abstractList2.isEmpty()) {
                        arrayList6.remove(abstractList2);
                    }
                }
            }
        }
        ArrayList arrayList7 = this.A03;
        int size9 = arrayList7.size();
        while (true) {
            size9--;
            if (size9 < 0) {
                A02(this.A06);
                A02(this.A04);
                A02(this.A00);
                A02(this.A02);
                A06();
                return;
            }
            AbstractList abstractList3 = (AbstractList) arrayList7.get(size9);
            int size10 = abstractList3.size();
            while (true) {
                size10--;
                if (size10 >= 0) {
                    C57263Sjv c57263Sjv2 = (C57263Sjv) abstractList3.get(size10);
                    C44C c44c7 = c57263Sjv2.A05;
                    if (c44c7 != null) {
                        A03(c57263Sjv2, c44c7);
                    }
                    C44C c44c8 = c57263Sjv2.A04;
                    if (c44c8 != null) {
                        A03(c57263Sjv2, c44c8);
                    }
                    if (abstractList3.isEmpty()) {
                        arrayList7.remove(abstractList3);
                    }
                }
            }
        }
    }

    @Override // p000X.C4FK
    public void A08() {
        ArrayList arrayList = this.A0A;
        boolean zIsEmpty = arrayList.isEmpty();
        ArrayList arrayList2 = this.A09;
        boolean zIsEmpty2 = arrayList2.isEmpty();
        ArrayList arrayList3 = this.A08;
        boolean zIsEmpty3 = arrayList3.isEmpty();
        ArrayList arrayList4 = this.A07;
        boolean zIsEmpty4 = arrayList4.isEmpty();
        if (zIsEmpty && zIsEmpty2 && zIsEmpty4 && zIsEmpty3) {
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            final C44C c44c = (C44C) it.next();
            final View view = c44c.A0I;
            final ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
            this.A06.add(c44c);
            viewPropertyAnimatorAnimate.setDuration(super.A03).alpha(0.0f).setListener(new AnimatorListenerAdapter() { // from class: X.5Pt
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    viewPropertyAnimatorAnimate.setListener(null);
                    view.setAlpha(1.0f);
                    C43621vt c43621vt = this;
                    C44C c44c2 = c44c;
                    c43621vt.A0Q(c44c2);
                    c43621vt.A06.remove(c44c2);
                    if (c43621vt.A0B()) {
                        return;
                    }
                    c43621vt.A06();
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                    this.A0N(c44c);
                }
            }).start();
        }
        arrayList.clear();
        if (!zIsEmpty2) {
            final ArrayList arrayList5 = new ArrayList();
            arrayList5.addAll(arrayList2);
            this.A05.add(arrayList5);
            arrayList2.clear();
            Runnable runnable = new Runnable() { // from class: X.5Gd
                public static final String __redex_internal_original_name = "DefaultItemAnimator$1";

                @Override // java.lang.Runnable
                public void run() {
                    ArrayList arrayList6 = arrayList5;
                    Iterator it2 = arrayList6.iterator();
                    while (it2.hasNext()) {
                        C110515Gc c110515Gc = (C110515Gc) it2.next();
                        final C43621vt c43621vt = this.A00;
                        final C44C c44c2 = c110515Gc.A04;
                        int i = c110515Gc.A00;
                        int i2 = c110515Gc.A01;
                        int i3 = c110515Gc.A02;
                        int i4 = c110515Gc.A03;
                        final View view2 = c44c2.A0I;
                        final int i5 = i3 - i;
                        final int i6 = i4 - i2;
                        if (i5 != 0) {
                            view2.animate().translationX(0.0f);
                        }
                        if (i6 != 0) {
                            view2.animate().translationY(0.0f);
                        }
                        final ViewPropertyAnimator viewPropertyAnimatorAnimate2 = view2.animate();
                        c43621vt.A04.add(c44c2);
                        viewPropertyAnimatorAnimate2.setDuration(((C4FK) c43621vt).A02).setListener(new AnimatorListenerAdapter() { // from class: X.5Ge
                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public void onAnimationCancel(Animator animator) {
                                if (i5 != 0) {
                                    view2.setTranslationX(0.0f);
                                }
                                if (i6 != 0) {
                                    view2.setTranslationY(0.0f);
                                }
                            }

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public void onAnimationEnd(Animator animator) {
                                viewPropertyAnimatorAnimate2.setListener(null);
                                C43621vt c43621vt2 = c43621vt;
                                C44C c44c3 = c44c2;
                                c43621vt2.A0P(c44c3);
                                c43621vt2.A04.remove(c44c3);
                                if (c43621vt2.A0B()) {
                                    return;
                                }
                                c43621vt2.A06();
                            }

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public void onAnimationStart(Animator animator) {
                                c43621vt.A0L(c44c2);
                            }
                        }).start();
                    }
                    arrayList6.clear();
                    this.A00.A05.remove(arrayList6);
                }
            };
            if (zIsEmpty) {
                runnable.run();
            } else {
                ((C110515Gc) arrayList5.get(0)).A04.A0I.postOnAnimationDelayed(runnable, super.A03);
            }
        }
        if (!zIsEmpty3) {
            final ArrayList arrayListA0t = AnonymousClass001.A0t();
            arrayListA0t.addAll(arrayList3);
            this.A03.add(arrayListA0t);
            arrayList3.clear();
            Runnable runnable2 = new Runnable() { // from class: X.3XM
                public static final String __redex_internal_original_name = "DefaultItemAnimator$2";

                @Override // java.lang.Runnable
                public void run() {
                    ArrayList arrayList6 = arrayListA0t;
                    Iterator it2 = arrayList6.iterator();
                    while (it2.hasNext()) {
                        C57263Sjv c57263Sjv = (C57263Sjv) it2.next();
                        C43621vt c43621vt = this.A00;
                        C44C c44c2 = c57263Sjv.A05;
                        View view2 = c44c2 == null ? null : c44c2.A0I;
                        C44C c44c3 = c57263Sjv.A04;
                        View view3 = c44c3 != null ? c44c3.A0I : null;
                        if (view2 != null) {
                            ViewPropertyAnimator duration = view2.animate().setDuration(((C4FK) c43621vt).A01);
                            c43621vt.A02.add(c57263Sjv.A05);
                            duration.translationX(c57263Sjv.A02 - c57263Sjv.A00);
                            duration.translationY(c57263Sjv.A03 - c57263Sjv.A01);
                            duration.alpha(0.0f).setListener(new S2M(view2, duration, c57263Sjv, c43621vt, 0)).start();
                        }
                        if (view3 != null) {
                            ViewPropertyAnimator viewPropertyAnimatorAnimate2 = view3.animate();
                            c43621vt.A02.add(c57263Sjv.A04);
                            viewPropertyAnimatorAnimate2.translationX(0.0f).translationY(0.0f).setDuration(((C4FK) c43621vt).A01).alpha(1.0f).setListener(new S2M(view3, viewPropertyAnimatorAnimate2, c57263Sjv, c43621vt, 1)).start();
                        }
                    }
                    arrayList6.clear();
                    this.A00.A03.remove(arrayList6);
                }
            };
            if (zIsEmpty) {
                runnable2.run();
            } else {
                ((C57263Sjv) arrayListA0t.get(0)).A05.A0I.postOnAnimationDelayed(runnable2, super.A03);
            }
        }
        if (zIsEmpty4) {
            return;
        }
        final ArrayList arrayList6 = new ArrayList();
        arrayList6.addAll(arrayList4);
        this.A01.add(arrayList6);
        arrayList4.clear();
        Runnable runnable3 = new Runnable() { // from class: X.5Gf
            public static final String __redex_internal_original_name = "DefaultItemAnimator$3";

            @Override // java.lang.Runnable
            public void run() {
                ArrayList arrayList7 = arrayList6;
                Iterator it2 = arrayList7.iterator();
                while (it2.hasNext()) {
                    C44C c44c2 = (C44C) it2.next();
                    C43621vt c43621vt = this.A00;
                    View view2 = c44c2.A0I;
                    ViewPropertyAnimator viewPropertyAnimatorAnimate2 = view2.animate();
                    c43621vt.A00.add(c44c2);
                    viewPropertyAnimatorAnimate2.alpha(1.0f).setDuration(c43621vt.A05()).setListener(new S0N(view2, viewPropertyAnimatorAnimate2, c43621vt, c44c2)).start();
                }
                arrayList7.clear();
                this.A00.A01.remove(arrayList7);
            }
        };
        if (zIsEmpty && zIsEmpty2 && zIsEmpty3) {
            runnable3.run();
        } else {
            ((C44C) arrayList6.get(0)).A0I.postOnAnimationDelayed(runnable3, (!zIsEmpty ? super.A03 : 0L) + Math.max(!zIsEmpty2 ? super.A02 : 0L, zIsEmpty3 ? 0L : super.A01));
        }
    }

    @Override // p000X.C4FK
    public void A0A(C44C c44c) {
        View view = c44c.A0I;
        view.animate().cancel();
        ArrayList arrayList = this.A09;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            if (((C110515Gc) arrayList.get(size)).A04 == c44c) {
                view.setTranslationY(0.0f);
                view.setTranslationX(0.0f);
                A0P(c44c);
                arrayList.remove(size);
            }
        }
        A01(c44c, this.A08);
        if (this.A0A.remove(c44c)) {
            view.setAlpha(1.0f);
            A0Q(c44c);
        }
        if (this.A07.remove(c44c)) {
            view.setAlpha(1.0f);
            A0O(c44c);
        }
        ArrayList arrayList2 = this.A03;
        int size2 = arrayList2.size();
        while (true) {
            size2--;
            if (size2 < 0) {
                break;
            }
            ArrayList arrayList3 = (ArrayList) arrayList2.get(size2);
            A01(c44c, arrayList3);
            if (arrayList3.isEmpty()) {
                arrayList2.remove(size2);
            }
        }
        ArrayList arrayList4 = this.A05;
        int size3 = arrayList4.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            AbstractList abstractList = (AbstractList) arrayList4.get(size3);
            int size4 = abstractList.size();
            while (true) {
                size4--;
                if (size4 < 0) {
                    break;
                }
                if (((C110515Gc) abstractList.get(size4)).A04 == c44c) {
                    view.setTranslationY(0.0f);
                    view.setTranslationX(0.0f);
                    A0P(c44c);
                    abstractList.remove(size4);
                    if (abstractList.isEmpty()) {
                        arrayList4.remove(size3);
                    }
                }
            }
        }
        ArrayList arrayList5 = this.A01;
        int size5 = arrayList5.size();
        while (true) {
            size5--;
            if (size5 < 0) {
                break;
            }
            AbstractCollection abstractCollection = (AbstractCollection) arrayList5.get(size5);
            if (abstractCollection.remove(c44c)) {
                view.setAlpha(1.0f);
                A0O(c44c);
                if (abstractCollection.isEmpty()) {
                    arrayList5.remove(size5);
                }
            }
        }
        this.A06.remove(c44c);
        this.A00.remove(c44c);
        this.A02.remove(c44c);
        this.A04.remove(c44c);
        if (A0B()) {
            return;
        }
        A06();
    }

    @Override // p000X.C4FK
    public boolean A0B() {
        return (this.A07.isEmpty() && this.A08.isEmpty() && this.A09.isEmpty() && this.A0A.isEmpty() && this.A04.isEmpty() && this.A06.isEmpty() && this.A00.isEmpty() && this.A02.isEmpty() && this.A05.isEmpty() && this.A01.isEmpty() && this.A03.isEmpty()) ? false : true;
    }

    @Override // p000X.C4FK
    public boolean A0H(C44C c44c, List list) {
        return !list.isEmpty() || A0G(c44c);
    }

    @Override // p000X.C4Hv
    public boolean A0R(C44C c44c) {
        A00(c44c);
        c44c.A0I.setAlpha(0.0f);
        this.A07.add(c44c);
        return true;
    }

    @Override // p000X.C4Hv
    public boolean A0S(C44C c44c) {
        A00(c44c);
        this.A0A.add(c44c);
        return true;
    }

    @Override // p000X.C4Hv
    public boolean A0T(C44C c44c, int i, int i2, int i3, int i4) {
        View view = c44c.A0I;
        int translationX = i + ((int) view.getTranslationX());
        int translationY = i2 + ((int) view.getTranslationY());
        A00(c44c);
        int i5 = i4 - translationY;
        if (i3 - translationX != 0) {
            view.setTranslationX(-r0);
            if (i5 != 0) {
            }
            ArrayList arrayList = this.A09;
            C110515Gc c110515Gc = new C110515Gc();
            c110515Gc.A04 = c44c;
            c110515Gc.A00 = translationX;
            c110515Gc.A01 = translationY;
            c110515Gc.A02 = i3;
            c110515Gc.A03 = i4;
            arrayList.add(c110515Gc);
            return true;
        }
        if (i5 == 0) {
            A0P(c44c);
            return false;
        }
        view.setTranslationY(-i5);
        ArrayList arrayList2 = this.A09;
        C110515Gc c110515Gc2 = new C110515Gc();
        c110515Gc2.A04 = c44c;
        c110515Gc2.A00 = translationX;
        c110515Gc2.A01 = translationY;
        c110515Gc2.A02 = i3;
        c110515Gc2.A03 = i4;
        arrayList2.add(c110515Gc2);
        return true;
    }

    @Override // p000X.C4Hv
    public boolean A0U(C44C c44c, C44C c44c2, int i, int i2, int i3, int i4) {
        if (c44c == c44c2) {
            return A0T(c44c, i, i2, i3, i4);
        }
        View view = c44c.A0I;
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        float alpha = view.getAlpha();
        A00(c44c);
        view.setTranslationX(translationX);
        view.setTranslationY(translationY);
        view.setAlpha(alpha);
        A00(c44c2);
        View view2 = c44c2.A0I;
        view2.setTranslationX(-((int) ((i3 - i) - translationX)));
        view2.setTranslationY(-((int) ((i4 - i2) - translationY)));
        view2.setAlpha(0.0f);
        ArrayList arrayList = this.A08;
        C57263Sjv c57263Sjv = new C57263Sjv();
        c57263Sjv.A05 = c44c;
        c57263Sjv.A04 = c44c2;
        c57263Sjv.A00 = i;
        c57263Sjv.A01 = i2;
        c57263Sjv.A02 = i3;
        c57263Sjv.A03 = i4;
        arrayList.add(c57263Sjv);
        return true;
    }
}
