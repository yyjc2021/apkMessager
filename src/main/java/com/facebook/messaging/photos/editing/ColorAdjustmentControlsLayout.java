package com.facebook.messaging.photos.editing;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$layout.C01932;
import com.facebook.p116ui.compat.fbrelativelayout.FbRelativeLayout;
import com.facebook.resources.compat.RedexResourcesCompat;
import com.facebook.widget.CustomFrameLayout;
import com.facebook.widget.text.BetterTextView;
import p000X.AbstractC07540Bh;
import p000X.AbstractC165627oS;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36437HSs;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C18M;
import p000X.C271918d;
import p000X.C2KC;
import p000X.C37213HkV;
import p000X.C38783IZd;
import p000X.EnumC39885IwU;
import p000X.JNV;
import p000X.JWC;
import p000X.ViewOnClickListenerC42214JzX;

/* loaded from: classes8.dex */
public class ColorAdjustmentControlsLayout extends CustomFrameLayout {
    public View A00;
    public C38783IZd A01;
    public EnumC39885IwU A02;
    public JWC A03;
    public ColorAdjustmentSliderView A04;
    public FbRelativeLayout A05;
    public BetterTextView A06;
    public BetterTextView A07;
    public boolean A08;
    public GestureDetector A09;
    public View A0A;
    public C0M4 A0B;

    public ColorAdjustmentControlsLayout(Context context, AttributeSet attributeSet, int i) throws Resources.NotFoundException {
        super(context, attributeSet, i);
        A00();
    }

    private void A00() throws Resources.NotFoundException {
        this.A0B = C271918d.A00(114797);
        A0T(C01932._name_removed__res_0x7f1e03ad);
        View viewA02 = AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b12fd);
        this.A0A = viewA02;
        viewA02.setOnClickListener(new ViewOnClickListenerC42214JzX(this));
        this.A0B.get();
        this.A01 = new C38783IZd(this.A0A);
        AbstractC36435HSq.A1S(this.A0A);
        this.A05 = (FbRelativeLayout) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b04a8);
        this.A06 = AbstractC93764aE.A0P(this, R.id._name_removed__res_0x7f0b04a1);
        this.A07 = AbstractC93764aE.A0P(this, R.id._name_removed__res_0x7f0b04a9);
        ColorAdjustmentSliderView colorAdjustmentSliderView = (ColorAdjustmentSliderView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b04a6);
        this.A04 = colorAdjustmentSliderView;
        colorAdjustmentSliderView.A00 = new JNV(this);
        C2KC.A01(colorAdjustmentSliderView, C0RG.A03);
        this.A00 = AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b04a5);
        Context context = getContext();
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19000e);
        Resources resources = context.getResources();
        int identifier = RedexResourcesCompat.getIdentifier(resources, C18M.A00(101), "dimen", "android");
        if (dimensionPixelSize == (identifier > 0 ? resources.getDimensionPixelSize(identifier) : 0)) {
            int iA03 = AbstractC165627oS.A03(context);
            ViewGroup.MarginLayoutParams marginLayoutParamsA0i = AbstractC36435HSq.A0i(this.A04);
            if (marginLayoutParamsA0i != null) {
                marginLayoutParamsA0i.setMargins(marginLayoutParamsA0i.leftMargin, marginLayoutParamsA0i.topMargin, marginLayoutParamsA0i.rightMargin, marginLayoutParamsA0i.bottomMargin + iA03);
            }
            ViewGroup.MarginLayoutParams marginLayoutParamsA0i2 = AbstractC36435HSq.A0i(this.A05);
            if (marginLayoutParamsA0i2 != null) {
                marginLayoutParamsA0i2.setMargins(marginLayoutParamsA0i2.leftMargin, marginLayoutParamsA0i2.topMargin, marginLayoutParamsA0i2.rightMargin, marginLayoutParamsA0i2.bottomMargin + iA03);
            }
            ViewGroup.LayoutParams layoutParams = this.A00.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height += iA03;
                this.A00.setLayoutParams(layoutParams);
            }
        }
        this.A02 = EnumC39885IwU.PRESET;
        this.A04.setVisibility(8);
        this.A00.setVisibility(8);
        this.A09 = new GestureDetector(context, new C37213HkV(this));
        A0V(EnumC39885IwU.BRIGHTNESS);
    }

    public void A0U(int i) {
        BetterTextView betterTextView = this.A07;
        if (betterTextView != null) {
            if (i == 0) {
                betterTextView.setVisibility(8);
            } else {
                betterTextView.setVisibility(0);
                this.A07.setText(AbstractC36437HSs.A0S(this).getString(i > 0 ? 2132027130 : 2132027131, AnonymousClass001.A1Z(i)));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0V(EnumC39885IwU enumC39885IwU) {
        BetterTextView betterTextView;
        int i;
        JWC jwc;
        if (this.A02 == enumC39885IwU) {
            return;
        }
        this.A02 = enumC39885IwU;
        if (enumC39885IwU.ordinal() != 0) {
            BetterTextView betterTextView2 = this.A06;
            i = 0;
            if (betterTextView2 != null) {
                betterTextView2.setText(enumC39885IwU.descriptionStringId);
                betterTextView = this.A06;
            }
            this.A04.setVisibility(i);
            this.A00.setVisibility(i);
            jwc = this.A03;
            if (jwc == null) {
                jwc.A01.A0V(enumC39885IwU);
                return;
            }
            return;
        }
        betterTextView = this.A06;
        i = 8;
        betterTextView.setVisibility(i);
        this.A04.setVisibility(i);
        this.A00.setVisibility(i);
        jwc = this.A03;
        if (jwc == null) {
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        JWC jwc;
        int iA05 = C0DX.A05(1867044130);
        if (!this.A08) {
            C0DX.A0B(1005590336, iA05);
            return false;
        }
        boolean zOnTouchEvent = this.A09.onTouchEvent(motionEvent);
        if (!zOnTouchEvent && motionEvent.getAction() == 1 && (jwc = this.A03) != null) {
            jwc.A00(true);
        }
        C0DX.A0B(408793575, iA05);
        return zOnTouchEvent;
    }

    public ColorAdjustmentControlsLayout(Context context) throws Resources.NotFoundException {
        super(context);
        A00();
    }

    public ColorAdjustmentControlsLayout(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet);
        A00();
    }
}
