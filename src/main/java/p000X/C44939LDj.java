package p000X;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.LDj, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C44939LDj extends FrameLayout {
    public static final Interpolator A08 = new PathInterpolator(0.17f, 0.17f, 0.0f, 1.0f);
    public LDX A00;
    public boolean A01;
    public final ObjectAnimator A02;
    public final ObjectAnimator A03;
    public final ObjectAnimator A04;
    public final ObjectAnimator A05;
    public final Animator.AnimatorListener A06;
    public final List A07;

    public C44939LDj(Context context) {
        super(context);
        LE6 le6 = new LE6(this, 0);
        this.A06 = le6;
        ObjectAnimator objectAnimator = new ObjectAnimator();
        Interpolator interpolator = A08;
        objectAnimator.setInterpolator(interpolator);
        objectAnimator.addListener(le6);
        this.A04 = objectAnimator;
        ObjectAnimator objectAnimator2 = new ObjectAnimator();
        objectAnimator2.setInterpolator(interpolator);
        this.A05 = objectAnimator2;
        ObjectAnimator objectAnimator3 = new ObjectAnimator();
        objectAnimator3.setInterpolator(interpolator);
        objectAnimator3.addListener(le6);
        this.A02 = objectAnimator3;
        ObjectAnimator objectAnimator4 = new ObjectAnimator();
        objectAnimator4.setInterpolator(interpolator);
        this.A03 = objectAnimator4;
        this.A07 = AnonymousClass001.A0t();
    }

    private final void A00(long j, long j2) {
        this.A04.setDuration(j);
        this.A05.setDuration(j2);
        this.A02.setDuration(j);
        this.A03.setDuration(j2);
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00ef  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A01(View view, EnumC36980HgU enumC36980HgU, C44939LDj c44939LDj, boolean z, boolean z2) {
        ObjectAnimator objectAnimator;
        ObjectAnimator objectAnimator2;
        ObjectAnimator objectAnimator3;
        float[] fArr;
        int iOrdinal = enumC36980HgU.ordinal();
        if (iOrdinal != 2) {
            if (iOrdinal == 1) {
                c44939LDj.A00(250L, 250L);
                ObjectAnimator objectAnimator4 = c44939LDj.A04;
                Property property = View.ALPHA;
                objectAnimator4.setProperty(property);
                objectAnimator4.setFloatValues(0.0f, 1.0f);
                ObjectAnimator objectAnimator5 = c44939LDj.A05;
                objectAnimator5.setProperty(property);
                objectAnimator5.setFloatValues(1.0f, 0.0f);
                ObjectAnimator objectAnimator6 = c44939LDj.A02;
                objectAnimator6.setProperty(property);
                objectAnimator6.setFloatValues(0.0f, 1.0f);
                objectAnimator3 = c44939LDj.A03;
                objectAnimator3.setProperty(property);
                fArr = new float[]{1.0f, 0.0f};
            } else {
                if (iOrdinal != 0) {
                    throw C18N.A16();
                }
                c44939LDj.A00(280L, 200L);
                Context contextA0B = AbstractC93734aB.A0B(c44939LDj);
                if ((contextA0B.getApplicationInfo().flags & 4194304) != 0) {
                    boolean z3 = 1 == AbstractC165617oR.A0A(contextA0B).getLayoutDirection();
                    ObjectAnimator objectAnimator7 = c44939LDj.A04;
                    Property property2 = View.TRANSLATION_X;
                    objectAnimator7.setProperty(property2);
                    float[] fArr2 = new float[2];
                    int width = c44939LDj.getWidth();
                    if (z3) {
                        width = -width;
                    }
                    fArr2[0] = width;
                    fArr2[1] = 0.0f;
                    objectAnimator7.setFloatValues(fArr2);
                    ObjectAnimator objectAnimator8 = c44939LDj.A05;
                    objectAnimator8.setProperty(property2);
                    float[] fArr3 = new float[2];
                    fArr3[0] = 0.0f;
                    int width2 = c44939LDj.getWidth();
                    if (!z3) {
                        width2 = -width2;
                    }
                    fArr3[1] = width2;
                    objectAnimator8.setFloatValues(fArr3);
                    ObjectAnimator objectAnimator9 = c44939LDj.A02;
                    objectAnimator9.setProperty(property2);
                    float[] fArr4 = new float[2];
                    int width3 = c44939LDj.getWidth();
                    if (!z3) {
                        width3 = -width3;
                    }
                    fArr4[0] = width3;
                    fArr4[1] = 0.0f;
                    objectAnimator9.setFloatValues(fArr4);
                    objectAnimator3 = c44939LDj.A03;
                    objectAnimator3.setProperty(property2);
                    fArr = new float[2];
                    fArr[0] = 0.0f;
                    int width4 = c44939LDj.getWidth();
                    if (z3) {
                        width4 = -width4;
                    }
                    fArr[1] = width4;
                }
            }
            objectAnimator3.setFloatValues(fArr);
        } else {
            c44939LDj.A00(0L, 0L);
        }
        ViewParent parent = view.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(view);
        }
        c44939LDj.addView(view, new ViewGroup.LayoutParams(-1, c44939LDj.A01 ? -2 : -1));
        int childCount = c44939LDj.getChildCount();
        ObjectAnimator objectAnimator10 = null;
        if (enumC36980HgU == EnumC36980HgU.A04) {
            objectAnimator = null;
        } else if (z) {
            objectAnimator = c44939LDj.A04;
            objectAnimator10 = c44939LDj.A05;
        } else {
            objectAnimator = c44939LDj.A02;
            objectAnimator10 = c44939LDj.A03;
        }
        for (int i = 0; i < childCount; i++) {
            View childAt = c44939LDj.getChildAt(i);
            if (childAt == view) {
                childAt.setVisibility(0);
                if (childCount > 1 && objectAnimator != null) {
                    objectAnimator2 = objectAnimator;
                    if (objectAnimator2.isStarted()) {
                        objectAnimator2.cancel();
                    }
                    objectAnimator2.setTarget(childAt);
                    C0ID.A00(objectAnimator2);
                }
            } else if (childAt.getVisibility() == 0) {
                if (objectAnimator10 != null) {
                    objectAnimator2 = objectAnimator10;
                    if (objectAnimator2.isStarted()) {
                    }
                    objectAnimator2.setTarget(childAt);
                    C0ID.A00(objectAnimator2);
                } else {
                    c44939LDj.A07.add(childAt);
                }
            }
        }
        if (z2) {
            c44939LDj.A03();
        }
    }

    public static final void A02(View view, C44939LDj c44939LDj) {
        LDX ldx = c44939LDj.A00;
        if (ldx != null) {
            C24750yX.A0G(view, 0);
            Iterator it = ldx.A0O.iterator();
            C24750yX.A0C(it);
            while (it.hasNext()) {
                C44937LDf c44937LDf = (C44937LDf) it.next();
                if (c44937LDf.A00 == view) {
                    c44937LDf.A03.ANz();
                    c44937LDf.A00 = null;
                }
            }
            Iterator it2 = ldx.A0P.iterator();
            while (it2.hasNext()) {
                C44937LDf c44937LDf2 = (C44937LDf) it2.next();
                if (c44937LDf2.A00 == view) {
                    it2.remove();
                    InterfaceC50568OZd interfaceC50568OZd = c44937LDf2.A03;
                    interfaceC50568OZd.ANz();
                    c44937LDf2.A00 = null;
                    interfaceC50568OZd.destroy();
                }
            }
        }
        c44939LDj.removeView(view);
    }

    public final void A03() {
        List list = this.A07;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            A02((View) it.next(), this);
        }
        list.clear();
    }
}
