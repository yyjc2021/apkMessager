package com.facebook.smartcapture.view;

import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.transition.TransitionManager;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.smartcapture.p109ui.ResourcesTextView;
import com.facebook.smartcapture.p109ui.SCImageView;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36437HSs;
import p000X.AbstractC41984JtF;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.C41788JnZ;
import p000X.InterfaceC44337Kuy;
import p000X.RunnableC42973KSz;
import p000X.SY2;

/* loaded from: classes8.dex */
public final class HelpButton extends LinearLayout {
    public ResourcesTextView A00;
    public boolean A01;
    public Drawable A02;
    public SCImageView A03;
    public final Handler A04;
    public final Runnable A05;
    public final Paint A06;
    public final RectF A07;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HelpButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        this.A07 = AbstractC36435HSq.A0a();
        this.A06 = AbstractC36435HSq.A0V(1);
        this.A04 = AnonymousClass001.A09();
        this.A05 = new RunnableC42973KSz(this);
        A00(context);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void A00(Context context) {
        SCImageView sCImageView;
        setOrientation(0);
        setWillNotDraw(false);
        this.A06.setColor(AbstractC41984JtF.A01(context, R.attr._name_removed__res_0x7f040b86));
        LayoutInflater.from(context).inflate(C01932._name_removed__res_0x7f1e027d, (ViewGroup) this, true);
        Object objA0R = context;
        while (!(objA0R instanceof InterfaceC44337Kuy) && (objA0R instanceof ContextWrapper)) {
            objA0R = AbstractC36435HSq.A0R(objA0R);
        }
        C41788JnZ c41788JnZAkd = objA0R instanceof InterfaceC44337Kuy ? ((InterfaceC44337Kuy) objA0R).Akd() : null;
        SCImageView sCImageView2 = (SCImageView) requireViewById(R.id._name_removed__res_0x7f0b0c01);
        this.A03 = sCImageView2;
        String str = "ivIcon";
        if (c41788JnZAkd == null) {
            sCImageView = this.A03;
            if (sCImageView != null) {
                sCImageView.setColorFilter(AbstractC41984JtF.A01(context, R.attr._name_removed__res_0x7f040b87));
                ResourcesTextView resourcesTextView = (ResourcesTextView) requireViewById(R.id._name_removed__res_0x7f0b17be);
                this.A00 = resourcesTextView;
                if (resourcesTextView != null) {
                    resourcesTextView.setTextColor(AbstractC41984JtF.A01(context, R.attr._name_removed__res_0x7f040b88));
                    this.A01 = false;
                    ResourcesTextView resourcesTextView2 = this.A00;
                    if (resourcesTextView2 != null) {
                        resourcesTextView2.setVisibility(8);
                        TransitionManager.beginDelayedTransition(this);
                        AbstractC36437HSs.A1I(this, 4);
                        return;
                    }
                }
                str = "title";
            }
        } else if (sCImageView2 != null) {
            sCImageView2.setImageDrawable(c41788JnZAkd.A04().A03(context, SY2.AGN));
            this.A02 = c41788JnZAkd.A04().A03(context, SY2.AGL);
            sCImageView = this.A03;
            if (sCImageView != null) {
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onDraw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        float fMin = Math.min(getMeasuredWidth(), getMeasuredHeight()) / 2.0f;
        if (this.A01) {
            ResourcesTextView resourcesTextView = this.A00;
            if (resourcesTextView == null) {
                C24750yX.A0O("title");
                throw C0RU.createAndThrow();
            }
            if (resourcesTextView.getLineCount() > 1) {
                fMin /= 2.0f;
            }
        }
        canvas.drawRoundRect(this.A07, fMin, fMin, this.A06);
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        int iA06 = C0DX.A06(1800556241);
        this.A07.set(0.0f, 0.0f, i, i2);
        C0DX.A0C(677007966, iA06);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        this.A06.setColor(i);
        invalidate();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HelpButton(Context context) {
        super(context);
        C24750yX.A0G(context, 1);
        this.A07 = AbstractC36435HSq.A0a();
        this.A06 = AbstractC36435HSq.A0V(1);
        this.A04 = AnonymousClass001.A09();
        this.A05 = new RunnableC42973KSz(this);
        A00(context);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HelpButton(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        C24750yX.A0G(context, 1);
        this.A07 = AbstractC36435HSq.A0a();
        this.A06 = AbstractC36435HSq.A0V(1);
        this.A04 = AnonymousClass001.A09();
        this.A05 = new RunnableC42973KSz(this);
        A00(context);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HelpButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C24750yX.A0G(context, 1);
        this.A07 = AbstractC36435HSq.A0a();
        this.A06 = AbstractC36435HSq.A0V(1);
        this.A04 = AnonymousClass001.A09();
        this.A05 = new RunnableC42973KSz(this);
        A00(context);
    }
}
