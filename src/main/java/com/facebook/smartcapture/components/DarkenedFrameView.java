package com.facebook.smartcapture.components;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import p000X.AbstractC36435HSq;
import p000X.AbstractC41984JtF;
import p000X.C24750yX;

/* loaded from: classes8.dex */
public final class DarkenedFrameView extends View {
    public final float A00;
    public final float A01;
    public final Path A02;
    public final RectF A03;
    public final RectF A04;
    public final int A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DarkenedFrameView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C24750yX.A0G(context, 1);
        this.A02 = AbstractC36435HSq.A0W();
        this.A04 = AbstractC36435HSq.A0a();
        this.A03 = AbstractC36435HSq.A0a();
        this.A05 = AbstractC41984JtF.A01(context, R.attr._name_removed__res_0x7f040b80);
        Resources resources = getResources();
        this.A01 = resources.getDimension(C01882._name_removed__res_0x7f19000d);
        this.A00 = resources.getDimension(C01882._name_removed__res_0x7f19000e);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        super.onDraw(canvas);
        canvas.clipOutPath(this.A02);
        canvas.drawColor(this.A05);
    }
}
