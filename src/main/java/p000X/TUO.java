package p000X;

import android.graphics.Paint;
import android.graphics.Rect;
import android.util.DisplayMetrics;
import android.util.Log;

/* loaded from: classes11.dex */
public abstract class TUO {
    public static int A00 = 50;
    public static int A01 = 8000;
    public static Paint.FontMetrics A03;
    public static Rect A05;
    public static DisplayMetrics A06;
    public static C57241SjT A07;
    public static Rect A09;
    public static Rect A08 = AbstractC36435HSq.A0Y();
    public static Paint.FontMetrics A02 = new Paint.FontMetrics();
    public static Rect A04 = AbstractC36435HSq.A0Y();

    static {
        C57241SjT c57241SjT = new C57241SjT();
        c57241SjT.A00(1);
        A07 = c57241SjT;
        A09 = AbstractC36435HSq.A0Y();
        A05 = AbstractC36435HSq.A0Y();
        A03 = new Paint.FontMetrics();
    }

    public static float A00(double d) {
        if (Double.isInfinite(d) || Double.isNaN(d) || d == 0.0d) {
            return 0.0f;
        }
        return Math.round(d * r3) / ((float) Math.pow(10.0d, 1 - AbstractC56225RyY.A04((float) Math.log10(d < 0.0d ? -d : d))));
    }

    public static float A01(float f) {
        DisplayMetrics displayMetrics = A06;
        if (displayMetrics != null) {
            return f * displayMetrics.density;
        }
        Log.e("MPChartLib-Utils", "Utils NOT INITIALIZED. You need to call Utils.init(...) at least once before calling Utils.convertDpToPixel(...). Otherwise conversion does not take place.");
        return f;
    }

    public static int A02(Paint paint, String str) {
        Rect rect = A08;
        rect.set(0, 0, 0, 0);
        paint.getTextBounds(str, 0, str.length(), rect);
        return rect.height();
    }

    public static SR1 A03(Paint paint, String str) {
        SR1 sr1 = (SR1) SR1.A02.A02();
        sr1.A01 = 0.0f;
        sr1.A00 = 0.0f;
        Rect rect = A04;
        rect.set(0, 0, 0, 0);
        paint.getTextBounds(str, 0, str.length(), rect);
        sr1.A01 = rect.width();
        sr1.A00 = rect.height();
        return sr1;
    }
}
