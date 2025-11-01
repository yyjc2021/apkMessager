package com.google.android.material.tabs;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import androidx.viewpager.widget.ViewPager;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$style.C01942;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p000X.AbstractC1072351x;
import p000X.AbstractC10760Rg;
import p000X.AbstractC125985wO;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36436HSr;
import p000X.AbstractC36438HSt;
import p000X.AbstractC41119JcU;
import p000X.AbstractC41822JoF;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.AnonymousClass065;
import p000X.C0DX;
import p000X.C0ID;
import p000X.C0KE;
import p000X.C0X5;
import p000X.C125895wF;
import p000X.C36458HTw;
import p000X.C36516HWt;
import p000X.C37044Hhd;
import p000X.C37327Hne;
import p000X.C37328Hnn;
import p000X.C39320Imu;
import p000X.C41121JcW;
import p000X.C42067Jus;
import p000X.C42716KIo;
import p000X.C5Z1;
import p000X.C5Z3;
import p000X.C5Z4;
import p000X.InterfaceC09790Ms;
import p000X.InterfaceC44154Kry;
import p000X.JK0;
import p000X.JT0;
import p000X.K31;
import p000X.K32;
import redex.C$StoreFenceHelper;

@ViewPager.DecorView
/* loaded from: classes8.dex */
public class TabLayout extends HorizontalScrollView {
    public static final InterfaceC09790Ms A0d = new AnonymousClass065(16);
    public float A00;
    public float A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public int A08;
    public int A09;
    public int A0A;
    public int A0B;
    public int A0C;
    public int A0D;
    public ValueAnimator A0E;
    public ColorStateList A0F;
    public ColorStateList A0G;
    public ColorStateList A0H;
    public Drawable A0I;
    public ViewPager A0J;
    public C41121JcW A0K;
    public JT0 A0L;
    public boolean A0M;
    public boolean A0N;
    public boolean A0O;
    public DataSetObserver A0P;
    public C0X5 A0Q;
    public K31 A0R;
    public InterfaceC44154Kry A0S;
    public K32 A0T;
    public boolean A0U;
    public final int A0V;
    public final int A0W;
    public final int A0X;
    public final InterfaceC09790Ms A0Y;
    public final C37328Hnn A0Z;
    public final ArrayList A0a;
    public final ArrayList A0b;
    public final int A0c;

    /* JADX WARN: Code restructure failed: missing block: B:102:0x020e, code lost:
    
        if (r0 != 2) goto L92;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public TabLayout(Context context, AttributeSet attributeSet, int i) throws Resources.NotFoundException {
        C41121JcW c41121JcW;
        int i2;
        C37328Hnn c37328Hnn;
        super(C5Z1.A00(context, attributeSet, i, R.style._name_removed__res_0x7f150006), attributeSet, i);
        this.A0b = AnonymousClass001.A0t();
        this.A0I = AbstractC36435HSq.A0c();
        this.A0C = 0;
        this.A07 = Integer.MAX_VALUE;
        this.A0a = AnonymousClass001.A0t();
        this.A0Y = new C0KE(12);
        Context context2 = getContext();
        setHorizontalScrollBarEnabled(false);
        C37328Hnn c37328Hnn2 = new C37328Hnn(context2, this);
        this.A0Z = c37328Hnn2;
        super.addView(c37328Hnn2, 0, new FrameLayout.LayoutParams(-2, -1));
        TypedArray typedArrayA00 = C5Z4.A00(context2, attributeSet, C5Z3.A0M, new int[]{23}, i, R.style._name_removed__res_0x7f150006);
        if (getBackground() instanceof ColorDrawable) {
            ColorDrawable colorDrawable = (ColorDrawable) getBackground();
            C125895wF c125895wF = new C125895wF();
            c125895wF.A0A(ColorStateList.valueOf(colorDrawable.getColor()));
            c125895wF.A09(context2);
            c125895wF.A08(getElevation());
            setBackground(c125895wF);
        }
        Drawable drawableA01 = AbstractC41822JoF.A01(context2, typedArrayA00, 5);
        if (this.A0I != drawableA01) {
            this.A0I = drawableA01 == null ? AbstractC36435HSq.A0c() : drawableA01;
        }
        this.A0C = typedArrayA00.getColor(8, 0);
        int dimensionPixelSize = typedArrayA00.getDimensionPixelSize(11, -1);
        TabLayout tabLayout = c37328Hnn2.A03;
        Rect bounds = tabLayout.A0I.getBounds();
        tabLayout.A0I.setBounds(bounds.left, 0, bounds.right, dimensionPixelSize);
        c37328Hnn2.requestLayout();
        int i3 = typedArrayA00.getInt(10, 0);
        if (this.A06 != i3) {
            this.A06 = i3;
            this.A0Z.postInvalidateOnAnimation();
        }
        this.A0N = typedArrayA00.getBoolean(9, true);
        this.A0Z.postInvalidateOnAnimation();
        int i4 = typedArrayA00.getInt(7, 0);
        if (i4 == 0) {
            c41121JcW = new C41121JcW();
        } else {
            if (i4 != 1) {
                throw AnonymousClass001.A0L(AbstractC10760Rg.A0D(i4, " is not a valid TabIndicatorAnimationMode"));
            }
            c41121JcW = new C39320Imu();
        }
        this.A0K = c41121JcW;
        int dimensionPixelSize2 = typedArrayA00.getDimensionPixelSize(16, 0);
        this.A08 = dimensionPixelSize2;
        this.A09 = dimensionPixelSize2;
        this.A0B = dimensionPixelSize2;
        this.A0A = dimensionPixelSize2;
        this.A0A = typedArrayA00.getDimensionPixelSize(19, dimensionPixelSize2);
        this.A0B = typedArrayA00.getDimensionPixelSize(20, this.A0B);
        this.A09 = typedArrayA00.getDimensionPixelSize(18, this.A09);
        this.A08 = typedArrayA00.getDimensionPixelSize(17, this.A08);
        int resourceId = typedArrayA00.getResourceId(23, C01942._name_removed__res_0x7f1f03ac);
        this.A0D = resourceId;
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(resourceId, AbstractC1072351x.A0N);
        try {
            this.A01 = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
            this.A0H = AbstractC41822JoF.A00(context2, typedArrayObtainStyledAttributes, 3);
            typedArrayObtainStyledAttributes.recycle();
            if (typedArrayA00.hasValue(24)) {
                this.A0H = AbstractC41822JoF.A00(context2, typedArrayA00, 24);
            }
            if (typedArrayA00.hasValue(22)) {
                this.A0H = AbstractC36438HSt.A0O(new int[][]{View.SELECTED_STATE_SET, View.EMPTY_STATE_SET}, typedArrayA00.getColor(22, 0), this.A0H.getDefaultColor());
            }
            this.A0F = AbstractC41822JoF.A00(context2, typedArrayA00, 3);
            typedArrayA00.getInt(4, -1);
            this.A0G = AbstractC41822JoF.A00(context2, typedArrayA00, 21);
            this.A05 = typedArrayA00.getInt(6, MapboxConstants.ANIMATION_DURATION);
            this.A0V = typedArrayA00.getDimensionPixelSize(14, -1);
            this.A0c = typedArrayA00.getDimensionPixelSize(13, -1);
            this.A0X = typedArrayA00.getResourceId(0, 0);
            this.A02 = typedArrayA00.getDimensionPixelSize(1, 0);
            this.A03 = typedArrayA00.getInt(15, 1);
            this.A04 = typedArrayA00.getInt(2, 0);
            this.A0M = typedArrayA00.getBoolean(12, false);
            this.A0O = typedArrayA00.getBoolean(25, false);
            typedArrayA00.recycle();
            Resources resources = getResources();
            this.A00 = resources.getDimensionPixelSize(C01882._name_removed__res_0x7f190030);
            this.A0W = resources.getDimensionPixelSize(R.dimen._name_removed__res_0x7f07001f);
            int i5 = this.A03;
            int iA0F = (i5 == 0 || i5 == 2) ? AbstractC36435HSq.A0F(this.A02, this.A0A, 0) : 0;
            C37328Hnn c37328Hnn3 = this.A0Z;
            c37328Hnn3.setPaddingRelative(iA0F, 0, 0, 0);
            if (i5 == 0) {
                int i6 = this.A04;
                if (i6 != 0) {
                    i2 = 1;
                    if (i6 == 1) {
                        c37328Hnn = this.A0Z;
                        c37328Hnn.setGravity(i2);
                    }
                } else {
                    Log.w("TabLayout", "MODE_SCROLLABLE + GRAVITY_FILL is not supported, GRAVITY_START will be used instead");
                }
                c37328Hnn = this.A0Z;
                i2 = 8388611;
                c37328Hnn.setGravity(i2);
            } else if (i5 == 1 || i5 == 2) {
                if (this.A04 == 2) {
                    Log.w("TabLayout", "GRAVITY_START is not supported with the current tab mode, GRAVITY_CENTER will be used instead");
                }
                c37328Hnn3.setGravity(1);
            }
            A08(true);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    private int A00(int i, float f) {
        int i2 = this.A03;
        if (i2 != 0 && i2 != 2) {
            return 0;
        }
        C37328Hnn c37328Hnn = this.A0Z;
        View childAt = c37328Hnn.getChildAt(i);
        int i3 = i + 1;
        View childAt2 = i3 < c37328Hnn.getChildCount() ? c37328Hnn.getChildAt(i3) : null;
        int width = childAt != null ? childAt.getWidth() : 0;
        int width2 = childAt2 != null ? childAt2.getWidth() : 0;
        int left = (childAt.getLeft() + (width / 2)) - (getWidth() / 2);
        int i4 = (int) ((width + width2) * 0.5f * f);
        return getLayoutDirection() == 0 ? left + i4 : left - i4;
    }

    private void A01(int i) {
        if (i != -1) {
            if (getWindowToken() != null && isLaidOut()) {
                C37328Hnn c37328Hnn = this.A0Z;
                int childCount = c37328Hnn.getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    if (c37328Hnn.getChildAt(i2).getWidth() > 0) {
                    }
                }
                int scrollX = getScrollX();
                int iA00 = A00(i, 0.0f);
                if (scrollX != iA00) {
                    if (this.A0E == null) {
                        ValueAnimator valueAnimator = new ValueAnimator();
                        this.A0E = valueAnimator;
                        valueAnimator.setInterpolator(JK0.A02);
                        this.A0E.setDuration(this.A05);
                        C36458HTw.A03(this.A0E, this, 59);
                    }
                    this.A0E.setIntValues(scrollX, iA00);
                    C0ID.A00(this.A0E);
                }
                int i3 = this.A05;
                ValueAnimator valueAnimator2 = c37328Hnn.A02;
                if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                    c37328Hnn.A02.cancel();
                }
                View childAt = c37328Hnn.getChildAt(c37328Hnn.A01);
                View childAt2 = c37328Hnn.getChildAt(i);
                if (childAt2 == null) {
                    C37328Hnn.A01(c37328Hnn);
                    return;
                }
                C42067Jus c42067Jus = new C42067Jus(4, c37328Hnn, childAt, childAt2);
                ValueAnimator valueAnimator3 = new ValueAnimator();
                c37328Hnn.A02 = valueAnimator3;
                valueAnimator3.setInterpolator(JK0.A02);
                valueAnimator3.setDuration(i3);
                float[] fArrA1Y = AbstractC36435HSq.A1Y();
                // fill-array-data instruction
                fArrA1Y[0] = 0.0f;
                fArrA1Y[1] = 1.0f;
                valueAnimator3.setFloatValues(fArrA1Y);
                valueAnimator3.addUpdateListener(c42067Jus);
                valueAnimator3.addListener(new C36516HWt(i, 6, c37328Hnn));
                C0ID.A00(valueAnimator3);
                return;
            }
            A05(0.0f, i, true, true);
        }
    }

    private void A02(int i) {
        C37328Hnn c37328Hnn = this.A0Z;
        int childCount = c37328Hnn.getChildCount();
        if (i < childCount) {
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = c37328Hnn.getChildAt(i2);
                boolean z = true;
                childAt.setSelected(AnonymousClass001.A1P(i2, i));
                if (i2 != i) {
                    z = false;
                }
                childAt.setActivated(z);
            }
        }
    }

    public static void A03(ViewPager viewPager, TabLayout tabLayout, boolean z) {
        List list;
        ViewPager viewPager2 = tabLayout.A0J;
        if (viewPager2 != null) {
            K32 k32 = tabLayout.A0T;
            if (k32 != null) {
                viewPager2.A0V(k32);
            }
            K31 k31 = tabLayout.A0R;
            if (k31 != null && (list = tabLayout.A0J.A0D) != null) {
                list.remove(k31);
            }
        }
        InterfaceC44154Kry interfaceC44154Kry = tabLayout.A0S;
        if (interfaceC44154Kry != null) {
            tabLayout.A0a.remove(interfaceC44154Kry);
            tabLayout.A0S = null;
        }
        if (viewPager != null) {
            tabLayout.A0J = viewPager;
            K32 k322 = tabLayout.A0T;
            if (k322 == null) {
                k322 = new K32();
                k322.A02 = AbstractC93734aB.A1C(tabLayout);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                tabLayout.A0T = k322;
            }
            k322.A01 = 0;
            k322.A00 = 0;
            viewPager.A0U(k322);
            C42716KIo c42716KIo = new C42716KIo();
            c42716KIo.A00 = viewPager;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            tabLayout.A0S = c42716KIo;
            ArrayList arrayList = tabLayout.A0a;
            if (!arrayList.contains(c42716KIo)) {
                arrayList.add(c42716KIo);
            }
            C0X5 c0x5A0J = viewPager.A0J();
            if (c0x5A0J != null) {
                tabLayout.A06(c0x5A0J, true);
            }
            K31 k312 = tabLayout.A0R;
            if (k312 == null) {
                k312 = new K31(tabLayout);
                tabLayout.A0R = k312;
            }
            k312.A00 = true;
            List listA0t = viewPager.A0D;
            if (listA0t == null) {
                listA0t = AnonymousClass001.A0t();
                viewPager.A0D = listA0t;
            }
            listA0t.add(k312);
            tabLayout.A05(0.0f, viewPager.A0I(), true, true);
        } else {
            tabLayout.A0J = null;
            tabLayout.A06(null, false);
        }
        tabLayout.A0U = z;
    }

    public void A04() {
        C37327Hne c37327Hne;
        float f;
        C37328Hnn c37328Hnn = this.A0Z;
        int childCount = c37328Hnn.getChildCount();
        while (true) {
            childCount--;
            if (childCount < 0) {
                break;
            }
            C37327Hne c37327Hne2 = (C37327Hne) c37328Hnn.getChildAt(childCount);
            c37328Hnn.removeViewAt(childCount);
            if (c37327Hne2 != null) {
                if (null != c37327Hne2.A03) {
                    c37327Hne2.A03 = null;
                    c37327Hne2.A00();
                }
                c37327Hne2.setSelected(false);
                this.A0Y.Cmm(c37327Hne2);
            }
            requestLayout();
        }
        ArrayList arrayList = this.A0b;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            JT0 jt0 = (JT0) it.next();
            it.remove();
            jt0.A02 = null;
            jt0.A01 = null;
            jt0.A03 = null;
            jt0.A00 = -1;
            A0d.Cmm(jt0);
        }
        this.A0L = null;
        C0X5 c0x5 = this.A0Q;
        if (c0x5 != null) {
            int iA0D = c0x5.A0D();
            for (int i = 0; i < iA0D; i++) {
                JT0 jt02 = (JT0) A0d.A3k();
                if (jt02 == null) {
                    jt02 = new JT0();
                }
                jt02.A02 = this;
                InterfaceC09790Ms interfaceC09790Ms = this.A0Y;
                if (interfaceC09790Ms == null || (c37327Hne = (C37327Hne) interfaceC09790Ms.A3k()) == null) {
                    c37327Hne = new C37327Hne(getContext(), this);
                }
                if (jt02 != c37327Hne.A03) {
                    c37327Hne.A03 = jt02;
                    c37327Hne.A00();
                }
                c37327Hne.setFocusable(true);
                int i2 = this.A0V;
                if (i2 == -1) {
                    int i3 = this.A03;
                    i2 = (i3 == 0 || i3 == 2) ? this.A0W : 0;
                }
                c37327Hne.setMinimumWidth(i2);
                c37327Hne.setContentDescription(TextUtils.isEmpty(null) ? jt02.A03 : null);
                jt02.A01 = c37327Hne;
                CharSequence charSequenceA0C = this.A0Q.A0C(i);
                if (TextUtils.isEmpty(null) && !TextUtils.isEmpty(charSequenceA0C)) {
                    jt02.A01.setContentDescription(charSequenceA0C);
                }
                jt02.A03 = charSequenceA0C;
                C37327Hne c37327Hne3 = jt02.A01;
                if (c37327Hne3 != null) {
                    c37327Hne3.A00();
                }
                int size = arrayList.size();
                if (jt02.A02 != this) {
                    throw AnonymousClass001.A0L("Tab belongs to a different TabLayout.");
                }
                jt02.A00 = size;
                arrayList.add(size, jt02);
                int size2 = arrayList.size();
                while (true) {
                    size++;
                    if (size >= size2) {
                        break;
                    } else {
                        ((JT0) arrayList.get(size)).A00 = size;
                    }
                }
                C37327Hne c37327Hne4 = jt02.A01;
                c37327Hne4.setSelected(false);
                c37327Hne4.setActivated(false);
                int i4 = jt02.A00;
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -1);
                if (this.A03 == 1 && this.A04 == 0) {
                    ((ViewGroup.LayoutParams) layoutParams).width = 0;
                    f = 1.0f;
                } else {
                    ((ViewGroup.LayoutParams) layoutParams).width = -2;
                    f = 0.0f;
                }
                layoutParams.weight = f;
                c37328Hnn.addView(c37327Hne4, i4, layoutParams);
            }
            ViewPager viewPager = this.A0J;
            if (viewPager == null || iA0D <= 0) {
                return;
            }
            int iA0I = viewPager.A0I();
            JT0 jt03 = this.A0L;
            if (iA0I == (jt03 != null ? jt03.A00 : -1) || iA0I >= arrayList.size()) {
                return;
            }
            A07((iA0I < 0 || iA0I >= arrayList.size()) ? null : (JT0) arrayList.get(iA0I), true);
        }
    }

    public void A05(float f, int i, boolean z, boolean z2) {
        int iRound = Math.round(i + f);
        if (iRound >= 0) {
            C37328Hnn c37328Hnn = this.A0Z;
            if (iRound < c37328Hnn.getChildCount()) {
                if (z2) {
                    ValueAnimator valueAnimator = c37328Hnn.A02;
                    if (valueAnimator != null && valueAnimator.isRunning()) {
                        c37328Hnn.A02.cancel();
                    }
                    c37328Hnn.A01 = i;
                    c37328Hnn.A00 = f;
                    C37328Hnn.A00(c37328Hnn.getChildAt(i), c37328Hnn.getChildAt(c37328Hnn.A01 + 1), c37328Hnn, c37328Hnn.A00);
                }
                ValueAnimator valueAnimator2 = this.A0E;
                if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                    this.A0E.cancel();
                }
                scrollTo(A00(i, f), 0);
                if (z) {
                    A02(iRound);
                }
            }
        }
    }

    public void A06(C0X5 c0x5, boolean z) {
        DataSetObserver dataSetObserver;
        C0X5 c0x52 = this.A0Q;
        if (c0x52 != null && (dataSetObserver = this.A0P) != null) {
            c0x52.A08(dataSetObserver);
        }
        this.A0Q = c0x5;
        if (z && c0x5 != null) {
            DataSetObserver c37044Hhd = this.A0P;
            if (c37044Hhd == null) {
                c37044Hhd = new C37044Hhd(this);
                this.A0P = c37044Hhd;
            }
            c0x5.A07(c37044Hhd);
        }
        A04();
    }

    public void A07(JT0 jt0, boolean z) {
        JT0 jt02 = this.A0L;
        if (jt02 != jt0) {
            int i = jt0 != null ? jt0.A00 : -1;
            if (z) {
                if ((jt02 == null || jt02.A00 == -1) && i != -1) {
                    A05(0.0f, i, true, true);
                } else {
                    A01(i);
                }
                if (i != -1) {
                    A02(i);
                }
            }
            this.A0L = jt0;
            if (jt02 != null) {
                ArrayList arrayList = this.A0a;
                int size = arrayList.size();
                while (true) {
                    size--;
                    if (size < 0) {
                        break;
                    } else {
                        arrayList.get(size);
                    }
                }
            }
            if (jt0 == null) {
                return;
            }
            ArrayList arrayList2 = this.A0a;
            int size2 = arrayList2.size();
            while (true) {
                size2--;
                if (size2 < 0) {
                    return;
                } else {
                    ((C42716KIo) ((InterfaceC44154Kry) arrayList2.get(size2))).A00.A0M(jt0.A00);
                }
            }
        } else {
            if (jt02 == null) {
                return;
            }
            ArrayList arrayList3 = this.A0a;
            int size3 = arrayList3.size();
            while (true) {
                size3--;
                if (size3 < 0) {
                    A01(jt0.A00);
                    return;
                }
                arrayList3.get(size3);
            }
        }
    }

    public void A08(boolean z) {
        float f;
        int i = 0;
        while (true) {
            C37328Hnn c37328Hnn = this.A0Z;
            if (i >= c37328Hnn.getChildCount()) {
                return;
            }
            View childAt = c37328Hnn.getChildAt(i);
            int i2 = this.A0V;
            if (i2 == -1) {
                int i3 = this.A03;
                i2 = (i3 == 0 || i3 == 2) ? this.A0W : 0;
            }
            childAt.setMinimumWidth(i2);
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) childAt.getLayoutParams();
            if (this.A03 == 1 && this.A04 == 0) {
                ((ViewGroup.LayoutParams) layoutParams).width = 0;
                f = 1.0f;
            } else {
                ((ViewGroup.LayoutParams) layoutParams).width = -2;
                f = 0.0f;
            }
            layoutParams.weight = f;
            if (z) {
                childAt.requestLayout();
            }
            i++;
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        throw AnonymousClass001.A0L("Only TabItem instances can be added to TabLayout");
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return generateDefaultLayoutParams();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        int iA06 = C0DX.A06(-1891590377);
        super.onAttachedToWindow();
        Drawable background = getBackground();
        if (background instanceof C125895wF) {
            AbstractC125985wO.A00(this, (C125895wF) background);
        }
        if (this.A0J == null) {
            ViewParent parent = getParent();
            if (parent instanceof ViewPager) {
                A03((ViewPager) parent, this, true);
            }
        }
        C0DX.A0C(77190589, iA06);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(-1530616597);
        super.onDetachedFromWindow();
        if (this.A0U) {
            A03(null, this, false);
            this.A0U = false;
        }
        C0DX.A0C(481970430, iA06);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        C37327Hne c37327Hne;
        Drawable drawable;
        int i = 0;
        while (true) {
            C37328Hnn c37328Hnn = this.A0Z;
            if (i >= c37328Hnn.getChildCount()) {
                super.onDraw(canvas);
                return;
            }
            View childAt = c37328Hnn.getChildAt(i);
            if ((childAt instanceof C37327Hne) && (drawable = (c37327Hne = (C37327Hne) childAt).A00) != null) {
                drawable.setBounds(c37327Hne.getLeft(), c37327Hne.getTop(), c37327Hne.getRight(), c37327Hne.getBottom());
                c37327Hne.A00.draw(canvas);
            }
            i++;
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(1, this.A0b.size(), false, 1));
    }

    /* JADX WARN: Removed duplicated region for block: B:77:? A[RETURN, SYNTHETIC] */
    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onMeasure(int i, int i2) {
        Context context = getContext();
        ArrayList arrayList = this.A0b;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            arrayList.get(i3);
        }
        int iRound = Math.round(AbstractC41119JcU.A00(context, 48));
        int mode = View.MeasureSpec.getMode(i2);
        if (mode != Integer.MIN_VALUE) {
            if (mode == 0) {
                i2 = View.MeasureSpec.makeMeasureSpec(iRound + getPaddingTop() + getPaddingBottom(), Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING);
            }
        } else if (getChildCount() == 1 && View.MeasureSpec.getSize(i2) >= iRound) {
            getChildAt(0).setMinimumHeight(iRound);
        }
        int size2 = View.MeasureSpec.getSize(i);
        if (View.MeasureSpec.getMode(i) != 0) {
            int iA00 = this.A0c;
            if (iA00 <= 0) {
                iA00 = (int) (size2 - AbstractC41119JcU.A00(context, 56));
            }
            this.A07 = iA00;
        }
        super.onMeasure(i, i2);
        if (getChildCount() == 1) {
            View childAt = getChildAt(0);
            int i4 = this.A03;
            if (i4 == 0) {
                if (childAt.getMeasuredWidth() >= getMeasuredWidth()) {
                    return;
                }
            } else if (i4 != 1) {
                if (i4 != 2) {
                    return;
                }
                if (childAt.getMeasuredWidth() >= getMeasuredWidth()) {
                }
            } else if (childAt.getMeasuredWidth() == getMeasuredWidth()) {
                return;
            }
            AbstractC36436HSr.A19(childAt, getMeasuredWidth(), Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING, ViewGroup.getChildMeasureSpec(i2, AbstractC36438HSt.A0H(this), childAt.getLayoutParams().height));
        }
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        Drawable background = getBackground();
        if (background instanceof C125895wF) {
            ((C125895wF) background).A08(f);
        }
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return Math.max(0, AbstractC36438HSt.A0J(this, this.A0Z.getWidth() - getWidth())) > 0;
    }

    public TabLayout(Context context) {
        this(context, null);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public void addView(View view) {
        throw AnonymousClass001.A0L("Only TabItem instances can be added to TabLayout");
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public FrameLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return generateDefaultLayoutParams();
    }

    public TabLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr._name_removed__res_0x7f040d16);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public void addView(View view, int i) {
        throw AnonymousClass001.A0L("Only TabItem instances can be added to TabLayout");
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup, android.view.ViewManager
    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        throw AnonymousClass001.A0L("Only TabItem instances can be added to TabLayout");
    }
}
