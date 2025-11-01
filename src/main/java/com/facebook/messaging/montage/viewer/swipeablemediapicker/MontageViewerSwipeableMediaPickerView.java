package com.facebook.messaging.montage.viewer.swipeablemediapicker;

import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC07540Bh;
import p000X.AbstractC165647oU;
import p000X.AbstractC36437HSs;
import p000X.AbstractC36438HSt;
import p000X.AbstractC36439HSu;
import p000X.AbstractC93764aE;
import p000X.C0ID;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C36458HTw;
import p000X.C36896Hf6;
import p000X.C37520HsF;
import p000X.C39187IiC;
import p000X.C40296J8r;
import p000X.ECK;
import p000X.HTD;
import p000X.HTL;
import p000X.KC7;
import p000X.L6B;
import p000X.ViewOnTouchListenerC42244K0b;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public class MontageViewerSwipeableMediaPickerView extends C39187IiC {
    public int A00;
    public VelocityTracker A01;
    public L6B A02;
    public C39187IiC A03;
    public final MontageViewerSwipeableMediaPickerContainerView A04;
    public final HTD A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MontageViewerSwipeableMediaPickerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        A0T(C01932._name_removed__res_0x7f1e04ea);
        MontageViewerSwipeableMediaPickerContainerView montageViewerSwipeableMediaPickerContainerView = (MontageViewerSwipeableMediaPickerContainerView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0ee3);
        this.A04 = montageViewerSwipeableMediaPickerContainerView;
        montageViewerSwipeableMediaPickerContainerView.setOnTouchListener(new ViewOnTouchListenerC42244K0b(AbstractC93764aE.A08(context), this));
        this.A05 = new HTD(context);
    }

    public static final int A00(MontageViewerSwipeableMediaPickerView montageViewerSwipeableMediaPickerView) {
        View viewA0F = AbstractC36439HSu.A0F(montageViewerSwipeableMediaPickerView);
        if (viewA0F == null) {
            return 0;
        }
        return viewA0F.getHeight();
    }

    public static final int A01(MontageViewerSwipeableMediaPickerView montageViewerSwipeableMediaPickerView) {
        View viewFindViewById = montageViewerSwipeableMediaPickerView.getRootView().findViewById(android.R.id.content);
        return viewFindViewById != null ? viewFindViewById.getHeight() : montageViewerSwipeableMediaPickerView.A05.A05();
    }

    private final void A02(int i) {
        if (i < A00(this) || i > A01(this)) {
            return;
        }
        int i2 = this.A04.getLayoutParams().height;
        ValueAnimator valueAnimatorA0R = AbstractC36437HSs.A0R(i2, i);
        valueAnimatorA0R.setDuration(250L);
        C36458HTw.A03(valueAnimatorA0R, this, 23);
        if (i < i2) {
            C36896Hf6.A00(valueAnimatorA0R, this, 14);
        }
        C0ID.A00(valueAnimatorA0R);
    }

    public static final void A03(MotionEvent motionEvent, MontageViewerSwipeableMediaPickerView montageViewerSwipeableMediaPickerView) {
        if (montageViewerSwipeableMediaPickerView.A01 != null) {
            MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
            AbstractC36438HSt.A18(motionEvent, motionEventObtain);
            VelocityTracker velocityTracker = montageViewerSwipeableMediaPickerView.A01;
            C24750yX.A0F(velocityTracker);
            velocityTracker.addMovement(motionEventObtain);
        }
    }

    public static final void A04(View view, MontageViewerSwipeableMediaPickerView montageViewerSwipeableMediaPickerView) {
        if (montageViewerSwipeableMediaPickerView.A03 == null) {
            montageViewerSwipeableMediaPickerView.A03 = new C39187IiC(montageViewerSwipeableMediaPickerView.getContext());
            ViewGroup viewGroup = (ViewGroup) montageViewerSwipeableMediaPickerView.getRootView().findViewById(android.R.id.content);
            if (viewGroup != null) {
                viewGroup.addView(montageViewerSwipeableMediaPickerView.A03);
            }
        }
        if (view.getParent() != montageViewerSwipeableMediaPickerView.A03) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(view.getWidth(), view.getHeight(), 80);
            C39187IiC c39187IiC = montageViewerSwipeableMediaPickerView.A03;
            if (c39187IiC != null) {
                c39187IiC.A0U(view, layoutParams);
            }
            L6B l6b = montageViewerSwipeableMediaPickerView.A02;
            if (l6b != null) {
                l6b.Cah();
            }
        }
    }

    public final void A0V(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        MontageViewerSwipeableMediaPickerContainerView montageViewerSwipeableMediaPickerContainerView = this.A04;
        HTL htl = (HTL) C273418w.A0D(montageViewerSwipeableMediaPickerContainerView.A0F);
        Context context = montageViewerSwipeableMediaPickerContainerView.A0C;
        C40296J8r c40296J8r = new C40296J8r();
        c40296J8r.A02 = false;
        c40296J8r.A0B = false;
        c40296J8r.A0A = false;
        c40296J8r.A09 = false;
        c40296J8r.A08 = false;
        c40296J8r.A0C = false;
        c40296J8r.A00 = 1;
        c40296J8r.A03 = true;
        c40296J8r.A04 = true;
        c40296J8r.A07 = true;
        c40296J8r.A0D = false;
        c40296J8r.A05 = false;
        c40296J8r.A06 = false;
        c40296J8r.A0E = false;
        c40296J8r.A01 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C37520HsF c37520HsFA0f = htl.A0f(context, fbUserSession, c40296J8r, null, null, null);
        c37520HsFA0f.A0C = new KC7(montageViewerSwipeableMediaPickerContainerView);
        montageViewerSwipeableMediaPickerContainerView.A03 = c37520HsFA0f;
        RecyclerView recyclerView = montageViewerSwipeableMediaPickerContainerView.A02;
        C24750yX.A0F(recyclerView);
        recyclerView.A19(c37520HsFA0f);
    }

    public final void A0W(boolean z) {
        if (z) {
            A02(A00(this));
            this.A04.A0V(false);
        } else {
            MontageViewerSwipeableMediaPickerContainerView montageViewerSwipeableMediaPickerContainerView = this.A04;
            A04(montageViewerSwipeableMediaPickerContainerView, this);
            A02(A01(this));
            montageViewerSwipeableMediaPickerContainerView.A0V(true);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MontageViewerSwipeableMediaPickerView(Context context) {
        this(context, null, 0);
        C24750yX.A0G(context, 1);
    }

    public /* synthetic */ MontageViewerSwipeableMediaPickerView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, AbstractC165647oU.A0H(attributeSet, i2), ECK.A01(i2, i));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MontageViewerSwipeableMediaPickerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        C24750yX.A0G(context, 1);
    }
}
