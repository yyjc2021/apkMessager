package com.facebook.messaging.p070ui.facepile;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableList;
import p000X.AbstractC272018e;
import p000X.AbstractC36436HSr;
import p000X.AbstractC36439HSu;
import p000X.AbstractC43441vY;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C0RU;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C37118Hip;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class FaceView extends View {
    public C37118Hip A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FaceView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        A00(attributeSet, i, 0);
    }

    private final void A00(AttributeSet attributeSet, int i, int i2) {
        Context context = getContext();
        TypedArray typedArrayA0I = AbstractC36436HSr.A0I(context, attributeSet, AbstractC43441vY.A0q, i, i2);
        int dimensionPixelSize = typedArrayA0I.getDimensionPixelSize(2, 0);
        int dimensionPixelSize2 = typedArrayA0I.getDimensionPixelSize(0, 0);
        boolean z = typedArrayA0I.getBoolean(1, false);
        typedArrayA0I.recycle();
        if (dimensionPixelSize <= 0) {
            throw AnonymousClass001.A0P("Must have tile size attribute");
        }
        FbUserSession fbUserSessionA08 = AbstractC93764aE.A08(context);
        AbstractC272018e.A05(114828);
        C24750yX.A0G(fbUserSessionA08, 1);
        C37118Hip c37118Hip = new C37118Hip();
        c37118Hip.A04 = fbUserSessionA08;
        c37118Hip.A03 = context;
        c37118Hip.A02 = dimensionPixelSize;
        c37118Hip.A01 = dimensionPixelSize2;
        c37118Hip.A00 = 6;
        c37118Hip.A08 = z;
        c37118Hip.A06 = ImmutableList.m410of();
        c37118Hip.A05 = ImmutableList.m410of();
        c37118Hip.A07 = true;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c37118Hip;
        c37118Hip.setCallback(this);
        setWillNotDraw(false);
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        int iA06 = C0DX.A06(-202495593);
        super.onAttachedToWindow();
        C37118Hip c37118Hip = this.A00;
        if (c37118Hip == null) {
            C24750yX.A0O("facePileDrawable");
            throw C0RU.createAndThrow();
        }
        c37118Hip.Bpd();
        C0DX.A0C(758253473, iA06);
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(-1349871734);
        super.onDetachedFromWindow();
        C37118Hip c37118Hip = this.A00;
        if (c37118Hip != null) {
            c37118Hip.C0D();
            FbUserSession fbUserSessionA0H = AbstractC36439HSu.A0H(this);
            C37118Hip c37118Hip2 = this.A00;
            if (c37118Hip2 != null) {
                c37118Hip2.A01(fbUserSessionA0H, C18N.A0c());
                C0DX.A0C(761841542, iA06);
                return;
            }
        }
        C24750yX.A0O("facePileDrawable");
        throw C0RU.createAndThrow();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        super.onDraw(canvas);
        canvas.save();
        canvas.translate(getPaddingLeft(), 0.0f);
        C37118Hip c37118Hip = this.A00;
        if (c37118Hip == null) {
            C24750yX.A0O("facePileDrawable");
            throw C0RU.createAndThrow();
        }
        c37118Hip.draw(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        C37118Hip c37118Hip = this.A00;
        if (c37118Hip != null) {
            int iResolveSize = View.resolveSize(c37118Hip.getIntrinsicWidth() + paddingLeft + paddingRight, i);
            C37118Hip c37118Hip2 = this.A00;
            if (c37118Hip2 != null) {
                int iResolveSize2 = View.resolveSize(c37118Hip2.getIntrinsicHeight() + paddingTop + paddingBottom, i2);
                setMeasuredDimension(iResolveSize, iResolveSize2);
                C37118Hip c37118Hip3 = this.A00;
                if (c37118Hip3 != null) {
                    c37118Hip3.setBounds(paddingLeft, paddingTop, iResolveSize - paddingRight, iResolveSize2 - paddingBottom);
                    return;
                }
            }
        }
        C24750yX.A0O("facePileDrawable");
        throw C0RU.createAndThrow();
    }

    @Override // android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        C24750yX.A0G(drawable, 0);
        C37118Hip c37118Hip = this.A00;
        if (c37118Hip != null) {
            return drawable == c37118Hip || super.verifyDrawable(drawable);
        }
        C24750yX.A0O("facePileDrawable");
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FaceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C24750yX.A0G(context, 1);
        A00(attributeSet, 0, 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FaceView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        A00(attributeSet, i, i2);
    }
}
