package com.bloks.stdlib.components.bkcomponentscollection;

import android.content.Context;
import android.graphics.PointF;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import p000X.AbstractC10760Rg;
import p000X.AbstractC16250gj;
import p000X.AbstractC36820Hdo;
import p000X.AbstractC882949k;
import p000X.AbstractC93754aD;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.C18M;
import p000X.C18P;
import p000X.C23183Ayb;
import p000X.C24750yX;
import p000X.C43591vq;
import p000X.C43651vw;
import p000X.C43711w2;
import p000X.C44C;
import p000X.C46R;
import p000X.C48760NRu;
import p000X.C4K7;
import p000X.ViewTreeObserverOnGlobalLayoutListenerC190928yp;
import redex.C$StoreFenceHelper;

/* loaded from: classes4.dex */
public final class StickyHeadersLinearLayoutManager extends LinearLayoutManager {
    public int A00;
    public int A01;
    public int A02;
    public View A03;
    public AbstractC36820Hdo A04;
    public final List A05;
    public final C23183Ayb A06;

    /* loaded from: classes9.dex */
    public final class SavedState implements Parcelable {
        public static final C48760NRu CREATOR = C48760NRu.A00(45);
        public int A00;
        public int A01;
        public Parcelable A02;

        public SavedState(Parcel parcel) {
            int i = Build.VERSION.SDK_INT;
            ClassLoader classLoader = SavedState.class.getClassLoader();
            Object parcelable = i >= 33 ? parcel.readParcelable(classLoader, SavedState.class) : parcel.readParcelable(classLoader);
            int i2 = parcel.readInt();
            int i3 = parcel.readInt();
            this.A02 = (SavedState) parcelable;
            this.A01 = i2;
            this.A00 = i3;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            C24750yX.A0G(parcel, 0);
            parcel.writeParcelable(this.A02, i);
            parcel.writeInt(this.A01);
            parcel.writeInt(this.A00);
        }
    }

    public StickyHeadersLinearLayoutManager(Context context, int i) {
        super(context, i, false);
        this.A05 = AnonymousClass001.A0t();
        this.A06 = new C23183Ayb(this);
        this.A02 = -1;
        this.A01 = -1;
    }

    private final int A00(int i) {
        List list = this.A05;
        int iA05 = AnonymousClass001.A05(list);
        int i2 = 0;
        while (i2 <= iA05) {
            int i3 = (i2 + iA05) / 2;
            if (AbstractC93754aD.A06(list, i3) > i) {
                iA05 = i3 - 1;
            } else {
                if (i3 >= AnonymousClass001.A05(list) || AbstractC93754aD.A06(list, i3 + 1) > i) {
                    return i3;
                }
                i2 = i3 + 1;
            }
        }
        return -1;
    }

    public static final int A05(StickyHeadersLinearLayoutManager stickyHeadersLinearLayoutManager, int i) {
        List list = stickyHeadersLinearLayoutManager.A05;
        int iA1B = AbstractC16250gj.A1B(Integer.valueOf(i), list, list.size());
        if (iA1B < 0) {
            return -1;
        }
        return iA1B;
    }

    public static final int A0E(StickyHeadersLinearLayoutManager stickyHeadersLinearLayoutManager, int i) {
        List list = stickyHeadersLinearLayoutManager.A05;
        int iA05 = AnonymousClass001.A05(list);
        int i2 = 0;
        while (i2 <= iA05) {
            int i3 = (i2 + iA05) / 2;
            if (i3 > 0 && AbstractC93754aD.A06(list, i3 - 1) >= i) {
                iA05 = i3 - 1;
            } else {
                if (AbstractC93754aD.A06(list, i3) >= i) {
                    return i3;
                }
                i2 = i3 + 1;
            }
        }
        return -1;
    }

    private final void A0F() {
        View view = this.A03;
        if (view != null) {
            AbstractC882949k.A08(view, this, -1);
        }
    }

    private final void A0G() {
        int iA05;
        View view = this.A03;
        if (view == null || (iA05 = ((AbstractC882949k) this).A05.A05(view)) < 0) {
            return;
        }
        ((AbstractC882949k) this).A05.A08(iA05);
    }

    private final void A0H(View view) {
        A0o(view);
        if (((LinearLayoutManager) this).A01 == 1) {
            view.layout(A0Y(), 0, ((AbstractC882949k) this).A03 - A0Z(), view.getMeasuredHeight());
        } else {
            view.layout(0, A0a(), view.getMeasuredWidth(), ((AbstractC882949k) this).A00 - A0X());
        }
    }

    private final void A0I(C4K7 c4k7) {
        AbstractC36820Hdo abstractC36820Hdo = this.A04;
        if (abstractC36820Hdo != null) {
            abstractC36820Hdo.DGo(this.A06);
        }
        if (!(c4k7 instanceof AbstractC36820Hdo)) {
            this.A04 = null;
            this.A05.clear();
            return;
        }
        AbstractC36820Hdo abstractC36820Hdo2 = (AbstractC36820Hdo) c4k7;
        this.A04 = abstractC36820Hdo2;
        C23183Ayb c23183Ayb = this.A06;
        abstractC36820Hdo2.Cm8(c23183Ayb);
        c23183Ayb.A02();
    }

    public static final void A0J(C43591vq c43591vq, StickyHeadersLinearLayoutManager stickyHeadersLinearLayoutManager) {
        View view = stickyHeadersLinearLayoutManager.A03;
        if (view != null) {
            stickyHeadersLinearLayoutManager.A03 = null;
            stickyHeadersLinearLayoutManager.A02 = -1;
            view.setTranslationX(0.0f);
            view.setTranslationY(0.0f);
            C44C c44cA08 = RecyclerView.A08(view);
            c44cA08.A00 &= -129;
            c44cA08.A05();
            c44cA08.A00 |= 4;
            stickyHeadersLinearLayoutManager.A0p(view);
            if (c43591vq != null) {
                c43591vq.A09(view);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:191:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x0259 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:327:0x0259 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void A0M(C43591vq c43591vq, boolean z) {
        float left;
        int i;
        float right;
        float translationX;
        int iA06;
        int iA062;
        View view;
        C46R c46r;
        ViewGroup.LayoutParams layoutParamsGenerateLayoutParams;
        float right2;
        int i2;
        float left2;
        float translationX2;
        List list = this.A05;
        int size = list.size();
        int iA0V = A0V();
        if (size > 0 && iA0V > 0) {
            int i3 = 0;
            while (true) {
                View view2 = null;
                if (i3 >= iA0V) {
                    break;
                }
                View viewA0g = A0g(i3);
                ViewGroup.LayoutParams layoutParams = viewA0g != null ? viewA0g.getLayoutParams() : null;
                C46R c46r2 = layoutParams instanceof C46R ? (C46R) layoutParams : null;
                if (viewA0g != null && c46r2 != null) {
                    C44C c44c = c46r2.A00;
                    if (!c44c.A08() && (c44c.A00 & 4) == 0) {
                        int i4 = ((LinearLayoutManager) this).A01;
                        boolean z2 = ((LinearLayoutManager) this).A07;
                        if (i4 == 1) {
                            if (z2) {
                                left = viewA0g.getTop() + viewA0g.getTranslationY();
                                i = ((AbstractC882949k) this).A00;
                                if (left <= i) {
                                    continue;
                                } else if (!viewA0g.equals(this.A03)) {
                                    int iA03 = c46r2.A00.A03();
                                    if (iA03 != -1) {
                                        int iA00 = A00(iA03);
                                        if (iA00 != -1) {
                                            iA06 = AbstractC93754aD.A06(list, iA00);
                                            if (size <= iA00 + 1) {
                                                iA062 = -1;
                                            }
                                            if (iA06 != -1) {
                                                if (iA06 == iA03) {
                                                    int i5 = ((LinearLayoutManager) this).A01;
                                                    boolean z3 = ((LinearLayoutManager) this).A07;
                                                    if (i5 == 1) {
                                                        if (z3) {
                                                            right2 = viewA0g.getBottom() - viewA0g.getTranslationY();
                                                            i2 = ((AbstractC882949k) this).A00;
                                                            if (right2 >= i2) {
                                                                if (iA062 != iA06 + 1) {
                                                                    View view3 = this.A03;
                                                                    Integer numValueOf = view3 != null ? Integer.valueOf(RecyclerView.A08(view3).A01) : null;
                                                                    AbstractC36820Hdo abstractC36820Hdo = this.A04;
                                                                    if (!C24750yX.areEqual(numValueOf, abstractC36820Hdo != null ? Integer.valueOf(abstractC36820Hdo.getItemViewType(iA06)) : null)) {
                                                                        A0J(c43591vq, this);
                                                                    }
                                                                    View viewA00 = this.A03;
                                                                    if (viewA00 == null) {
                                                                        viewA00 = C43591vq.A00(c43591vq, iA06);
                                                                        C24750yX.A0C(viewA00);
                                                                        A0n(viewA00);
                                                                        A0H(viewA00);
                                                                        ViewParent parent = viewA00.getParent();
                                                                        RecyclerView recyclerView = ((AbstractC882949k) this).A07;
                                                                        if (parent != recyclerView || recyclerView.indexOfChild(viewA00) == -1) {
                                                                            throw AbstractC10760Rg.A04("View should be fully attached to be ignored", ((AbstractC882949k) this).A07.A0o());
                                                                        }
                                                                        C44C c44cA08 = RecyclerView.A08(viewA00);
                                                                        c44cA08.A00 = 128 | c44cA08.A00;
                                                                        ((AbstractC882949k) this).A07.A13.A05(c44cA08);
                                                                        this.A03 = viewA00;
                                                                        this.A02 = iA06;
                                                                    }
                                                                    if ((z || viewA00 == null || AbstractC882949k.A04(viewA00) != iA06) && (view = this.A03) != null) {
                                                                        C44C c44cA082 = RecyclerView.A08(view);
                                                                        if (c44cA082 == null) {
                                                                            throw AbstractC10760Rg.A04("The view does not have a ViewHolder. You cannot pass arbitrary views to this method, they should be created by the Adapter", c43591vq.A07.A0o());
                                                                        }
                                                                        RecyclerView recyclerView2 = c43591vq.A07;
                                                                        int iA01 = C43711w2.A01(recyclerView2.A0D, iA06, 0);
                                                                        if (iA01 < 0 || iA01 >= recyclerView2.A0H.getItemCount()) {
                                                                            throw new IndexOutOfBoundsException(AbstractC10760Rg.A10(C18M.A00(761), "(offset:", ").state:", recyclerView2.A0o(), iA06, iA01, recyclerView2.mState.A00()));
                                                                        }
                                                                        C43591vq.A04(c43591vq, c44cA082, iA01, iA06, Long.MAX_VALUE);
                                                                        View view4 = c44cA082.A0I;
                                                                        ViewGroup.LayoutParams layoutParams2 = view4.getLayoutParams();
                                                                        if (layoutParams2 == null) {
                                                                            layoutParamsGenerateLayoutParams = recyclerView2.generateDefaultLayoutParams();
                                                                        } else if (recyclerView2.checkLayoutParams(layoutParams2)) {
                                                                            c46r = (C46R) layoutParams2;
                                                                            c46r.A01 = true;
                                                                            c46r.A00 = c44cA082;
                                                                            c46r.A02 = view4.getParent() == null;
                                                                            this.A02 = iA06;
                                                                            A0H(view);
                                                                            if (this.A01 != -1) {
                                                                                ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
                                                                                viewTreeObserver.addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC190928yp(viewTreeObserver, this, 0));
                                                                            }
                                                                        } else {
                                                                            layoutParamsGenerateLayoutParams = recyclerView2.generateLayoutParams(layoutParams2);
                                                                        }
                                                                        c46r = (C46R) layoutParamsGenerateLayoutParams;
                                                                        view4.setLayoutParams(c46r);
                                                                        c46r.A01 = true;
                                                                        c46r.A00 = c44cA082;
                                                                        c46r.A02 = view4.getParent() == null;
                                                                        this.A02 = iA06;
                                                                        A0H(view);
                                                                        if (this.A01 != -1) {
                                                                        }
                                                                    }
                                                                    if (iA062 != -1) {
                                                                        View viewA0g2 = A0g(i3 + (iA062 - iA03));
                                                                        if (!C24750yX.areEqual(viewA0g2, this.A03)) {
                                                                            view2 = viewA0g2;
                                                                        }
                                                                    }
                                                                    View view5 = this.A03;
                                                                    if (view5 != null) {
                                                                        if (((LinearLayoutManager) this).A01 != 1) {
                                                                            width = (((LinearLayoutManager) this).A07 || A24()) ? 0 + (((AbstractC882949k) this).A03 - view5.getWidth()) : 0;
                                                                            if (view2 != null) {
                                                                                width = (((LinearLayoutManager) this).A07 || A24()) ? Math.max(view2.getRight(), width) : Math.min(view2.getLeft() - view5.getWidth(), width);
                                                                            }
                                                                        }
                                                                        view5.setTranslationX(width);
                                                                        if (((LinearLayoutManager) this).A01 == 1) {
                                                                            height = ((LinearLayoutManager) this).A07 ? 0 + (((AbstractC882949k) this).A00 - view5.getHeight()) : 0;
                                                                            if (view2 != null) {
                                                                                height = ((LinearLayoutManager) this).A07 ? Math.max(view2.getBottom(), height) : Math.min(view2.getTop() - view5.getHeight(), height);
                                                                            }
                                                                        }
                                                                        view5.setTranslationY(height);
                                                                        return;
                                                                    }
                                                                    return;
                                                                }
                                                            }
                                                        } else {
                                                            left2 = viewA0g.getTop();
                                                            translationX2 = viewA0g.getTranslationY();
                                                            if (left2 + translationX2 <= 0.0f) {
                                                            }
                                                        }
                                                    } else if (z3 || A24()) {
                                                        right2 = viewA0g.getRight() - viewA0g.getTranslationX();
                                                        i2 = ((AbstractC882949k) this).A03;
                                                        if (right2 >= i2) {
                                                        }
                                                    } else {
                                                        left2 = viewA0g.getLeft();
                                                        translationX2 = viewA0g.getTranslationX();
                                                        if (left2 + translationX2 <= 0.0f) {
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                            iA06 = -1;
                                        }
                                        iA062 = AbstractC93754aD.A06(list, iA00 + 1);
                                        if (iA06 != -1) {
                                        }
                                    }
                                }
                            } else {
                                right = viewA0g.getBottom();
                                translationX = viewA0g.getTranslationY();
                                if (right - translationX >= 0.0f) {
                                    continue;
                                }
                            }
                        } else if (z2 || A24()) {
                            left = viewA0g.getLeft() + viewA0g.getTranslationX();
                            i = ((AbstractC882949k) this).A03;
                            if (left <= i) {
                            }
                        } else {
                            right = viewA0g.getRight();
                            translationX = viewA0g.getTranslationX();
                            if (right - translationX >= 0.0f) {
                            }
                        }
                    }
                }
                i3++;
            }
        }
        if (this.A03 != null) {
            A0J(c43591vq, this);
        }
    }

    @Override // p000X.AbstractC882949k
    public void A18(RecyclerView recyclerView) {
        A0I(recyclerView.A0H);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, p000X.AbstractC882949k
    public int A1C(C43591vq c43591vq, C43651vw c43651vw, int i) {
        C18P.A1I(c43591vq, c43651vw);
        A0G();
        int iA1C = super.A1C(c43591vq, c43651vw, i);
        A0F();
        if (iA1C != 0) {
            A0M(c43591vq, false);
        }
        return iA1C;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, p000X.AbstractC882949k
    public int A1D(C43591vq c43591vq, C43651vw c43651vw, int i) {
        C18P.A1I(c43591vq, c43651vw);
        A0G();
        int iA1D = super.A1D(c43591vq, c43651vw, i);
        A0F();
        if (iA1D != 0) {
            A0M(c43591vq, false);
        }
        return iA1D;
    }

    @Override // p000X.AbstractC882949k
    public int A1E(C43651vw c43651vw) {
        C24750yX.A0G(c43651vw, 0);
        A0G();
        int iA0B = LinearLayoutManager.A0B(this, c43651vw);
        A0F();
        return iA0B;
    }

    @Override // p000X.AbstractC882949k
    public int A1F(C43651vw c43651vw) {
        C24750yX.A0G(c43651vw, 0);
        A0G();
        int iA0C = LinearLayoutManager.A0C(this, c43651vw);
        A0F();
        return iA0C;
    }

    @Override // p000X.AbstractC882949k
    public int A1G(C43651vw c43651vw) {
        C24750yX.A0G(c43651vw, 0);
        A0G();
        int iA0D = LinearLayoutManager.A0D(this, c43651vw);
        A0F();
        return iA0D;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, p000X.AbstractC882949k
    public int A1H(C43651vw c43651vw) {
        C24750yX.A0G(c43651vw, 0);
        A0G();
        int iA0B = LinearLayoutManager.A0B(this, c43651vw);
        A0F();
        return iA0B;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, p000X.AbstractC882949k
    public int A1I(C43651vw c43651vw) {
        C24750yX.A0G(c43651vw, 0);
        A0G();
        int iA0C = LinearLayoutManager.A0C(this, c43651vw);
        A0F();
        return iA0C;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, p000X.AbstractC882949k
    public int A1J(C43651vw c43651vw) {
        C24750yX.A0G(c43651vw, 0);
        A0G();
        int iA0D = LinearLayoutManager.A0D(this, c43651vw);
        A0F();
        return iA0D;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, p000X.AbstractC882949k
    public Parcelable A1K() {
        Parcelable parcelableA1K = super.A1K();
        int i = this.A01;
        int i2 = this.A00;
        SavedState savedState = new SavedState();
        savedState.A02 = parcelableA1K;
        savedState.A01 = i;
        savedState.A00 = i2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return savedState;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, p000X.AbstractC882949k
    public View A1L(View view, C43591vq c43591vq, C43651vw c43651vw, int i) {
        AbstractC93764aE.A0j(0, view, c43591vq, c43651vw);
        A0G();
        View viewA1L = super.A1L(view, c43591vq, c43651vw, i);
        A0F();
        return viewA1L;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, p000X.AbstractC882949k
    public void A1T(int i) {
        CuE(i, Integer.MIN_VALUE);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, p000X.AbstractC882949k
    public void A1W(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.A1W(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        this.A01 = savedState.A01;
        this.A00 = savedState.A00;
        super.A1W(savedState.A02);
    }

    @Override // p000X.AbstractC882949k
    public void A1a(C4K7 c4k7) {
        A0I(c4k7);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, p000X.AbstractC882949k
    public void A1c(C43591vq c43591vq, C43651vw c43651vw) {
        boolean zA0V = C24750yX.A0V(c43591vq, c43651vw);
        A0G();
        super.A1c(c43591vq, c43651vw);
        A0F();
        if (c43651vw.A08) {
            return;
        }
        A0M(c43591vq, zA0V);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, p000X.InterfaceC90654Kx
    public PointF AHO(int i) {
        A0G();
        PointF pointFAHO = super.AHO(i);
        A0F();
        return pointFAHO;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public void CuE(int i, int i2) {
        this.A01 = -1;
        this.A00 = Integer.MIN_VALUE;
        int iA00 = A00(i);
        if (iA00 == -1 || A05(this, i) != -1) {
            super.CuE(i, i2);
            return;
        }
        if (A05(this, i - 1) != -1) {
            super.CuE(i - 1, i2);
            return;
        }
        View view = this.A03;
        if (view == null || iA00 != A05(this, this.A02)) {
            this.A01 = i;
            this.A00 = i2;
            super.CuE(i, i2);
        } else {
            if (i2 == Integer.MIN_VALUE) {
                i2 = 0;
            }
            super.CuE(i, i2 + (((LinearLayoutManager) this).A01 == 1 ? view.getHeight() : view.getWidth()));
        }
    }
}
