package com.facebook.messaging.montage.viewer.swipeablemediapicker;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.auth.login.p006ui.AuthFragmentLogoViewGroup;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.widget.CustomFrameLayout;
import com.google.common.collect.ImmutableList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC07540Bh;
import p000X.AbstractC165647oU;
import p000X.AbstractC22354AkF;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36437HSs;
import p000X.AbstractC36438HSt;
import p000X.AbstractC81593qX;
import p000X.C0ID;
import p000X.C18N;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C37520HsF;
import p000X.C37531HsQ;
import p000X.C37553Hsm;
import p000X.C42060Jul;
import p000X.ECK;
import p000X.InterfaceC44577Kyx;
import p000X.K09;

/* loaded from: classes8.dex */
public final class MontageViewerSwipeableMediaPickerContainerView extends CustomFrameLayout {
    public View A00;
    public View A01;
    public RecyclerView A02;
    public C37520HsF A03;
    public InterfaceC44577Kyx A04;
    public ImmutableList A05;
    public int A06;
    public int A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;
    public final Context A0C;
    public final Rect A0D;
    public final C273418w A0E;
    public final C273418w A0F;
    public final C273418w A0G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MontageViewerSwipeableMediaPickerContainerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        this.A0C = context;
        this.A0G = C273518x.A00(65777);
        this.A0E = C273318u.A01(context, 100939);
        this.A0F = C273318u.A00(528);
        this.A05 = C18N.A0c();
        A0T(C01932._name_removed__res_0x7f1e04eb);
        this.A00 = AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0ee4);
        this.A01 = AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0ee7);
        A0U(0.0f);
        K09.A01(AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0ee5), this, 107);
        RecyclerView recyclerView = (RecyclerView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0d86);
        this.A02 = recyclerView;
        if (recyclerView != null) {
            GridLayoutManager gridLayoutManager = new GridLayoutManager(recyclerView.getContext(), 3);
            gridLayoutManager.A1y(1);
            recyclerView.A1G(gridLayoutManager);
            int iA02 = AbstractC81593qX.A02(3.0f);
            C37531HsQ c37531HsQ = new C37531HsQ();
            c37531HsQ.A00 = iA02;
            recyclerView.A1E(c37531HsQ);
            recyclerView.A1J(new C37553Hsm(gridLayoutManager, this));
        }
        this.A0D = AbstractC36435HSq.A0Y();
    }

    public final void A0U(float f) {
        View view = this.A00;
        C24750yX.A0F(view);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.height = (int) (125.0f * f);
        view.setLayoutParams(layoutParams);
        view.requestLayout();
        View view2 = this.A01;
        C24750yX.A0F(view2);
        view2.setAlpha(1.0f - f);
    }

    public final void A0V(boolean z) {
        View view = this.A00;
        C24750yX.A0F(view);
        ValueAnimator valueAnimatorA0R = AbstractC36437HSs.A0R(view.getLayoutParams().height, z ? AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS : 0);
        valueAnimatorA0R.setDuration(100L);
        valueAnimatorA0R.addUpdateListener(new C42060Jul(1, this, z));
        C0ID.A00(valueAnimatorA0R);
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x0027, code lost:
    
        if (r1 != 3) goto L48;
     */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0052  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        C24750yX.A0G(motionEvent, 0);
        AbstractC36438HSt.A1D(this, false);
        int rawY = (int) motionEvent.getRawY();
        RecyclerView recyclerView = this.A02;
        C24750yX.A0F(recyclerView);
        Rect rect = this.A0D;
        recyclerView.getHitRect(rect);
        boolean zA1R = C18P.A1R(rect, motionEvent);
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    if (!this.A09) {
                        this.A09 = !zA1R;
                        if (!zA1R && this.A08 && !this.A0B) {
                            motionEvent.setAction(0);
                            this.A0B = true;
                        }
                    }
                    if (rawY > this.A07) {
                        boolean z = rawY - this.A06 > 30;
                        this.A0A = z;
                        if (this.A08 && z && !AbstractC22354AkF.A1Z(recyclerView) && !this.A0B) {
                            motionEvent.setAction(0);
                            this.A0B = true;
                        }
                        this.A07 = rawY;
                    }
                }
                return super.dispatchTouchEvent(motionEvent);
            }
            this.A08 = false;
            this.A09 = false;
            this.A0A = false;
        } else {
            this.A08 = zA1R;
            this.A07 = rawY;
            this.A06 = rawY;
        }
        this.A0B = false;
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        InterfaceC44577Kyx interfaceC44577Kyx;
        C24750yX.A0G(motionEvent, 0);
        if (motionEvent.getAction() == 0 && this.A08 && (interfaceC44577Kyx = this.A04) != null) {
            interfaceC44577Kyx.Cah();
        }
        if (!this.A08) {
            return false;
        }
        RecyclerView recyclerView = this.A02;
        C24750yX.A0F(recyclerView);
        return (!AbstractC22354AkF.A1Z(recyclerView) && this.A0A) || this.A09;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MontageViewerSwipeableMediaPickerContainerView(Context context) {
        this(context, null, 0);
        C24750yX.A0G(context, 1);
    }

    public /* synthetic */ MontageViewerSwipeableMediaPickerContainerView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, AbstractC165647oU.A0H(attributeSet, i2), ECK.A01(i2, i));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MontageViewerSwipeableMediaPickerContainerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        C24750yX.A0G(context, 1);
    }
}
