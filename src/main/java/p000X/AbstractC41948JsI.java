package p000X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.SystemClock;
import java.lang.ref.Reference;
import java.util.HashMap;
import java.util.Iterator;

/* renamed from: X.JsI, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC41948JsI {
    public static float A00 = 1.0f;
    public static long A01;
    public static Context A02;
    public static final HashMap A03 = new HashMap(16);
    public static final float A04 = ((float) Math.sqrt(3.0d)) / 2.0f;

    public static JKG A00() {
        JKG jkgA00;
        String strA0U = AbstractC10760Rg.A0U("hue_", 240.0f);
        HashMap map = A03;
        Reference reference = (Reference) map.get(strA0U);
        if (reference == null || (jkgA00 = (JKG) reference.get()) == null) {
            Paint paintA0V = AbstractC36435HSq.A0V(1);
            float f = A00 * 10.0f;
            int iA0A = AbstractC36435HSq.A0A(2.0f, f);
            int iA0A2 = AbstractC36435HSq.A0A(3.0f, f);
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iA0A + 10, iA0A2 + 10, Bitmap.Config.ARGB_4444);
            Canvas canvasA0S = AbstractC36435HSq.A0S(bitmapCreateBitmap);
            float[] fArrA1a = AbstractC36436HSr.A1a(240.0f, 3);
            fArrA1a[1] = 1.0f;
            fArrA1a[2] = 1.0f;
            int iHSVToColor = Color.HSVToColor(fArrA1a);
            fArrA1a[2] = 0.8f;
            int iHSVToColor2 = Color.HSVToColor(fArrA1a);
            fArrA1a[2] = 0.5f;
            int iHSVToColor3 = Color.HSVToColor(fArrA1a);
            paintA0V.setColor(iHSVToColor);
            float f2 = f + 5.0f;
            float f3 = iA0A2 + 5;
            A02(canvasA0S, paintA0V, f2, f3, f);
            paintA0V.setColor(iHSVToColor3);
            canvasA0S.drawCircle(f2, f2, f / 2.5f, paintA0V);
            AbstractC36435HSq.A1Q(paintA0V);
            paintA0V.setStrokeWidth(A00);
            paintA0V.setColor(iHSVToColor2);
            A02(canvasA0S, paintA0V, f2, f3, f);
            if (bitmapCreateBitmap == null) {
                return null;
            }
            jkgA00 = JKG.A00(bitmapCreateBitmap, strA0U, map);
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        long j = A01;
        if (j >= 600000 || j == 0) {
            A01 = jUptimeMillis;
            Iterator itA10 = AnonymousClass001.A10(map);
            while (itA10.hasNext()) {
                if (((Reference) C18P.A0g(itA10)).get() == null) {
                    itA10.remove();
                }
            }
        }
        return jkgA00;
    }

    public static JKG A01(int i) {
        JKG jkgA00;
        if (A02 == null) {
            return null;
        }
        String strA0V = AbstractC10760Rg.A0V("resource_", i);
        HashMap map = A03;
        Reference reference = (Reference) map.get(strA0V);
        if (reference == null || (jkgA00 = (JKG) reference.get()) == null) {
            Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(A02.getResources(), i);
            if (bitmapDecodeResource == null) {
                return null;
            }
            jkgA00 = JKG.A00(bitmapDecodeResource, strA0V, map);
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        long j = A01;
        if (j >= 600000 || j == 0) {
            A01 = jUptimeMillis;
            Iterator itA10 = AnonymousClass001.A10(map);
            while (itA10.hasNext()) {
                if (((Reference) C18P.A0g(itA10)).get() == null) {
                    itA10.remove();
                }
            }
        }
        return jkgA00;
    }

    public static void A02(Canvas canvas, Paint paint, float f, float f2, float f3) {
        Path pathA0W = AbstractC36435HSq.A0W();
        float f4 = f3 * 2.0f;
        float f5 = f2 - f4;
        pathA0W.moveTo(f, f5);
        pathA0W.arcTo(AbstractC36435HSq.A0b(f - f3, f5 - f3, f + f3, f5 + f3), 30.0f, -240.0f, true);
        pathA0W.lineTo(f, f4 + f5);
        AbstractC36440HSv.A0o(canvas, paint, pathA0W, f + (A04 * f3), f5 + (f3 * 0.5f));
    }
}
