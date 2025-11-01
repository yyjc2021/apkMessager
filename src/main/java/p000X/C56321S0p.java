package p000X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.view.GestureDetector;
import com.google.common.collect.LinkedListMultimap;
import java.util.Deque;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import redex.C$StoreFenceHelper;

/* renamed from: X.S0p */
/* loaded from: classes11.dex */
public final class C56321S0p extends Drawable {
    public long A00;
    public long A01;
    public Paint A02;
    public GestureDetector A03;
    public InterfaceC76673fl A04;
    public SkB A05;
    public L8G A06;
    public UAL A07;
    public AbstractC56277RzT A08;
    public TC8 A09;
    public LinkedListMultimap A0A;
    public Deque A0B;
    public Queue A0C;
    public boolean A0D;
    public boolean A0E;

    public static final C56321S0p A00(C45U c45u) {
        C56321S0p c56321S0p = new C56321S0p();
        c56321S0p.A0C = new LinkedList();
        c56321S0p.A0B = new LinkedList();
        c56321S0p.A0A = new LinkedListMultimap();
        c56321S0p.A02 = new Paint();
        c56321S0p.A08 = new C56620SLv(c56321S0p, 1);
        c56321S0p.A0E = true;
        c56321S0p.A04 = c45u.BBz();
        Context context = (Context) AbstractC272018e.A06(66026);
        UAL ual = (UAL) C272118f.A01(114689);
        L8G l8g = (L8G) C272118f.A01(131324);
        c56321S0p.A07 = ual;
        c56321S0p.A06 = l8g;
        GestureDetector gestureDetector = new GestureDetector(context, new S3M(c56321S0p));
        c56321S0p.A03 = gestureDetector;
        gestureDetector.setIsLongpressEnabled(false);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c56321S0p;
    }

    public static void A01(U8F u8f, C56321S0p c56321S0p) {
        if (c56321S0p.A0B.isEmpty() && c56321S0p.A0C.isEmpty()) {
            c56321S0p.A07.Chx(c56321S0p.A08);
        }
        Queue queue = c56321S0p.A0C;
        if (queue.isEmpty()) {
            c56321S0p.A01 = Math.max(c56321S0p.A01, SystemClock.uptimeMillis());
        }
        c56321S0p.A0D = true;
        queue.add(u8f);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        canvas.save();
        canvas.translate(canvas.getWidth() / 2, 0.0f);
        for (SkB skB : this.A0B) {
            Paint paint = this.A02;
            paint.setAlpha((int) skB.A00);
            canvas.save();
            canvas.translate(skB.A04, skB.A05);
            canvas.rotate(skB.A01);
            float f = skB.A03;
            canvas.scale(f, f);
            C59124Tic c59124Tic = skB.A07;
            float fB7n = skB.A09.B7n(skB.A06);
            List list = c59124Tic.A0C;
            Drawable drawable = (Drawable) list.get((int) (list.size() * AbstractC18590mV.A00(fB7n, 0.0f, 0.99f)));
            drawable.setAlpha(paint.getAlpha());
            drawable.setBounds((-((Drawable) list.get(0)).getIntrinsicWidth()) / 2, (-((Drawable) list.get(0)).getIntrinsicHeight()) / 2, ((Drawable) list.get(0)).getIntrinsicWidth() / 2, ((Drawable) list.get(0)).getIntrinsicHeight() / 2);
            drawable.draw(canvas);
            canvas.restore();
        }
        this.A02.setAlpha(255);
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.A02.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.A02.setColorFilter(colorFilter);
    }
}
