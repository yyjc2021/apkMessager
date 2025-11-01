package p000X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewPropertyAnimator;
import com.facebook.rtc.views.omnigrid.OmniGridLayoutManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.8HA, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8HA extends C4FK {
    public final TimeInterpolator A00;
    public final OmniGridLayoutManager A02;
    public final List A03 = new ArrayList();
    public final List A01 = new ArrayList();

    public C8HA(OmniGridLayoutManager omniGridLayoutManager) {
        this.A02 = omniGridLayoutManager;
        TimeInterpolator interpolator = new ValueAnimator().getInterpolator();
        C24750yX.A0C(interpolator);
        this.A00 = interpolator;
    }

    public static final C98V A00(C189998xD c189998xD, int i, int i2, boolean z) {
        float f;
        float f2;
        C51033Oir c51033Oir = c189998xD.A02;
        int iIntValue = c189998xD.A03.intValue();
        Float fValueOf = Float.valueOf(0.0f);
        switch (iIntValue) {
            case 0:
                return null;
            case 1:
                f2 = -(c51033Oir.A03 + c51033Oir.A00);
                return new C98V(null, null, Float.valueOf(f2), null, null, null, !z, z);
            case 2:
                f = -(c51033Oir.A02 + c51033Oir.A01);
                return new C98V(null, Float.valueOf(f), null, null, null, null, !z, z);
            case 3:
                int i3 = c51033Oir.A00;
                f2 = (i3 - c51033Oir.A03) + ((i2 - i3) * 2.0f);
                return new C98V(null, null, Float.valueOf(f2), null, null, null, !z, z);
            case 4:
                int i4 = c51033Oir.A02;
                f = (i4 - c51033Oir.A01) + ((i - i4) * 2.0f);
                return new C98V(null, Float.valueOf(f), null, null, null, null, !z, z);
            case 5:
                return new C98V(null, null, null, fValueOf, fValueOf, null, !z, z);
            case 6:
                return new C98V(null, null, null, null, null, fValueOf, !z, z);
            default:
                throw C18N.A16();
        }
    }

    public static final C189998xD A01(List list, long j) {
        Object next;
        C02M.A05("findOutputItem", -589794435);
        try {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (((C189998xD) next).A01 == j) {
                    break;
                }
            }
            C189998xD c189998xD = (C189998xD) next;
            C02M.A00(2032410821);
            return c189998xD;
        } catch (Throwable th) {
            C02M.A00(654576426);
            throw th;
        }
    }

    private final void A02(C1928698a c1928698a) {
        AbstractC1928497y abstractC1928497y;
        C98V c98v = c1928698a.A03;
        C44C c44c = c1928698a.A02;
        View view = c44c.A0I;
        C24750yX.A0B(view);
        if (c98v.A06) {
            view.setElevation(0.0f);
        }
        C98V.A00(view, c98v, true);
        if ((c44c instanceof AbstractC1928497y) && (abstractC1928497y = (AbstractC1928497y) c44c) != null) {
            abstractC1928497y.A0B(C0RG.A01);
        }
        A09(c44c);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00df  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final boolean A03(C44C c44c, boolean z) {
        C51033Oir c51033Oir;
        int i;
        long jA05;
        long jMax;
        AbstractC1928497y abstractC1928497y;
        int i2;
        int i3;
        int i4;
        OmniGridLayoutManager omniGridLayoutManager = this.A02;
        long j = c44c.A07;
        C02M.A05("OmniGridLayoutManager.gridItemAnimationFor", -79429704);
        try {
            C189998xD c189998xDA01 = A01(omniGridLayoutManager.A07.A09, j);
            C189998xD c189998xDA012 = A01(omniGridLayoutManager.A08.A09, j);
            C03R c03r = (C03R) omniGridLayoutManager.A0B.get(Long.valueOf(j));
            C98V c98vA00 = null;
            if (c03r != null) {
                C51033Oir c51033Oir2 = (C51033Oir) c03r.first;
                C24750yX.A0G(c51033Oir2, 0);
                C51033Oir c51033OirA1q = omniGridLayoutManager.A1q();
                int i5 = c51033Oir2.A01;
                int i6 = i5 + c51033OirA1q.A01;
                int i7 = c51033Oir2.A03;
                int i8 = i7 + c51033OirA1q.A03;
                c51033Oir = new C51033Oir(i6, i8, (c51033Oir2.A02 - i5) + i6, (c51033Oir2.A00 - i7) + i8);
            } else {
                c51033Oir = c189998xDA012 != null ? c189998xDA012.A02 : null;
            }
            if (c189998xDA01 != null) {
                if (c51033Oir != null) {
                    C51033Oir c51033Oir3 = c189998xDA01.A02;
                    int i9 = omniGridLayoutManager.A00 - omniGridLayoutManager.A02;
                    int i10 = omniGridLayoutManager.A01 - omniGridLayoutManager.A03;
                    C51033Oir c51033Oir4 = c51033Oir;
                    if (z) {
                        c51033Oir4 = c51033Oir3;
                        c51033Oir3 = c51033Oir;
                    }
                    int i11 = c51033Oir3.A02 - c51033Oir3.A01;
                    if (i11 > 0 && (i4 = (i2 = c51033Oir3.A00) - (i3 = c51033Oir3.A03)) > 0) {
                        int i12 = c51033Oir4.A01;
                        int i13 = c51033Oir4.A02;
                        float f = (((i12 + i13) >> 1) - ((r2 + r14) >> 1)) + i9;
                        int i14 = c51033Oir4.A03;
                        int i15 = c51033Oir4.A00;
                        float f2 = (((i14 + i15) >> 1) - ((i3 + i2) >> 1)) + i10;
                        float f3 = (i13 - i12) / i11;
                        float f4 = (i15 - i14) / i4;
                        if (f != 0.0f || f2 != 0.0f || f3 != 1.0f || f4 != 1.0f) {
                            if (c03r != null || f3 == f4) {
                                c98vA00 = new C98V(c03r != null ? (C186298pl) c03r.second : null, f == 0.0f ? null : Float.valueOf(f), f2 == 0.0f ? null : Float.valueOf(f2), f3 == 1.0f ? null : Float.valueOf(f3), f4 == 1.0f ? null : Float.valueOf(f4), null, true, !z);
                            } else if (f4 != 0.0f) {
                                double d = f3 / f4;
                                if (0.618d <= d && d <= 1.618d) {
                                }
                            }
                        }
                    }
                    i = -33136591;
                } else {
                    C8H8 c8h8 = omniGridLayoutManager.A07;
                    c98vA00 = A00(c189998xDA01, c8h8.A03, c8h8.A02, true);
                    i = 1205819913;
                }
            } else if (c189998xDA012 != null) {
                C8H8 c8h82 = omniGridLayoutManager.A08;
                c98vA00 = A00(c189998xDA012, c8h82.A03, c8h82.A02, false);
                i = -372321722;
            } else {
                i = 1396555322;
            }
            C02M.A00(i);
            if (c98vA00 == null) {
                A09(c44c);
                return false;
            }
            View view = c44c.A0I;
            view.animate().setInterpolator(this.A00);
            A0A(c44c);
            boolean z2 = c98vA00.A06;
            if (z2) {
                view.setElevation(1.0f);
            }
            C98V.A00(view, c98vA00, !z2);
            if ((c44c instanceof AbstractC1928497y) && (abstractC1928497y = (AbstractC1928497y) c44c) != null) {
                Integer num = C0RG.A01;
                abstractC1928497y.A0C(num, num, -1, -1);
            }
            C03R c03r2 = new C03R(Boolean.valueOf(c98vA00.A07), Boolean.valueOf(z2));
            if (c03r2.equals(new C03R(false, true))) {
                jA05 = A05();
                jMax = Math.max(0L, jA05 - super.A03);
            } else {
                if (c03r2.equals(new C03R(true, false))) {
                    jA05 = super.A03;
                } else {
                    if (!c03r2.equals(new C03R(true, true))) {
                        throw AnonymousClass002.A05(c98vA00, "Invalid ", AnonymousClass001.A0k());
                    }
                    jA05 = super.A02;
                }
                jMax = 0;
            }
            this.A03.add(new C1928698a(c44c, c98vA00, jA05, jMax));
            return true;
        } catch (Throwable th) {
            C02M.A00(7215815);
            throw th;
        }
    }

    @Override // p000X.C4FK
    public void A07() {
        List list = this.A03;
        Iterator it = AbstractC12100Xa.A0m(list).iterator();
        while (it.hasNext()) {
            A02((C1928698a) it.next());
        }
        list.clear();
        List list2 = this.A01;
        Iterator it2 = AbstractC12100Xa.A0m(list2).iterator();
        while (it2.hasNext()) {
            ((C1928698a) it2.next()).A02.A0I.animate().cancel();
        }
        list2.clear();
        A06();
    }

    @Override // p000X.C4FK
    public void A08() {
        List<C1928698a> list = this.A03;
        for (final C1928698a c1928698a : list) {
            final C44C c44c = c1928698a.A02;
            final C98V c98v = c1928698a.A03;
            View view = c44c.A0I;
            C24750yX.A0B(view);
            final ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
            this.A01.add(c1928698a);
            C186298pl c186298pl = c98v.A00;
            if (c186298pl != null) {
                viewPropertyAnimatorAnimate.setDuration(c186298pl.A00);
                viewPropertyAnimatorAnimate.setStartDelay(0L);
                TimeInterpolator timeInterpolator = (TimeInterpolator) c186298pl.A01;
                if (timeInterpolator != null) {
                    viewPropertyAnimatorAnimate.setInterpolator(timeInterpolator);
                }
            } else {
                viewPropertyAnimatorAnimate.setDuration(c1928698a.A01);
                viewPropertyAnimatorAnimate.setStartDelay(c1928698a.A00);
            }
            boolean z = c98v.A06;
            Float f = c98v.A04;
            if (f != null) {
                float fFloatValue = f.floatValue();
                if (z) {
                    fFloatValue = 0.0f;
                }
                viewPropertyAnimatorAnimate.translationX(fFloatValue);
            }
            Float f2 = c98v.A05;
            if (f2 != null) {
                viewPropertyAnimatorAnimate.translationY(z ? 0.0f : f2.floatValue());
            }
            Float f3 = c98v.A02;
            if (f3 != null) {
                float fFloatValue2 = f3.floatValue();
                if (z) {
                    fFloatValue2 = 1.0f;
                }
                viewPropertyAnimatorAnimate.scaleX(fFloatValue2);
            }
            Float f4 = c98v.A03;
            if (f4 != null) {
                float fFloatValue3 = f4.floatValue();
                if (z) {
                    fFloatValue3 = 1.0f;
                }
                viewPropertyAnimatorAnimate.scaleY(fFloatValue3);
            }
            Float f5 = c98v.A01;
            if (f5 != null) {
                viewPropertyAnimatorAnimate.alpha(z ? 1.0f : f5.floatValue());
            }
            viewPropertyAnimatorAnimate.setListener(new AnimatorListenerAdapter() { // from class: X.99L
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animator) {
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    AbstractC1928497y abstractC1928497y;
                    C44C c44c2 = c44c;
                    viewPropertyAnimatorAnimate.setListener(null);
                    C98V c98v2 = c98v;
                    View view2 = c44c2.A0I;
                    C24750yX.A0B(view2);
                    if (c98v2.A06) {
                        view2.setElevation(0.0f);
                    }
                    C98V.A00(view2, c98v2, true);
                    if ((c44c2 instanceof AbstractC1928497y) && (abstractC1928497y = (AbstractC1928497y) c44c2) != null) {
                        abstractC1928497y.A0B(C0RG.A01);
                    }
                    C8HA c8ha = this;
                    c8ha.A09(c44c2);
                    c8ha.A01.remove(c1928698a);
                    if (c8ha.A0B()) {
                        return;
                    }
                    c8ha.A06();
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                }
            }).start();
        }
        list.clear();
    }

    @Override // p000X.C4FK
    public void A0A(C44C c44c) {
        c44c.A0I.animate().cancel();
        List list = this.A03;
        for (C1928698a c1928698a : AbstractC12100Xa.A0m(list)) {
            if (c44c.equals(c1928698a.A02)) {
                A02(c1928698a);
                list.remove(c1928698a);
            }
        }
        if (A0B()) {
            return;
        }
        A06();
    }

    @Override // p000X.C4FK
    public boolean A0B() {
        return (this.A03.isEmpty() || this.A01.isEmpty()) ? false : true;
    }

    @Override // p000X.C4FK
    public boolean A0C(C110505Gb c110505Gb, C110505Gb c110505Gb2, C44C c44c) {
        return A03(c44c, false);
    }

    @Override // p000X.C4FK
    public boolean A0D(C110505Gb c110505Gb, C110505Gb c110505Gb2, C44C c44c) {
        return A03(c44c, true);
    }

    @Override // p000X.C4FK
    public boolean A0E(C110505Gb c110505Gb, C110505Gb c110505Gb2, C44C c44c) {
        return A03(c44c, false);
    }

    @Override // p000X.C4FK
    public boolean A0F(C110505Gb c110505Gb, C110505Gb c110505Gb2, C44C c44c, C44C c44c2) {
        return A03(c44c, false);
    }

    @Override // p000X.C4FK
    public boolean A0G(C44C c44c) {
        return true;
    }
}
