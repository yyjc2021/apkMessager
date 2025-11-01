package com.facebook.widget.loadingindicator;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.orca.R$style.C01942;
import com.facebook.widget.CustomFrameLayout;
import com.google.common.base.Preconditions;
import p000X.AbstractC43441vY;
import p000X.AbstractC44810L6p;
import p000X.AbstractC81593qX;
import p000X.AnonymousClass001;
import p000X.C02M;
import p000X.C0Js;
import p000X.C0RG;
import p000X.C18O;
import p000X.C272118f;
import p000X.C51541Ov7;
import p000X.ECH;
import p000X.MU5;
import p000X.OCR;
import p000X.OSE;

@Deprecated
/* loaded from: classes9.dex */
public class LoadingIndicatorView extends CustomFrameLayout {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public View A07;
    public View A08;
    public C0Js A09;
    public MU5 A0A;
    public Integer A0B;
    public Integer A0C;
    public String A0D;
    public String A0E;
    public long A0F;
    public final Handler A0G;

    public LoadingIndicatorView(Context context) {
        this(context, null);
    }

    public static void A00(OSE ose, LoadingIndicatorView loadingIndicatorView) {
        long j = 0;
        if (loadingIndicatorView.A0F > 0) {
            long jNow = loadingIndicatorView.A09.now() - loadingIndicatorView.A0F;
            long j2 = jNow < 500 ? 500 - jNow : 0L;
            loadingIndicatorView.A0F = 0L;
            j = j2;
        }
        A01(loadingIndicatorView, C0RG.A00, false);
        loadingIndicatorView.A0G.postDelayed(new OCR(ose, loadingIndicatorView), j);
    }

    public static void A01(LoadingIndicatorView loadingIndicatorView, Integer num, boolean z) {
        int i;
        int i2;
        int visibility;
        if (num != null) {
            if (z || loadingIndicatorView.A0C != num) {
                int iIntValue = num.intValue();
                if (iIntValue == 0) {
                    i = 0;
                    i2 = 4;
                    MU5 mu5 = loadingIndicatorView.A0A;
                    visibility = mu5 != null ? mu5.A00.getVisibility() : 8;
                    if (loadingIndicatorView.A0C == C0RG.A01) {
                        visibility = 4;
                    }
                } else if (iIntValue == 1) {
                    Preconditions.checkNotNull(loadingIndicatorView.A0A, "notifyLoadingFailed() should be called before updating the state to ERROR");
                    i = 4;
                    i2 = 4;
                    visibility = 0;
                } else {
                    if (iIntValue != 2) {
                        throw C18O.A0W("Incorrect loading state is given: ", "LOADING");
                    }
                    View view = loadingIndicatorView.A07;
                    if (view instanceof ViewStub) {
                        loadingIndicatorView.A07 = ((ViewStub) view).inflate();
                    }
                    i = 8;
                    i2 = 0;
                    visibility = 8;
                }
                loadingIndicatorView.A08.setVisibility(i);
                View view2 = loadingIndicatorView.A07;
                if (view2 != null && !(view2 instanceof ViewStub)) {
                    view2.setVisibility(i2);
                }
                MU5 mu52 = loadingIndicatorView.A0A;
                if (mu52 != null) {
                    mu52.A00.setVisibility(visibility);
                }
                loadingIndicatorView.A0C = num;
            }
        }
    }

    public void A0U() {
        A01(this, C0RG.A00, false);
        this.A0F = this.A09.now();
        if (getLayoutParams() instanceof C51541Ov7) {
            ((C51541Ov7) getLayoutParams()).A01 = true;
        }
    }

    public void A0V(OSE ose, LoadingIndicatorState loadingIndicatorState) throws Resources.NotFoundException {
        String string = loadingIndicatorState.A02;
        if (string == null) {
            string = getResources().getString(2132023194);
        }
        this.A0D = string;
        String string2 = loadingIndicatorState.A03;
        if (string2 == null) {
            string2 = getResources().getString(2132023220);
        }
        this.A0E = string2;
        int i = loadingIndicatorState.A00;
        if (i == 0) {
            int i2 = this.A03;
            i = C01892.frowncloudbig;
            if (i2 == 0) {
                i = C01892.frowncloud;
            }
        }
        this.A02 = i;
        A00(ose, this);
    }

    public LoadingIndicatorView(Context context, AttributeSet attributeSet, int i) {
        Integer num;
        super(context, attributeSet, i);
        this.A0G = AnonymousClass001.A09();
        this.A09 = (C0Js) C272118f.A01(65750);
        C02M.A05("LoadingIndicatorView.createContentView", 1994233085);
        try {
            Context context2 = getContext();
            this.A08 = new ProgressBar(new ContextThemeWrapper(context2, C01942._name_removed__res_0x7f1f06c6));
            int iA02 = AbstractC81593qX.A02(20.0f);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iA02, iA02, 17);
            int iA01 = AbstractC81593qX.A01();
            ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = iA01;
            ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = iA01;
            addView(this.A08, layoutParams);
            C02M.A00(-1819978332);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC43441vY.A1h, i, 0);
            int i2 = typedArrayObtainStyledAttributes.getInt(8, 17);
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.A08.getLayoutParams();
            layoutParams2.gravity = i2;
            this.A08.setLayoutParams(layoutParams2);
            if (typedArrayObtainStyledAttributes.hasValue(0)) {
                int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
                View view = this.A07;
                if (view != null) {
                    removeView(view);
                }
                View viewA06 = AbstractC44810L6p.A06(ECH.A06(this), resourceId);
                this.A07 = viewA06;
                addView(viewA06);
                A01(this, this.A0C, true);
            }
            if (typedArrayObtainStyledAttributes.getInteger(1, 0) == 0) {
                num = C0RG.A01;
            } else {
                num = C0RG.A00;
            }
            this.A0B = num;
            int integer = typedArrayObtainStyledAttributes.getInteger(6, 0);
            this.A03 = integer;
            this.A02 = integer == 0 ? C01892.frowncloud : C01892.frowncloudbig;
            this.A0E = getResources().getString(2132023220);
            this.A04 = typedArrayObtainStyledAttributes.getLayoutDimension(7, -2);
            this.A01 = typedArrayObtainStyledAttributes.getLayoutDimension(5, -2);
            this.A06 = typedArrayObtainStyledAttributes.getLayoutDimension(3, 0);
            this.A05 = typedArrayObtainStyledAttributes.getLayoutDimension(2, 0);
            TypedValue typedValue = new TypedValue();
            context2.getTheme().resolveAttribute(R.attr.textColorPrimary, typedValue, true);
            this.A00 = typedArrayObtainStyledAttributes.getColor(4, typedValue.data);
            typedArrayObtainStyledAttributes.recycle();
            A01(this, C0RG.A0C, false);
        } catch (Throwable th) {
            C02M.A00(-1667115487);
            throw th;
        }
    }

    public LoadingIndicatorView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
