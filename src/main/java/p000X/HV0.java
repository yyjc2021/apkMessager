package p000X;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Point;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.facebook.widget.CustomRelativeLayout;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.Map;
import java.util.PriorityQueue;

/* loaded from: classes8.dex */
public abstract class HV0 extends CustomRelativeLayout {
    public static final Comparator A0C = new Comparator() { // from class: X.6I2
        @Override // java.util.Comparator
        public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
            View view = (View) obj2;
            ViewGroup.LayoutParams layoutParams = ((View) obj).getLayoutParams();
            if (layoutParams != null) {
                C131796Ii c131796Ii = (C131796Ii) layoutParams;
                layoutParams = view.getLayoutParams();
                if (layoutParams != null) {
                    C131796Ii c131796Ii2 = (C131796Ii) layoutParams;
                    int i = c131796Ii.A00 - c131796Ii2.A00;
                    if (i != 0) {
                        return i;
                    }
                    int iCompareTo = c131796Ii.A03.compareTo(c131796Ii2.A03);
                    if (iCompareTo != 0) {
                        return iCompareTo;
                    }
                    int iCompareTo2 = c131796Ii.A04.compareTo(c131796Ii2.A04);
                    return iCompareTo2 == 0 ? c131796Ii.A01 - c131796Ii2.A01 : iCompareTo2;
                }
            }
            C24750yX.A0K(layoutParams, "null cannot be cast to non-null type com.facebook.video.plugins.common.AnchorLayout.LayoutParams");
            throw C0RU.createAndThrow();
        }
    };
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public View A06;
    public Map A07;
    public int[] A08;
    public ArrayList[] A09;
    public int A0A;
    public int A0B;

    public HV0(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.A0B = -1;
        this.A0A = -1;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC43441vY.A02);
            C24750yX.A0C(typedArrayObtainStyledAttributes);
            this.A03 = typedArrayObtainStyledAttributes.getResourceId(0, 0);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private final void A09(EnumC131806Ij enumC131806Ij, C36668HbH c36668HbH, int[] iArr) {
        char c;
        double d;
        int i;
        double d2;
        int i2;
        double dMax;
        int measuredHeight;
        int i3;
        Iterator<E> it = EnumC131816Ik.A00.iterator();
        while (it.hasNext()) {
            int iOrdinal = ((EnumC131816Ik) it.next()).ordinal();
            int i4 = iOrdinal != 2 ? iOrdinal != 1 ? 0 : c36668HbH.A05 - c36668HbH.A08[iOrdinal] : (c36668HbH.A05 - c36668HbH.A08[iOrdinal]) / 2;
            Iterator it2 = c36668HbH.A09[iOrdinal].iterator();
            C24750yX.A0C(it2);
            while (it2.hasNext()) {
                Object next = it2.next();
                C24750yX.A0C(next);
                View view = (View) next;
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                if (layoutParams == null) {
                    C24750yX.A0K(layoutParams, "null cannot be cast to non-null type com.facebook.video.plugins.common.AnchorLayout.LayoutParams");
                    throw C0RU.createAndThrow();
                }
                C131796Ii c131796Ii = (C131796Ii) layoutParams;
                boolean z = c36668HbH.A06.isHorizontal;
                int i5 = c36668HbH.A03;
                if (z) {
                    c131796Ii.A02 = new Point(i5 + i4, (c36668HbH.A04 + ((c36668HbH.A02 - view.getMeasuredHeight()) / 2)) - ((ViewGroup.MarginLayoutParams) c131796Ii).topMargin);
                    measuredHeight = ((ViewGroup.MarginLayoutParams) c131796Ii).leftMargin + view.getMeasuredWidth();
                    i3 = ((ViewGroup.MarginLayoutParams) c131796Ii).rightMargin;
                } else {
                    c131796Ii.A02 = new Point((i5 + ((c36668HbH.A02 - view.getMeasuredWidth()) / 2)) - ((ViewGroup.MarginLayoutParams) c131796Ii).leftMargin, c36668HbH.A04 + i4);
                    measuredHeight = ((ViewGroup.MarginLayoutParams) c131796Ii).topMargin + view.getMeasuredHeight();
                    i3 = ((ViewGroup.MarginLayoutParams) c131796Ii).bottomMargin;
                }
                i4 += measuredHeight + i3;
            }
        }
        switch (enumC131806Ij.ordinal()) {
            case 1:
                iArr[1] = c36668HbH.A00;
                c = 5;
                d = c36668HbH.A00;
                i = this.A05;
                dMax = Math.max(d, i);
                iArr[c] = (int) dMax;
                return;
            case 2:
                iArr[2] = c36668HbH.A04;
                c = 6;
                d2 = c36668HbH.A04;
                i2 = this.A01;
                dMax = Math.min(d2, i2);
                iArr[c] = (int) dMax;
                return;
            case 3:
                iArr[3] = c36668HbH.A01;
                c = 7;
                d = c36668HbH.A01;
                i = this.A04;
                dMax = Math.max(d, i);
                iArr[c] = (int) dMax;
                return;
            case 4:
                iArr[4] = c36668HbH.A03;
                c = '\b';
                d2 = c36668HbH.A03;
                i2 = this.A02;
                dMax = Math.min(d2, i2);
                iArr[c] = (int) dMax;
                return;
            case 5:
                c = 5;
                d = c36668HbH.A00;
                i = this.A05;
                dMax = Math.max(d, i);
                iArr[c] = (int) dMax;
                return;
            case 6:
                c = 6;
                d2 = c36668HbH.A04;
                i2 = this.A01;
                dMax = Math.min(d2, i2);
                iArr[c] = (int) dMax;
                return;
            case 7:
                c = 7;
                d = c36668HbH.A01;
                i = this.A04;
                dMax = Math.max(d, i);
                iArr[c] = (int) dMax;
                return;
            case 8:
                c = '\b';
                d2 = c36668HbH.A03;
                i2 = this.A02;
                dMax = Math.min(d2, i2);
                iArr[c] = (int) dMax;
                return;
            default:
                this.A00 += c36668HbH.A02;
                return;
        }
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        C24750yX.A0G(layoutParams, 0);
        return layoutParams instanceof C131796Ii;
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        C131796Ii c131796Ii = new C131796Ii(-1, -1);
        c131796Ii.A03 = EnumC131806Ij.A0A;
        c131796Ii.A04 = EnumC131816Ik.A02;
        return c131796Ii;
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup
    public RelativeLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        C24750yX.A0G(attributeSet, 0);
        Context context = getContext();
        C24750yX.A0C(context);
        C131796Ii c131796Ii = new C131796Ii(context, attributeSet);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC43441vY.A03);
        C24750yX.A0C(typedArrayObtainStyledAttributes);
        c131796Ii.A03 = EnumC131806Ij.values()[typedArrayObtainStyledAttributes.getInteger(2, 0)];
        c131796Ii.A00 = typedArrayObtainStyledAttributes.getInteger(0, 0);
        c131796Ii.A04 = EnumC131816Ik.values()[typedArrayObtainStyledAttributes.getInteger(1, 2)];
        typedArrayObtainStyledAttributes.recycle();
        return c131796Ii;
    }

    @Override // android.view.View
    public void invalidate() {
        super.invalidate();
        this.A0A = -1;
        this.A0B = -1;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        C24750yX.A0G(configuration, 0);
        super.onConfigurationChanged(configuration);
        requestLayout();
    }

    @Override // android.view.View
    public void onFinishInflate() {
        int iA06 = C0DX.A06(1477137075);
        super.onFinishInflate();
        int i = this.A03;
        if (i != 0) {
            View viewFindViewById = findViewById(i);
            this.A06 = viewFindViewById;
            if (viewFindViewById == null) {
                IllegalArgumentException illegalArgumentExceptionA0L = AnonymousClass001.A0L("Invalid inner view resourceId specified in layout.");
                C0DX.A0C(-1289694131, iA06);
                throw illegalArgumentExceptionA0L;
            }
        }
        C0DX.A0C(1341882416, iA06);
    }

    @Override // com.facebook.widget.CustomRelativeLayout, android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        super.onLayout(z, i, i2, i3, i4);
        int childCount = getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = getChildAt(i7);
            C24750yX.A0C(childAt);
            if (childAt.getVisibility() != 8) {
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                C24750yX.A0C(layoutParams);
                if (layoutParams instanceof C131796Ii) {
                    ViewGroup.LayoutParams layoutParams2 = childAt.getLayoutParams();
                    C24750yX.A0K(layoutParams2, "null cannot be cast to non-null type com.facebook.video.plugins.common.AnchorLayout.LayoutParams");
                    C131796Ii c131796Ii = (C131796Ii) layoutParams2;
                    if (c131796Ii.A03 != EnumC131806Ij.A0A) {
                        Point point = c131796Ii.A02;
                        if (point != null) {
                            i6 = point.x;
                            i5 = point.y;
                        } else {
                            i5 = 0;
                            i6 = 0;
                        }
                        int paddingLeft = getPaddingLeft() + i6 + ((ViewGroup.MarginLayoutParams) c131796Ii).leftMargin;
                        int paddingTop = getPaddingTop() + i5 + ((ViewGroup.MarginLayoutParams) c131796Ii).topMargin;
                        if (c131796Ii.A03 == EnumC131806Ij.A03 || c131796Ii.A03 == EnumC131806Ij.A06) {
                            paddingTop -= this.A00 / 2;
                        }
                        childAt.layout(paddingLeft, paddingTop, childAt.getMeasuredWidth() + paddingLeft, childAt.getMeasuredHeight() + paddingTop);
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:176:0x0185  */
    @Override // com.facebook.widget.CustomRelativeLayout, com.facebook.p116ui.compat.fbrelativelayout.FbRelativeLayout, android.widget.RelativeLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onMeasure(int i, int i2) {
        int measuredWidth;
        int iOrdinal;
        Point point;
        int i3;
        int i4;
        C36668HbH c36668HbHA00;
        super.onMeasure(i, i2);
        if (getChildCount() <= 0) {
            return;
        }
        int iA0J = AbstractC36438HSt.A0J(this, getMeasuredWidth());
        int iA0I = AbstractC36438HSt.A0I(this, getMeasuredHeight());
        if (iA0J != this.A0B || iA0I != this.A0A) {
            if (this.A07 == null) {
                this.A07 = new EnumMap(EnumC131806Ij.class);
                int length = EnumC131806Ij.values().length;
                ArrayList[] arrayListArr = new ArrayList[length];
                for (int i5 = 0; i5 < length; i5++) {
                    arrayListArr[i5] = new ArrayList();
                }
                this.A09 = arrayListArr;
                this.A08 = new int[length];
            }
            Map map = this.A07;
            if (map == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            ArrayList[] arrayListArr2 = this.A09;
            if (arrayListArr2 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            int[] iArr = this.A08;
            if (iArr == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            Iterator itA0u = C18O.A0u(map);
            while (itA0u.hasNext()) {
                ((AbstractCollection) itA0u.next()).clear();
            }
            int childCount = getChildCount();
            int i6 = 0;
            for (int i7 = 0; i7 < childCount; i7++) {
                View childAt = getChildAt(i7);
                C24750yX.A0C(childAt);
                if (childAt.getVisibility() != 8) {
                    ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                    C24750yX.A0C(layoutParams);
                    if (layoutParams instanceof C131796Ii) {
                        ViewGroup.LayoutParams layoutParams2 = childAt.getLayoutParams();
                        C24750yX.A0K(layoutParams2, "null cannot be cast to non-null type com.facebook.video.plugins.common.AnchorLayout.LayoutParams");
                        C131796Ii c131796Ii = (C131796Ii) layoutParams2;
                        if (c131796Ii.A03 != EnumC131806Ij.A0A) {
                            int i8 = i6 + 1;
                            c131796Ii.A01 = i6;
                            AbstractCollection priorityQueue = (AbstractCollection) map.get(c131796Ii.A03);
                            if (priorityQueue == null) {
                                priorityQueue = new PriorityQueue(4, A0C);
                                map.put(c131796Ii.A03, priorityQueue);
                            }
                            priorityQueue.add(childAt);
                            i6 = i8;
                        }
                    }
                }
            }
            for (ArrayList arrayList : arrayListArr2) {
                arrayList.clear();
            }
            View view = this.A06;
            if (view != null) {
                ViewGroup.LayoutParams layoutParams3 = view.getLayoutParams();
                if (layoutParams3 == null) {
                    C24750yX.A0K(layoutParams3, "null cannot be cast to non-null type com.facebook.video.plugins.common.AnchorLayout.LayoutParams");
                    throw C0RU.createAndThrow();
                }
                int measuredHeight = ((RelativeLayout.LayoutParams) layoutParams3).getRules()[10] == -1 ? 0 : (iA0I - view.getMeasuredHeight()) / 2;
                this.A05 = measuredHeight;
                this.A01 = measuredHeight + view.getMeasuredHeight();
                measuredWidth = (iA0J - view.getMeasuredWidth()) / 2;
            } else {
                this.A05 = 0;
                this.A01 = iA0I;
                measuredWidth = 0;
            }
            this.A04 = measuredWidth;
            int measuredWidth2 = view == null ? iA0J : (view.getMeasuredWidth() + iA0J) / 2;
            this.A02 = measuredWidth2;
            iArr[1] = 0;
            iArr[2] = iA0I;
            iArr[3] = 0;
            iArr[4] = iA0J;
            int i9 = this.A05;
            iArr[5] = i9;
            int i10 = this.A01;
            iArr[6] = i10;
            iArr[7] = this.A04;
            iArr[8] = measuredWidth2;
            iArr[10] = (i9 + i10) / 2;
            int i11 = iA0I / 2;
            iArr[9] = i11;
            this.A00 = 0;
            for (EnumC131806Ij enumC131806Ij : EnumC131806Ij.values()) {
                PriorityQueue priorityQueue2 = (PriorityQueue) map.get(enumC131806Ij);
                if (priorityQueue2 != null) {
                    if (enumC131806Ij.isHorizontal) {
                        iOrdinal = enumC131806Ij.ordinal();
                        point = new Point(iA0J / 2, iArr[iOrdinal]);
                    } else {
                        iOrdinal = enumC131806Ij.ordinal();
                        point = new Point(iArr[iOrdinal], i11);
                    }
                    int i12 = iA0J;
                    switch (iOrdinal) {
                        case 1:
                        case 2:
                            C36668HbH c36668HbH = new C36668HbH(point, enumC131806Ij, i12);
                            arrayListArr2[iOrdinal].add(c36668HbH);
                            while (!priorityQueue2.isEmpty()) {
                                View view2 = (View) priorityQueue2.poll();
                                if (view2 != null && (c36668HbHA00 = c36668HbH.A00(view2)) != null) {
                                    A09(enumC131806Ij, c36668HbH, iArr);
                                    arrayListArr2[iOrdinal].add(c36668HbHA00);
                                    c36668HbH = c36668HbHA00;
                                }
                            }
                            A09(enumC131806Ij, c36668HbH, iArr);
                            continue;
                        case 3:
                        case 4:
                            i3 = iArr[2];
                            i4 = iArr[1];
                            break;
                        case 5:
                        case 6:
                        default:
                            i3 = iArr[8];
                            i4 = iArr[7];
                            break;
                        case 7:
                        case 8:
                            i3 = iArr[6];
                            i4 = iArr[5];
                            break;
                    }
                    i12 = i3 - i4;
                    C36668HbH c36668HbH2 = new C36668HbH(point, enumC131806Ij, i12);
                    arrayListArr2[iOrdinal].add(c36668HbH2);
                    while (!priorityQueue2.isEmpty()) {
                    }
                    A09(enumC131806Ij, c36668HbH2, iArr);
                    continue;
                }
            }
        }
        this.A0A = iA0I;
        this.A0B = iA0J;
    }

    @Override // android.widget.RelativeLayout, android.view.View, android.view.ViewParent
    public void requestLayout() {
        super.requestLayout();
        this.A0A = -1;
        this.A0B = -1;
    }
}
