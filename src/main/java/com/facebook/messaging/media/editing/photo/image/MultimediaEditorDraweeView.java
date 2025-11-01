package com.facebook.messaging.media.editing.photo.image;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import com.facebook.orca.R$dimen.C01882;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC165647oU;
import p000X.AbstractC36435HSq;
import p000X.AbstractC40381JBy;
import p000X.AbstractC40416JDl;
import p000X.AbstractC93744aC;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C40623JLr;
import p000X.ECK;
import p000X.InterfaceC84623wX;

/* loaded from: classes8.dex */
public final class MultimediaEditorDraweeView extends AppCompatImageView {
    public Drawable A00;
    public InterfaceC84623wX A01;
    public C40623JLr A02;
    public boolean A03;
    public final Resources A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultimediaEditorDraweeView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        this.A04 = C18N.A0F(context);
        this.A01 = InterfaceC84623wX.A05;
        this.A00 = null;
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        if (this.A03) {
            float dimensionPixelSize = this.A04.getDimensionPixelSize(C01882._name_removed__res_0x7f190015);
            Path pathA0W = AbstractC36435HSq.A0W();
            pathA0W.addRoundRect(new RectF(0.0f, 0.0f, AbstractC36435HSq.A04(this), AbstractC36435HSq.A05(this)), dimensionPixelSize, dimensionPixelSize, Path.Direction.CW);
            canvas.clipPath(pathA0W);
        }
        super.onDraw(canvas);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onMeasure(int i, int i2) {
        Bitmap bitmapA00;
        BitmapDrawable bitmapDrawable;
        boolean zA1X = AbstractC93744aC.A1X(getScaleType(), ImageView.ScaleType.FIT_CENTER);
        boolean z = this.A01 != InterfaceC84623wX.A05;
        if (getDrawable() == null || (zA1X && z)) {
            super.onMeasure(i, i2);
            return;
        }
        Drawable drawable = getDrawable();
        if ((!(drawable instanceof BitmapDrawable) || (bitmapDrawable = (BitmapDrawable) drawable) == null || (bitmapA00 = bitmapDrawable.getBitmap()) == null) && (bitmapA00 = AbstractC40416JDl.A00(this)) == null) {
            super.onMeasure(i, i2);
            return;
        }
        int iResolveSize = View.resolveSize(Integer.MAX_VALUE, i);
        float fResolveSize = View.resolveSize(Integer.MAX_VALUE, i2);
        float height = fResolveSize / bitmapA00.getHeight();
        float width = iResolveSize;
        float width2 = width / bitmapA00.getWidth();
        if (height < width2) {
            width = bitmapA00.getWidth() * height;
        } else {
            fResolveSize = bitmapA00.getHeight() * width2;
        }
        setMeasuredDimension((int) width, (int) fResolveSize);
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
        C24750yX.A0G(scaleType, 0);
        this.A01 = AbstractC40381JBy.A00(scaleType);
        super.setScaleType(scaleType);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MultimediaEditorDraweeView(Context context) {
        this(context, null, 0);
        C24750yX.A0G(context, 1);
    }

    public /* synthetic */ MultimediaEditorDraweeView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, AbstractC165647oU.A0H(attributeSet, i2), ECK.A01(i2, i));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MultimediaEditorDraweeView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        C24750yX.A0G(context, 1);
    }
}
