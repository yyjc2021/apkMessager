package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.facebook.messaging.threadview.scheme.interfaces.ThreadViewColorScheme;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01892;

/* renamed from: X.6Yz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C135946Yz extends View {
    public Drawable A00;
    public float A01;
    public float A02;
    public int A03;
    public final float A04;
    public final float A05;
    public final int A06;
    public final int A07;
    public final Paint A08;

    public C135946Yz(Context context) {
        super(context);
        Resources resources = getResources();
        float dimensionPixelSize = resources.getDimensionPixelSize(C01882._name_removed__res_0x7f190014);
        this.A04 = dimensionPixelSize;
        this.A07 = resources.getDimensionPixelSize(C01882._name_removed__res_0x7f19000e) / 2;
        this.A05 = resources.getDimensionPixelSize(C01882._name_removed__res_0x7f190079) + dimensionPixelSize;
        this.A06 = resources.getDimensionPixelSize(C01882._name_removed__res_0x7f19001a);
        Paint paint = new Paint();
        paint.setColor(520093696);
        this.A08 = paint;
    }

    public final void A00(ThreadViewColorScheme threadViewColorScheme) {
        C24750yX.A0G(threadViewColorScheme, 0);
        this.A08.setColor(threadViewColorScheme.A05);
        C45811zp c45811zp = C45801zo.A03;
        Resources resources = getResources();
        C24750yX.A0C(resources);
        Drawable drawable = getContext().getDrawable(C01892.fb_ic_reply_filled_20);
        if (drawable == null) {
            throw C18N.A0j();
        }
        this.A00 = c45811zp.A03(resources, drawable, threadViewColorScheme.A0E.B7P());
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0018 A[PHI: r2 r3 r9
      0x0018: PHI (r2v3 float) = (r2v0 float), (r2v4 float) binds: [B:13:0x0042, B:5:0x0016] A[DONT_GENERATE, DONT_INLINE]
      0x0018: PHI (r3v2 float) = (r3v0 float), (r3v3 float) binds: [B:13:0x0042, B:5:0x0016] A[DONT_GENERATE, DONT_INLINE]
      0x0018: PHI (r9v2 float) = (r9v1 float), (r9v3 float) binds: [B:13:0x0042, B:5:0x0016] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A01(Integer num, float f, float f2, float f3) {
        float f4;
        float f5;
        float f6;
        float f7;
        float fAbs = Math.abs(f);
        if (num.intValue() != 1) {
            f4 = this.A06;
            f5 = (f3 - fAbs) + f4;
            f7 = this.A05;
            f6 = f3 - f7;
            if (f5 < f6) {
                f5 = f6;
            }
        } else {
            f4 = this.A06;
            f5 = fAbs - f4;
            f6 = this.A05;
            f7 = f6;
            if (f5 > f6) {
            }
        }
        this.A01 = f5;
        this.A02 = f2 / 2.0f;
        float f8 = (fAbs * 100.0f) / (f7 + f4);
        if (f8 > 100.0f) {
            f8 = 100.0f;
        }
        int i = (int) ((f8 * 255.0f) / 100.0f);
        this.A03 = i;
        this.A08.setAlpha(i);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        super.onDraw(canvas);
        canvas.drawCircle(this.A01, this.A02, this.A04, this.A08);
        Drawable drawable = this.A00;
        if (drawable == null) {
            drawable = getContext().getDrawable(C01892.fb_ic_reply_filled_20);
            if (drawable == null) {
                throw C18N.A0j();
            }
            this.A00 = drawable;
        }
        drawable.setAlpha(this.A03);
        int i = (int) this.A01;
        int i2 = this.A07;
        int i3 = (int) this.A02;
        drawable.setBounds(i - i2, i3 - i2, i + i2, i3 + i2);
        drawable.draw(canvas);
    }
}
