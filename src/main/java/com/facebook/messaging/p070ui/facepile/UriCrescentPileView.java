package com.facebook.messaging.p070ui.facepile;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.user.profilepic.PicSquare;
import com.facebook.user.profilepic.PicSquareUrlWithSize;
import com.google.common.collect.ImmutableList;
import p000X.AbstractC272018e;
import p000X.AbstractC36436HSr;
import p000X.AbstractC43441vY;
import p000X.AbstractC53542a4;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C37119Hiq;
import p000X.C37132Hj3;
import p000X.C53472Zx;
import p000X.C53512a1;
import p000X.C53612aB;
import p000X.InterfaceC44307KuS;
import p000X.KH7;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class UriCrescentPileView extends View implements InterfaceC44307KuS {
    public C37119Hiq A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UriCrescentPileView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        A00(attributeSet, AbstractC93764aE.A08(context), i, 0);
    }

    private final void A00(AttributeSet attributeSet, FbUserSession fbUserSession, int i, int i2) {
        Context context = getContext();
        TypedArray typedArrayA0I = AbstractC36436HSr.A0I(context, attributeSet, AbstractC43441vY.A0P, i, i2);
        int dimensionPixelSize = typedArrayA0I.getDimensionPixelSize(2, 0);
        int dimensionPixelSize2 = typedArrayA0I.getDimensionPixelSize(1, (-dimensionPixelSize) / 2);
        int dimensionPixelSize3 = typedArrayA0I.getDimensionPixelSize(0, dimensionPixelSize / 8);
        int i3 = typedArrayA0I.getInt(3, 3);
        typedArrayA0I.recycle();
        if (dimensionPixelSize <= 0) {
            throw AnonymousClass001.A0P("Must have tile size attribute");
        }
        if (dimensionPixelSize2 >= 0) {
            throw AnonymousClass001.A0P("Crescent offset has to be negative.");
        }
        AbstractC272018e.A05(114826);
        C24750yX.A0G(fbUserSession, 1);
        C37119Hiq c37119Hiq = new C37119Hiq();
        c37119Hiq.A05 = fbUserSession;
        c37119Hiq.A04 = context;
        c37119Hiq.A06 = this;
        c37119Hiq.A01 = dimensionPixelSize;
        c37119Hiq.A03 = dimensionPixelSize2;
        c37119Hiq.A02 = dimensionPixelSize3;
        c37119Hiq.A00 = i3;
        c37119Hiq.A08 = ImmutableList.m410of();
        c37119Hiq.A07 = ImmutableList.m410of();
        c37119Hiq.A09 = true;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c37119Hiq;
        c37119Hiq.setCallback(this);
        setWillNotDraw(false);
    }

    public final void A01(ImmutableList immutableList) {
        C24750yX.A0G(immutableList, 0);
        C37119Hiq c37119Hiq = this.A00;
        if (c37119Hiq == null) {
            C24750yX.A0O("crescentPileDrawable");
            throw C0RU.createAndThrow();
        }
        c37119Hiq.A02(immutableList);
        requestLayout();
    }

    @Override // p000X.InterfaceC44307KuS
    public /* bridge */ /* synthetic */ Drawable BJZ(Context context, FbUserSession fbUserSession, Object obj, int i, int i2, int i3) {
        Uri uri = (Uri) obj;
        AbstractC93764aE.A13(fbUserSession, context, uri);
        C37132Hj3 c37132Hj3 = (C37132Hj3) AbstractC272018e.A07(context, 114829);
        c37132Hj3.A00 = i;
        c37132Hj3.A01 = uri;
        float f = i;
        ((C53472Zx) C273418w.A0D(c37132Hj3.A03)).A09(context, AbstractC53542a4.A00((i2 + i) / f, i3 / f, 180.0f, i), null, C53612aB.A0C, null, 0.0f, i, C53472Zx.A0U, false, false);
        ((C53472Zx) C273418w.A0D(c37132Hj3.A03)).A0B(C53512a1.A05(new PicSquare(new PicSquareUrlWithSize(i, uri.toString()), null, null)));
        ((C53472Zx) C273418w.A0D(c37132Hj3.A03)).A0D = new KH7(c37132Hj3, 3);
        return c37132Hj3;
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        int iA06 = C0DX.A06(722080547);
        super.onAttachedToWindow();
        C37119Hiq c37119Hiq = this.A00;
        if (c37119Hiq == null) {
            C24750yX.A0O("crescentPileDrawable");
            throw C0RU.createAndThrow();
        }
        c37119Hiq.Bpd();
        C0DX.A0C(-2004409983, iA06);
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(1263918147);
        super.onDetachedFromWindow();
        C37119Hiq c37119Hiq = this.A00;
        if (c37119Hiq != null) {
            C37119Hiq.A01(c37119Hiq);
            C37119Hiq c37119Hiq2 = this.A00;
            if (c37119Hiq2 != null) {
                c37119Hiq2.A02(ImmutableList.m410of());
                C0DX.A0C(768635645, iA06);
                return;
            }
        }
        C24750yX.A0O("crescentPileDrawable");
        throw C0RU.createAndThrow();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        super.onDraw(canvas);
        canvas.save();
        canvas.translate(getPaddingLeft(), 0.0f);
        C37119Hiq c37119Hiq = this.A00;
        if (c37119Hiq == null) {
            C24750yX.A0O("crescentPileDrawable");
            throw C0RU.createAndThrow();
        }
        c37119Hiq.draw(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        C37119Hiq c37119Hiq = this.A00;
        if (c37119Hiq != null) {
            int iResolveSize = View.resolveSize(c37119Hiq.getIntrinsicWidth() + paddingLeft + paddingRight, i);
            C37119Hiq c37119Hiq2 = this.A00;
            if (c37119Hiq2 != null) {
                int iResolveSize2 = View.resolveSize(c37119Hiq2.getIntrinsicHeight() + paddingTop + paddingBottom, i2);
                setMeasuredDimension(iResolveSize, iResolveSize2);
                C37119Hiq c37119Hiq3 = this.A00;
                if (c37119Hiq3 != null) {
                    c37119Hiq3.setBounds(paddingLeft, paddingTop, iResolveSize - paddingRight, iResolveSize2 - paddingBottom);
                    return;
                }
            }
        }
        C24750yX.A0O("crescentPileDrawable");
        throw C0RU.createAndThrow();
    }

    @Override // android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        C24750yX.A0G(drawable, 0);
        C37119Hiq c37119Hiq = this.A00;
        if (c37119Hiq != null) {
            return drawable == c37119Hiq || super.verifyDrawable(drawable);
        }
        C24750yX.A0O("crescentPileDrawable");
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UriCrescentPileView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C24750yX.A0G(context, 1);
        A00(attributeSet, AbstractC93764aE.A08(context), 0, 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UriCrescentPileView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        A00(attributeSet, AbstractC93764aE.A08(context), i, i2);
    }
}
