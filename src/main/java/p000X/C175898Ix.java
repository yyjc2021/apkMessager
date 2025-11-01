package p000X;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.text.TextPaint;
import android.widget.TextView;
import kotlin.jvm.functions.Function1;

/* renamed from: X.8Ix, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C175898Ix {
    public float A00;
    public int A01;
    public final TextView A02;

    public C175898Ix(TextView textView) {
        this.A02 = textView;
    }

    private final void A00(int i, int i2) {
        int iA01 = AbstractC165617oR.A01(i2);
        if (iA01 < 0) {
            iA01 = 0;
        } else if (iA01 > 255) {
            iA01 = 255;
        }
        this.A01 = Color.argb(iA01, Color.red(i), Color.green(i), Color.blue(i));
        this.A02.invalidate();
    }

    public final void A01(int i) {
        try {
            A00(Color.parseColor("#000000"), i);
        } catch (IllegalArgumentException unused) {
            A00(-16777216, i);
        }
    }

    public final void A02(Canvas canvas, Function1 function1) {
        TextView textView = this.A02;
        TextPaint paint = textView.getPaint();
        int currentTextColor = textView.getCurrentTextColor();
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(this.A00);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeCap(Paint.Cap.ROUND);
        textView.setTextColor(this.A01);
        function1.invoke(canvas);
        paint.setStyle(Paint.Style.FILL);
        textView.setTextColor(currentTextColor);
        function1.invoke(canvas);
    }
}
