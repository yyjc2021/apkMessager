package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.S2h */
/* loaded from: classes11.dex */
public final class C56352S2h extends Drawable {
    public long A00;
    public long A01;
    public String A02 = "";
    public boolean A03;
    public float A04;
    public boolean A05;
    public final float A06;
    public final float A07;
    public final float A08;
    public final long A09;
    public final S2w A0A;
    public final LinkedList A0B;
    public final List A0C;
    public final List A0D;
    public final List A0E;
    public final List A0F;
    public final Path A0G;
    public final RectF A0H;

    public C56352S2h(Context context, List list, float f, float f2, long j) {
        this.A07 = f;
        this.A06 = f2;
        ArrayList arrayListA01 = TNv.A01(context);
        ArrayList arrayListA1R = AnonymousClass177.A1R(list);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Drawable drawable = (Drawable) it.next();
            SUO suo = SUO.A06;
            Resources resources = context.getResources();
            C24750yX.A0C(resources);
            InterfaceC44540KyM interfaceC44540KyMA00 = AbstractC40475JFu.A00(resources, drawable, 1);
            C57146Sgy c57146Sgy = new C57146Sgy();
            c57146Sgy.A01 = interfaceC44540KyMA00;
            c57146Sgy.A02 = new int[]{0};
            c57146Sgy.A00 = SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA1R.add(new TD5(c57146Sgy, suo));
        }
        this.A0D = AbstractC12100Xa.A0e(arrayListA1R, arrayListA01);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        this.A0E = arrayListA0t;
        this.A0B = new LinkedList();
        C24750yX.A0C(context.getResources());
        this.A08 = C0CS.A03(r1, 50.0f);
        this.A09 = C09670Ly.A02(j / AbstractC36438HSt.A05(context));
        this.A0C = TNv.A02((int) (f2 * 255.0f));
        this.A0F = arrayListA0t;
        S2w s2w = new S2w();
        s2w.A00 = AbstractC93734aB.A1C(this);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0A = s2w;
        this.A0G = AbstractC36435HSq.A0W();
        this.A0H = new RectF();
    }

    public final void A00(float f) {
        if (this.A04 != f) {
            this.A04 = f;
            this.A05 = true;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Paint paintA0V;
        C24750yX.A0G(canvas, 0);
        long jUptimeMillis = SystemClock.uptimeMillis();
        long j = this.A00;
        if (j == 0) {
            j = jUptimeMillis - 16;
            this.A00 = j;
        }
        long j2 = jUptimeMillis - j;
        if (j2 > 60) {
            j2 = 60;
        }
        this.A00 = jUptimeMillis;
        List<TF6> list = this.A0E;
        ArrayList arrayListA0t = null;
        for (TF6 tf6 : list) {
            float f = j2 / 1000.0f;
            TG4 tg4 = tf6.A03;
            tg4.A00(f);
            TFF tff = tf6.A04;
            tg4.A01(tff, f);
            tf6.A00 += j2;
            if (tff.A06 > getBounds().bottom + (tf6.A02.A00 * tff.A03)) {
                if (arrayListA0t == null) {
                    arrayListA0t = AnonymousClass001.A0t();
                }
                arrayListA0t.add(tf6);
            }
        }
        if (arrayListA0t != null) {
            list.removeAll(arrayListA0t);
            this.A0B.addAll(arrayListA0t);
        }
        long j3 = this.A01 - j2;
        this.A01 = j3;
        if (j3 <= 0 && AbstractC22355AkG.A01(this) > 0) {
            this.A01 = (this.A09 * 100) / AbstractC22355AkG.A01(this);
            TF6 tf62 = (TF6) this.A0B.poll();
            if (tf62 == null) {
                List list2 = this.A0D;
                C08020Dh c08020Dh = AbstractC08010Dg.A00;
                TD5 td5 = (TD5) AbstractC12100Xa.A0S(list2, c08020Dh);
                if (td5.A03 == SUO.A06) {
                    paintA0V = AbstractC36435HSq.A0V(6);
                    paintA0V.setAlpha((int) (this.A06 * 255.0f));
                } else {
                    paintA0V = (Paint) AbstractC12100Xa.A0S(this.A0C, c08020Dh);
                }
                tf62 = new TF6(paintA0V, td5, AbstractC08010Dg.A01.A07());
            }
            list.add(tf62);
            TFF tff2 = tf62.A04;
            float f2 = getBounds().left;
            float f3 = getBounds().right;
            AbstractC08010Dg abstractC08010Dg = AbstractC08010Dg.A01;
            tff2.A05 = f2 + (abstractC08010Dg.A02() * (f3 - f2));
            tff2.A06 = getBounds().top - (tf62.A02.A00 * tff2.A03);
            tff2.A02 = abstractC08010Dg.A02() * 360.0f;
            float fA02 = 0.6f + (abstractC08010Dg.A02() * (1.1f - 0.6f));
            tff2.A03 = fA02;
            tff2.A04 = fA02;
            TG4 tg42 = tf62.A03;
            tg42.A09 = this.A08;
            float f4 = this.A07;
            float f5 = (-1.0f) * f4;
            tg42.A04 = f5 + (abstractC08010Dg.A02() * (f4 - f5));
        }
        if (this.A05) {
            Path path = this.A0G;
            path.rewind();
            RectF rectF = this.A0H;
            float f6 = this.A04;
            path.addRoundRect(rectF, f6, f6, Path.Direction.CW);
            this.A05 = false;
        }
        Path path2 = this.A0G;
        int iSave = canvas.save();
        canvas.clipPath(path2);
        try {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((TF6) it.next()).A00(canvas);
            }
            canvas.restoreToCount(iSave);
            this.A0A.postDelayed(new RunnableC59622Tu3(this), 33L);
        } catch (Throwable th) {
            canvas.restoreToCount(iSave);
            throw th;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        C24750yX.A0G(rect, 0);
        super.onBoundsChange(rect);
        RectF rectF = this.A0H;
        rectF.set(rect);
        Path path = this.A0G;
        path.rewind();
        float f = this.A04;
        path.addRoundRect(rectF, f, f, Path.Direction.CW);
        this.A01 = 0L;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        Iterator it = this.A0C.iterator();
        while (it.hasNext()) {
            ((Paint) it.next()).setAlpha((int) (this.A06 * i));
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }
}
