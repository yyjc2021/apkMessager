package p000X;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$layout.C01932;
import com.facebook.orca.R$style.C01942;
import com.facebook.resources.p103ui.FbTextView;
import java.util.Set;

/* renamed from: X.Ho2, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37336Ho2 extends ListView {
    public static final int[] A0D;
    public static final int[] A0E;
    public static final int[] A0F;
    public float A00;
    public int A01;
    public int A02;
    public int A03;
    public FbTextView A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;
    public int A08;
    public int A09;
    public final Set A0A;
    public final Set A0B;
    public final Set A0C;

    static {
        int[] iArrA1Z = AbstractC36435HSq.A1Z();
        // fill-array-data instruction
        iArrA1Z[0] = 16842916;
        iArrA1Z[1] = 16842918;
        A0F = iArrA1Z;
        A0D = new int[]{R.attr.state_first};
        A0E = new int[]{R.attr.state_last};
    }

    public C37336Ho2(Context context) {
        super(context, null, com.facebook.orca.R.attr._name_removed__res_0x7f040ab9);
        this.A05 = false;
        this.A06 = true;
        this.A07 = false;
        FbUserSession fbUserSessionA0N = AbstractC93754aD.A0N(context);
        this.A0A = C272118f.A02(21);
        this.A0B = AbstractC272018e.A0A(16454);
        this.A0C = C1C7.A07(fbUserSessionA0N, 47);
        Resources resources = getResources();
        this.A01 = resources.getDimensionPixelSize(C01882._name_removed__res_0x7f190039);
        this.A03 = resources.getDimensionPixelSize(C01882._name_removed__res_0x7f190057);
        this.A00 = 5.0f;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, AbstractC43441vY.A1v, com.facebook.orca.R.attr._name_removed__res_0x7f040ab9, C01942._name_removed__res_0x7f1f06b2);
        this.A01 = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, this.A01);
        this.A03 = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, this.A03);
        this.A00 = typedArrayObtainStyledAttributes.getFloat(1, this.A00);
        typedArrayObtainStyledAttributes.recycle();
        this.A04 = (FbTextView) LayoutInflater.from(context).inflate(C01932._name_removed__res_0x7f1e0211, (ViewGroup) this, false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        Context context = getContext();
        AbstractC93744aC.A17(context);
        for (C44G c44g : this.A0A) {
            AnonymousClass039.A00(context, Activity.class);
            c44g.Caf(motionEvent);
        }
        for (C44G c44g2 : this.A0B) {
            AnonymousClass039.A00(context, Activity.class);
            c44g2.Caf(motionEvent);
        }
        for (C44G c44g3 : this.A0C) {
            AnonymousClass039.A00(context, Activity.class);
            c44g3.Caf(motionEvent);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public int[] onCreateDrawableState(int i) {
        int[] iArr;
        if (!isPressed()) {
            return super.onCreateDrawableState(i);
        }
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i + 2);
        int childCount = getChildCount();
        int iPointToPosition = pointToPosition(this.A08, this.A09) - getFirstVisiblePosition();
        int i2 = childCount - 1;
        if (iPointToPosition == 0) {
            iArr = iPointToPosition == i2 ? A0F : A0D;
        } else {
            if (iPointToPosition != i2) {
                return iArrOnCreateDrawableState;
            }
            iArr = A0E;
        }
        View.mergeDrawableStates(iArrOnCreateDrawableState, iArr);
        return iArrOnCreateDrawableState;
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        ListAdapter adapter = getAdapter();
        if (adapter != null) {
            int count = adapter.getCount();
            accessibilityNodeInfo.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(count, 1, false, 0));
            if (count > 0) {
                accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_TO_POSITION);
            }
        }
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int iA0L;
        if (motionEvent.getActionMasked() == 0) {
            this.A08 = AbstractC36435HSq.A0K(motionEvent);
            iA0L = AbstractC36435HSq.A0L(motionEvent);
        } else {
            iA0L = -1;
            this.A08 = -1;
        }
        this.A09 = iA0L;
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.View
    public void onMeasure(int i, int i2) throws Resources.NotFoundException {
        int dimensionPixelSize;
        int i3;
        Resources resources = getResources();
        int i4 = resources.getDisplayMetrics().widthPixels;
        if (this.A06) {
            int i5 = this.A02;
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(i5 > 0 ? Math.min(i5, i4) : i4, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING), i2);
        }
        ListAdapter adapter = getAdapter();
        int i6 = 0;
        ListAdapter wrappedAdapter = adapter;
        if (adapter instanceof HeaderViewListAdapter) {
            wrappedAdapter = ((HeaderViewListAdapter) wrappedAdapter).getWrappedAdapter();
            dimensionPixelSize = resources.getDimensionPixelSize(C01882._name_removed__res_0x7f19005b);
        } else {
            dimensionPixelSize = 0;
        }
        boolean z = wrappedAdapter instanceof MenuC37281HmM;
        if (z) {
            MenuC37281HmM menuC37281HmM = (MenuC37281HmM) wrappedAdapter;
            boolean z2 = this.A05;
            if (menuC37281HmM.A05 != z2) {
                menuC37281HmM.A05 = z2;
                AbstractC17590kg.A00(menuC37281HmM, -1817407976);
            }
        }
        float count = wrappedAdapter == null ? 0.0f : wrappedAdapter.getCount();
        if (dimensionPixelSize > 0) {
            count += 1.0f;
        }
        float f = this.A00;
        if (count > f) {
            count = f - 0.5f;
        }
        if (dimensionPixelSize > 0) {
            count -= 1.0f;
        }
        int size = View.MeasureSpec.getSize(i2);
        int iA0H = AbstractC36438HSt.A0H(this) + dimensionPixelSize;
        int iMakeMeasureSpec = z ? View.MeasureSpec.makeMeasureSpec((!this.A07 || (i3 = this.A02) <= 0) ? i4 : Math.min(i3, i4), Integer.MIN_VALUE) : View.MeasureSpec.makeMeasureSpec(0, 0);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(size, 0);
        int count2 = adapter.getCount();
        int dividerHeight = getDividerHeight();
        if (this.A05 || !this.A06) {
            View view = null;
            int i7 = 0;
            while (true) {
                if (i6 >= count2) {
                    i4 = i7;
                    break;
                }
                view = wrappedAdapter.getView(i6, view, this);
                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                this.A03 = view.getMeasuredHeight();
                if (this.A05 && i6 < count) {
                    iA0H += view.getMeasuredHeight();
                    if (i6 > 0) {
                        iA0H += dividerHeight;
                    }
                }
                int measuredWidth = view.getMeasuredWidth();
                int i8 = this.A01;
                if (i8 != 0 && measuredWidth % i8 != 0) {
                    measuredWidth = ((measuredWidth / i8) + 1) * i8;
                }
                if (measuredWidth >= i4) {
                    if (i6 >= count) {
                        break;
                    } else {
                        i7 = i4;
                    }
                } else if (measuredWidth > i7) {
                    i7 = measuredWidth;
                }
                i6++;
            }
        } else {
            i4 = 0;
        }
        if (!this.A05) {
            iA0H += (int) ((this.A03 * count) + (dividerHeight * (count - 1.0f)));
        }
        int iMin = Math.min(iA0H, size);
        int iMax = Math.max(i4, getSuggestedMinimumWidth());
        int i9 = this.A02;
        boolean z3 = this.A06;
        if (i9 > 0) {
            if (z3) {
                iMax = getMeasuredWidth();
            }
            iMax = Math.min(i9, iMax);
        } else if (z3) {
            iMax = getMeasuredWidth();
        }
        if (!this.A06) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(iMax, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING), View.MeasureSpec.makeMeasureSpec(iMin, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING));
        }
        setMeasuredDimension(iMax, iMin);
    }
}
