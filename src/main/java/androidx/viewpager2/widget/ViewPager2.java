package androidx.viewpager2.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.Gravity;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.common.dextricks.Constants;
import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;
import p000X.AbstractC10760Rg;
import p000X.AbstractC22359AkK;
import p000X.AbstractC36435HSq;
import p000X.AbstractC50863Ofy;
import p000X.AbstractC52837PuG;
import p000X.AbstractC872343z;
import p000X.AbstractC882949k;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass000;
import p000X.AnonymousClass001;
import p000X.AnonymousClass033;
import p000X.C0AH;
import p000X.C18O;
import p000X.C37631Hu6;
import p000X.C40888JWr;
import p000X.C42122Jvp;
import p000X.C48H;
import p000X.C4FK;
import p000X.C4K7;
import p000X.C51327Oqf;
import p000X.C51534Ouy;
import p000X.C51544OvA;
import p000X.C51552OvI;
import p000X.C51553OvL;
import p000X.C51558OvQ;
import p000X.C51559OvR;
import p000X.C51560OvS;
import p000X.C51561OvT;
import p000X.C51562OvU;
import p000X.C52524Por;
import p000X.C54190Qxy;
import p000X.E73;
import p000X.InterfaceC55524Rjp;
import p000X.QBK;
import p000X.QIU;
import p000X.R12;
import p000X.RLN;
import p000X.RunnableC54719RKc;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class ViewPager2 extends ViewGroup {
    public int A00;
    public int A01;
    public LinearLayoutManager A02;
    public AbstractC872343z A03;
    public RecyclerView A04;
    public C51561OvT A05;
    public C52524Por A06;
    public C51560OvS A07;
    public C51544OvA A08;
    public C40888JWr A09;
    public boolean A0A;
    public boolean A0B;
    public int A0C;
    public Parcelable A0D;
    public C51553OvL A0E;
    public C4FK A0F;
    public C51561OvT A0G;
    public boolean A0H;
    public final Rect A0I;
    public final Rect A0J;

    /* loaded from: classes8.dex */
    public final class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator CREATOR = new C42122Jvp(2);
        public int A00;
        public int A01;
        public Parcelable A02;

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.A01);
            parcel.writeInt(this.A00);
            parcel.writeParcelable(this.A02, i);
        }
    }

    public ViewPager2(Context context) {
        super(context);
        this.A0J = AbstractC36435HSq.A0Y();
        this.A0I = AbstractC36435HSq.A0Y();
        this.A05 = new C51561OvT();
        this.A0A = false;
        this.A03 = new C51558OvQ(this);
        this.A0C = -1;
        this.A0F = null;
        this.A0H = false;
        this.A0B = true;
        this.A01 = -1;
        A01(context, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void A00() throws NumberFormatException {
        C4K7 c4k7;
        if (this.A0C == -1 || (c4k7 = this.A04.A0H) == 0) {
            return;
        }
        Parcelable parcelable = this.A0D;
        if (parcelable != null) {
            if (c4k7 instanceof InterfaceC55524Rjp) {
                C51327Oqf c51327Oqf = (C51327Oqf) ((InterfaceC55524Rjp) c4k7);
                AnonymousClass033 anonymousClass033 = c51327Oqf.A06;
                if (anonymousClass033.A01() == 0) {
                    AnonymousClass033 anonymousClass0332 = c51327Oqf.A04;
                    if (anonymousClass0332.A01() == 0) {
                        Bundle bundle = (Bundle) parcelable;
                        if (bundle.getClassLoader() == null) {
                            bundle.setClassLoader(C18O.A0Q(c51327Oqf));
                        }
                        Iterator itA0z = AnonymousClass001.A0z(bundle);
                        while (itA0z.hasNext()) {
                            String strA0h = AnonymousClass001.A0h(itA0z);
                            if (strA0h.startsWith("f#")) {
                                int length = strA0h.length();
                                int length2 = "f#".length();
                                if (length > length2) {
                                    anonymousClass0332.A0D(Long.parseLong(strA0h.substring(length2)), c51327Oqf.A07.A0Y(bundle, strA0h));
                                }
                            }
                            if (strA0h.startsWith("s#")) {
                                int length3 = strA0h.length();
                                int length4 = "s#".length();
                                if (length3 > length4) {
                                    long j = Long.parseLong(strA0h.substring(length4));
                                    Parcelable parcelable2 = bundle.getParcelable(strA0h);
                                    if (C51327Oqf.A03(c51327Oqf, j)) {
                                        anonymousClass033.A0D(j, parcelable2);
                                    }
                                }
                            }
                            throw AbstractC10760Rg.A04("Unexpected key in savedState: ", strA0h);
                        }
                        if (anonymousClass0332.A01() != 0) {
                            c51327Oqf.A01 = true;
                            c51327Oqf.A02 = true;
                            c51327Oqf.A0J();
                            Handler handlerA09 = AnonymousClass001.A09();
                            RLN rln = new RLN(c51327Oqf);
                            c51327Oqf.A08.addObserver(new C54190Qxy(handlerA09, c51327Oqf, rln));
                            handlerA09.postDelayed(rln, 10000L);
                        }
                    }
                }
                throw AnonymousClass001.A0P("Expected the adapter to be 'fresh' while restoring state.");
            }
            this.A0D = null;
        }
        int iMax = Math.max(0, Math.min(this.A0C, c4k7.getItemCount() - 1));
        this.A00 = iMax;
        this.A0C = -1;
        this.A04.A0w(iMax);
        this.A09.A00();
    }

    private void A01(Context context, AttributeSet attributeSet) {
        this.A09 = new C40888JWr(this);
        C51552OvI c51552OvI = new C51552OvI(context, this);
        this.A04 = c51552OvI;
        c51552OvI.setId(View.generateViewId());
        this.A04.setDescendantFocusability(131072);
        C48H c48h = new C48H(context, this);
        this.A02 = c48h;
        this.A04.A1G(c48h);
        RecyclerView recyclerView = this.A04;
        recyclerView.A06 = ViewConfiguration.get(recyclerView.getContext()).getScaledPagingTouchSlop();
        int[] iArr = QBK.A00;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr);
        C0AH.A07(context, typedArrayObtainStyledAttributes, attributeSet, this, iArr, 0, 0);
        try {
            this.A02.A1y(typedArrayObtainStyledAttributes.getInt(0, 0));
            this.A09.A00();
            typedArrayObtainStyledAttributes.recycle();
            AbstractC22359AkK.A19(this.A04);
            this.A04.A1H(new R12(this));
            C51544OvA c51544OvA = new C51544OvA();
            c51544OvA.A08 = this;
            RecyclerView recyclerView2 = this.A04;
            c51544OvA.A05 = recyclerView2;
            c51544OvA.A04 = (LinearLayoutManager) recyclerView2.A0K;
            c51544OvA.A06 = new QIU();
            C51544OvA.A00(c51544OvA);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            this.A08 = c51544OvA;
            C52524Por c52524Por = new C52524Por();
            c52524Por.A02 = this;
            c52524Por.A01 = c51544OvA;
            c52524Por.A00 = recyclerView2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            this.A06 = c52524Por;
            C51534Ouy c51534Ouy = new C51534Ouy(this);
            this.A0E = c51534Ouy;
            c51534Ouy.A04(recyclerView2);
            this.A04.A1J(this.A08);
            C51561OvT c51561OvT = new C51561OvT();
            this.A0G = c51561OvT;
            this.A08.A07 = c51561OvT;
            C51562OvU c51562OvU = new C51562OvU(this, 1);
            C37631Hu6 c37631Hu6 = new C37631Hu6(this, 0);
            c51561OvT.A00.add(c51562OvU);
            this.A0G.A00.add(c37631Hu6);
            C40888JWr c40888JWr = this.A09;
            this.A04.setImportantForAccessibility(2);
            c40888JWr.A00 = new C51559OvR(c40888JWr);
            ViewPager2 viewPager2 = c40888JWr.A04;
            if (viewPager2.getImportantForAccessibility() == 0) {
                viewPager2.setImportantForAccessibility(1);
            }
            C51561OvT c51561OvT2 = this.A0G;
            c51561OvT2.A00.add(this.A05);
            LinearLayoutManager linearLayoutManager = this.A02;
            C51560OvS c51560OvS = new C51560OvS();
            c51560OvS.A00 = linearLayoutManager;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            this.A07 = c51560OvS;
            this.A0G.A00.add(c51560OvS);
            RecyclerView recyclerView3 = this.A04;
            attachViewToParent(recyclerView3, 0, recyclerView3.getLayoutParams());
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    public int A02() {
        int width;
        int paddingRight;
        RecyclerView recyclerView = this.A04;
        if (this.A02.A01 == 1) {
            width = recyclerView.getHeight() - recyclerView.getPaddingTop();
            paddingRight = recyclerView.getPaddingBottom();
        } else {
            width = recyclerView.getWidth() - recyclerView.getPaddingLeft();
            paddingRight = recyclerView.getPaddingRight();
        }
        return width - paddingRight;
    }

    public void A03() {
        C51553OvL c51553OvL = this.A0E;
        if (c51553OvL == null) {
            throw AnonymousClass001.A0P("Design assumption violated.");
        }
        View viewA07 = c51553OvL.A07(this.A02);
        if (viewA07 != null) {
            int iA04 = AbstractC882949k.A04(viewA07);
            if (iA04 != this.A00 && this.A08.A02 == 0) {
                this.A0G.A01(iA04);
            }
            this.A0A = false;
        }
    }

    public void A04(int i, boolean z) {
        A05(i, z);
    }

    public void A05(int i, boolean z) {
        AbstractC52837PuG abstractC52837PuG;
        C4K7 c4k7 = this.A04.A0H;
        if (c4k7 == null) {
            if (this.A0C != -1) {
                this.A0C = Math.max(i, 0);
                return;
            }
            return;
        }
        if (c4k7.getItemCount() > 0) {
            int iMin = Math.min(Math.max(i, 0), c4k7.getItemCount() - 1);
            int i2 = this.A00;
            if (iMin == i2 && this.A08.A02 == 0) {
                return;
            }
            if (iMin == i2 && z) {
                return;
            }
            double d = i2;
            this.A00 = iMin;
            this.A09.A00();
            C51544OvA c51544OvA = this.A08;
            if (c51544OvA.A02 != 0) {
                C51544OvA.A01(c51544OvA);
                QIU qiu = c51544OvA.A06;
                d = qiu.A02 + qiu.A00;
            }
            C51544OvA c51544OvA2 = this.A08;
            c51544OvA2.A00 = z ? 2 : 3;
            boolean z2 = c51544OvA2.A03 != iMin;
            c51544OvA2.A03 = iMin;
            C51544OvA.A02(c51544OvA2, 2);
            if (z2 && (abstractC52837PuG = c51544OvA2.A07) != null) {
                abstractC52837PuG.A01(iMin);
            }
            if (!z) {
                this.A04.A0w(iMin);
                return;
            }
            double d2 = iMin;
            double dA00 = AbstractC50863Ofy.A00(d2, d);
            RecyclerView recyclerView = this.A04;
            if (dA00 <= 3.0d) {
                recyclerView.A0z(iMin);
                return;
            }
            int i3 = iMin + 3;
            if (d2 > d) {
                i3 = iMin - 3;
            }
            recyclerView.A0w(i3);
            RecyclerView recyclerView2 = this.A04;
            RunnableC54719RKc runnableC54719RKc = new RunnableC54719RKc();
            runnableC54719RKc.A00 = iMin;
            runnableC54719RKc.A01 = recyclerView2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            recyclerView2.post(runnableC54719RKc);
        }
    }

    public void A06(C4K7 c4k7) throws NumberFormatException {
        C4K7 c4k72 = this.A04.A0H;
        C40888JWr c40888JWr = this.A09;
        if (c4k72 != null) {
            c4k72.DGo(c40888JWr.A00);
            c4k72.DGo(this.A03);
        }
        this.A04.A19(c4k7);
        this.A00 = 0;
        A00();
        C40888JWr c40888JWr2 = this.A09;
        c40888JWr2.A00();
        c4k7.Cm8(c40888JWr2.A00);
        c4k7.Cm8(this.A03);
    }

    @NeverInline
    public void A07(AbstractC52837PuG abstractC52837PuG) {
        this.A05.A00.add(abstractC52837PuG);
    }

    public void A08(E73 e73) {
        if (!this.A0H) {
            this.A0F = this.A04.A0J;
            this.A0H = true;
        }
        this.A04.A1D(null);
        C51560OvS c51560OvS = this.A07;
        if (e73 != c51560OvS.A01) {
            c51560OvS.A01 = e73;
            C51544OvA c51544OvA = this.A08;
            C51544OvA.A01(c51544OvA);
            QIU qiu = c51544OvA.A06;
            double d = qiu.A02 + qiu.A00;
            int i = (int) d;
            float f = (float) (d - i);
            this.A07.A02(i, f, AbstractC36435HSq.A0A(A02(), f));
        }
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i) {
        return this.A04.canScrollHorizontally(i);
    }

    @Override // android.view.View
    public boolean canScrollVertically(int i) {
        return this.A04.canScrollVertically(i);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchRestoreInstanceState(SparseArray sparseArray) throws NumberFormatException {
        Parcelable parcelable = (Parcelable) sparseArray.get(getId());
        if (parcelable instanceof SavedState) {
            int i = ((SavedState) parcelable).A01;
            sparseArray.put(this.A04.getId(), sparseArray.get(i));
            sparseArray.remove(i);
        }
        super.dispatchRestoreInstanceState(sparseArray);
        A00();
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return AnonymousClass000.A00(203);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        int itemCount;
        int i;
        int itemCount2;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        ViewPager2 viewPager2 = this.A09.A04;
        C4K7 c4k7 = viewPager2.A04.A0H;
        if (c4k7 != null) {
            boolean zA1R = AbstractC93754aD.A1R(viewPager2.A02.A01);
            i = 1;
            itemCount = c4k7.getItemCount();
            if (zA1R) {
                i = itemCount;
                itemCount = 1;
            }
        } else {
            itemCount = 0;
            i = 0;
        }
        accessibilityNodeInfo.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(i, itemCount, false, 0));
        C4K7 c4k72 = viewPager2.A04.A0H;
        if (c4k72 == null || (itemCount2 = c4k72.getItemCount()) == 0 || !viewPager2.A0B) {
            return;
        }
        if (viewPager2.A00 > 0) {
            accessibilityNodeInfo.addAction(Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED);
        }
        if (viewPager2.A00 < itemCount2 - 1) {
            accessibilityNodeInfo.addAction(4096);
        }
        accessibilityNodeInfo.setScrollable(true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int measuredWidth = this.A04.getMeasuredWidth();
        int measuredHeight = this.A04.getMeasuredHeight();
        Rect rect = this.A0J;
        rect.left = getPaddingLeft();
        rect.right = (i3 - i) - getPaddingRight();
        rect.top = getPaddingTop();
        rect.bottom = (i4 - i2) - getPaddingBottom();
        Rect rect2 = this.A0I;
        Gravity.apply(8388659, measuredWidth, measuredHeight, rect, rect2);
        this.A04.layout(rect2.left, rect2.top, rect2.right, rect2.bottom);
        if (this.A0A) {
            A03();
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        measureChild(this.A04, i, i2);
        int measuredWidth = this.A04.getMeasuredWidth();
        int measuredHeight = this.A04.getMeasuredHeight();
        int measuredState = this.A04.getMeasuredState();
        int paddingLeft = measuredWidth + getPaddingLeft() + getPaddingRight();
        int paddingTop = measuredHeight + getPaddingTop() + getPaddingBottom();
        setMeasuredDimension(View.resolveSizeAndState(Math.max(paddingLeft, getSuggestedMinimumWidth()), i, measuredState), View.resolveSizeAndState(Math.max(paddingTop, getSuggestedMinimumHeight()), i2, measuredState << 16));
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.A0C = savedState.A00;
        this.A0D = savedState.A02;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14, types: [X.0X0] */
    /* JADX WARN: Type inference failed for: r5v0, types: [android.os.Parcelable] */
    /* JADX WARN: Type inference failed for: r5v1, types: [android.os.Parcelable] */
    /* JADX WARN: Type inference failed for: r5v2, types: [android.os.Bundle] */
    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.A01 = this.A04.getId();
        int i = this.A0C;
        if (i == -1) {
            i = this.A00;
        }
        savedState.A00 = i;
        ?? bundle = this.A0D;
        if (bundle == 0) {
            Object obj = this.A04.A0H;
            if (obj instanceof InterfaceC55524Rjp) {
                C51327Oqf c51327Oqf = (C51327Oqf) ((InterfaceC55524Rjp) obj);
                AnonymousClass033 anonymousClass033 = c51327Oqf.A04;
                int iA01 = anonymousClass033.A01();
                AnonymousClass033 anonymousClass0332 = c51327Oqf.A06;
                bundle = new Bundle(iA01 + anonymousClass0332.A01());
                for (int i2 = 0; i2 < anonymousClass033.A01(); i2++) {
                    long jA03 = anonymousClass033.A03(i2);
                    Fragment fragment = (Fragment) anonymousClass033.A06(jA03);
                    if (fragment != null && fragment.isAdded()) {
                        c51327Oqf.A07.A0z(bundle, fragment, AbstractC10760Rg.A0W("f#", jA03));
                    }
                }
                for (int i3 = 0; i3 < anonymousClass0332.A01(); i3++) {
                    long jA032 = anonymousClass0332.A03(i3);
                    if (C51327Oqf.A03(c51327Oqf, jA032)) {
                        bundle.putParcelable(AbstractC10760Rg.A0W("s#", jA032), (Parcelable) anonymousClass0332.A06(jA032));
                    }
                }
                savedState.A02 = bundle;
            }
        } else {
            savedState.A02 = bundle;
        }
        return savedState;
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        throw C18O.A0W(AnonymousClass001.A0X(this), " does not support direct child views");
    }

    @Override // android.view.View
    public boolean performAccessibilityAction(int i, Bundle bundle) {
        C40888JWr c40888JWr = this.A09;
        if (i != 8192 && i != 4096) {
            return super.performAccessibilityAction(i, bundle);
        }
        ViewPager2 viewPager2 = c40888JWr.A04;
        int i2 = viewPager2.A00;
        int i3 = i2 + 1;
        if (i == 8192) {
            i3 = i2 - 1;
        }
        if (!viewPager2.A0B) {
            return true;
        }
        viewPager2.A05(i3, true);
        return true;
    }

    @Override // android.view.View
    public void setLayoutDirection(int i) {
        super.setLayoutDirection(i);
        this.A09.A00();
    }

    public ViewPager2(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.A0J = AbstractC36435HSq.A0Y();
        this.A0I = AbstractC36435HSq.A0Y();
        this.A05 = new C51561OvT();
        this.A0A = false;
        this.A03 = new C51558OvQ(this);
        this.A0C = -1;
        this.A0F = null;
        this.A0H = false;
        this.A0B = true;
        this.A01 = -1;
        A01(context, attributeSet);
    }

    public ViewPager2(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.A0J = AbstractC36435HSq.A0Y();
        this.A0I = AbstractC36435HSq.A0Y();
        this.A05 = new C51561OvT();
        this.A0A = false;
        this.A03 = new C51558OvQ(this);
        this.A0C = -1;
        this.A0F = null;
        this.A0H = false;
        this.A0B = true;
        this.A01 = -1;
        A01(context, attributeSet);
    }

    public ViewPager2(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.A0J = AbstractC36435HSq.A0Y();
        this.A0I = AbstractC36435HSq.A0Y();
        this.A05 = new C51561OvT();
        this.A0A = false;
        this.A03 = new C51558OvQ(this);
        this.A0C = -1;
        this.A0F = null;
        this.A0H = false;
        this.A0B = true;
        this.A01 = -1;
        A01(context, attributeSet);
    }
}
