package p000X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.common.callercontext.CallerContext;
import java.util.Queue;
import java.util.concurrent.Executor;

/* renamed from: X.2FW */
/* loaded from: classes2.dex */
public final class C2FW extends AnonymousClass486 {
    public static final String __redex_internal_original_name = "NetworkDrawable";

    public C2FW(C2FY c2fy) {
        super(c2fy);
    }

    @Override // p000X.AnonymousClass486
    public /* bridge */ /* synthetic */ C49x A04(C49x c49x) {
        return new C2FY(c49x);
    }

    @Override // p000X.AnonymousClass486
    public void A06(Canvas canvas, Paint paint, Rect rect) {
        Bitmap bitmapA00 = ((C2FY) this.A00).A00();
        if (bitmapA00 != null) {
            try {
                canvas.drawBitmap(bitmapA00, (Rect) null, rect, paint);
            } catch (Exception unused) {
            }
        }
    }

    @Override // p000X.AnonymousClass486
    public boolean A0A() {
        return ((C2FY) this.A00).A00() != null;
    }

    public void A0B(int i, String str, int i2, String str2) {
        CallerContext callerContextA0A = CallerContext.A0A(C2FW.class, XplatRemoteAsset.UNKNOWN, str2);
        C2FX c2fx = (C2FX) this.A00.A02;
        ((C49E) c2fx).A02 = str;
        ((C49E) c2fx).A01 = callerContextA0A;
        c2fx.A01 = i;
        c2fx.A00 = i2;
        c2fx.A02 = C2F8.A01(C0C4.A04(str)).A04();
    }

    public void A0C(C3CN c3cn) {
        C49E c49e = this.A00.A02;
        Object objA06 = c49e.A06();
        if (objA06 == null) {
            Queue queue = c49e.A04;
            queue.add(c3cn);
            objA06 = c49e.A06();
            if (objA06 == null) {
                C49E.A02(c49e);
                return;
            } else if (!queue.remove(c3cn)) {
                return;
            }
        }
        C2D2 c2d2 = (C2D2) objA06;
        C24750yX.A0G(c2d2, 0);
        c3cn.A00(c2d2);
    }

    @Override // android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Drawable.ConstantState getConstantState() {
        return this.A00;
    }

    @Override // p000X.AnonymousClass486, android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return ((C2FX) this.A00.A02).A00;
    }

    @Override // p000X.AnonymousClass486, android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return ((C2FX) this.A00.A02).A01;
    }

    @Override // p000X.AnonymousClass486, android.graphics.drawable.Drawable
    public int getOpacity() {
        Bitmap bitmapA00 = ((C2FY) this.A00).A00();
        return (bitmapA00 == null || bitmapA00.hasAlpha() || getAlpha() < 255) ? -3 : -1;
    }

    public C2FW(Paint paint, C2DT c2dt, Executor executor) {
        super(new C2FY(new C2FX(paint, c2dt, executor)));
    }
}
