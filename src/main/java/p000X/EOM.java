package p000X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.SystemClock;
import android.view.View;
import com.facebook.common.callercontext.CallerContext;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class EOM extends View {
    public static final CallerContext A0C = CallerContext.A0B("BalloonsView");
    public static final Random A0D = new Random();
    public int A00;
    public int A01;
    public long A02;
    public Paint A03;
    public RectF A04;
    public C273418w A05;
    public Integer A06;
    public ArrayList A07;
    public List A08;
    public Function0 A09;
    public boolean A0A;
    public float A0B;

    public static final void A00(EOM eom, Integer num) {
        ArrayList arrayList = eom.A07;
        arrayList.clear();
        if (num.intValue() != 0) {
            throw C18N.A16();
        }
        C066307b c066307b = new C066307b(0, 11);
        ArrayList arrayListA1R = AnonymousClass177.A1R(c066307b);
        Iterator it = c066307b.iterator();
        while (it.hasNext()) {
            ((AbstractC09700Me) it).A00();
            int i = eom.A00;
            C32806FcP c32806FcP = new C32806FcP();
            double dRandom = Math.random();
            float f = 1.0f;
            if (dRandom < 0.5d) {
                f = -1.0f;
            }
            c32806FcP.A04 = f;
            c32806FcP.A06 = A0D.nextInt(i * 2) - i;
            c32806FcP.A05 = (int) (dRandom * i);
            c32806FcP.A00 = dRandom;
            c32806FcP.A01 = dRandom;
            c32806FcP.A03 = (((float) dRandom) * (0.6f - 0.2f)) + 0.2f;
            c32806FcP.A02 = (((int) (dRandom * 350.0d)) - 175) + 1100;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA1R.add(c32806FcP);
        }
        arrayList.addAll(arrayListA1R);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        int i;
        C24750yX.A0G(canvas, 0);
        if (this.A0A) {
            this.A0B = getWidth() / 8;
            Iterator it = this.A07.iterator();
            boolean z = false;
            int i2 = 0;
            while (it.hasNext()) {
                Object next = it.next();
                int i3 = i2 + 1;
                if (i2 < 0) {
                    AbstractC16250gj.A1L();
                    throw C0RU.createAndThrow();
                }
                C32806FcP c32806FcP = (C32806FcP) next;
                Bitmap bitmap = c32806FcP.A07;
                if (bitmap == null) {
                    List list = this.A08;
                    C24750yX.A0B(list);
                    bitmap = (Bitmap) AbstractC12100Xa.A0S(list, AbstractC08010Dg.A00);
                    c32806FcP.A07 = bitmap;
                }
                long jElapsedRealtime = SystemClock.elapsedRealtime() - this.A02;
                if (jElapsedRealtime >= 0) {
                    float f = jElapsedRealtime;
                    float f2 = c32806FcP.A02;
                    if (f < f2) {
                        float f3 = f / f2;
                        int height = bitmap.getHeight() / 2;
                        float height2 = ((r1 - height) - ((f3 * getHeight()) * 0.5f)) + ((float) (c32806FcP.A01 * this.A01));
                        float f4 = this.A0B;
                        float f5 = ((float) (c32806FcP.A00 * f4)) + (f4 * (i2 % 8)) + c32806FcP.A06;
                        double d = f3;
                        double dSin = (float) ((Math.sin(((c32806FcP.A04 * 6.0f) * 3.141592653589793d) * d) + 1.0d) / 2.0d);
                        double d2 = c32806FcP.A05;
                        float fA00 = f5 + ((float) AbstractC33477FqG.A00(dSin, -d2, d2));
                        float width = bitmap.getWidth() / 2;
                        float f6 = c32806FcP.A03;
                        if (f3 > 0.9f) {
                            double d3 = 1.0d - 0.8999999761581421d;
                            f6 = (float) (f6 * (1.0d + ((d3 != 0.0d ? (d - 0.8999999761581421d) / d3 : 0.0d) * (1.5d - 1.0d))));
                        }
                        float f7 = width * f6;
                        if (f3 > 0.9f) {
                            double d4 = 1.0d - 0.8999999761581421d;
                            i = (int) (255.0d + ((d4 != 0.0d ? (d - 0.8999999761581421d) / d4 : 0.0d) * (0.0d - 255.0d)));
                        } else {
                            i = 255;
                        }
                        RectF rectF = this.A04;
                        rectF.left = fA00 - f7;
                        rectF.right = fA00 + f7;
                        rectF.top = height2 - f7;
                        rectF.bottom = height2 + f7;
                        Paint paint = this.A03;
                        paint.setAlpha(i);
                        if (!bitmap.isRecycled()) {
                            canvas.drawBitmap(bitmap, (Rect) null, rectF, paint);
                        }
                        z = true;
                    }
                }
                i2 = i3;
            }
            if (z) {
                postInvalidateOnAnimation();
                return;
            }
            A00(this, this.A06);
            this.A08.clear();
            this.A0A = false;
            Function0 function0 = this.A09;
            if (function0 != null) {
                function0.invoke();
            }
        }
    }
}
