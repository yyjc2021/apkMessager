package p000X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import com.facebook.orca.R$color.C01872;

/* renamed from: X.67B */
/* loaded from: classes4.dex */
public final class C67B extends C67A {
    public final int A00;
    public final String A01;
    public final int A02;
    public final int A03;
    public final boolean A04;
    public final int[] A05;
    public final /* synthetic */ C64T A06;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C67B(Context context, C64T c64t, String str, int i, int i2, boolean z) {
        super(c64t, null, 0, false);
        this.A06 = c64t;
        this.A00 = i;
        this.A02 = i2;
        this.A04 = z;
        this.A05 = new int[]{context.getColor(C01872._name_removed__res_0x7f1802ff), context.getColor(C01872._name_removed__res_0x7f1802fe)};
        this.A03 = i / 8;
        this.A01 = str;
    }

    @Override // p000X.AbstractC36457HTv, p000X.C4ZN
    public C2D2 Cix(Bitmap bitmap, C4KU c4ku) {
        boolean zA0U = C24750yX.A0U(bitmap, c4ku);
        int i = this.A00;
        int i2 = this.A02;
        Bitmap.Config config = bitmap.getConfig();
        if (config == null) {
            config = Bitmap.Config.ARGB_8888;
        }
        C2D2 c2d2A04 = c4ku.A04(config, i, i2);
        Canvas canvas = new Canvas((Bitmap) c2d2A04.A09());
        Paint paint = new Paint(5);
        paint.setShader(new LinearGradient(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), this.A05, (float[]) null, Shader.TileMode.MIRROR));
        canvas.drawPaint(paint);
        TextPaint textPaint = new TextPaint(69);
        textPaint.setStyle(Paint.Style.FILL);
        textPaint.setTextSize(this.A03);
        textPaint.setColor(-1);
        int i3 = (int) (i * 0.05f);
        StaticLayout staticLayout = new StaticLayout(TextUtils.ellipsize(this.A01, textPaint, r0 * 3, TextUtils.TruncateAt.END), textPaint, i - (i3 * 2), Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, zA0U);
        int height = (i2 - staticLayout.getHeight()) / 2;
        canvas.save();
        canvas.translate(i3, height);
        staticLayout.draw(canvas);
        canvas.restore();
        return this.A04 ? super.Cix((Bitmap) c2d2A04.A09(), c4ku) : c2d2A04;
    }

    @Override // p000X.AbstractC36457HTv, p000X.C4ZN
    public String getName() {
        String strA0X = AnonymousClass001.A0X(this);
        C24750yX.A0C(strA0X);
        return strA0X;
    }
}
