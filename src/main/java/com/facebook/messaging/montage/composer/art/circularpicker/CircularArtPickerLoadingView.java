package com.facebook.messaging.montage.composer.art.circularpicker;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$dimen.C01882;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC165647oU;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36437HSs;
import p000X.C0RG;
import p000X.C24750yX;
import p000X.ECK;

/* loaded from: classes8.dex */
public final class CircularArtPickerLoadingView extends View {
    public Integer A00;
    public int A01;
    public int A02;
    public int A03;
    public LinearGradient A04;
    public Paint A05;
    public int[] A06;
    public final Paint A07;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CircularArtPickerLoadingView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        Integer num = C0RG.A0C;
        this.A00 = num;
        this.A05 = AbstractC36435HSq.A0V(1);
        this.A07 = AbstractC36435HSq.A0V(1);
        Resources resources = getResources();
        this.A02 = resources.getDimensionPixelSize(C01882._name_removed__res_0x7f190043);
        this.A01 = resources.getDimensionPixelSize(2132344837);
        this.A00 = num;
        AbstractC36437HSs.A1E(this.A05, PorterDuff.Mode.SRC_IN);
        int color = context.getColor(C01872._name_removed__res_0x7f1800bc);
        int color2 = context.getColor(C01872._name_removed__res_0x7f180074);
        this.A06 = new int[]{color, color2, color2, color};
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0017  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onDraw(Canvas canvas) {
        boolean z;
        C24750yX.A0G(canvas, 0);
        super.onDraw(canvas);
        Integer num = this.A00;
        Integer num2 = C0RG.A0C;
        int i = 0;
        if (num != num2) {
            z = num == C0RG.A0N;
        }
        if (this.A04 == null) {
            LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, z ? getWidth() : 0, z ? 0 : getHeight(), this.A06, (float[]) null, Shader.TileMode.MIRROR);
            this.A04 = linearGradient;
            this.A05.setShader(linearGradient);
            this.A03 = AbstractC36435HSq.A07((z ? getWidth() : getHeight()) / (this.A02 + this.A01));
        }
        int i2 = this.A01;
        int i3 = this.A02;
        int i4 = i2 + i3;
        int i5 = i3 / 2;
        Integer num3 = this.A00;
        if (num3 == num2) {
            int right = getRight() - i5;
            int i6 = this.A03;
            while (i < i6) {
                float f = i5;
                canvas.drawCircle(right - (i4 * i), f, f, this.A07);
                i++;
            }
        } else if (num3 == C0RG.A0N) {
            int left = getLeft() + i5;
            int i7 = this.A03;
            while (i < i7) {
                float f2 = i5;
                canvas.drawCircle((i4 * i) + left, f2, f2, this.A07);
                i++;
            }
        } else if (num3 == C0RG.A00) {
            int bottom = getBottom() - i5;
            int i8 = this.A03;
            while (i < i8) {
                float f3 = i5;
                canvas.drawCircle(f3, bottom - (i4 * i), f3, this.A07);
                i++;
            }
        } else if (num3 == C0RG.A01) {
            int top = getTop() + i5;
            int i9 = this.A03;
            while (i < i9) {
                float f4 = i5;
                canvas.drawCircle(f4, (i4 * i) + top, f4, this.A07);
                i++;
            }
        }
        canvas.drawRect(0.0f, 0.0f, AbstractC36435HSq.A04(this), AbstractC36435HSq.A05(this), this.A05);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CircularArtPickerLoadingView(Context context) {
        this(context, null, 0);
        C24750yX.A0G(context, 1);
    }

    public /* synthetic */ CircularArtPickerLoadingView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, AbstractC165647oU.A0H(attributeSet, i2), ECK.A01(i2, i));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CircularArtPickerLoadingView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        C24750yX.A0G(context, 1);
    }
}
