package androidx.coordinatorlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.customview.view.AbsSavedState;
import com.facebook.orca.R;
import com.facebook.orca.R$style.C01942;
import com.google.android.material.appbar.AppBarLayout;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import p000X.AbstractC10760Rg;
import p000X.AbstractC125825w4;
import p000X.AnonymousClass001;
import p000X.AnonymousClass065;
import p000X.C0A1;
import p000X.C0AH;
import p000X.C0B7;
import p000X.C0B9;
import p000X.C0DX;
import p000X.C0KX;
import p000X.C0SJ;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C1v2;
import p000X.C3NG;
import p000X.C43011ui;
import p000X.C43191v1;
import p000X.C43461va;
import p000X.C63812up;
import p000X.C64882wl;
import p000X.InterfaceC09240Jp;
import p000X.InterfaceC09790Ms;
import p000X.InterfaceC11400Ue;
import p000X.InterfaceC45291yq;

/* loaded from: classes2.dex */
public class CoordinatorLayout extends ViewGroup implements InterfaceC09240Jp, C0KX {
    public static final String A0J;
    public static final ThreadLocal A0K;
    public static final Comparator A0L;
    public static final Class[] A0M;
    public static final InterfaceC09790Ms A0N;
    public ViewGroup.OnHierarchyChangeListener A00;
    public C3NG A01;
    public C0A1 A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;
    public Drawable A06;
    public View A07;
    public View A08;
    public InterfaceC11400Ue A09;
    public boolean A0A;
    public int[] A0B;
    public final C43191v1 A0C;
    public final List A0D;
    public final int[] A0E;
    public final C0B7 A0F;
    public final List A0G;
    public final int[] A0H;
    public final int[] A0I;

    @Retention(RetentionPolicy.RUNTIME)
    @Deprecated
    public @interface DefaultBehavior {
        Class value();
    }

    public final class SavedState extends AbsSavedState {
        public static final Parcelable.Creator CREATOR = new C63812up(0);
        public SparseArray A00;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            int i = parcel.readInt();
            int[] iArr = new int[i];
            parcel.readIntArray(iArr);
            Parcelable[] parcelableArray = parcel.readParcelableArray(classLoader);
            SparseArray sparseArray = new SparseArray(i);
            this.A00 = sparseArray;
            for (int i2 = 0; i2 < i; i2++) {
                sparseArray.append(iArr[i2], parcelableArray[i2]);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            SparseArray sparseArray = this.A00;
            int size = sparseArray != null ? sparseArray.size() : 0;
            parcel.writeInt(size);
            int[] iArr = new int[size];
            Parcelable[] parcelableArr = new Parcelable[size];
            for (int i2 = 0; i2 < size; i2++) {
                iArr[i2] = this.A00.keyAt(i2);
                parcelableArr[i2] = this.A00.valueAt(i2);
            }
            parcel.writeIntArray(iArr);
            parcel.writeParcelableArray(parcelableArr, i);
        }
    }

    static {
        Package r1 = CoordinatorLayout.class.getPackage();
        A0J = r1 != null ? r1.getName() : null;
        A0L = new C43011ui();
        A0M = new Class[]{Context.class, AttributeSet.class};
        A0K = new ThreadLocal();
        A0N = new AnonymousClass065(12);
    }

    public CoordinatorLayout(Context context) {
        this(context, null);
    }

    private int A00(int i) {
        StringBuilder sbA0k;
        int[] iArr = this.A0B;
        if (iArr == null) {
            sbA0k = AnonymousClass001.A0k();
            sbA0k.append("No keylines defined for ");
            sbA0k.append(this);
            sbA0k.append(" - attempted index lookup ");
            sbA0k.append(i);
        } else {
            if (i >= 0 && i < iArr.length) {
                return iArr[i];
            }
            sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Keyline index ");
            sbA0k.append(i);
            sbA0k.append(" out of range for ");
            sbA0k.append(this);
        }
        Log.e("CoordinatorLayout", sbA0k.toString());
        return 0;
    }

    public static Rect A01() {
        Rect rect = (Rect) A0N.A3k();
        return rect == null ? new Rect() : rect;
    }

    public static C43461va A02(View view) {
        C43461va c43461va = (C43461va) view.getLayoutParams();
        if (!c43461va.A0B) {
            if (view instanceof InterfaceC45291yq) {
                c43461va.A01(new AppBarLayout.Behavior());
            } else {
                Class<?> superclass = view.getClass();
                while (true) {
                    if (superclass == null) {
                        break;
                    }
                    DefaultBehavior defaultBehavior = (DefaultBehavior) superclass.getAnnotation(DefaultBehavior.class);
                    if (defaultBehavior == null) {
                        superclass = superclass.getSuperclass();
                    } else {
                        try {
                            c43461va.A01((Behavior) defaultBehavior.value().getDeclaredConstructor(null).newInstance(null));
                            break;
                        } catch (Exception e) {
                            Log.e("CoordinatorLayout", AbstractC10760Rg.A0k("Default behavior class ", defaultBehavior.value().getName(), " could not be instantiated. Did you forget a default constructor?"), e);
                        }
                    }
                }
            }
            c43461va.A0B = true;
        }
        return c43461va;
    }

    private void A03() {
        View view = this.A07;
        if (view != null) {
            Behavior behavior = C18N.A0H(view).A0A;
            if (behavior != null) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                behavior.onTouchEvent(this, this.A07, motionEventObtain);
                motionEventObtain.recycle();
            }
            this.A07 = null;
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            getChildAt(i).getLayoutParams();
        }
        this.A0A = false;
    }

    private void A04() {
        if (!getFitsSystemWindows()) {
            C0B9.A00(this, null);
            return;
        }
        InterfaceC11400Ue c64882wl = this.A09;
        if (c64882wl == null) {
            c64882wl = new C64882wl(this, 0);
            this.A09 = c64882wl;
        }
        C0B9.A00(this, c64882wl);
        setSystemUiVisibility(1280);
    }

    public static void A05(Rect rect) {
        rect.setEmpty();
        A0N.Cmm(rect);
    }

    public static void A06(Rect rect, Rect rect2, C43461va c43461va, int i, int i2, int i3) {
        int i4 = c43461va.A02;
        if (i4 == 0) {
            i4 = 17;
        }
        int absoluteGravity = Gravity.getAbsoluteGravity(i4, i);
        int i5 = c43461va.A00;
        if ((i5 & 7) == 0) {
            i5 |= 8388611;
        }
        if ((i5 & 112) == 0) {
            i5 |= 48;
        }
        int absoluteGravity2 = Gravity.getAbsoluteGravity(i5, i);
        int i6 = absoluteGravity & 7;
        int i7 = absoluteGravity & 112;
        int i8 = absoluteGravity2 & 7;
        int i9 = absoluteGravity2 & 112;
        int iWidth = i8 != 1 ? i8 != 5 ? rect.left : rect.right : rect.left + (rect.width() / 2);
        int iHeight = i9 != 16 ? i9 != 80 ? rect.top : rect.bottom : rect.top + (rect.height() / 2);
        if (i6 == 1) {
            iWidth -= i2 / 2;
        } else if (i6 != 5) {
            iWidth -= i2;
        }
        if (i7 == 16) {
            iHeight -= i3 / 2;
        } else if (i7 != 80) {
            iHeight -= i3;
        }
        rect2.set(iWidth, iHeight, i2 + iWidth, i3 + iHeight);
    }

    private void A07(Rect rect, C43461va c43461va, int i, int i2) {
        int width = getWidth();
        int height = getHeight();
        int iMax = Math.max(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) c43461va).leftMargin, Math.min(rect.left, ((width - getPaddingRight()) - i) - ((ViewGroup.MarginLayoutParams) c43461va).rightMargin));
        int iMax2 = Math.max(getPaddingTop() + ((ViewGroup.MarginLayoutParams) c43461va).topMargin, Math.min(rect.top, ((height - getPaddingBottom()) - i2) - ((ViewGroup.MarginLayoutParams) c43461va).bottomMargin));
        rect.set(iMax, iMax2, i + iMax, i2 + iMax2);
    }

    private boolean A08(MotionEvent motionEvent, int i) {
        int actionMasked = motionEvent.getActionMasked();
        List list = this.A0G;
        list.clear();
        boolean zIsChildrenDrawingOrderEnabled = isChildrenDrawingOrderEnabled();
        int childCount = getChildCount();
        for (int i2 = childCount - 1; i2 >= 0; i2--) {
            list.add(getChildAt(zIsChildrenDrawingOrderEnabled ? getChildDrawingOrder(childCount, i2) : i2));
        }
        Collections.sort(list, A0L);
        int size = list.size();
        MotionEvent motionEventObtain = null;
        boolean zOnTouchEvent = false;
        for (int i3 = 0; i3 < size; i3++) {
            View view = (View) list.get(i3);
            Behavior behavior = ((C43461va) view.getLayoutParams()).A0A;
            if (zOnTouchEvent) {
                if (actionMasked != 0 && behavior != null) {
                    if (motionEventObtain == null) {
                        motionEventObtain = MotionEvent.obtain(motionEvent);
                        motionEventObtain.setAction(3);
                    }
                    if (i != 0) {
                        behavior.onTouchEvent(this, view, motionEventObtain);
                    } else {
                        behavior.onInterceptTouchEvent(this, view, motionEventObtain);
                    }
                }
            } else if (behavior != null) {
                zOnTouchEvent = i != 0 ? behavior.onTouchEvent(this, view, motionEvent) : behavior.onInterceptTouchEvent(this, view, motionEvent);
                if (zOnTouchEvent) {
                    this.A07 = view;
                    if (actionMasked != 3 && actionMasked != 1) {
                        for (int i4 = 0; i4 < i3; i4++) {
                            View view2 = (View) list.get(i4);
                            Behavior behavior2 = C18N.A0H(view2).A0A;
                            if (behavior2 != null) {
                                if (motionEventObtain == null) {
                                    motionEventObtain = MotionEvent.obtain(motionEvent);
                                    motionEventObtain.setAction(3);
                                }
                                if (i != 0) {
                                    behavior2.onTouchEvent(this, view2, motionEventObtain);
                                } else {
                                    behavior2.onInterceptTouchEvent(this, view2, motionEventObtain);
                                }
                            }
                        }
                    }
                }
            }
        }
        list.clear();
        if (motionEventObtain != null) {
            motionEventObtain.recycle();
        }
        return zOnTouchEvent;
    }

    public List A09(View view) {
        C0SJ c0sj = this.A0C.A00;
        int size = c0sj.size();
        ArrayList arrayListA0q = null;
        for (int i = 0; i < size; i++) {
            AbstractCollection abstractCollection = (AbstractCollection) c0sj.A06(i);
            if (abstractCollection != null && abstractCollection.contains(view)) {
                arrayListA0q = C18O.A0q(arrayListA0q);
                arrayListA0q.add(c0sj.A04(i));
            }
        }
        return arrayListA0q == null ? Collections.emptyList() : arrayListA0q;
    }

    /* JADX WARN: Removed duplicated region for block: B:265:0x023d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A0A(int i) {
        int i2;
        boolean zOnDependentViewChanged;
        boolean z;
        C43461va c43461vaA0H;
        int i3;
        boolean z2;
        int width;
        int i4;
        int i5;
        int i6;
        int height;
        int i7;
        int i8;
        int i9;
        Behavior behavior;
        int layoutDirection = getLayoutDirection();
        List list = this.A0D;
        int size = list.size();
        Rect rectA01 = A01();
        Rect rectA012 = A01();
        Rect rectA013 = A01();
        for (int i10 = 0; i10 < size; i10++) {
            View view = (View) list.get(i10);
            C43461va c43461vaA0H2 = C18N.A0H(view);
            if (i != 0 || view.getVisibility() != 8) {
                for (int i11 = 0; i11 < i10; i11++) {
                    if (c43461vaA0H2.A08 == list.get(i11)) {
                        C43461va c43461va = (C43461va) view.getLayoutParams();
                        if (c43461va.A09 != null) {
                            Rect rectA014 = A01();
                            Rect rectA015 = A01();
                            Rect rectA016 = A01();
                            AbstractC125825w4.A01(rectA014, c43461va.A09, this);
                            if (view.isLayoutRequested() || view.getVisibility() == 8) {
                                rectA015.setEmpty();
                            } else {
                                rectA015.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
                            }
                            int measuredWidth = view.getMeasuredWidth();
                            int measuredHeight = view.getMeasuredHeight();
                            A06(rectA014, rectA016, c43461va, layoutDirection, measuredWidth, measuredHeight);
                            boolean z3 = (rectA016.left == rectA015.left && rectA016.top == rectA015.top) ? false : true;
                            A07(rectA016, c43461va, measuredWidth, measuredHeight);
                            int i12 = rectA016.left - rectA015.left;
                            int i13 = rectA016.top - rectA015.top;
                            if (i12 != 0) {
                                view.offsetLeftAndRight(i12);
                            }
                            if (i13 != 0) {
                                view.offsetTopAndBottom(i13);
                            }
                            if (z3 && (behavior = c43461va.A0A) != null) {
                                behavior.onDependentViewChanged(this, view, c43461va.A09);
                            }
                            A05(rectA014);
                            A05(rectA015);
                            A05(rectA016);
                        }
                    }
                }
                if (view.isLayoutRequested() || view.getVisibility() == 8) {
                    rectA012.setEmpty();
                } else {
                    AbstractC125825w4.A01(rectA012, view, this);
                }
                if (c43461vaA0H2.A03 != 0 && !rectA012.isEmpty()) {
                    int absoluteGravity = Gravity.getAbsoluteGravity(c43461vaA0H2.A03, layoutDirection);
                    int i14 = absoluteGravity & 112;
                    if (i14 == 48) {
                        rectA01.top = Math.max(rectA01.top, rectA012.bottom);
                    } else if (i14 == 80) {
                        rectA01.bottom = Math.max(rectA01.bottom, getHeight() - rectA012.top);
                    }
                    int i15 = absoluteGravity & 7;
                    if (i15 == 3) {
                        rectA01.left = Math.max(rectA01.left, rectA012.right);
                    } else if (i15 == 5) {
                        rectA01.right = Math.max(rectA01.right, getWidth() - rectA012.left);
                    }
                }
                if (c43461vaA0H2.A01 != 0 && view.getVisibility() == 0 && view.isLaidOut() && view.getWidth() > 0 && view.getHeight() > 0) {
                    C43461va c43461vaA0H3 = C18N.A0H(view);
                    Behavior behavior2 = c43461vaA0H3.A0A;
                    Rect rectA017 = A01();
                    Rect rectA018 = A01();
                    rectA018.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
                    if (behavior2 != null) {
                        behavior2.getInsetDodgeRect(this, view, rectA017);
                    }
                    rectA017.set(rectA018);
                    A05(rectA018);
                    if (!rectA017.isEmpty()) {
                        int absoluteGravity2 = Gravity.getAbsoluteGravity(c43461vaA0H3.A01, layoutDirection);
                        int i16 = 0;
                        if ((absoluteGravity2 & 48) != 48 || (i8 = (rectA017.top - ((ViewGroup.MarginLayoutParams) c43461vaA0H3).topMargin) - c43461vaA0H3.A07) >= (i9 = rectA01.top)) {
                            z = false;
                        } else {
                            int i17 = i9 - i8;
                            C43461va c43461vaA0H4 = C18N.A0H(view);
                            int i18 = c43461vaA0H4.A07;
                            if (i18 != i17) {
                                view.offsetTopAndBottom(i17 - i18);
                                c43461vaA0H4.A07 = i17;
                            }
                            z = true;
                        }
                        if ((absoluteGravity2 & 80) == 80 && (height = ((getHeight() - rectA017.bottom) - ((ViewGroup.MarginLayoutParams) c43461vaA0H3).bottomMargin) + c43461vaA0H3.A07) < (i7 = rectA01.bottom)) {
                            int i19 = height - i7;
                            C43461va c43461vaA0H5 = C18N.A0H(view);
                            int i20 = c43461vaA0H5.A07;
                            if (i20 != i19) {
                                view.offsetTopAndBottom(i19 - i20);
                                c43461vaA0H5.A07 = i19;
                            }
                        } else if (!z && (i3 = (c43461vaA0H = C18N.A0H(view)).A07) != 0) {
                            view.offsetTopAndBottom(-i3);
                            c43461vaA0H.A07 = 0;
                        }
                        if ((absoluteGravity2 & 3) != 3 || (i5 = (rectA017.left - ((ViewGroup.MarginLayoutParams) c43461vaA0H3).leftMargin) - c43461vaA0H3.A06) >= (i6 = rectA01.left)) {
                            z2 = false;
                        } else {
                            int i21 = i6 - i5;
                            C43461va c43461vaA0H6 = C18N.A0H(view);
                            int i22 = c43461vaA0H6.A06;
                            if (i22 != i21) {
                                view.offsetLeftAndRight(i21 - i22);
                                c43461vaA0H6.A06 = i21;
                            }
                            z2 = true;
                        }
                        if ((absoluteGravity2 & 5) == 5 && (width = ((getWidth() - rectA017.right) - ((ViewGroup.MarginLayoutParams) c43461vaA0H3).rightMargin) + c43461vaA0H3.A06) < (i4 = rectA01.right)) {
                            i16 = width - i4;
                        } else if (!z2) {
                        }
                        C43461va c43461vaA0H7 = C18N.A0H(view);
                        int i23 = c43461vaA0H7.A06;
                        if (i23 != i16) {
                            view.offsetLeftAndRight(i16 - i23);
                            c43461vaA0H7.A06 = i16;
                        }
                    }
                    A05(rectA017);
                }
                if (i != 2) {
                    rectA013.set(C18N.A0H(view).A0F);
                    if (!rectA013.equals(rectA012)) {
                        C18N.A0H(view).A0F.set(rectA012);
                        for (i2 = i10 + 1; i2 < size; i2++) {
                            View view2 = (View) list.get(i2);
                            C43461va c43461vaA0H8 = C18N.A0H(view2);
                            Behavior behavior3 = c43461vaA0H8.A0A;
                            if (behavior3 != null && behavior3.layoutDependsOn(this, view2, view)) {
                                if (i == 0) {
                                    if (c43461vaA0H8.A0E) {
                                        zOnDependentViewChanged = false;
                                    }
                                    c43461vaA0H8.A0E = zOnDependentViewChanged;
                                } else if (i == 2) {
                                    behavior3.onDependentViewRemoved(this, view2, view);
                                }
                                zOnDependentViewChanged = behavior3.onDependentViewChanged(this, view2, view);
                                if (i == 1) {
                                    c43461vaA0H8.A0E = zOnDependentViewChanged;
                                }
                            }
                        }
                    }
                } else {
                    while (i2 < size) {
                    }
                }
            }
        }
        A05(rectA01);
        A05(rectA012);
        A05(rectA013);
    }

    public void A0B(View view, int i) {
        Rect rectA01;
        Rect rectA012;
        C43461va c43461va = (C43461va) view.getLayoutParams();
        View view2 = c43461va.A09;
        if (view2 != null) {
            rectA01 = A01();
            rectA012 = A01();
            try {
                AbstractC125825w4.A01(rectA01, view2, this);
                C43461va c43461vaA0H = C18N.A0H(view);
                int measuredWidth = view.getMeasuredWidth();
                int measuredHeight = view.getMeasuredHeight();
                A06(rectA01, rectA012, c43461vaA0H, i, measuredWidth, measuredHeight);
                A07(rectA012, c43461vaA0H, measuredWidth, measuredHeight);
                view.layout(rectA012.left, rectA012.top, rectA012.right, rectA012.bottom);
            } finally {
                A05(rectA01);
                A05(rectA012);
            }
        } else {
            if (c43461va.A05 != -1) {
                throw AnonymousClass001.A0P("An anchor may not be changed after CoordinatorLayout measurement begins before layout is complete.");
            }
            int i2 = c43461va.A04;
            if (i2 >= 0) {
                C43461va c43461vaA0H2 = C18N.A0H(view);
                int i3 = c43461vaA0H2.A02;
                if (i3 == 0) {
                    i3 = 8388661;
                }
                int absoluteGravity = Gravity.getAbsoluteGravity(i3, i);
                int i4 = absoluteGravity & 7;
                int i5 = absoluteGravity & 112;
                int width = getWidth();
                int height = getHeight();
                int measuredWidth2 = view.getMeasuredWidth();
                int measuredHeight2 = view.getMeasuredHeight();
                if (i == 1) {
                    i2 = width - i2;
                }
                int iA00 = A00(i2) - measuredWidth2;
                if (i4 == 1) {
                    iA00 += measuredWidth2 / 2;
                } else if (i4 == 5) {
                    iA00 += measuredWidth2;
                }
                int i6 = 0;
                if (i5 == 16) {
                    i6 = 0 + (measuredHeight2 / 2);
                } else if (i5 == 80) {
                    i6 = measuredHeight2;
                }
                int iMax = Math.max(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) c43461vaA0H2).leftMargin, Math.min(iA00, ((width - getPaddingRight()) - measuredWidth2) - ((ViewGroup.MarginLayoutParams) c43461vaA0H2).rightMargin));
                int iMax2 = Math.max(getPaddingTop() + ((ViewGroup.MarginLayoutParams) c43461vaA0H2).topMargin, Math.min(i6, ((height - getPaddingBottom()) - measuredHeight2) - ((ViewGroup.MarginLayoutParams) c43461vaA0H2).bottomMargin));
                view.layout(iMax, iMax2, measuredWidth2 + iMax, measuredHeight2 + iMax2);
                return;
            }
            C43461va c43461va2 = (C43461va) view.getLayoutParams();
            rectA01 = A01();
            rectA01.set(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) c43461va2).leftMargin, getPaddingTop() + ((ViewGroup.MarginLayoutParams) c43461va2).topMargin, (getWidth() - getPaddingRight()) - ((ViewGroup.MarginLayoutParams) c43461va2).rightMargin, (getHeight() - getPaddingBottom()) - ((ViewGroup.MarginLayoutParams) c43461va2).bottomMargin);
            if (this.A02 != null && getFitsSystemWindows() && !view.getFitsSystemWindows()) {
                rectA01.left += this.A02.A00.A0B().A01;
                rectA01.top += this.A02.A00.A0B().A03;
                rectA01.right -= this.A02.A00.A0B().A02;
                rectA01.bottom -= this.A02.A00.A0B().A00;
            }
            rectA012 = A01();
            int i7 = c43461va2.A02;
            if ((i7 & 7) == 0) {
                i7 |= 8388611;
            }
            if ((i7 & 112) == 0) {
                i7 |= 48;
            }
            Gravity.apply(i7, view.getMeasuredWidth(), view.getMeasuredHeight(), rectA01, rectA012, i);
            view.layout(rectA012.left, rectA012.top, rectA012.right, rectA012.bottom);
        }
    }

    public void A0C(View view, int i, int i2, int i3, int i4) {
        measureChildWithMargins(view, i, i2, i3, i4);
    }

    public boolean A0D(View view, int i, int i2) {
        Rect rectA01 = A01();
        AbstractC125825w4.A01(rectA01, view, this);
        try {
            return rectA01.contains(i, i2);
        } finally {
            A05(rectA01);
        }
    }

    @Override // p000X.InterfaceC09240Jp
    public void CGz(View view, int[] iArr, int i, int i2, int i3) {
        Behavior behavior;
        int childCount = getChildCount();
        boolean z = false;
        int iMax = 0;
        int iMax2 = 0;
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            if (childAt.getVisibility() != 8) {
                C43461va c43461vaA0H = C18N.A0H(childAt);
                if ((i3 != 0 ? c43461vaA0H.A0C : c43461vaA0H.A0D) && (behavior = c43461vaA0H.A0A) != null) {
                    int[] iArr2 = this.A0H;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    behavior.onNestedPreScroll(this, childAt, view, i, i2, iArr2, i3);
                    int i5 = iArr2[0];
                    iMax = i > 0 ? Math.max(iMax, i5) : Math.min(iMax, i5);
                    int i6 = iArr2[1];
                    iMax2 = i2 > 0 ? Math.max(iMax2, i6) : Math.min(iMax2, i6);
                    z = true;
                }
            }
        }
        iArr[0] = iMax;
        iArr[1] = iMax2;
        if (z) {
            A0A(1);
        }
    }

    @Override // p000X.InterfaceC09240Jp
    public void CH0(View view, int i, int i2, int i3, int i4, int i5) {
        CH1(view, this.A0I, i, i2, i3, i4, 0);
    }

    @Override // p000X.C0KX
    public void CH1(View view, int[] iArr, int i, int i2, int i3, int i4, int i5) {
        Behavior behavior;
        int childCount = getChildCount();
        boolean z = false;
        int iMax = 0;
        int iMax2 = 0;
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            if (childAt.getVisibility() != 8) {
                C43461va c43461vaA0H = C18N.A0H(childAt);
                if ((i5 != 0 ? c43461vaA0H.A0C : c43461vaA0H.A0D) && (behavior = c43461vaA0H.A0A) != null) {
                    int[] iArr2 = this.A0H;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    behavior.onNestedScroll(this, childAt, view, i, i2, i3, i4, i5, iArr2);
                    int i7 = iArr2[0];
                    iMax = i3 > 0 ? Math.max(iMax, i7) : Math.min(iMax, i7);
                    int i8 = iArr2[1];
                    iMax2 = i4 > 0 ? Math.max(iMax2, i8) : Math.min(iMax2, i8);
                    z = true;
                }
            }
        }
        iArr[0] = iArr[0] + iMax;
        iArr[1] = iArr[1] + iMax2;
        if (z) {
            A0A(1);
        }
    }

    @Override // p000X.InterfaceC09240Jp
    public void CH2(View view, View view2, int i, int i2) {
        Behavior behavior;
        C0B7 c0b7 = this.A0F;
        if (i2 == 1) {
            c0b7.A00 = i;
        } else {
            c0b7.A01 = i;
        }
        this.A08 = view2;
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            C43461va c43461vaA0H = C18N.A0H(childAt);
            if ((i2 != 0 ? c43461vaA0H.A0C : c43461vaA0H.A0D) && (behavior = c43461vaA0H.A0A) != null) {
                behavior.onNestedScrollAccepted(this, childAt, view, view2, i, i2);
            }
        }
    }

    @Override // p000X.InterfaceC09240Jp
    public boolean CW0(View view, View view2, int i, int i2) {
        boolean zOnStartNestedScroll;
        int childCount = getChildCount();
        boolean z = false;
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt.getVisibility() != 8) {
                C43461va c43461va = (C43461va) childAt.getLayoutParams();
                Behavior behavior = c43461va.A0A;
                if (behavior != null) {
                    zOnStartNestedScroll = behavior.onStartNestedScroll(this, childAt, view, view2, i, i2);
                    z |= zOnStartNestedScroll;
                } else {
                    zOnStartNestedScroll = false;
                }
                if (i2 != 0) {
                    c43461va.A0C = zOnStartNestedScroll;
                } else {
                    c43461va.A0D = zOnStartNestedScroll;
                }
            }
        }
        return z;
    }

    @Override // p000X.InterfaceC09240Jp
    public void CX3(View view, int i) {
        C0B7 c0b7 = this.A0F;
        if (i == 1) {
            c0b7.A00 = 0;
        } else {
            c0b7.A01 = 0;
        }
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            C43461va c43461vaA0H = C18N.A0H(childAt);
            if (i != 0 ? c43461vaA0H.A0C : c43461vaA0H.A0D) {
                Behavior behavior = c43461vaA0H.A0A;
                if (behavior != null) {
                    behavior.onStopNestedScroll(this, childAt, view, i);
                }
                if (i != 0) {
                    c43461vaA0H.A0C = false;
                } else {
                    c43461vaA0H.A0D = false;
                }
                c43461vaA0H.A0E = false;
            }
        }
        this.A08 = null;
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof C43461va) && super.checkLayoutParams(layoutParams);
    }

    /* JADX WARN: Code restructure failed: missing block: B:83:0x002b, code lost:
    
        if (r1 != 123) goto L84;
     */
    /* JADX WARN: Removed duplicated region for block: B:109:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x00de A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:121:0x00bf A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x003c A[LOOP:2: B:88:0x0036->B:90:0x003c, LOOP_END] */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int height;
        int height2;
        View focusedChild;
        int[] iArr;
        int i;
        boolean zDispatchKeyEvent = super.dispatchKeyEvent(keyEvent);
        if (!zDispatchKeyEvent && keyEvent.getAction() == 0) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode == 19) {
                if (!keyEvent.isAltPressed()) {
                    height = (int) (getHeight() * 0.2f);
                }
                height2 = -height;
                focusedChild = this;
                while (true) {
                    if (focusedChild != null) {
                    }
                }
                zDispatchKeyEvent = true;
                CW0(this, focusedChild, 2, 1);
                iArr = this.A0E;
                CGz(focusedChild, iArr, 0, height2, 1);
                int i2 = iArr[1];
                iArr[0] = 0;
                iArr[1] = 0;
                CH1(focusedChild, iArr, 0, i2, 0, height2, 1);
                CX3(focusedChild, 1);
                if (iArr[1] > 0) {
                }
            } else if (keyCode != 20) {
                if (keyCode != 62) {
                    if (keyCode != 92) {
                        if (keyCode != 93) {
                            if (keyCode != 122) {
                            }
                            int height3 = 0;
                            for (i = 0; i < getChildCount(); i++) {
                                View childAt = getChildAt(i);
                                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) childAt.getLayoutParams();
                                height3 += childAt.getHeight() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
                            }
                            height2 = -height3;
                        }
                    }
                } else if (keyEvent.isShiftPressed()) {
                    int height32 = 0;
                    while (i < getChildCount()) {
                    }
                    height2 = -height32;
                } else {
                    int height4 = 0;
                    for (int i3 = 0; i3 < getChildCount(); i3++) {
                        View childAt2 = getChildAt(i3);
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) childAt2.getLayoutParams();
                        height4 += childAt2.getHeight() + marginLayoutParams2.topMargin + marginLayoutParams2.bottomMargin;
                    }
                    height2 = height4 - getHeight();
                }
                focusedChild = this;
                while (true) {
                    if (focusedChild != null) {
                        focusedChild = null;
                        break;
                    }
                    if (focusedChild.isFocused()) {
                        break;
                    }
                    focusedChild = focusedChild instanceof ViewGroup ? ((ViewGroup) focusedChild).getFocusedChild() : null;
                }
                zDispatchKeyEvent = true;
                CW0(this, focusedChild, 2, 1);
                iArr = this.A0E;
                CGz(focusedChild, iArr, 0, height2, 1);
                int i22 = iArr[1];
                iArr[0] = 0;
                iArr[1] = 0;
                CH1(focusedChild, iArr, 0, i22, 0, height2, 1);
                CX3(focusedChild, 1);
                if (iArr[1] > 0) {
                    return false;
                }
            } else {
                height2 = !keyEvent.isAltPressed() ? (int) (getHeight() * 0.2f) : getHeight();
                focusedChild = this;
                while (true) {
                    if (focusedChild != null) {
                    }
                }
                zDispatchKeyEvent = true;
                CW0(this, focusedChild, 2, 1);
                iArr = this.A0E;
                CGz(focusedChild, iArr, 0, height2, 1);
                int i222 = iArr[1];
                iArr[0] = 0;
                iArr[1] = 0;
                CH1(focusedChild, iArr, 0, i222, 0, height2, 1);
                CX3(focusedChild, 1);
                if (iArr[1] > 0) {
                }
            }
            height = getHeight();
            height2 = -height;
            focusedChild = this;
            while (true) {
                if (focusedChild != null) {
                }
            }
            zDispatchKeyEvent = true;
            CW0(this, focusedChild, 2, 1);
            iArr = this.A0E;
            CGz(focusedChild, iArr, 0, height2, 1);
            int i2222 = iArr[1];
            iArr[0] = 0;
            iArr[1] = 0;
            CH1(focusedChild, iArr, 0, i2222, 0, height2, 1);
            CX3(focusedChild, 1);
            if (iArr[1] > 0) {
            }
        }
        return zDispatchKeyEvent;
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j) {
        view.getLayoutParams();
        return super.drawChild(canvas, view, j);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.A06;
        if (drawable != null && drawable.isStateful() && drawable.setState(drawableState)) {
            invalidate();
        }
    }

    @Override // android.view.ViewGroup
    public /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new C43461va(-2, -2);
    }

    @Override // android.view.ViewGroup
    public /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C43461va ? new C43461va((C43461va) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new C43461va((ViewGroup.MarginLayoutParams) layoutParams) : new C43461va(layoutParams);
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        C0B7 c0b7 = this.A0F;
        return c0b7.A01 | c0b7.A00;
    }

    @Override // android.view.View
    public int getSuggestedMinimumHeight() {
        return Math.max(super.getSuggestedMinimumHeight(), getPaddingTop() + getPaddingBottom());
    }

    @Override // android.view.View
    public int getSuggestedMinimumWidth() {
        return Math.max(super.getSuggestedMinimumWidth(), getPaddingLeft() + getPaddingRight());
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        int iA06 = C0DX.A06(-1150113293);
        super.onAttachedToWindow();
        A03();
        if (this.A05) {
            if (this.A01 == null) {
                this.A01 = new C3NG(this);
            }
            getViewTreeObserver().addOnPreDrawListener(this.A01);
        }
        if (this.A02 == null && getFitsSystemWindows()) {
            requestApplyInsets();
        }
        this.A04 = true;
        C0DX.A0C(-1230308864, iA06);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(-2145637674);
        super.onDetachedFromWindow();
        A03();
        if (this.A05 && this.A01 != null) {
            getViewTreeObserver().removeOnPreDrawListener(this.A01);
        }
        View view = this.A08;
        if (view != null) {
            onStopNestedScroll(view);
        }
        this.A04 = false;
        C0DX.A0C(-1487264345, iA06);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Drawable drawable;
        C0A1 c0a1;
        int i;
        super.onDraw(canvas);
        if (!this.A03 || (drawable = this.A06) == null || (c0a1 = this.A02) == null || (i = c0a1.A00.A0B().A03) <= 0) {
            return;
        }
        drawable.setBounds(0, 0, getWidth(), i);
        drawable.draw(canvas);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            A03();
        }
        boolean zA08 = A08(motionEvent, 0);
        if (actionMasked == 1 || actionMasked == 3) {
            this.A07 = null;
            A03();
        }
        return zA08;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        Behavior behavior;
        int layoutDirection = getLayoutDirection();
        List list = this.A0D;
        int size = list.size();
        for (int i5 = 0; i5 < size; i5++) {
            View view = (View) list.get(i5);
            if (view.getVisibility() != 8 && ((behavior = ((C43461va) view.getLayoutParams()).A0A) == null || !behavior.onLayoutChild(this, view, layoutDirection))) {
                A0B(view, layoutDirection);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:209:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:311:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:335:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x02c4  */
    /* JADX WARN: Removed duplicated region for block: B:342:0x02ce  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onMeasure(int i, int i2) {
        boolean z;
        int iMax;
        int iMakeMeasureSpec;
        int iMakeMeasureSpec2;
        Behavior behavior;
        int i3;
        boolean z2;
        View viewFindViewById;
        View view;
        int i4;
        View childAt;
        int layoutDirection;
        int absoluteGravity;
        Behavior behavior2;
        List list = this.A0D;
        list.clear();
        C43191v1 c43191v1 = this.A0C;
        C0SJ c0sj = c43191v1.A00;
        int size = c0sj.size();
        for (int i5 = 0; i5 < size; i5++) {
            AbstractCollection abstractCollection = (AbstractCollection) c0sj.A06(i5);
            if (abstractCollection != null) {
                abstractCollection.clear();
                c43191v1.A01.Cmm(abstractCollection);
            }
        }
        c0sj.clear();
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt2 = getChildAt(i6);
            C43461va c43461vaA02 = A02(childAt2);
            if (c43461vaA02.A05 == -1) {
                view = null;
            } else {
                View view2 = c43461vaA02.A09;
                if (view2 == null || view2.getId() != c43461vaA02.A05) {
                    viewFindViewById = findViewById(c43461vaA02.A05);
                    c43461vaA02.A09 = viewFindViewById;
                    view = null;
                    if (viewFindViewById == null) {
                        if (viewFindViewById != this) {
                            for (ViewParent parent = viewFindViewById.getParent(); parent != this && parent != null; parent = parent.getParent()) {
                                if (parent != childAt2) {
                                    if (parent instanceof View) {
                                        viewFindViewById = parent;
                                    }
                                } else if (!isInEditMode()) {
                                    throw AnonymousClass001.A0P("Anchor must not be a descendant of the anchored view");
                                }
                            }
                            c43461vaA02.A08 = viewFindViewById;
                        } else if (!isInEditMode()) {
                            throw AnonymousClass001.A0P("View can not be anchored to the the parent CoordinatorLayout");
                        }
                    } else if (!isInEditMode()) {
                        StringBuilder sbA0k = AnonymousClass001.A0k();
                        sbA0k.append("Could not find CoordinatorLayout descendant view with id ");
                        sbA0k.append(getResources().getResourceName(c43461vaA02.A05));
                        throw C18P.A0d(childAt2, " to anchor view ", sbA0k);
                    }
                } else {
                    viewFindViewById = c43461vaA02.A09;
                    for (ViewParent parent2 = viewFindViewById.getParent(); parent2 != this; parent2 = parent2.getParent()) {
                        if (parent2 == null || parent2 == childAt2) {
                            c43461vaA02.A08 = null;
                            c43461vaA02.A09 = null;
                            viewFindViewById = findViewById(c43461vaA02.A05);
                            c43461vaA02.A09 = viewFindViewById;
                            view = null;
                            if (viewFindViewById == null) {
                            }
                        } else {
                            if (parent2 instanceof View) {
                                viewFindViewById = parent2;
                            }
                        }
                    }
                    c43461vaA02.A08 = viewFindViewById;
                }
                if (!c0sj.containsKey(childAt2)) {
                    c0sj.put(childAt2, null);
                }
                for (i4 = 0; i4 < childCount; i4++) {
                    if (i4 != i6 && ((childAt = getChildAt(i4)) == c43461vaA02.A08 || (((absoluteGravity = Gravity.getAbsoluteGravity(((C43461va) childAt.getLayoutParams()).A03, (layoutDirection = getLayoutDirection()))) != 0 && (Gravity.getAbsoluteGravity(c43461vaA02.A01, layoutDirection) & absoluteGravity) == absoluteGravity) || ((behavior2 = c43461vaA02.A0A) != null && behavior2.layoutDependsOn(this, childAt2, childAt))))) {
                        if (!c0sj.containsKey(childAt) && !c0sj.containsKey(childAt)) {
                            c0sj.put(childAt, null);
                        }
                        if (!c0sj.containsKey(childAt) || !c0sj.containsKey(childAt2)) {
                            throw AnonymousClass001.A0L("All nodes must be present in the graph before being added as an edge");
                        }
                        AbstractCollection abstractCollectionA0t = (AbstractCollection) c0sj.get(childAt);
                        if (abstractCollectionA0t == null) {
                            abstractCollectionA0t = (AbstractCollection) c43191v1.A01.A3k();
                            if (abstractCollectionA0t == null) {
                                abstractCollectionA0t = AnonymousClass001.A0t();
                            }
                            c0sj.put(childAt, abstractCollectionA0t);
                        }
                        abstractCollectionA0t.add(childAt2);
                    }
                }
            }
            c43461vaA02.A08 = view;
            c43461vaA02.A09 = view;
            if (!c0sj.containsKey(childAt2)) {
            }
            while (i4 < childCount) {
            }
        }
        ArrayList arrayList = c43191v1.A02;
        arrayList.clear();
        HashSet hashSet = c43191v1.A03;
        hashSet.clear();
        int size2 = c0sj.size();
        for (int i7 = 0; i7 < size2; i7++) {
            C43191v1.A00(c43191v1, c0sj.A04(i7), arrayList, hashSet);
        }
        list.addAll(arrayList);
        Collections.reverse(list);
        int childCount2 = getChildCount();
        boolean z3 = false;
        int i8 = 0;
        loop6: while (true) {
            if (i8 >= childCount2) {
                break;
            }
            View childAt3 = getChildAt(i8);
            int size3 = c0sj.size();
            for (int i9 = 0; i9 < size3; i9++) {
                AbstractCollection abstractCollection2 = (AbstractCollection) c0sj.A06(i9);
                if (abstractCollection2 != null && abstractCollection2.contains(childAt3)) {
                    z3 = true;
                    break loop6;
                }
            }
            i8++;
        }
        if (z3 != this.A05) {
            boolean z4 = this.A04;
            if (z3) {
                if (z4) {
                    if (this.A01 == null) {
                        this.A01 = new C3NG(this);
                    }
                    getViewTreeObserver().addOnPreDrawListener(this.A01);
                }
                z2 = true;
            } else {
                if (z4 && this.A01 != null) {
                    getViewTreeObserver().removeOnPreDrawListener(this.A01);
                }
                z2 = false;
            }
            this.A05 = z2;
        }
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = getPaddingRight();
        int paddingBottom = getPaddingBottom();
        int layoutDirection2 = getLayoutDirection();
        boolean z5 = layoutDirection2 == 1;
        int mode = View.MeasureSpec.getMode(i);
        int size4 = View.MeasureSpec.getSize(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size5 = View.MeasureSpec.getSize(i2);
        int i10 = paddingLeft + paddingRight;
        int i11 = paddingTop + paddingBottom;
        int suggestedMinimumWidth = getSuggestedMinimumWidth();
        int suggestedMinimumHeight = getSuggestedMinimumHeight();
        if (this.A02 != null) {
            z = getFitsSystemWindows();
        }
        int size6 = list.size();
        int iCombineMeasuredStates = 0;
        for (int i12 = 0; i12 < size6; i12++) {
            View view3 = (View) list.get(i12);
            if (view3.getVisibility() != 8) {
                C43461va c43461va = (C43461va) view3.getLayoutParams();
                if (c43461va.A04 < 0 || mode == 0) {
                    iMax = 0;
                    if (!z || view3.getFitsSystemWindows()) {
                        iMakeMeasureSpec = i;
                        iMakeMeasureSpec2 = i2;
                    } else {
                        int i13 = this.A02.A00.A0B().A01 + this.A02.A00.A0B().A02;
                        int i14 = this.A02.A00.A0B().A03 + this.A02.A00.A0B().A00;
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size4 - i13, mode);
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(size5 - i14, mode2);
                    }
                    behavior = c43461va.A0A;
                    if (behavior != null || !behavior.onMeasureChild(this, view3, iMakeMeasureSpec, iMax, iMakeMeasureSpec2, 0)) {
                        A0C(view3, iMakeMeasureSpec, iMax, iMakeMeasureSpec2, 0);
                    }
                    suggestedMinimumWidth = Math.max(suggestedMinimumWidth, i10 + view3.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) c43461va).leftMargin + ((ViewGroup.MarginLayoutParams) c43461va).rightMargin);
                    suggestedMinimumHeight = Math.max(suggestedMinimumHeight, i11 + view3.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c43461va).topMargin + ((ViewGroup.MarginLayoutParams) c43461va).bottomMargin);
                    iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, view3.getMeasuredState());
                } else {
                    int iA00 = A00(c43461va.A04);
                    int i15 = c43461va.A02;
                    if (i15 == 0) {
                        i15 = 8388661;
                    }
                    int absoluteGravity2 = Gravity.getAbsoluteGravity(i15, layoutDirection2) & 7;
                    if (absoluteGravity2 == 3) {
                        i3 = z5 ? iA00 - paddingLeft : (size4 - paddingRight) - iA00;
                    } else {
                        if (absoluteGravity2 == 5) {
                            if (z5) {
                            }
                        }
                        iMax = 0;
                        if (z) {
                            iMakeMeasureSpec = i;
                            iMakeMeasureSpec2 = i2;
                            behavior = c43461va.A0A;
                            if (behavior != null) {
                                A0C(view3, iMakeMeasureSpec, iMax, iMakeMeasureSpec2, 0);
                                suggestedMinimumWidth = Math.max(suggestedMinimumWidth, i10 + view3.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) c43461va).leftMargin + ((ViewGroup.MarginLayoutParams) c43461va).rightMargin);
                                suggestedMinimumHeight = Math.max(suggestedMinimumHeight, i11 + view3.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c43461va).topMargin + ((ViewGroup.MarginLayoutParams) c43461va).bottomMargin);
                                iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, view3.getMeasuredState());
                            }
                        }
                    }
                    iMax = Math.max(0, i3);
                    if (z) {
                    }
                }
            }
        }
        setMeasuredDimension(View.resolveSizeAndState(suggestedMinimumWidth, i, (-16777216) & iCombineMeasuredStates), View.resolveSizeAndState(suggestedMinimumHeight, i2, iCombineMeasuredStates << 16));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f, float f2, boolean z) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() != 8) {
                childAt.getLayoutParams();
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f, float f2) {
        Behavior behavior;
        int childCount = getChildCount();
        boolean zOnNestedPreFling = false;
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() != 8) {
                C43461va c43461vaA0H = C18N.A0H(childAt);
                if (c43461vaA0H.A0D && (behavior = c43461vaA0H.A0A) != null) {
                    zOnNestedPreFling |= behavior.onNestedPreFling(this, childAt, view, f, f2);
                }
            }
        }
        return zOnNestedPreFling;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        CGz(view, iArr, i, i2, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        CH0(view, i, i2, i3, i4, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScrollAccepted(View view, View view2, int i) {
        CH2(view, view2, i, 0);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        Parcelable parcelable2;
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(((AbsSavedState) savedState).A00);
        SparseArray sparseArray = savedState.A00;
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            int id = childAt.getId();
            Behavior behavior = A02(childAt).A0A;
            if (id != -1 && behavior != null && (parcelable2 = (Parcelable) sparseArray.get(id)) != null) {
                behavior.onRestoreInstanceState(this, childAt, parcelable2);
            }
        }
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        Parcelable parcelableOnSaveInstanceState;
        Parcelable.Creator creator = SavedState.CREATOR;
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        SparseArray sparseArray = new SparseArray();
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            int id = childAt.getId();
            Behavior behavior = ((C43461va) childAt.getLayoutParams()).A0A;
            if (id != -1 && behavior != null && (parcelableOnSaveInstanceState = behavior.onSaveInstanceState(this, childAt)) != null) {
                sparseArray.append(id, parcelableOnSaveInstanceState);
            }
        }
        savedState.A00 = sparseArray;
        return savedState;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(View view, View view2, int i) {
        return CW0(view, view2, i, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onStopNestedScroll(View view) {
        CX3(view, 0);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zA08;
        int iA05 = C0DX.A05(1710293130);
        int actionMasked = motionEvent.getActionMasked();
        View view = this.A07;
        boolean z = false;
        if (view != null) {
            Behavior behavior = C18N.A0H(view).A0A;
            zA08 = behavior != null ? behavior.onTouchEvent(this, this.A07, motionEvent) : false;
        } else {
            zA08 = A08(motionEvent, 1);
            if (actionMasked != 0 && zA08) {
                z = true;
            }
        }
        if (this.A07 == null || actionMasked == 3) {
            zA08 |= super.onTouchEvent(motionEvent);
        } else if (z) {
            MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
            motionEventObtain.setAction(3);
            super.onTouchEvent(motionEventObtain);
            motionEventObtain.recycle();
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.A07 = null;
            A03();
        }
        C0DX.A0B(-1448077126, iA05);
        return zA08;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        Behavior behavior = C18N.A0H(view).A0A;
        if (behavior == null || !behavior.onRequestChildRectangleOnScreen(this, view, rect, z)) {
            return super.requestChildRectangleOnScreen(view, rect, z);
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z) {
        super.requestDisallowInterceptTouchEvent(z);
        if (!z || this.A0A) {
            return;
        }
        if (this.A07 == null) {
            int childCount = getChildCount();
            MotionEvent motionEventObtain = null;
            for (int i = 0; i < childCount; i++) {
                View childAt = getChildAt(i);
                Behavior behavior = ((C43461va) childAt.getLayoutParams()).A0A;
                if (behavior != null) {
                    if (motionEventObtain == null) {
                        long jUptimeMillis = SystemClock.uptimeMillis();
                        motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                    }
                    behavior.onInterceptTouchEvent(this, childAt, motionEventObtain);
                }
            }
            if (motionEventObtain != null) {
                motionEventObtain.recycle();
            }
        }
        A03();
        this.A0A = true;
    }

    @Override // android.view.View
    public void setFitsSystemWindows(boolean z) {
        super.setFitsSystemWindows(z);
        A04();
    }

    @Override // android.view.ViewGroup
    public void setOnHierarchyChangeListener(ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener) {
        this.A00 = onHierarchyChangeListener;
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        boolean z = i == 0;
        Drawable drawable = this.A06;
        if (drawable == null || drawable.isVisible() == z) {
            return;
        }
        drawable.setVisible(z, false);
    }

    @Override // android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.A06;
    }

    public abstract class Behavior {
        public boolean blocksInteractionBelow(CoordinatorLayout coordinatorLayout, View view) {
            return false;
        }

        public boolean getInsetDodgeRect(CoordinatorLayout coordinatorLayout, View view, Rect rect) {
            return false;
        }

        public int getScrimColor(CoordinatorLayout coordinatorLayout, View view) {
            return -16777216;
        }

        public float getScrimOpacity(CoordinatorLayout coordinatorLayout, View view) {
            return 0.0f;
        }

        public boolean layoutDependsOn(CoordinatorLayout coordinatorLayout, View view, View view2) {
            return false;
        }

        public C0A1 onApplyWindowInsets(CoordinatorLayout coordinatorLayout, View view, C0A1 c0a1) {
            return c0a1;
        }

        public void onAttachedToLayoutParams(C43461va c43461va) {
        }

        public boolean onDependentViewChanged(CoordinatorLayout coordinatorLayout, View view, View view2) {
            return false;
        }

        public void onDependentViewRemoved(CoordinatorLayout coordinatorLayout, View view, View view2) {
        }

        public void onDetachedFromLayoutParams() {
        }

        public boolean onInterceptTouchEvent(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
            return false;
        }

        public abstract boolean onLayoutChild(CoordinatorLayout coordinatorLayout, View view, int i);

        public boolean onMeasureChild(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3, int i4) {
            return false;
        }

        public boolean onNestedFling(CoordinatorLayout coordinatorLayout, View view, View view2, float f, float f2, boolean z) {
            return false;
        }

        public boolean onNestedPreFling(CoordinatorLayout coordinatorLayout, View view, View view2, float f, float f2) {
            return false;
        }

        public void onNestedPreScroll(CoordinatorLayout coordinatorLayout, View view, View view2, int i, int i2, int[] iArr, int i3) {
        }

        @Deprecated
        public void onNestedScroll(CoordinatorLayout coordinatorLayout, View view, View view2, int i, int i2, int i3, int i4, int i5) {
        }

        @Deprecated
        public void onNestedScrollAccepted(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i) {
        }

        public boolean onRequestChildRectangleOnScreen(CoordinatorLayout coordinatorLayout, View view, Rect rect, boolean z) {
            return false;
        }

        public void onRestoreInstanceState(CoordinatorLayout coordinatorLayout, View view, Parcelable parcelable) {
        }

        public Parcelable onSaveInstanceState(CoordinatorLayout coordinatorLayout, View view) {
            return android.view.AbsSavedState.EMPTY_STATE;
        }

        @Deprecated
        public boolean onStartNestedScroll(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i) {
            return false;
        }

        public void onStopNestedScroll(CoordinatorLayout coordinatorLayout, View view, View view2, int i) {
        }

        public boolean onTouchEvent(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
            return false;
        }

        public boolean onStartNestedScroll(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i, int i2) {
            return false;
        }

        @Deprecated
        public void onStopNestedScroll(CoordinatorLayout coordinatorLayout, View view, View view2) {
        }

        @Deprecated
        public void onNestedScroll(CoordinatorLayout coordinatorLayout, View view, View view2, int i, int i2, int i3, int i4) {
        }

        @Deprecated
        public void onNestedPreScroll(CoordinatorLayout coordinatorLayout, View view, View view2, int i, int i2, int[] iArr) {
        }

        public void onNestedScrollAccepted(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i, int i2) {
        }

        public void onNestedScroll(CoordinatorLayout coordinatorLayout, View view, View view2, int i, int i2, int i3, int i4, int i5, int[] iArr) {
            iArr[0] = iArr[0] + i3;
            iArr[1] = iArr[1] + i4;
        }
    }

    public CoordinatorLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr._name_removed__res_0x7f0402b5);
    }

    @Override // android.view.ViewGroup
    public /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C43461va(getContext(), attributeSet);
    }

    public CoordinatorLayout(Context context, AttributeSet attributeSet, int i) {
        TypedArray typedArrayObtainStyledAttributes;
        super(context, attributeSet, i);
        this.A0D = new ArrayList();
        this.A0C = new C43191v1();
        this.A0G = new ArrayList();
        this.A0H = new int[2];
        this.A0I = new int[2];
        this.A0E = new int[2];
        this.A0F = new C0B7();
        int[] iArr = C1v2.A00;
        if (i == 0) {
            typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, 0, C01942._name_removed__res_0x7f1f06cd);
            C0AH.A07(context, typedArrayObtainStyledAttributes, attributeSet, this, iArr, 0, C01942._name_removed__res_0x7f1f06cd);
        } else {
            typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i, 0);
            C0AH.A07(context, typedArrayObtainStyledAttributes, attributeSet, this, iArr, i, 0);
        }
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        if (resourceId != 0) {
            Resources resources = context.getResources();
            this.A0B = resources.getIntArray(resourceId);
            float f = resources.getDisplayMetrics().density;
            int[] iArr2 = this.A0B;
            int length = iArr2.length;
            for (int i2 = 0; i2 < length; i2++) {
                iArr2[i2] = (int) (iArr2[i2] * f);
            }
        }
        this.A06 = typedArrayObtainStyledAttributes.getDrawable(1);
        typedArrayObtainStyledAttributes.recycle();
        A04();
        super.setOnHierarchyChangeListener(new ViewGroup.OnHierarchyChangeListener() { // from class: X.1v3
            public C1v3() {
            }

            @Override // android.view.ViewGroup.OnHierarchyChangeListener
            public void onChildViewAdded(View view, View view2) {
                ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = this.A00.A00;
                if (onHierarchyChangeListener != null) {
                    onHierarchyChangeListener.onChildViewAdded(view, view2);
                }
            }

            @Override // android.view.ViewGroup.OnHierarchyChangeListener
            public void onChildViewRemoved(View view, View view2) {
                CoordinatorLayout coordinatorLayout = this.A00;
                coordinatorLayout.A0A(2);
                ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = coordinatorLayout.A00;
                if (onHierarchyChangeListener != null) {
                    onHierarchyChangeListener.onChildViewRemoved(view, view2);
                }
            }
        });
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
    }
}
