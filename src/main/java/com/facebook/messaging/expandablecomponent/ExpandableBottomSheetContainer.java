package com.facebook.messaging.expandablecomponent;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.widget.CustomFrameLayout;
import p000X.AbstractC07540Bh;
import p000X.AbstractC1072652a;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36437HSs;
import p000X.C0RU;
import p000X.C18P;
import p000X.C24750yX;
import p000X.InterfaceC44518Ky0;

/* loaded from: classes8.dex */
public final class ExpandableBottomSheetContainer extends CustomFrameLayout {
    public View A00;
    public InterfaceC44518Ky0 A01;
    public CustomFrameLayout A02;
    public CustomFrameLayout A03;
    public boolean A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;
    public int A0A;
    public int A0B;
    public int A0C;
    public int A0D;
    public int A0E;
    public Rect A0F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExpandableBottomSheetContainer(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        A00();
    }

    private final void A00() {
        A0T(C01932._name_removed__res_0x7f1e01dd);
        CustomFrameLayout customFrameLayout = (CustomFrameLayout) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b02ce);
        C24750yX.A0G(customFrameLayout, 0);
        this.A02 = customFrameLayout;
        this.A00 = AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b09b9);
        this.A03 = (CustomFrameLayout) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b09c0);
        this.A0A = AbstractC36437HSs.A08(getContext());
        this.A0F = AbstractC36435HSq.A0Y();
        this.A06 = false;
        this.A07 = false;
        this.A08 = false;
        this.A09 = false;
        this.A04 = false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:96:0x0030, code lost:
    
        if (r6 != 3) goto L97;
     */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0095  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        String str;
        InterfaceC44518Ky0 interfaceC44518Ky0;
        InterfaceC44518Ky0 interfaceC44518Ky02;
        InterfaceC44518Ky0 interfaceC44518Ky03;
        InterfaceC44518Ky0 interfaceC44518Ky04;
        InterfaceC44518Ky0 interfaceC44518Ky05;
        InterfaceC44518Ky0 interfaceC44518Ky06;
        C24750yX.A0G(motionEvent, 0);
        CustomFrameLayout customFrameLayout = this.A02;
        if (customFrameLayout != null) {
            Rect rect = this.A0F;
            str = "tempHitContentDetectionRect";
            if (rect != null) {
                customFrameLayout.getHitRect(rect);
                int rawY = (int) motionEvent.getRawY();
                int rawX = (int) motionEvent.getRawX();
                Rect rect2 = this.A0F;
                if (rect2 != null) {
                    boolean zA1R = C18P.A1R(rect2, motionEvent);
                    int action = motionEvent.getAction();
                    if (action != 0) {
                        if (action != 1) {
                            if (action == 2) {
                                if (rawY < this.A0E) {
                                    boolean z = this.A0D - rawY > 30;
                                    this.A09 = z;
                                    if (this.A05 && z && !this.A04 && (interfaceC44518Ky05 = this.A01) != null && !interfaceC44518Ky05.D7Z() && (interfaceC44518Ky06 = this.A01) != null && interfaceC44518Ky06.BYG()) {
                                        motionEvent.setAction(0);
                                        this.A04 = true;
                                    }
                                    if (!this.A07) {
                                        this.A07 = !zA1R;
                                        if (!zA1R && this.A06 && !this.A04 && (interfaceC44518Ky04 = this.A01) != null && !interfaceC44518Ky04.D7Z()) {
                                            motionEvent.setAction(0);
                                            this.A04 = true;
                                        }
                                    }
                                    if (rawY > this.A0E) {
                                        boolean z2 = rawY - this.A0D > 30;
                                        this.A08 = z2;
                                        if (this.A06 && z2 && !this.A04 && (interfaceC44518Ky0 = this.A01) != null && !interfaceC44518Ky0.D7Z() && (interfaceC44518Ky02 = this.A01) != null && interfaceC44518Ky02.BW6() && (interfaceC44518Ky03 = this.A01) != null && !interfaceC44518Ky03.BYG()) {
                                            motionEvent.setAction(0);
                                            this.A04 = true;
                                        }
                                        this.A0E = rawY;
                                        this.A0C = rawX;
                                    }
                                }
                            }
                            return super.dispatchTouchEvent(motionEvent);
                        }
                        AbstractC1072652a.A01(this);
                        this.A06 = false;
                        this.A07 = false;
                        this.A08 = false;
                        this.A09 = false;
                    } else {
                        this.A06 = zA1R;
                        this.A0E = rawY;
                        this.A0D = rawY;
                        this.A0C = rawX;
                        this.A0B = rawX;
                    }
                    this.A04 = false;
                    return super.dispatchTouchEvent(motionEvent);
                }
            }
        } else {
            str = "contentContainer";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0068 A[ADDED_TO_REGION] */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int iAbs;
        boolean z;
        boolean z2;
        InterfaceC44518Ky0 interfaceC44518Ky0;
        InterfaceC44518Ky0 interfaceC44518Ky02;
        InterfaceC44518Ky0 interfaceC44518Ky03 = this.A01;
        if ((interfaceC44518Ky03 != null && interfaceC44518Ky03.D7Z()) || ((iAbs = (int) Math.abs(this.A0C - this.A0B)) > ((int) Math.abs(this.A0E - this.A0D)) && iAbs > this.A0A)) {
            return false;
        }
        if (this.A06) {
            boolean z3 = this.A07;
            InterfaceC44518Ky0 interfaceC44518Ky04 = this.A01;
            if (interfaceC44518Ky04 != null && interfaceC44518Ky04.BW6() && this.A06 && this.A08 && (interfaceC44518Ky02 = this.A01) != null) {
                z = true;
                if (interfaceC44518Ky02.BYG()) {
                }
                if (!this.A05) {
                    z2 = false;
                    if (!z3) {
                    }
                    return true;
                }
            } else {
                z = false;
                if (!this.A05 && this.A09 && (interfaceC44518Ky0 = this.A01) != null) {
                    boolean zBYG = interfaceC44518Ky0.BYG();
                    z2 = true;
                    if (!zBYG) {
                    }
                    if (!z3) {
                    }
                    return true;
                }
                z2 = false;
                if (!z3 || z || z2) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExpandableBottomSheetContainer(Context context) {
        super(context);
        C24750yX.A0G(context, 1);
        A00();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExpandableBottomSheetContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C24750yX.A0G(context, 1);
        A00();
    }
}
