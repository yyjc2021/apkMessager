package com.facebook.navigation.tabbar.glyph;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36439HSu;
import p000X.AbstractC93734aB;
import p000X.C02M;
import p000X.C0DX;
import p000X.C0RG;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C41898JrJ;
import p000X.C42622KEr;
import p000X.ECI;
import p000X.InterfaceC44112KrI;
import p000X.InterfaceC44633Kzs;

/* loaded from: classes8.dex */
public class BadgableGlyphView extends View implements InterfaceC44633Kzs, InterfaceC44112KrI {
    public Drawable A00;
    public Looper A01;
    public int A02;
    public int A03;
    public final C273418w A04;
    public final C41898JrJ A05;
    public final Rect A06;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BadgableGlyphView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        this.A06 = AbstractC36435HSq.A0Y();
        this.A04 = AbstractC93734aB.A0W();
        C02M.A05("BadgableGlyphView#constructor", 6631078);
        try {
            ECI.A1M(this.A04);
            this.A01 = Looper.myLooper();
            this.A05 = new C41898JrJ(context, new C42622KEr(this), C0RG.A00);
            C02M.A00(-1326810446);
        } catch (Throwable th) {
            C02M.A00(1395042536);
            throw th;
        }
    }

    public void A00(Drawable drawable) {
        Drawable drawable2 = this.A00;
        if (drawable2 != null) {
            drawable2.setVisible(false, false);
        }
        this.A00 = drawable;
        int i = this.A03;
        int i2 = this.A02;
        this.A03 = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        this.A02 = intrinsicHeight;
        if (this.A03 != i || intrinsicHeight != i2) {
            requestLayout();
        }
        drawable.setVisible(true, true);
        drawable.setCallback(this);
        Drawable drawable3 = this.A00;
        if (drawable3 != null) {
            drawable3.setState(isSelected() ? View.SELECTED_STATE_SET : View.EMPTY_STATE_SET);
        }
    }

    @Override // p000X.InterfaceC44633Kzs
    public void Cwe(String str) {
        this.A05.A02 = str;
    }

    @Override // p000X.InterfaceC44633Kzs
    public void D5r(int i) {
        ECI.A1M(this.A04);
        FbUserSession fbUserSessionA0H = AbstractC36439HSu.A0H(this);
        C41898JrJ c41898JrJ = this.A05;
        C24750yX.A0G(fbUserSessionA0H, 0);
        if (c41898JrJ.A01 != i) {
            c41898JrJ.A01 = i;
            c41898JrJ.A00 = i > 0 ? 1.0f : 0.0f;
            c41898JrJ.A0A.CVY();
        }
        requestLayout();
    }

    @Override // android.view.View, android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        C24750yX.A0G(drawable, 0);
        super.invalidateDrawable(drawable);
        ECI.A1M(this.A04);
        if (drawable == this.A00) {
            invalidate(drawable.getBounds());
        }
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(-1225631804);
        super.onDetachedFromWindow();
        Drawable drawable = this.A00;
        if (drawable != null) {
            drawable.setVisible(false, false);
        }
        C0DX.A0C(-467517081, iA06);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        super.onDraw(canvas);
        canvas.save();
        C41898JrJ c41898JrJ = this.A05;
        if (c41898JrJ.A01 > 0 && !C24750yX.areEqual(c41898JrJ.A02, "num")) {
            canvas.clipPath(c41898JrJ.A07, Region.Op.DIFFERENCE);
        }
        Drawable drawable = this.A00;
        if (drawable != null) {
            drawable.setBounds(this.A06);
        }
        Drawable drawable2 = this.A00;
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
        canvas.restore();
        c41898JrJ.A02(canvas);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) throws Resources.NotFoundException {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int i3 = size / 2;
        int i4 = size2 / 2;
        Rect rect = this.A06;
        int i5 = this.A03 / 2;
        rect.left = i3 - i5;
        rect.right = i3 + i5;
        int i6 = this.A02 / 2;
        rect.top = i4 - i6;
        rect.bottom = i4 + i6;
        this.A05.A03(rect);
        setMeasuredDimension(size, size2);
    }

    @Override // android.view.View
    public void setSelected(boolean z) {
        ECI.A1M(this.A04);
        super.setSelected(z);
        Drawable drawable = this.A00;
        if (drawable != null) {
            drawable.setState(isSelected() ? View.SELECTED_STATE_SET : View.EMPTY_STATE_SET);
        }
    }

    @Override // android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        C24750yX.A0G(drawable, 0);
        return this.A00 == drawable || super.verifyDrawable(drawable);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BadgableGlyphView(Context context) {
        this(context, null, 0);
        C24750yX.A0G(context, 1);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BadgableGlyphView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        C24750yX.A0G(context, 1);
    }
}
