package com.facebook.navigation.tabbar.glyph;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.drawee.fbpipeline.FbDraweeView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC165647oU;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36438HSt;
import p000X.AbstractC36439HSu;
import p000X.C0RG;
import p000X.C24750yX;
import p000X.C41898JrJ;
import p000X.C42621KEq;
import p000X.ECK;
import p000X.InterfaceC44633Kzs;

/* loaded from: classes8.dex */
public final class BadgableDraweeView extends FbDraweeView implements InterfaceC44633Kzs {
    public final C41898JrJ A00;
    public final Rect A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BadgableDraweeView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        this.A01 = AbstractC36435HSq.A0Y();
        this.A00 = new C41898JrJ(context, new C42621KEq(this), C0RG.A00);
    }

    @Override // p000X.InterfaceC44633Kzs
    public void Cwe(String str) {
        this.A00.A02 = str;
    }

    @Override // p000X.InterfaceC44633Kzs
    public void D5r(int i) {
        FbUserSession fbUserSessionA0H = AbstractC36439HSu.A0H(this);
        C41898JrJ c41898JrJ = this.A00;
        C24750yX.A0G(fbUserSessionA0H, 0);
        if (c41898JrJ.A01 != i) {
            c41898JrJ.A01 = i;
            c41898JrJ.A00 = i > 0 ? 1.0f : 0.0f;
            c41898JrJ.A0A.CVY();
        }
        requestLayout();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        super.onDraw(canvas);
        this.A00.A02(canvas);
    }

    @Override // com.facebook.drawee.view.DraweeView, android.widget.ImageView, android.view.View
    public void onMeasure(int i, int i2) throws Resources.NotFoundException {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int i3 = size / 2;
        int i4 = size2 / 2;
        int paddingRight = (size - getPaddingRight()) - getPaddingLeft();
        int iA0I = AbstractC36438HSt.A0I(this, size2);
        Rect rect = this.A01;
        int i5 = paddingRight / 2;
        rect.left = i3 - i5;
        rect.right = i3 + i5;
        int i6 = iA0I / 2;
        rect.top = i4 - i6;
        rect.bottom = i4 + i6;
        C41898JrJ c41898JrJ = this.A00;
        c41898JrJ.A03 = true;
        c41898JrJ.A03(rect);
        setMeasuredDimension(size, size2);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BadgableDraweeView(Context context) {
        this(context, null, 0);
        C24750yX.A0G(context, 1);
    }

    public /* synthetic */ BadgableDraweeView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, AbstractC165647oU.A0H(attributeSet, i2), ECK.A01(i2, i));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BadgableDraweeView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        C24750yX.A0G(context, 1);
    }
}
