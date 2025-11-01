package p000X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.facebook.android.maps.model.LatLng;

/* renamed from: X.OwM */
/* loaded from: classes10.dex */
public final class C51616OwM extends AbstractC53782Qb4 implements InterfaceC44208Ksq {
    public static final Matrix A0Y = AbstractC36435HSq.A0T();
    public static final Paint A0Z = new Paint(1);
    public static final Path A0a = AbstractC36435HSq.A0W();
    public static final C53550QNp A0b = new C53550QNp();
    public float A00;
    public float A01;
    public float A02;
    public float A03;
    public float A04;
    public float A05;
    public float A06;
    public float A07;
    public float A08;
    public float A09;
    public float A0A;
    public float A0B;
    public float A0C;
    public float A0D;
    public int A0E;
    public int A0F;
    public int A0G;
    public View A0H;
    public R1V A0I;
    public LatLng A0J;
    public JKG A0K;
    public Object A0L;
    public String A0M;
    public String A0N;
    public boolean A0O;
    public boolean A0P;
    public boolean A0Q;
    public boolean A0R;
    public float[] A0S;
    public float[] A0T;
    public float[] A0U;
    public float A0V;
    public float A0W;
    public float A0X;

    public static void A00(C51616OwM c51616OwM) {
        Bitmap bitmap = c51616OwM.A0K.A00;
        float width = bitmap.getWidth();
        float[] fArr = c51616OwM.A0S;
        float f = fArr[0] * width;
        c51616OwM.A05 = f;
        c51616OwM.A07 = width - f;
        float height = bitmap.getHeight();
        float f2 = fArr[1] * height;
        c51616OwM.A09 = f2;
        c51616OwM.A01 = height - f2;
        float[] fArr2 = c51616OwM.A0T;
        c51616OwM.A02 = fArr2[0] * width;
        c51616OwM.A0A = fArr2[1] * height;
        float f3 = c51616OwM.A06;
        if (width < f3) {
            c51616OwM.A03 = (f3 - width) / 2.0f;
        } else {
            c51616OwM.A03 = 0.0f;
        }
        if (height < f3) {
            c51616OwM.A0B = (f3 - height) / 2.0f;
        } else {
            c51616OwM.A0B = 0.0f;
        }
        Matrix matrix = A0Y;
        matrix.setRotate(0.0f);
        float[] fArr3 = ((AbstractC53782Qb4) c51616OwM).A0C;
        fArr3[0] = c51616OwM.A05 - c51616OwM.A02;
        fArr3[1] = c51616OwM.A09 - c51616OwM.A0A;
        matrix.mapPoints(fArr3);
        c51616OwM.A0X = c51616OwM.A0F + c51616OwM.A04 + fArr3[1];
        float f4 = c51616OwM.A0G / 2;
        float f5 = fArr3[0];
        c51616OwM.A0V = f4 + f5;
        c51616OwM.A0W = f4 - f5;
    }

    public static boolean A01(C51616OwM c51616OwM) {
        boolean z = c51616OwM.A0Q && !(c51616OwM.A0N == null && c51616OwM.A0M == null);
        c51616OwM.A08 = 0.0f + 0.0f;
        C53550QNp c53550QNp = A0b;
        double d = ((AbstractC53782Qb4) c51616OwM).A00;
        C53938QjL c53938QjL = ((AbstractC53782Qb4) c51616OwM).A0B;
        double dA03 = d - c53938QjL.A03(c51616OwM.A05);
        c53550QNp.A01 = dA03;
        double dA032 = d + c53938QjL.A03(c51616OwM.A07);
        c53550QNp.A02 = dA032;
        double d2 = ((AbstractC53782Qb4) c51616OwM).A01;
        double dA033 = d2 - c53938QjL.A03(c51616OwM.A09);
        c53550QNp.A03 = dA033;
        c53550QNp.A00 = d2 + c53938QjL.A03(c51616OwM.A01);
        if (z) {
            double dA034 = d2 - c53938QjL.A03(c51616OwM.A0X);
            if (dA034 < dA033) {
                c53550QNp.A03 = dA034;
            }
            double dA035 = d - c53938QjL.A03(c51616OwM.A0V);
            if (dA035 < dA03) {
                c53550QNp.A01 = dA035;
            }
            double dA036 = d + c53938QjL.A03(c51616OwM.A0W);
            if (dA032 < dA036) {
                c53550QNp.A02 = dA036;
            }
        }
        float[] fArr = ((AbstractC53782Qb4) c51616OwM).A0C;
        if (!c51616OwM.A07(c53550QNp, fArr)) {
            return false;
        }
        double dCeil = d + fArr[0];
        C53550QNp c53550QNp2 = c53938QjL.A01;
        c53938QjL.A06(c53550QNp2);
        double d3 = c53550QNp2.A01;
        if (dCeil < d3 || dCeil > c53550QNp2.A02) {
            dCeil += (int) Math.ceil(d3 - dCeil);
            double d4 = c53550QNp2.A02;
            if (dCeil > d4) {
                double d5 = dCeil - 1.0d;
                if (d3 - d5 < dCeil - d4) {
                    dCeil = d5;
                }
            }
        }
        c53938QjL.A07(fArr, dCeil, d2);
        c51616OwM.A0C = fArr[0];
        c51616OwM.A0D = fArr[1];
        return true;
    }

    @Override // p000X.AbstractC53782Qb4
    public void A08(Canvas canvas) {
        long jNanoTime = System.nanoTime();
        try {
            Bitmap bitmap = this.A0K.A00;
            boolean z = this.A0Q && !(this.A0N == null && this.A0M == null);
            if (A01(this)) {
                Paint paint = A0Z;
                paint.setAlpha((int) (this.A00 * 255.0f));
                Matrix matrix = A0Y;
                matrix.setTranslate(this.A0C - this.A05, this.A0D - this.A09);
                matrix.postRotate(this.A08, this.A0C, this.A0D);
                canvas.drawBitmap(bitmap, matrix, paint);
                paint.setAlpha(255);
                if (z) {
                    float[] fArr = this.A0U;
                    fArr[0] = this.A02;
                    fArr[1] = this.A0A;
                    matrix.mapPoints(fArr);
                    long jNanoTime2 = System.nanoTime();
                    int i = this.A0G / 2;
                    if (this.A0R) {
                        Path path = A0a;
                        path.reset();
                        float f = i;
                        float f2 = fArr[0] - f;
                        float f3 = fArr[1] - this.A0F;
                        float f4 = this.A04;
                        float f5 = f4 * 1.0f;
                        path.moveTo(f2, f3 - f5);
                        path.lineTo(fArr[0] + f, (fArr[1] - this.A0F) - f5);
                        path.lineTo(fArr[0] + f, fArr[1] - f5);
                        path.lineTo(fArr[0] + f4, fArr[1] - f5);
                        path.lineTo(fArr[0], fArr[1]);
                        path.lineTo(fArr[0] - f4, fArr[1] - f5);
                        path.lineTo(fArr[0] - f, fArr[1] - f5);
                        path.close();
                        paint.setColor(-16777216);
                        paint.setShadowLayer(12.0f, 0.0f, 0.0f, -16777216);
                        canvas.drawPath(path, paint);
                        paint.setColor(this.A0P ? -2236963 : -1);
                        canvas.drawPath(path, paint);
                    }
                    matrix.setTranslate(fArr[0] - i, (fArr[1] - this.A0F) - this.A04);
                    this.A0H.setDrawingCacheEnabled(true);
                    canvas.drawBitmap(this.A0H.getDrawingCache(), matrix, paint);
                    AbstractC50864Ofz.A1N(C53996QlE.A0J, jNanoTime2);
                }
            }
        } finally {
            AbstractC50864Ofz.A1N(C53996QlE.A0M, jNanoTime);
        }
    }

    public void A09() {
        R1V r1v = this.A0I;
        if (r1v != null) {
            r1v.A0V.remove(this);
            r1v.A0E.invalidate();
            r1v.A08(this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00af  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0A() {
        int i;
        int i2;
        String str;
        this.A0H = null;
        R1V r1v = super.A08;
        this.A0R = true;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        Context context = super.A07;
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setLayoutParams(layoutParams);
        linearLayout.setOrientation(1);
        String str2 = this.A0N;
        if (str2 == null || this.A0M == null) {
            i = this.A0E;
            i2 = i;
            if (str2 != null) {
            }
            str = this.A0M;
            if (str != null) {
                TextView textView = new TextView(context);
                textView.setPadding(i2, i, i2, i2);
                textView.setText(str);
                textView.setMaxLines(5);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                textView.setTextColor(-12303292);
                layoutParams.gravity = 3;
                linearLayout.addView(textView, layoutParams);
            }
            this.A0H = linearLayout;
            AbstractC51389OsH abstractC51389OsH = r1v.A0E;
            linearLayout.measure(View.MeasureSpec.makeMeasureSpec(abstractC51389OsH.getWidth(), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(abstractC51389OsH.getHeight(), Integer.MIN_VALUE));
            this.A0G = this.A0H.getMeasuredWidth();
            int measuredHeight = this.A0H.getMeasuredHeight();
            this.A0F = measuredHeight;
            this.A0H.layout(0, 0, this.A0G, measuredHeight);
            A00(this);
            A03();
            if (super.A03 != 4) {
                super.A03 = 4;
                A09();
            }
            this.A0Q = true;
        }
        i2 = this.A0E;
        i = i2 / 3;
        TextView textView2 = new TextView(context);
        textView2.setPadding(i2, i2, i2, i);
        textView2.setText(str2);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        textView2.setMaxLines(1);
        textView2.setTypeface(Typeface.DEFAULT_BOLD);
        textView2.setGravity(17);
        textView2.setTextColor(-16777216);
        ((ViewGroup.LayoutParams) layoutParams).width = -1;
        linearLayout.addView(textView2, layoutParams);
        str = this.A0M;
        if (str != null) {
        }
        this.A0H = linearLayout;
        AbstractC51389OsH abstractC51389OsH2 = r1v.A0E;
        linearLayout.measure(View.MeasureSpec.makeMeasureSpec(abstractC51389OsH2.getWidth(), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(abstractC51389OsH2.getHeight(), Integer.MIN_VALUE));
        this.A0G = this.A0H.getMeasuredWidth();
        int measuredHeight2 = this.A0H.getMeasuredHeight();
        this.A0F = measuredHeight2;
        this.A0H.layout(0, 0, this.A0G, measuredHeight2);
        A00(this);
        A03();
        if (super.A03 != 4) {
        }
        this.A0Q = true;
    }

    @Override // p000X.InterfaceC44208Ksq
    public void D3B(LatLng latLng) {
        this.A0J = latLng;
        super.A00 = C53938QjL.A01(latLng.A01);
        super.A01 = C53938QjL.A00(latLng.A00);
        A03();
    }
}
