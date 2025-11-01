package com.facebook.messaging.quicksnap.creation.p062ui;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import com.facebook.litho.LithoView;
import com.facebook.messaging.quicksnap.creation.composer.MsgrQuicksnapComposerFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.resources.p103ui.FbFrameLayout;
import p000X.AbstractC22352AkD;
import p000X.C0DX;
import p000X.C24269Bd4;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C27241CrF;
import p000X.C90W;
import p000X.HTD;
import p000X.JFU;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public class ClippedQuicksnapFrameLayout extends FbFrameLayout {
    public C27241CrF A00;
    public Integer A01;
    public final Path A02;
    public final Paint A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClippedQuicksnapFrameLayout(Context context) {
        super(context);
        C24750yX.A0G(context, 1);
        this.A02 = new Path();
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        this.A03 = paint;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        Path path = this.A02;
        if (path.isEmpty()) {
            super.dispatchDraw(canvas);
            return;
        }
        canvas.save();
        Integer num = this.A01;
        if (num != null) {
            int iIntValue = num.intValue();
            Paint paint = this.A03;
            paint.setColor(iIntValue);
            canvas.drawPath(path, paint);
        }
        canvas.clipPath(path);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        int iA06 = C0DX.A06(-1462437883);
        super.onSizeChanged(i, i2, i3, i4);
        Path path = this.A02;
        path.reset();
        if (i > 0 && i2 > 0) {
            int iMin = Math.min(i, i2);
            path.addPath(JFU.A00(iMin), (i - iMin) / 2.0f, (i2 - iMin) / 2.0f);
            C27241CrF c27241CrF = this.A00;
            if (c27241CrF != null) {
                int iA07 = ((HTD) C272118f.A01(67301)).A07() - iMin;
                MsgrQuicksnapComposerFragment msgrQuicksnapComposerFragment = c27241CrF.A02;
                C90W c90w = new C90W(5, c27241CrF.A00, msgrQuicksnapComposerFragment);
                LithoView lithoView = c27241CrF.A01;
                MigColorScheme migColorSchemeA0d = AbstractC22352AkD.A0d(msgrQuicksnapComposerFragment.A0M);
                C24750yX.A0G(migColorSchemeA0d, 1);
                C24269Bd4 c24269Bd4 = new C24269Bd4();
                c24269Bd4.A01 = migColorSchemeA0d;
                c24269Bd4.A00 = iA07;
                c24269Bd4.A02 = c90w;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                lithoView.A10(c24269Bd4);
            }
        }
        C0DX.A0C(-852586759, iA06);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClippedQuicksnapFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C24750yX.A0G(context, 1);
        this.A02 = new Path();
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        this.A03 = paint;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClippedQuicksnapFrameLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        this.A02 = new Path();
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        this.A03 = paint;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClippedQuicksnapFrameLayout(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        C24750yX.A0G(context, 1);
        this.A02 = new Path();
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        this.A03 = paint;
    }
}
