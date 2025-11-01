package androidx.viewpager.widget;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.SoundEffectConstants;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.Interpolator;
import android.widget.EdgeEffect;
import android.widget.Scroller;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.customview.view.AbsSavedState;
import androidx.viewpager.widget.ViewPager;
import com.facebook.common.dextricks.Constants;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import p000X.AbstractC10760Rg;
import p000X.AbstractC94824cH;
import p000X.AnonymousClass001;
import p000X.C0AH;
import p000X.C0B9;
import p000X.C0DX;
import p000X.C0M0;
import p000X.C0Qf;
import p000X.C0U5;
import p000X.C0X5;
import p000X.C10540Qe;
import p000X.C10560Qi;
import p000X.C270317m;
import p000X.InterfaceC11400Ue;
import p000X.InterfaceC12360Yu;
import p000X.InterfaceC12370Yv;
import p000X.InterfaceC12380Yw;

/* loaded from: classes.dex */
public class ViewPager extends ViewGroup {
    public float A00;
    public float A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public VelocityTracker A06;
    public EdgeEffect A07;
    public EdgeEffect A08;
    public Scroller A09;
    public C0X5 A0A;
    public InterfaceC12370Yv A0B;
    public InterfaceC12370Yv A0C;
    public List A0D;
    public List A0E;
    public boolean A0F;
    public boolean A0G;
    public boolean A0H;
    public boolean A0I;
    public boolean A0J;
    public float A0K;
    public float A0L;
    public float A0M;
    public float A0N;
    public int A0O;
    public int A0P;
    public int A0Q;
    public int A0R;
    public int A0S;
    public int A0T;
    public int A0U;
    public int A0V;
    public int A0W;
    public int A0X;
    public int A0Y;
    public int A0Z;
    public int A0a;
    public Parcelable A0b;
    public InterfaceC12380Yw A0c;
    public C0M0 A0d;
    public ClassLoader A0e;
    public ArrayList A0f;
    public boolean A0g;
    public boolean A0h;
    public boolean A0i;
    public boolean A0j;
    public final ArrayList A0k;
    public final Rect A0l;
    public final C0Qf A0m;
    public final Runnable A0n;
    public static final int[] A0o = {R.attr.layout_gravity};
    public static final Comparator A0r = new C270317m(0);
    public static final Interpolator A0p = new Interpolator() { // from class: X.0Qd
        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            float f2 = f - 1.0f;
            return (f2 * f2 * f2 * f2 * f2) + 1.0f;
        }
    };
    public static final C10540Qe A0q = new C10540Qe();

    @Target({ElementType.TYPE})
    @Retention(RetentionPolicy.RUNTIME)
    public @interface DecorView {
    }

    public final class SavedState extends AbsSavedState {
        public static final Parcelable.Creator CREATOR = new Parcelable.ClassLoaderCreator() { // from class: X.0Qh
            @Override // android.os.Parcelable.ClassLoaderCreator
            public /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
                ViewPager.SavedState savedState = new ViewPager.SavedState(parcel, classLoader);
                if (classLoader == null) {
                    classLoader = savedState.getClass().getClassLoader();
                }
                savedState.A00 = parcel.readInt();
                savedState.A01 = parcel.readParcelable(classLoader);
                savedState.A02 = classLoader;
                return savedState;
            }

            @Override // android.os.Parcelable.Creator
            public /* bridge */ /* synthetic */ Object[] newArray(int i) {
                return new ViewPager.SavedState[i];
            }

            @Override // android.os.Parcelable.Creator
            public /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
                ViewPager.SavedState savedState = new ViewPager.SavedState(parcel, null);
                ClassLoader classLoader = savedState.getClass().getClassLoader();
                savedState.A00 = parcel.readInt();
                savedState.A01 = parcel.readParcelable(classLoader);
                savedState.A02 = classLoader;
                synchronized (AnonymousClass085.A00) {
                }
                return savedState;
            }
        };
        public int A00;
        public Parcelable A01;
        public ClassLoader A02;

        public String toString() {
            return AbstractC10760Rg.A0J(this.A00, "FragmentPager.SavedState{", Integer.toHexString(System.identityHashCode(this)), " position=", "}");
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.A00);
            parcel.writeParcelable(this.A01, i);
        }
    }

    private C0Qf A06(View view) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.A0k;
            if (i >= arrayList.size()) {
                return null;
            }
            C0Qf c0Qf = (C0Qf) arrayList.get(i);
            if (this.A0A.A0I(view, c0Qf.A03)) {
                return c0Qf;
            }
            i++;
        }
    }

    private void A0B(Context context) {
        setWillNotDraw(false);
        setDescendantFocusability(Constants.LOAD_RESULT_DEX2OAT_TRY_PERIODIC_PGO_COMP_ATTEMPTED);
        setFocusable(true);
        this.A09 = new Scroller(context, A0p);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        float f = context.getResources().getDisplayMetrics().density;
        this.A0a = viewConfiguration.getScaledPagingTouchSlop();
        this.A0W = (int) (400.0f * f);
        this.A0V = viewConfiguration.getScaledMaximumFlingVelocity();
        this.A07 = new EdgeEffect(context);
        this.A08 = new EdgeEffect(context);
        this.A0U = (int) (25.0f * f);
        this.A0P = (int) (2.0f * f);
        this.A0R = (int) (f * 16.0f);
        C0AH.A0B(this, new C0U5() { // from class: X.0K5
            /* JADX WARN: Removed duplicated region for block: B:12:0x0036  */
            @Override // p000X.C0U5
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void A0T(View view, AccessibilityEvent accessibilityEvent) {
                boolean z;
                C0X5 c0x5;
                super.A0T(view, accessibilityEvent);
                accessibilityEvent.setClassName("androidx.viewpager.widget.ViewPager");
                ViewPager viewPager = this.A00;
                C0X5 c0x52 = viewPager.A0A;
                if (c0x52 != null) {
                    z = c0x52.A0D() > 1;
                }
                accessibilityEvent.setScrollable(z);
                if (accessibilityEvent.getEventType() != 4096 || (c0x5 = viewPager.A0A) == null) {
                    return;
                }
                accessibilityEvent.setItemCount(c0x5.A0D());
                accessibilityEvent.setFromIndex(viewPager.A02);
                accessibilityEvent.setToIndex(viewPager.A02);
            }

            @Override // p000X.C0U5
            public boolean A0W(View view, int i, Bundle bundle) {
                ViewPager viewPager;
                int i2;
                if (!super.A0W(view, i, bundle)) {
                    if (i == 4096) {
                        viewPager = this.A00;
                        if (viewPager.canScrollHorizontally(1)) {
                            i2 = viewPager.A02 + 1;
                            viewPager.A0M(i2);
                        }
                        return false;
                    }
                    if (i == 8192) {
                        viewPager = this.A00;
                        if (viewPager.canScrollHorizontally(-1)) {
                            i2 = viewPager.A02 - 1;
                            viewPager.A0M(i2);
                        }
                    }
                    return false;
                }
                return true;
            }

            /* JADX WARN: Removed duplicated region for block: B:13:0x0033  */
            @Override // p000X.C0U5
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void A0Z(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                boolean z;
                super.A0Z(view, accessibilityNodeInfoCompat);
                accessibilityNodeInfoCompat.A0C("androidx.viewpager.widget.ViewPager");
                ViewPager viewPager = this.A00;
                C0X5 c0x5 = viewPager.A0A;
                if (c0x5 != null) {
                    z = c0x5.A0D() > 1;
                }
                accessibilityNodeInfoCompat.A02.setScrollable(z);
                if (viewPager.canScrollHorizontally(1)) {
                    accessibilityNodeInfoCompat.A08(4096);
                }
                if (viewPager.canScrollHorizontally(-1)) {
                    accessibilityNodeInfoCompat.A08(Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED);
                }
            }
        });
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
        C0B9.A00(this, new InterfaceC11400Ue() { // from class: X.0LG
            public final Rect A00 = new Rect();

            @Override // p000X.InterfaceC11400Ue
            public C0A1 BpV(View view, C0A1 c0a1) {
                C0A1 c0a1A05 = C0AH.A05(view, c0a1);
                C08290Eo c08290Eo = c0a1A05.A00;
                if (c08290Eo.A0A()) {
                    return c0a1A05;
                }
                Rect rect = this.A00;
                rect.left = c08290Eo.A0B().A01;
                rect.top = c08290Eo.A0B().A03;
                rect.right = c08290Eo.A0B().A02;
                rect.bottom = c08290Eo.A0B().A00;
                ViewPager viewPager = this.A01;
                int childCount = viewPager.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    C08290Eo c08290Eo2 = C0AH.A04(viewPager.getChildAt(i), c0a1A05).A00;
                    rect.left = Math.min(c08290Eo2.A0B().A01, rect.left);
                    rect.top = Math.min(c08290Eo2.A0B().A03, rect.top);
                    rect.right = Math.min(c08290Eo2.A0B().A02, rect.right);
                    rect.bottom = Math.min(c08290Eo2.A0B().A00, rect.bottom);
                }
                C0A3 c0a3 = new C0A3(c0a1A05);
                C0PO c0poA00 = C0PO.A00(rect.left, rect.top, rect.right, rect.bottom);
                AbstractC09330Kc abstractC09330Kc = c0a3.A00;
                abstractC09330Kc.A06(c0poA00);
                return abstractC09330Kc.A00();
            }
        });
    }

    private boolean A0F() {
        this.A0O = -1;
        this.A0G = false;
        this.A0I = false;
        VelocityTracker velocityTracker = this.A06;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.A06 = null;
        }
        this.A07.onRelease();
        this.A08.onRelease();
        return (this.A07.isFinished() && this.A08.isFinished()) ? false : true;
    }

    public C0Qf A0K(int i) {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.A0k;
            if (i2 >= arrayList.size()) {
                return null;
            }
            C0Qf c0Qf = (C0Qf) arrayList.get(i2);
            if (c0Qf.A02 == i) {
                return c0Qf;
            }
            i2++;
        }
    }

    public void A0M(int i) {
        this.A0j = false;
        A0R(i, 0, !this.A0h, false);
    }

    public void A0N(int i) throws Resources.NotFoundException {
        if (i < 1) {
            Log.w("ViewPager", AbstractC10760Rg.A0C(i, 1, "Requested offscreen page limit ", " too small; defaulting to "));
            i = 1;
        }
        if (i != this.A0X) {
            this.A0X = i;
            A0D(this, this.A02);
        }
    }

    public void A0S(int i, boolean z) {
        this.A0j = false;
        A0R(i, 0, z, false);
    }

    public void A0W(InterfaceC12380Yw interfaceC12380Yw) throws Resources.NotFoundException {
        boolean z = this.A0c == null;
        this.A0c = interfaceC12380Yw;
        setChildrenDrawingOrderEnabled(true);
        this.A0S = 1;
        this.A05 = 2;
        if (z) {
            A0D(this, this.A02);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addTouchables(ArrayList arrayList) {
        C0Qf c0QfA06;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() == 0 && (c0QfA06 = A06(childAt)) != null && c0QfA06.A02 == this.A02) {
                childAt.addTouchables(arrayList);
            }
        }
    }

    @Override // android.view.View
    public void computeScroll() {
        this.A0H = true;
        if (this.A09.isFinished() || !this.A09.computeScrollOffset()) {
            A0E(true);
            return;
        }
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        int currX = this.A09.getCurrX();
        int currY = this.A09.getCurrY();
        if (scrollX != currX || scrollY != currY) {
            scrollTo(currX, currY);
            if (!A0H(currX)) {
                this.A09.abortAnimation();
                scrollTo(0, currY);
            }
        }
        postInvalidateOnAnimation();
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0081  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onMeasure(int i, int i2) throws Resources.NotFoundException {
        C10560Qi c10560Qi;
        C10560Qi c10560Qi2;
        int i3;
        int i4;
        int i5;
        setMeasuredDimension(View.getDefaultSize(0, i), View.getDefaultSize(0, i2));
        int measuredWidth = getMeasuredWidth();
        this.A03 = Math.min(measuredWidth / 10, this.A0R);
        int paddingLeft = (measuredWidth - getPaddingLeft()) - getPaddingRight();
        int measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
        int childCount = getChildCount();
        int i6 = 0;
        while (true) {
            boolean z = true;
            int i7 = Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING;
            if (i6 >= childCount) {
                break;
            }
            View childAt = getChildAt(i6);
            if (childAt.getVisibility() != 8 && (c10560Qi2 = (C10560Qi) childAt.getLayoutParams()) != null && c10560Qi2.A04) {
                int i8 = c10560Qi2.A02;
                int i9 = i8 & 7;
                int i10 = i8 & 112;
                if (i10 != 48) {
                    boolean z2 = i10 == 80;
                    if (i9 != 3 && i9 != 5) {
                        z = false;
                    }
                    int i11 = Integer.MIN_VALUE;
                    if (z2) {
                        i11 = Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING;
                    } else {
                        i3 = Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING;
                        if (!z) {
                        }
                        if (((ViewGroup.LayoutParams) c10560Qi2).width == -2) {
                            i4 = ((ViewGroup.LayoutParams) c10560Qi2).width != -1 ? ((ViewGroup.LayoutParams) c10560Qi2).width : paddingLeft;
                            i11 = Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING;
                        } else {
                            i4 = paddingLeft;
                        }
                        if (((ViewGroup.LayoutParams) c10560Qi2).height == -2) {
                            i5 = ((ViewGroup.LayoutParams) c10560Qi2).height != -1 ? ((ViewGroup.LayoutParams) c10560Qi2).height : measuredHeight;
                        } else {
                            i5 = measuredHeight;
                            i7 = i3;
                        }
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i4, i11), View.MeasureSpec.makeMeasureSpec(i5, i7));
                        if (!z2) {
                            measuredHeight -= childAt.getMeasuredHeight();
                        } else if (z) {
                            paddingLeft -= childAt.getMeasuredWidth();
                        }
                    }
                    i3 = Integer.MIN_VALUE;
                    if (((ViewGroup.LayoutParams) c10560Qi2).width == -2) {
                    }
                    if (((ViewGroup.LayoutParams) c10560Qi2).height == -2) {
                    }
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i4, i11), View.MeasureSpec.makeMeasureSpec(i5, i7));
                    if (!z2) {
                    }
                }
            }
            i6++;
        }
        View.MeasureSpec.makeMeasureSpec(paddingLeft, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING);
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredHeight, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING);
        this.A0i = true;
        A0D(this, this.A02);
        this.A0i = false;
        int childCount2 = getChildCount();
        for (int i12 = 0; i12 < childCount2; i12++) {
            View childAt2 = getChildAt(i12);
            if (childAt2.getVisibility() != 8 && ((c10560Qi = (C10560Qi) childAt2.getLayoutParams()) == null || !c10560Qi.A04)) {
                childAt2.measure(View.MeasureSpec.makeMeasureSpec((int) (paddingLeft * c10560Qi.A00), Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING), iMakeMeasureSpec);
            }
        }
    }

    private Rect A03(Rect rect, View view) {
        if (rect == null) {
            rect = new Rect();
        }
        if (view == null) {
            rect.set(0, 0, 0, 0);
        } else {
            rect.left = view.getLeft();
            rect.right = view.getRight();
            rect.top = view.getTop();
            int bottom = view.getBottom();
            while (true) {
                rect.bottom = bottom;
                Object parent = view.getParent();
                if (!(parent instanceof ViewGroup) || parent == this) {
                    break;
                }
                view = (View) parent;
                rect.left += view.getLeft();
                rect.right += view.getRight();
                rect.top += view.getTop();
                bottom = rect.bottom + view.getBottom();
            }
        }
        return rect;
    }

    private C0Qf A05(int i, int i2) {
        C0Qf c0Qf = new C0Qf();
        c0Qf.A02 = i;
        c0Qf.A03 = this.A0A.A0F(this, i);
        c0Qf.A01 = this.A0A.A04(i);
        if (i2 >= 0) {
            ArrayList arrayList = this.A0k;
            if (i2 < arrayList.size()) {
                arrayList.add(i2, c0Qf);
                return c0Qf;
            }
        }
        this.A0k.add(c0Qf);
        return c0Qf;
    }

    private void A07() {
        if (this.A0S != 0) {
            ArrayList arrayList = this.A0f;
            if (arrayList == null) {
                this.A0f = new ArrayList();
            } else {
                arrayList.clear();
            }
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                this.A0f.add(getChildAt(i));
            }
            Collections.sort(this.A0f, A0q);
        }
    }

    private void A08(int i) {
        InterfaceC12370Yv interfaceC12370Yv = this.A0C;
        if (interfaceC12370Yv != null) {
            interfaceC12370Yv.CJ6(i);
        }
        List list = this.A0E;
        if (list != null) {
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                InterfaceC12370Yv interfaceC12370Yv2 = (InterfaceC12370Yv) this.A0E.get(i2);
                if (interfaceC12370Yv2 != null) {
                    interfaceC12370Yv2.CJ6(i);
                }
            }
        }
        InterfaceC12370Yv interfaceC12370Yv3 = this.A0B;
        if (interfaceC12370Yv3 != null) {
            interfaceC12370Yv3.CJ6(i);
        }
    }

    private void A09(int i, int i2, int i3, int i4) {
        int iMin;
        if (i2 <= 0 || this.A0k.isEmpty()) {
            C0Qf c0QfA0K = A0K(this.A02);
            iMin = (int) ((c0QfA0K != null ? Math.min(c0QfA0K.A00, this.A01) : 0.0f) * ((i - getPaddingLeft()) - getPaddingRight()));
            if (iMin == getScrollX()) {
                return;
            } else {
                A0E(false);
            }
        } else if (!this.A09.isFinished()) {
            this.A09.setFinalX(A0I() * A01());
            return;
        } else {
            iMin = (int) ((getScrollX() / (((i2 - getPaddingLeft()) - getPaddingRight()) + i4)) * (((i - getPaddingLeft()) - getPaddingRight()) + i3));
        }
        scrollTo(iMin, getScrollY());
    }

    /* JADX WARN: Removed duplicated region for block: B:447:0x0118 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:448:0x0111 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A0D(ViewPager viewPager, int i) throws Resources.NotFoundException {
        C0Qf c0QfA0K;
        String hexString;
        ArrayList arrayList;
        C0Qf c0QfA05;
        C0Qf c0QfA06;
        C0Qf c0Qf;
        C0Qf c0Qf2;
        int i2 = viewPager.A02;
        if (i2 != i) {
            c0QfA0K = viewPager.A0K(i2);
            viewPager.A02 = i;
        } else {
            c0QfA0K = null;
        }
        if (viewPager.A0A == null || viewPager.A0j) {
            viewPager.A07();
            return;
        }
        if (viewPager.getWindowToken() != null) {
            viewPager.A0A.A0B(viewPager);
            int i3 = viewPager.A0X;
            int iMax = Math.max(0, viewPager.A02 - i3);
            int iA0D = viewPager.A0A.A0D();
            int i4 = viewPager.A02;
            int iMin = Math.min(iA0D - 1, i4 + i3);
            if (iA0D != viewPager.A0T) {
                try {
                    hexString = viewPager.getResources().getResourceName(viewPager.getId());
                } catch (Resources.NotFoundException unused) {
                    hexString = Integer.toHexString(viewPager.getId());
                }
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("The application's PagerAdapter changed the adapter's contents without calling PagerAdapter#notifyDataSetChanged! Expected adapter item count: ");
                sbA0k.append(viewPager.A0T);
                sbA0k.append(", found: ");
                sbA0k.append(iA0D);
                sbA0k.append(" Pager id: ");
                sbA0k.append(hexString);
                AnonymousClass001.A1D(viewPager, " Pager class: ", sbA0k);
                sbA0k.append(" Problematic adapter: ");
                throw AnonymousClass001.A0P(AnonymousClass001.A0b(viewPager.A0A.getClass(), sbA0k));
            }
            int i5 = 0;
            while (true) {
                arrayList = viewPager.A0k;
                if (i5 >= arrayList.size()) {
                    break;
                }
                c0QfA05 = (C0Qf) arrayList.get(i5);
                int i6 = c0QfA05.A02;
                if (i6 >= i4) {
                    if (i6 != i4) {
                        break;
                    }
                } else {
                    i5++;
                }
            }
            c0QfA05 = null;
            if (iA0D > 0) {
                c0QfA05 = viewPager.A05(i4, i5);
            }
            if (c0QfA05 != null) {
                int i7 = i5 - 1;
                C0Qf c0Qf3 = i7 >= 0 ? (C0Qf) arrayList.get(i7) : null;
                int iA01 = viewPager.A01();
                float paddingLeft = iA01 <= 0 ? 0.0f : (2.0f - c0QfA05.A01) + (viewPager.getPaddingLeft() / iA01);
                float f = 0.0f;
                for (int i8 = viewPager.A02 - 1; i8 >= 0; i8--) {
                    if (f >= paddingLeft && i8 < iMax) {
                        if (c0Qf3 == null) {
                            break;
                        }
                        if (i8 == c0Qf3.A02 && !c0Qf3.A04) {
                            arrayList.remove(i7);
                            viewPager.A0A.A0H(viewPager, c0Qf3.A03, i8);
                            i7--;
                            i5--;
                        }
                    } else if (c0Qf3 == null || i8 != c0Qf3.A02) {
                        f += viewPager.A05(i8, i7 + 1).A01;
                        i5++;
                    } else {
                        f += c0Qf3.A01;
                        i7--;
                    }
                    c0Qf3 = i7 >= 0 ? (C0Qf) arrayList.get(i7) : null;
                }
                float f2 = c0QfA05.A01;
                int i9 = i5 + 1;
                int i10 = i9;
                if (f2 < 2.0f) {
                    C0Qf c0Qf4 = i9 < arrayList.size() ? (C0Qf) arrayList.get(i9) : null;
                    float paddingRight = iA01 <= 0 ? 0.0f : (viewPager.getPaddingRight() / iA01) + 2.0f;
                    int i11 = viewPager.A02;
                    while (true) {
                        i11++;
                        if (i11 >= iA0D) {
                            break;
                        }
                        if (f2 >= paddingRight && i11 > iMin) {
                            if (c0Qf4 == null) {
                                break;
                            }
                            if (i11 == c0Qf4.A02 && !c0Qf4.A04) {
                                arrayList.remove(i9);
                                viewPager.A0A.A0H(viewPager, c0Qf4.A03, i11);
                                if (i9 >= arrayList.size()) {
                                }
                            }
                        } else {
                            if (c0Qf4 == null || i11 != c0Qf4.A02) {
                                C0Qf c0QfA052 = viewPager.A05(i11, i9);
                                i9++;
                                f2 += c0QfA052.A01;
                            } else {
                                f2 += c0Qf4.A01;
                                i9++;
                            }
                            c0Qf4 = i9 >= arrayList.size() ? (C0Qf) arrayList.get(i9) : null;
                        }
                    }
                }
                int iA0D2 = viewPager.A0A.A0D();
                int iA012 = viewPager.A01();
                float f3 = iA012 > 0 ? viewPager.A04 / iA012 : 0.0f;
                if (c0QfA0K != null) {
                    int i12 = c0QfA0K.A02;
                    int i13 = c0QfA05.A02;
                    if (i12 < i13) {
                        float fA04 = c0QfA0K.A00 + c0QfA0K.A01 + f3;
                        int i14 = i12 + 1;
                        int i15 = 0;
                        while (i14 <= c0QfA05.A02 && i15 < arrayList.size()) {
                            while (true) {
                                c0Qf2 = (C0Qf) arrayList.get(i15);
                                if (i14 <= c0Qf2.A02 || i15 >= arrayList.size() - 1) {
                                    break;
                                } else {
                                    i15++;
                                }
                            }
                            while (i14 < c0Qf2.A02) {
                                fA04 += viewPager.A0A.A04(i14) + f3;
                                i14++;
                            }
                            c0Qf2.A00 = fA04;
                            fA04 += c0Qf2.A01 + f3;
                            i14++;
                        }
                    } else if (i12 > i13) {
                        int size = arrayList.size() - 1;
                        float fA042 = c0QfA0K.A00;
                        while (true) {
                            i12--;
                            if (i12 < c0QfA05.A02 || size < 0) {
                                break;
                            }
                            while (true) {
                                c0Qf = (C0Qf) arrayList.get(size);
                                if (i12 >= c0Qf.A02 || size <= 0) {
                                    break;
                                } else {
                                    size--;
                                }
                            }
                            while (i12 > c0Qf.A02) {
                                fA042 -= viewPager.A0A.A04(i12) + f3;
                                i12--;
                            }
                            fA042 -= c0Qf.A01 + f3;
                            c0Qf.A00 = fA042;
                        }
                    }
                }
                int size2 = arrayList.size();
                float fA043 = c0QfA05.A00;
                int i16 = c0QfA05.A02;
                int i17 = i16 - 1;
                viewPager.A00 = i16 == 0 ? fA043 : -3.4028235E38f;
                int i18 = iA0D2 - 1;
                viewPager.A01 = i16 == i18 ? (c0QfA05.A01 + fA043) - 1.0f : Float.MAX_VALUE;
                int i19 = i5 - 1;
                while (i19 >= 0) {
                    C0Qf c0Qf5 = (C0Qf) arrayList.get(i19);
                    while (i17 > c0Qf5.A02) {
                        fA043 -= viewPager.A0A.A04(i17) + f3;
                        i17--;
                    }
                    fA043 -= c0Qf5.A01 + f3;
                    c0Qf5.A00 = fA043;
                    if (c0Qf5.A02 == 0) {
                        viewPager.A00 = fA043;
                    }
                    i19--;
                    i17--;
                }
                float fA044 = c0QfA05.A00 + c0QfA05.A01 + f3;
                int i20 = c0QfA05.A02 + 1;
                while (i10 < size2) {
                    C0Qf c0Qf6 = (C0Qf) arrayList.get(i10);
                    while (i20 < c0Qf6.A02) {
                        fA044 += viewPager.A0A.A04(i20) + f3;
                        i20++;
                    }
                    if (c0Qf6.A02 == i18) {
                        viewPager.A01 = (c0Qf6.A01 + fA044) - 1.0f;
                    }
                    c0Qf6.A00 = fA044;
                    fA044 += c0Qf6.A01 + f3;
                    i10++;
                    i20++;
                }
                viewPager.A0A.A0G(viewPager, c0QfA05.A03, viewPager.A02);
            }
            viewPager.A0A.A0A(viewPager);
            int childCount = viewPager.getChildCount();
            for (int i21 = 0; i21 < childCount; i21++) {
                View childAt = viewPager.getChildAt(i21);
                C10560Qi c10560Qi = (C10560Qi) childAt.getLayoutParams();
                c10560Qi.A01 = i21;
                if (!c10560Qi.A04 && c10560Qi.A00 == 0.0f && (c0QfA06 = viewPager.A06(childAt)) != null) {
                    c10560Qi.A00 = c0QfA06.A01;
                    c10560Qi.A03 = c0QfA06.A02;
                }
            }
            viewPager.A07();
            if (viewPager.hasFocus()) {
                View viewFindFocus = viewPager.findFocus();
                if (viewFindFocus != null) {
                    while (true) {
                        Object parent = viewFindFocus.getParent();
                        if (parent == viewPager) {
                            C0Qf c0QfA062 = viewPager.A06(viewFindFocus);
                            if (c0QfA062 != null && c0QfA062.A02 == viewPager.A02) {
                                return;
                            }
                        } else if (!(parent instanceof View)) {
                            break;
                        } else {
                            viewFindFocus = (View) parent;
                        }
                    }
                }
                for (int i22 = 0; i22 < viewPager.getChildCount(); i22++) {
                    View childAt2 = viewPager.getChildAt(i22);
                    C0Qf c0QfA063 = viewPager.A06(childAt2);
                    if (c0QfA063 != null && c0QfA063.A02 == viewPager.A02 && childAt2.requestFocus(2)) {
                        return;
                    }
                }
            }
        }
    }

    private void A0E(boolean z) {
        boolean z2 = false;
        if (this.A0Z == 2) {
            z2 = true;
            if (this.A0J) {
                this.A0J = false;
            }
            if (!this.A09.isFinished()) {
                this.A09.abortAnimation();
                int scrollX = getScrollX();
                int scrollY = getScrollY();
                int currX = this.A09.getCurrX();
                int currY = this.A09.getCurrY();
                if (scrollX != currX || scrollY != currY) {
                    scrollTo(currX, currY);
                    if (currX != scrollX) {
                        A0H(currX);
                    }
                }
            }
        }
        this.A0j = false;
        int i = 0;
        while (true) {
            ArrayList arrayList = this.A0k;
            if (i >= arrayList.size()) {
                break;
            }
            C0Qf c0Qf = (C0Qf) arrayList.get(i);
            if (c0Qf.A04) {
                c0Qf.A04 = false;
                z2 = true;
            }
            i++;
        }
        if (z2) {
            Runnable runnable = this.A0n;
            if (z) {
                postOnAnimation(runnable);
            } else {
                runnable.run();
            }
        }
    }

    private boolean A0G(float f, float f2) {
        boolean z;
        float f3 = this.A0M - f;
        this.A0M = f;
        float fA00 = A00(f3, f2);
        float f4 = f3 - fA00;
        boolean z2 = true;
        boolean z3 = false;
        boolean zA1N = AnonymousClass001.A1N((fA00 > 0.0f ? 1 : (fA00 == 0.0f ? 0 : -1)));
        if (Math.abs(f4) >= 1.0E-4f) {
            float scrollX = getScrollX() + f4;
            float fA01 = A01();
            float f5 = fA01 * this.A00;
            float f6 = fA01 * this.A01;
            ArrayList arrayList = this.A0k;
            C0Qf c0Qf = (C0Qf) arrayList.get(0);
            C0Qf c0Qf2 = (C0Qf) arrayList.get(arrayList.size() - 1);
            if (c0Qf.A02 != 0) {
                f5 = c0Qf.A00 * fA01;
                z = false;
            } else {
                z = true;
            }
            if (c0Qf2.A02 != this.A0A.A0D() - 1) {
                f6 = c0Qf2.A00 * fA01;
            } else {
                z3 = true;
            }
            if (scrollX < f5) {
                if (z) {
                    AbstractC94824cH.A01(this.A07, (f5 - scrollX) / fA01, 1.0f - (f2 / getHeight()));
                } else {
                    z2 = zA1N;
                }
                zA1N = z2;
                scrollX = f5;
            } else if (scrollX > f6) {
                if (z3) {
                    AbstractC94824cH.A01(this.A08, (scrollX - f6) / fA01, f2 / getHeight());
                } else {
                    z2 = zA1N;
                }
                zA1N = z2;
                scrollX = f6;
            }
            int i = (int) scrollX;
            this.A0M += scrollX - i;
            scrollTo(i, getScrollY());
            A0H(i);
        }
        return zA1N;
    }

    private boolean A0H(int i) {
        if (this.A0k.size() == 0) {
            if (!this.A0h) {
                this.A0g = false;
                A0Q(0, 0.0f, 0);
                if (!this.A0g) {
                    throw AnonymousClass001.A0P("onPageScrolled did not call superclass implementation");
                }
            }
            return false;
        }
        C0Qf c0QfA04 = A04();
        int iA01 = A01();
        int i2 = this.A04;
        int i3 = iA01 + i2;
        float f = i2;
        float f2 = iA01;
        int i4 = c0QfA04.A02;
        float f3 = ((i / f2) - c0QfA04.A00) / (c0QfA04.A01 + (f / f2));
        this.A0g = false;
        A0Q(i4, f3, (int) (i3 * f3));
        if (this.A0g) {
            return true;
        }
        throw AnonymousClass001.A0P("onPageScrolled did not call superclass implementation");
    }

    public int A0I() {
        return this.A02;
    }

    public C0X5 A0J() {
        return this.A0A;
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0L() throws Resources.NotFoundException {
        boolean z;
        int iA0D = this.A0A.A0D();
        this.A0T = iA0D;
        ArrayList arrayList = this.A0k;
        if (arrayList.size() < (this.A0X * 2) + 1) {
            z = arrayList.size() < iA0D;
        }
        int iMax = this.A02;
        int i = 0;
        boolean z2 = false;
        while (i < arrayList.size()) {
            C0Qf c0Qf = (C0Qf) arrayList.get(i);
            int iA0E = this.A0A.A0E(c0Qf.A03);
            if (iA0E != -1) {
                if (iA0E == -2) {
                    arrayList.remove(i);
                    i--;
                    if (!z2) {
                        this.A0A.A0B(this);
                        z2 = true;
                    }
                    this.A0A.A0H(this, c0Qf.A03, c0Qf.A02);
                    int i2 = this.A02;
                    if (i2 == c0Qf.A02) {
                        iMax = Math.max(0, Math.min(i2, iA0D - 1));
                    }
                } else if (c0Qf.A02 != iA0E) {
                    if (c0Qf.A02 == this.A02) {
                        iMax = iA0E;
                    }
                    c0Qf.A02 = iA0E;
                }
                z = true;
            }
            i++;
        }
        if (z2) {
            this.A0A.A0A(this);
        }
        Collections.sort(arrayList, A0r);
        if (z) {
            int childCount = getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                C10560Qi c10560Qi = (C10560Qi) getChildAt(i3).getLayoutParams();
                if (!c10560Qi.A04) {
                    c10560Qi.A00 = 0.0f;
                }
            }
            A0R(iMax, 0, false, true);
            requestLayout();
        }
    }

    public void A0O(int i) {
        int i2 = this.A04;
        this.A04 = i;
        int width = getWidth();
        A09(width, width, i, i2);
        requestLayout();
    }

    public void A0P(int i) {
        if (this.A0Z != i) {
            this.A0Z = i;
            if (this.A0c != null) {
                boolean zA1N = AnonymousClass001.A1N(i);
                int childCount = getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    getChildAt(i2).setLayerType(zA1N ? this.A05 : 0, null);
                }
            }
            InterfaceC12370Yv interfaceC12370Yv = this.A0C;
            if (interfaceC12370Yv != null) {
                interfaceC12370Yv.CJ4(i);
            }
            List list = this.A0E;
            if (list != null) {
                int size = list.size();
                for (int i3 = 0; i3 < size; i3++) {
                    InterfaceC12370Yv interfaceC12370Yv2 = (InterfaceC12370Yv) this.A0E.get(i3);
                    if (interfaceC12370Yv2 != null) {
                        interfaceC12370Yv2.CJ4(i);
                    }
                }
            }
            InterfaceC12370Yv interfaceC12370Yv3 = this.A0B;
            if (interfaceC12370Yv3 != null) {
                interfaceC12370Yv3.CJ4(i);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:74:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0Q(int i, float f, int i2) {
        int iMax;
        int width;
        int left;
        if (this.A0Q > 0) {
            int scrollX = getScrollX();
            int paddingLeft = getPaddingLeft();
            int paddingRight = getPaddingRight();
            int width2 = getWidth();
            int childCount = getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = getChildAt(i3);
                C10560Qi c10560Qi = (C10560Qi) childAt.getLayoutParams();
                if (c10560Qi.A04) {
                    int i4 = c10560Qi.A02 & 7;
                    if (i4 != 1) {
                        if (i4 == 3) {
                            width = childAt.getWidth() + paddingLeft;
                        } else if (i4 != 5) {
                            width = paddingLeft;
                        } else {
                            iMax = (width2 - paddingRight) - childAt.getMeasuredWidth();
                            paddingRight += childAt.getMeasuredWidth();
                        }
                        left = (paddingLeft + scrollX) - childAt.getLeft();
                        if (left != 0) {
                            childAt.offsetLeftAndRight(left);
                        }
                        paddingLeft = width;
                    } else {
                        iMax = Math.max((width2 - childAt.getMeasuredWidth()) / 2, paddingLeft);
                    }
                    width = paddingLeft;
                    paddingLeft = iMax;
                    left = (paddingLeft + scrollX) - childAt.getLeft();
                    if (left != 0) {
                    }
                    paddingLeft = width;
                }
            }
        }
        InterfaceC12370Yv interfaceC12370Yv = this.A0C;
        if (interfaceC12370Yv != null) {
            interfaceC12370Yv.CJ5(i, f, i2);
        }
        List list = this.A0E;
        if (list != null) {
            int size = list.size();
            for (int i5 = 0; i5 < size; i5++) {
                InterfaceC12370Yv interfaceC12370Yv2 = (InterfaceC12370Yv) this.A0E.get(i5);
                if (interfaceC12370Yv2 != null) {
                    interfaceC12370Yv2.CJ5(i, f, i2);
                }
            }
        }
        InterfaceC12370Yv interfaceC12370Yv3 = this.A0B;
        if (interfaceC12370Yv3 != null) {
            interfaceC12370Yv3.CJ5(i, f, i2);
        }
        if (this.A0c != null) {
            int scrollX2 = getScrollX();
            int childCount2 = getChildCount();
            for (int i6 = 0; i6 < childCount2; i6++) {
                View childAt2 = getChildAt(i6);
                if (!((C10560Qi) childAt2.getLayoutParams()).A04) {
                    this.A0c.DFm(childAt2, (childAt2.getLeft() - scrollX2) / A01());
                }
            }
        }
        this.A0g = true;
    }

    public void A0R(int i, int i2, boolean z, boolean z2) throws Resources.NotFoundException {
        C0X5 c0x5 = this.A0A;
        if (c0x5 == null || c0x5.A0D() <= 0 || !(z2 || this.A02 != i || this.A0k.size() == 0)) {
            if (this.A0J) {
                this.A0J = false;
                return;
            }
            return;
        }
        if (i < 0) {
            i = 0;
        } else if (i >= this.A0A.A0D()) {
            i = this.A0A.A0D() - 1;
        }
        int i3 = this.A0X;
        int i4 = this.A02;
        if (i > i4 + i3 || i < i4 - i3) {
            int i5 = 0;
            while (true) {
                ArrayList arrayList = this.A0k;
                if (i5 >= arrayList.size()) {
                    break;
                }
                ((C0Qf) arrayList.get(i5)).A04 = true;
                i5++;
            }
        }
        boolean z3 = i4 != i;
        if (!this.A0h) {
            A0D(this, i);
            A0A(i, i2, z, z3);
        } else {
            this.A02 = i;
            if (z3) {
                A08(i);
            }
            requestLayout();
        }
    }

    /* JADX WARN: Type inference failed for: r1v6, types: [X.0M0] */
    public void A0T(C0X5 c0x5) {
        ArrayList arrayList;
        C0X5 c0x52 = this.A0A;
        if (c0x52 != null) {
            synchronized (c0x52) {
                c0x52.A00 = null;
            }
            this.A0A.A0B(this);
            int i = 0;
            while (true) {
                arrayList = this.A0k;
                if (i >= arrayList.size()) {
                    break;
                }
                C0Qf c0Qf = (C0Qf) arrayList.get(i);
                this.A0A.A0H(this, c0Qf.A03, c0Qf.A02);
                i++;
            }
            this.A0A.A0A(this);
            arrayList.clear();
            int i2 = 0;
            while (i2 < getChildCount()) {
                if (!((C10560Qi) getChildAt(i2).getLayoutParams()).A04) {
                    removeViewAt(i2);
                    i2--;
                }
                i2++;
            }
            this.A02 = 0;
            scrollTo(0, 0);
        }
        C0X5 c0x53 = this.A0A;
        this.A0A = c0x5;
        this.A0T = 0;
        if (c0x5 != null) {
            C0M0 c0m0 = this.A0d;
            C0M0 c0m02 = c0m0;
            if (c0m0 == null) {
                ?? r1 = new DataSetObserver() { // from class: X.0M0
                    @Override // android.database.DataSetObserver
                    public void onChanged() throws Resources.NotFoundException {
                        this.A00.A0L();
                    }

                    @Override // android.database.DataSetObserver
                    public void onInvalidated() throws Resources.NotFoundException {
                        this.A00.A0L();
                    }
                };
                this.A0d = r1;
                c0m02 = r1;
            }
            C0X5 c0x54 = this.A0A;
            synchronized (c0x54) {
                c0x54.A00 = c0m02;
            }
            this.A0j = false;
            boolean z = this.A0h;
            this.A0h = true;
            this.A0T = this.A0A.A0D();
            if (this.A0Y >= 0) {
                this.A0A.A09(this.A0b, this.A0e);
                A0R(this.A0Y, 0, false, true);
                this.A0Y = -1;
                this.A0b = null;
                this.A0e = null;
            } else if (z) {
                requestLayout();
            } else {
                A0D(this, this.A02);
            }
        }
        List list = this.A0D;
        if (list == null || list.isEmpty()) {
            return;
        }
        int size = this.A0D.size();
        for (int i3 = 0; i3 < size; i3++) {
            ((InterfaceC12360Yu) this.A0D.get(i3)).BoF(c0x53, c0x5, this);
        }
    }

    public void A0U(InterfaceC12370Yv interfaceC12370Yv) {
        List arrayList = this.A0E;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.A0E = arrayList;
        }
        arrayList.add(interfaceC12370Yv);
    }

    public void A0V(InterfaceC12370Yv interfaceC12370Yv) {
        List list = this.A0E;
        if (list != null) {
            list.remove(interfaceC12370Yv);
        }
    }

    public boolean A0Y(View view, int i, int i2, int i3, boolean z) {
        int i4;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int scrollX = view.getScrollX();
            int scrollY = view.getScrollY();
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                int i5 = i2 + scrollX;
                if (i5 >= childAt.getLeft() && i5 < childAt.getRight() && (i4 = i3 + scrollY) >= childAt.getTop() && i4 < childAt.getBottom() && A0Y(childAt, i, i5 - childAt.getLeft(), i4 - childAt.getTop(), true)) {
                    return true;
                }
            }
        }
        return z && view.canScrollHorizontally(-i);
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i) {
        if (this.A0A == null) {
            return false;
        }
        int iA01 = A01();
        int scrollX = getScrollX();
        if (i < 0) {
            if (scrollX <= ((int) (iA01 * this.A00))) {
                return false;
            }
        } else if (i <= 0 || scrollX >= ((int) (iA01 * this.A01))) {
            return false;
        }
        return true;
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof C10560Qi) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new C10560Qi();
    }

    @Override // android.view.ViewGroup
    public int getChildDrawingOrder(int i, int i2) {
        return ((C10560Qi) ((View) this.A0f.get(i2)).getLayoutParams()).A01;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) throws Resources.NotFoundException {
        int action = motionEvent.getAction() & 255;
        if (action == 3 || action == 1) {
            A0F();
            return false;
        }
        if (action != 0) {
            if (this.A0G) {
                return true;
            }
            if (this.A0I) {
                return false;
            }
        }
        if (action == 0) {
            float x = motionEvent.getX();
            this.A0K = x;
            this.A0M = x;
            float y = motionEvent.getY();
            this.A0L = y;
            this.A0N = y;
            this.A0O = motionEvent.getPointerId(0);
            this.A0I = false;
            this.A0H = true;
            this.A09.computeScrollOffset();
            if (this.A0Z == 2 && Math.abs(this.A09.getFinalX() - this.A09.getCurrX()) > this.A0P) {
                this.A09.abortAnimation();
                this.A0j = false;
                A0D(this, this.A02);
                this.A0G = true;
                ViewParent parent = getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                }
                A0P(1);
            } else if (AbstractC94824cH.A00(this.A07) == 0.0f && AbstractC94824cH.A00(this.A08) == 0.0f) {
                A0E(false);
                this.A0G = false;
            } else {
                this.A0G = true;
                A0P(1);
                if (AbstractC94824cH.A00(this.A07) != 0.0f) {
                    AbstractC94824cH.A01(this.A07, 0.0f, 1.0f - (this.A0N / getHeight()));
                }
                if (AbstractC94824cH.A00(this.A08) != 0.0f) {
                    AbstractC94824cH.A01(this.A08, 0.0f, this.A0N / getHeight());
                }
            }
        } else if (action == 2) {
            int i = this.A0O;
            if (i != -1) {
                int iFindPointerIndex = motionEvent.findPointerIndex(i);
                float x2 = motionEvent.getX(iFindPointerIndex);
                float f = x2 - this.A0M;
                float fAbs = Math.abs(f);
                float y2 = motionEvent.getY(iFindPointerIndex);
                float fAbs2 = Math.abs(y2 - this.A0L);
                if (f != 0.0f) {
                    float f2 = this.A0M;
                    if ((this.A0F || ((f2 >= this.A03 || f <= 0.0f) && (f2 <= getWidth() - this.A03 || f >= 0.0f))) && A0Y(this, (int) f, (int) x2, (int) y2, false)) {
                        this.A0M = x2;
                        this.A0N = y2;
                        this.A0I = true;
                        return false;
                    }
                }
                float f3 = this.A0a;
                if (fAbs > f3 && fAbs * 0.5f > fAbs2) {
                    this.A0G = true;
                    ViewParent parent2 = getParent();
                    if (parent2 != null) {
                        parent2.requestDisallowInterceptTouchEvent(true);
                    }
                    A0P(1);
                    float f4 = this.A0K;
                    float f5 = this.A0a;
                    this.A0M = f > 0.0f ? f4 + f5 : f4 - f5;
                    this.A0N = y2;
                    if (!this.A0J) {
                        this.A0J = true;
                    }
                } else if (fAbs2 > f3) {
                    this.A0I = true;
                }
                if (this.A0G && A0G(x2, y2)) {
                    postInvalidateOnAnimation();
                }
            }
        } else if (action == 6) {
            A0C(motionEvent);
        }
        VelocityTracker velocityTrackerObtain = this.A06;
        if (velocityTrackerObtain == null) {
            velocityTrackerObtain = VelocityTracker.obtain();
            this.A06 = velocityTrackerObtain;
        }
        velocityTrackerObtain.addMovement(motionEvent);
        return this.A0G;
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) throws Resources.NotFoundException {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(((AbsSavedState) savedState).A00);
        C0X5 c0x5 = this.A0A;
        if (c0x5 != null) {
            c0x5.A09(savedState.A01, savedState.A02);
            A0R(savedState.A00, 0, false, true);
        } else {
            this.A0Y = savedState.A00;
            this.A0b = savedState.A01;
            this.A0e = savedState.A02;
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        if (this.A0i) {
            removeViewInLayout(view);
        } else {
            super.removeView(view);
        }
    }

    public ViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.A0k = new ArrayList();
        this.A0m = new C0Qf();
        this.A0l = new Rect();
        this.A0Y = -1;
        this.A0b = null;
        this.A0e = null;
        this.A00 = -3.4028235E38f;
        this.A01 = Float.MAX_VALUE;
        this.A0X = 1;
        this.A0F = true;
        this.A0O = -1;
        this.A0h = true;
        this.A0n = new Runnable() { // from class: X.0KR
            public static final String __redex_internal_original_name = "ViewPager$3";

            @Override // java.lang.Runnable
            public void run() throws Resources.NotFoundException {
                ViewPager viewPager = this.A00;
                viewPager.A0P(0);
                ViewPager.A0D(viewPager, viewPager.A02);
            }
        };
        this.A0Z = 0;
        A0B(context);
    }

    private float A00(float f, float f2) {
        float height = f2 / getHeight();
        float width = f / getWidth();
        float fA01 = 0.0f;
        if (AbstractC94824cH.A00(this.A07) != 0.0f) {
            fA01 = -AbstractC94824cH.A01(this.A07, -width, 1.0f - height);
        } else if (AbstractC94824cH.A00(this.A08) != 0.0f) {
            fA01 = AbstractC94824cH.A01(this.A08, width, height);
        }
        return fA01 * getWidth();
    }

    private int A01() {
        return (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
    }

    private int A02(float f, int i, int i2, int i3) {
        if (Math.abs(i3) <= this.A0U || Math.abs(i2) <= this.A0W || AbstractC94824cH.A00(this.A07) != 0.0f || AbstractC94824cH.A00(this.A08) != 0.0f) {
            i += (int) (f + (i >= this.A02 ? 0.4f : 0.6f));
        } else if (i2 <= 0) {
            i++;
        }
        ArrayList arrayList = this.A0k;
        if (arrayList.size() > 0) {
            return Math.max(((C0Qf) arrayList.get(0)).A02, Math.min(i, ((C0Qf) arrayList.get(arrayList.size() - 1)).A02));
        }
        return i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:53:0x0065, code lost:
    
        return r11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private C0Qf A04() {
        float scrollX;
        float f;
        C0Qf c0Qf;
        int iA01 = A01();
        float f2 = 0.0f;
        if (iA01 > 0) {
            float f3 = iA01;
            scrollX = getScrollX() / f3;
            f = this.A04 / f3;
        } else {
            scrollX = 0.0f;
            f = 0.0f;
        }
        C0Qf c0Qf2 = null;
        float f4 = 0.0f;
        int i = -1;
        int i2 = 0;
        boolean z = true;
        while (true) {
            ArrayList arrayList = this.A0k;
            if (i2 >= arrayList.size()) {
                break;
            }
            c0Qf = (C0Qf) arrayList.get(i2);
            if (!z && c0Qf.A02 != i + 1) {
                c0Qf = this.A0m;
                c0Qf.A00 = f2 + f4 + f;
                int i3 = i + 1;
                c0Qf.A02 = i3;
                c0Qf.A01 = this.A0A.A04(i3);
                i2--;
            }
            f2 = c0Qf.A00;
            f4 = c0Qf.A01;
            float f5 = f4 + f2 + f;
            if (!z && scrollX < f2) {
                break;
            }
            if (scrollX < f5 || i2 == arrayList.size() - 1) {
                break;
            }
            i = c0Qf.A02;
            i2++;
            z = false;
            c0Qf2 = c0Qf;
        }
        return c0Qf;
    }

    private void A0A(int i, int i2, boolean z, boolean z2) throws Resources.NotFoundException {
        int scrollX;
        C0Qf c0QfA0K = A0K(i);
        int iA01 = c0QfA0K != null ? (int) (A01() * Math.max(this.A00, Math.min(c0QfA0K.A00, this.A01))) : 0;
        if (!z) {
            if (z2) {
                A08(i);
            }
            A0E(false);
            scrollTo(iA01, 0);
            A0H(iA01);
            return;
        }
        if (getChildCount() != 0) {
            Scroller scroller = this.A09;
            if (scroller == null || scroller.isFinished()) {
                scrollX = getScrollX();
            } else {
                boolean z3 = this.A0H;
                Scroller scroller2 = this.A09;
                scrollX = z3 ? scroller2.getCurrX() : scroller2.getStartX();
                this.A09.abortAnimation();
                if (this.A0J) {
                    this.A0J = false;
                }
            }
            int scrollY = getScrollY();
            int i3 = iA01 - scrollX;
            int i4 = -scrollY;
            if (i3 == 0 && i4 == 0) {
                A0E(false);
                A0D(this, this.A02);
                A0P(0);
            } else {
                if (!this.A0J) {
                    this.A0J = true;
                }
                A0P(2);
                int iA012 = A01();
                float fAbs = Math.abs(i3);
                float f = iA012;
                float f2 = iA012 / 2;
                float fSin = f2 + (f2 * ((float) Math.sin((Math.min(1.0f, (fAbs * 1.0f) / f) - 0.5f) * 0.47123894f)));
                int iAbs = Math.abs(i2);
                int iMin = Math.min(iAbs > 0 ? Math.round(Math.abs(fSin / iAbs) * 1000.0f) * 4 : (int) (((fAbs / ((f * this.A0A.A04(this.A02)) + this.A04)) + 1.0f) * 100.0f), 600);
                this.A0H = false;
                this.A09.startScroll(scrollX, scrollY, i3, i4, iMin);
                postInvalidateOnAnimation();
            }
        } else if (this.A0J) {
            this.A0J = false;
        }
        if (z2) {
            A08(i);
        }
    }

    private void A0C(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.A0O) {
            boolean zA1O = AnonymousClass001.A1O(actionIndex);
            this.A0M = motionEvent.getX(zA1O ? 1 : 0);
            this.A0O = motionEvent.getPointerId(zA1O ? 1 : 0);
            VelocityTracker velocityTracker = this.A06;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:76:0x006e, code lost:
    
        if (r1 >= r0) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x00a0, code lost:
    
        if (r1 <= r0) goto L95;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A0X(int i) {
        boolean zRequestFocus;
        int i2;
        View viewFindFocus = findFocus();
        if (viewFindFocus == this) {
            viewFindFocus = null;
        } else if (viewFindFocus != null) {
            for (ViewParent parent = viewFindFocus.getParent(); parent instanceof ViewGroup; parent = parent.getParent()) {
                if (parent == this) {
                    break;
                }
            }
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append(AnonymousClass001.A0X(viewFindFocus));
            for (ViewParent parent2 = viewFindFocus.getParent(); parent2 instanceof ViewGroup; parent2 = parent2.getParent()) {
                sbA0k.append(" => ");
                sbA0k.append(AnonymousClass001.A0X(parent2));
            }
            Log.e("ViewPager", AbstractC10760Rg.A0Z("arrowScroll tried to find focus based on non-child current focused view ", sbA0k.toString()));
            viewFindFocus = null;
        }
        View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, i);
        if (viewFindNextFocus == null || viewFindNextFocus == viewFindFocus) {
            if (i != 17 && i != 1) {
                if (i != 66 && i != 2) {
                    return false;
                }
                C0X5 c0x5 = this.A0A;
                if (c0x5 != null) {
                    zRequestFocus = true;
                    if (this.A02 < c0x5.A0D() - 1) {
                        i2 = this.A02 + 1;
                        A0S(i2, zRequestFocus);
                    }
                }
                zRequestFocus = false;
            }
            int i3 = this.A02;
            if (i3 > 0) {
                zRequestFocus = true;
                i2 = i3 - 1;
                A0S(i2, zRequestFocus);
            }
            zRequestFocus = false;
        } else {
            if (i == 17) {
                Rect rect = this.A0l;
                int i4 = A03(rect, viewFindNextFocus).left;
                int i5 = A03(rect, viewFindFocus).left;
                if (viewFindFocus != null) {
                }
            } else {
                if (i != 66) {
                    return false;
                }
                Rect rect2 = this.A0l;
                int i6 = A03(rect2, viewFindNextFocus).left;
                int i7 = A03(rect2, viewFindFocus).left;
                if (viewFindFocus != null) {
                }
            }
            zRequestFocus = viewFindNextFocus.requestFocus();
        }
        if (zRequestFocus) {
            playSoundEffect(SoundEffectConstants.getContantForFocusDirection(i));
        }
        return zRequestFocus;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList arrayList, int i, int i2) {
        C0Qf c0QfA06;
        int size = arrayList.size();
        int descendantFocusability = getDescendantFocusability();
        if (descendantFocusability != 393216) {
            for (int i3 = 0; i3 < getChildCount(); i3++) {
                View childAt = getChildAt(i3);
                if (childAt.getVisibility() == 0 && (c0QfA06 = A06(childAt)) != null && c0QfA06.A02 == this.A02) {
                    childAt.addFocusables(arrayList, i, i2);
                }
            }
            if (descendantFocusability == 262144 && size != arrayList.size()) {
                return;
            }
        }
        if (isFocusable()) {
            if ((i2 & 1) == 1 && isInTouchMode() && !isFocusableInTouchMode()) {
                return;
            }
            arrayList.add(this);
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (!checkLayoutParams(layoutParams)) {
            layoutParams = new C10560Qi();
        }
        C10560Qi c10560Qi = (C10560Qi) layoutParams;
        boolean z = c10560Qi.A04 | (view.getClass().getAnnotation(DecorView.class) != null);
        c10560Qi.A04 = z;
        if (!this.A0i) {
            super.addView(view, i, layoutParams);
        } else {
            if (z) {
                throw AnonymousClass001.A0P("Cannot add pager decor view during layout");
            }
            c10560Qi.A05 = true;
            addViewInLayout(view, i, layoutParams);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:82:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:86:? A[RETURN, SYNTHETIC] */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        boolean z;
        int i;
        if (super.dispatchKeyEvent(keyEvent)) {
            return true;
        }
        if (keyEvent.getAction() != 0) {
            return false;
        }
        int keyCode = keyEvent.getKeyCode();
        int i2 = 2;
        if (keyCode != 21) {
            if (keyCode != 22) {
                if (keyCode != 61) {
                    return false;
                }
                if (!keyEvent.hasNoModifiers()) {
                    i2 = 1;
                    if (!keyEvent.hasModifiers(1)) {
                        return false;
                    }
                }
            } else {
                if (keyEvent.hasModifiers(2)) {
                    C0X5 c0x5 = this.A0A;
                    if (c0x5 == null) {
                        return false;
                    }
                    z = true;
                    if (this.A02 >= c0x5.A0D() - 1) {
                        return false;
                    }
                    i = this.A02 + 1;
                    A0S(i, z);
                    return true;
                }
                i2 = 66;
            }
            return !A0X(i2);
        }
        if (keyEvent.hasModifiers(2)) {
            int i3 = this.A02;
            if (i3 <= 0) {
                return false;
            }
            z = true;
            i = i3 - 1;
            A0S(i, z);
            return true;
        }
        i2 = 17;
        if (!A0X(i2)) {
        }
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        C0Qf c0QfA06;
        if (accessibilityEvent.getEventType() == 4096) {
            return super.dispatchPopulateAccessibilityEvent(accessibilityEvent);
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() == 0 && (c0QfA06 = A06(childAt)) != null && c0QfA06.A02 == this.A02 && childAt.dispatchPopulateAccessibilityEvent(accessibilityEvent)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        C0X5 c0x5;
        super.draw(canvas);
        int overScrollMode = getOverScrollMode();
        boolean zDraw = false;
        if (overScrollMode != 0 && (overScrollMode != 1 || (c0x5 = this.A0A) == null || c0x5.A0D() <= 1)) {
            this.A07.finish();
            this.A08.finish();
            return;
        }
        if (!this.A07.isFinished()) {
            int iSave = canvas.save();
            int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
            int width = getWidth();
            canvas.rotate(270.0f);
            canvas.translate((-height) + getPaddingTop(), this.A00 * width);
            this.A07.setSize(height, width);
            zDraw = false | this.A07.draw(canvas);
            canvas.restoreToCount(iSave);
        }
        if (!this.A08.isFinished()) {
            int iSave2 = canvas.save();
            int width2 = getWidth();
            int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
            canvas.rotate(90.0f);
            canvas.translate(-getPaddingTop(), (-(this.A01 + 1.0f)) * width2);
            this.A08.setSize(height2, width2);
            zDraw |= this.A08.draw(canvas);
            canvas.restoreToCount(iSave2);
        }
        if (zDraw) {
            postInvalidateOnAnimation();
        }
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        C10560Qi c10560Qi = new C10560Qi(context, attributeSet);
        c10560Qi.A00 = 0.0f;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, A0o);
        c10560Qi.A02 = typedArrayObtainStyledAttributes.getInteger(0, 48);
        typedArrayObtainStyledAttributes.recycle();
        return c10560Qi;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        int iA06 = C0DX.A06(-782663130);
        super.onAttachedToWindow();
        this.A0h = true;
        C0DX.A0C(-1814596170, iA06);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(1408290646);
        removeCallbacks(this.A0n);
        Scroller scroller = this.A09;
        if (scroller != null && !scroller.isFinished()) {
            this.A09.abortAnimation();
        }
        super.onDetachedFromWindow();
        C0DX.A0C(753494652, iA06);
    }

    /* JADX WARN: Removed duplicated region for block: B:79:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x006e  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onLayout(boolean z, int i, int i2, int i3, int i4) throws Resources.NotFoundException {
        boolean z2;
        C0Qf c0QfA06;
        int iMax;
        int measuredWidth;
        int iMax2;
        int measuredHeight;
        int childCount = getChildCount();
        int i5 = i3 - i;
        int i6 = i4 - i2;
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = getPaddingRight();
        int paddingBottom = getPaddingBottom();
        int scrollX = getScrollX();
        int i7 = 0;
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = getChildAt(i8);
            if (childAt.getVisibility() != 8) {
                C10560Qi c10560Qi = (C10560Qi) childAt.getLayoutParams();
                if (c10560Qi.A04) {
                    int i9 = c10560Qi.A02;
                    int i10 = i9 & 7;
                    int i11 = i9 & 112;
                    if (i10 != 1) {
                        if (i10 == 3) {
                            measuredWidth = childAt.getMeasuredWidth() + paddingLeft;
                        } else if (i10 != 5) {
                            measuredWidth = paddingLeft;
                        } else {
                            iMax = (i5 - paddingRight) - childAt.getMeasuredWidth();
                            paddingRight += childAt.getMeasuredWidth();
                        }
                        if (i11 == 16) {
                            if (i11 == 48) {
                                measuredHeight = childAt.getMeasuredHeight() + paddingTop;
                            } else if (i11 != 80) {
                                measuredHeight = paddingTop;
                            } else {
                                iMax2 = (i6 - paddingBottom) - childAt.getMeasuredHeight();
                                paddingBottom += childAt.getMeasuredHeight();
                            }
                            int i12 = paddingLeft + scrollX;
                            childAt.layout(i12, paddingTop, childAt.getMeasuredWidth() + i12, childAt.getMeasuredHeight() + paddingTop);
                            i7++;
                            paddingTop = measuredHeight;
                            paddingLeft = measuredWidth;
                        } else {
                            iMax2 = Math.max((i6 - childAt.getMeasuredHeight()) / 2, paddingTop);
                        }
                        measuredHeight = paddingTop;
                        paddingTop = iMax2;
                        int i122 = paddingLeft + scrollX;
                        childAt.layout(i122, paddingTop, childAt.getMeasuredWidth() + i122, childAt.getMeasuredHeight() + paddingTop);
                        i7++;
                        paddingTop = measuredHeight;
                        paddingLeft = measuredWidth;
                    } else {
                        iMax = Math.max((i5 - childAt.getMeasuredWidth()) / 2, paddingLeft);
                    }
                    measuredWidth = paddingLeft;
                    paddingLeft = iMax;
                    if (i11 == 16) {
                    }
                    measuredHeight = paddingTop;
                    paddingTop = iMax2;
                    int i1222 = paddingLeft + scrollX;
                    childAt.layout(i1222, paddingTop, childAt.getMeasuredWidth() + i1222, childAt.getMeasuredHeight() + paddingTop);
                    i7++;
                    paddingTop = measuredHeight;
                    paddingLeft = measuredWidth;
                }
            }
        }
        int i13 = (i5 - paddingLeft) - paddingRight;
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt2 = getChildAt(i14);
            if (childAt2.getVisibility() != 8) {
                C10560Qi c10560Qi2 = (C10560Qi) childAt2.getLayoutParams();
                if (!c10560Qi2.A04 && (c0QfA06 = A06(childAt2)) != null) {
                    float f = i13;
                    int i15 = ((int) (c0QfA06.A00 * f)) + paddingLeft;
                    if (c10560Qi2.A05) {
                        c10560Qi2.A05 = false;
                        childAt2.measure(View.MeasureSpec.makeMeasureSpec((int) (f * c10560Qi2.A00), Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING), View.MeasureSpec.makeMeasureSpec((i6 - paddingTop) - paddingBottom, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING));
                    }
                    childAt2.layout(i15, paddingTop, childAt2.getMeasuredWidth() + i15, childAt2.getMeasuredHeight() + paddingTop);
                }
            }
        }
        this.A0Q = i7;
        if (this.A0h) {
            z2 = false;
            A0A(this.A02, 0, false, false);
        } else {
            z2 = false;
        }
        this.A0h = z2;
    }

    @Override // android.view.ViewGroup
    public boolean onRequestFocusInDescendants(int i, Rect rect) {
        C0Qf c0QfA06;
        int childCount = getChildCount();
        int i2 = childCount - 1;
        int i3 = -1;
        int i4 = -1;
        if ((i & 2) != 0) {
            i3 = childCount;
            i2 = 0;
            i4 = 1;
        }
        while (i2 != i3) {
            View childAt = getChildAt(i2);
            if (childAt.getVisibility() == 0 && (c0QfA06 = A06(childAt)) != null && c0QfA06.A02 == this.A02 && childAt.requestFocus(i, rect)) {
                return true;
            }
            i2 += i4;
        }
        return false;
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.A00 = this.A02;
        C0X5 c0x5 = this.A0A;
        if (c0x5 != null) {
            savedState.A01 = c0x5.A05();
        }
        return savedState;
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        int iA06 = C0DX.A06(-2075028882);
        super.onSizeChanged(i, i2, i3, i4);
        if (i != i3) {
            int i5 = this.A04;
            A09(i, i3, i5, i5);
        }
        C0DX.A0C(-1549034334, iA06);
    }

    /* JADX WARN: Removed duplicated region for block: B:119:0x00cc  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent) throws Resources.NotFoundException {
        int i;
        boolean zA0F;
        EdgeEffect edgeEffect;
        int iA05 = C0DX.A05(-649692108);
        int actionIndex = 0;
        if (motionEvent.getAction() != 0 || motionEvent.getEdgeFlags() == 0) {
            C0X5 c0x5 = this.A0A;
            if (c0x5 != null && c0x5.A0D() != 0) {
                VelocityTracker velocityTrackerObtain = this.A06;
                if (velocityTrackerObtain == null) {
                    velocityTrackerObtain = VelocityTracker.obtain();
                    this.A06 = velocityTrackerObtain;
                }
                velocityTrackerObtain.addMovement(motionEvent);
                int action = motionEvent.getAction() & 255;
                if (action != 0) {
                    if (action != 1) {
                        if (action == 2) {
                            if (!this.A0G) {
                                int iFindPointerIndex = motionEvent.findPointerIndex(this.A0O);
                                if (iFindPointerIndex != -1) {
                                    float x = motionEvent.getX(iFindPointerIndex);
                                    float fAbs = Math.abs(x - this.A0M);
                                    float y = motionEvent.getY(iFindPointerIndex);
                                    float fAbs2 = Math.abs(y - this.A0N);
                                    if (fAbs > this.A0a && fAbs > fAbs2) {
                                        this.A0G = true;
                                        ViewParent parent = getParent();
                                        if (parent != null) {
                                            parent.requestDisallowInterceptTouchEvent(true);
                                        }
                                        float f = this.A0K;
                                        float f2 = x - f;
                                        float f3 = this.A0a;
                                        this.A0M = f2 > 0.0f ? f + f3 : f - f3;
                                        this.A0N = y;
                                        A0P(1);
                                        if (!this.A0J) {
                                            this.A0J = true;
                                        }
                                        ViewParent parent2 = getParent();
                                        if (parent2 != null) {
                                            parent2.requestDisallowInterceptTouchEvent(true);
                                        }
                                    }
                                }
                                zA0F = A0F();
                            }
                            if (this.A0G) {
                                int iFindPointerIndex2 = motionEvent.findPointerIndex(this.A0O);
                                zA0F = A0G(motionEvent.getX(iFindPointerIndex2), motionEvent.getY(iFindPointerIndex2));
                            }
                        } else if (action != 3) {
                            if (action == 5) {
                                actionIndex = motionEvent.getActionIndex();
                                this.A0M = motionEvent.getX(actionIndex);
                            } else if (action == 6) {
                                A0C(motionEvent);
                                this.A0M = motionEvent.getX(motionEvent.findPointerIndex(this.A0O));
                            }
                        } else if (this.A0G) {
                            A0A(this.A02, 0, true, false);
                            zA0F = A0F();
                        }
                        if (zA0F) {
                            postInvalidateOnAnimation();
                        }
                    } else if (this.A0G) {
                        VelocityTracker velocityTracker = this.A06;
                        velocityTracker.computeCurrentVelocity(SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE, this.A0V);
                        int xVelocity = (int) velocityTracker.getXVelocity(this.A0O);
                        this.A0j = true;
                        int iA01 = A01();
                        int scrollX = getScrollX();
                        C0Qf c0QfA04 = A04();
                        float f4 = iA01;
                        int i2 = c0QfA04.A02;
                        int iA02 = A02(((scrollX / f4) - c0QfA04.A00) / (c0QfA04.A01 + (this.A04 / f4)), i2, xVelocity, (int) (motionEvent.getX(motionEvent.findPointerIndex(this.A0O)) - this.A0K));
                        A0R(iA02, xVelocity, true, true);
                        zA0F = A0F();
                        if (iA02 == i2) {
                            if (zA0F) {
                                if (AbstractC94824cH.A00(this.A08) != 0.0f) {
                                    edgeEffect = this.A08;
                                    xVelocity = -xVelocity;
                                } else {
                                    if (AbstractC94824cH.A00(this.A07) != 0.0f) {
                                        edgeEffect = this.A07;
                                    }
                                    postInvalidateOnAnimation();
                                }
                                edgeEffect.onAbsorb(xVelocity);
                                postInvalidateOnAnimation();
                            }
                        } else if (zA0F) {
                        }
                    }
                    C0DX.A0B(-878972735, iA05);
                    return true;
                }
                this.A09.abortAnimation();
                this.A0j = false;
                A0D(this, this.A02);
                float x2 = motionEvent.getX();
                this.A0K = x2;
                this.A0M = x2;
                float y2 = motionEvent.getY();
                this.A0L = y2;
                this.A0N = y2;
                this.A0O = motionEvent.getPointerId(actionIndex);
                C0DX.A0B(-878972735, iA05);
                return true;
            }
            i = -576202369;
        } else {
            i = -961796525;
        }
        C0DX.A0B(i, iA05);
        return false;
    }

    @Override // android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }

    public ViewPager(Context context) {
        super(context);
        this.A0k = AnonymousClass001.A0t();
        this.A0m = new C0Qf();
        this.A0l = new Rect();
        this.A0Y = -1;
        this.A0b = null;
        this.A0e = null;
        this.A00 = -3.4028235E38f;
        this.A01 = Float.MAX_VALUE;
        this.A0X = 1;
        this.A0F = true;
        this.A0O = -1;
        this.A0h = true;
        this.A0n = new Runnable() { // from class: X.0KR
            public static final String __redex_internal_original_name = "ViewPager$3";

            @Override // java.lang.Runnable
            public void run() throws Resources.NotFoundException {
                ViewPager viewPager = this.A00;
                viewPager.A0P(0);
                ViewPager.A0D(viewPager, viewPager.A02);
            }
        };
        this.A0Z = 0;
        A0B(context);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new C10560Qi();
    }
}
