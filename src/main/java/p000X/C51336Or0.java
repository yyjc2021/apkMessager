package p000X;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import redex.C$StoreFenceHelper;

/* renamed from: X.Or0, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51336Or0 extends Drawable implements Animatable, InterfaceC44220Kt2 {
    public InterfaceC56121RwM A00;
    public InterfaceC164437mA A01;
    public final C111615Le A02;
    public final C52688Prg A03;
    public final RMQ A04;

    public C51336Or0(InterfaceC56121RwM interfaceC56121RwM) {
        this.A00 = interfaceC56121RwM;
        C24750yX.A0G(interfaceC56121RwM, 1);
        C50911Ogr c50911Ogr = new C50911Ogr();
        c50911Ogr.A01 = interfaceC56121RwM;
        c50911Ogr.A00 = -1L;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C52688Prg c52688Prg = new C52688Prg();
        c52688Prg.A06 = c50911Ogr;
        c52688Prg.A01 = -1;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A03 = c52688Prg;
        this.A01 = new C22544AnO();
        C111615Le c111615Le = new C111615Le();
        c111615Le.A01(this);
        this.A02 = c111615Le;
        this.A04 = new RMQ(this);
    }

    @Override // p000X.InterfaceC44220Kt2
    public void APu() {
        this.A00.clear();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        C52688Prg c52688Prg = this.A03;
        long jUptimeMillis = c52688Prg.A07 ? SystemClock.uptimeMillis() - c52688Prg.A05 : Math.max(c52688Prg.A03, 0L);
        int iA00 = c52688Prg.A06.A00(jUptimeMillis);
        c52688Prg.A03 = jUptimeMillis;
        if (iA00 == -1) {
            iA00 = this.A00.getFrameCount() - 1;
            c52688Prg.A07 = false;
            this.A01.BpC();
        } else if (iA00 == 0 && c52688Prg.A01 != -1) {
            SystemClock.uptimeMillis();
        }
        if (this.A00.APh(canvas, this, iA00)) {
            this.A01.Bp9(this, iA00);
            c52688Prg.A01 = iA00;
        } else {
            c52688Prg.A00++;
        }
        if (c52688Prg.A07) {
            long jA02 = c52688Prg.A06.A02(SystemClock.uptimeMillis() - c52688Prg.A05);
            if (jA02 != -1) {
                long j = jA02 + 8;
                if (j != -1) {
                    scheduleSelf(this.A04, j);
                    return;
                }
            } else {
                c52688Prg.A07 = false;
            }
        }
        this.A01.BpC();
        c52688Prg.A07 = false;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.A00.AuK();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.A00.AuN();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.A03.A07;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        C24750yX.A0G(rect, 0);
        this.A00.Cwj(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.A02.A00 = i;
        this.A00.Cw8(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.A02.A00(colorFilter);
        this.A00.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        if (this.A00.getFrameCount() > 0) {
            C52688Prg c52688Prg = this.A03;
            if (!c52688Prg.A07) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                c52688Prg.A05 = jUptimeMillis - c52688Prg.A04;
                c52688Prg.A03 = jUptimeMillis - c52688Prg.A02;
                c52688Prg.A01 = -1;
                c52688Prg.A07 = true;
            }
            this.A01.BpB();
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        C52688Prg c52688Prg = this.A03;
        if (c52688Prg.A07) {
            long jUptimeMillis = SystemClock.uptimeMillis();
            c52688Prg.A04 = jUptimeMillis - c52688Prg.A05;
            c52688Prg.A02 = jUptimeMillis - c52688Prg.A03;
            c52688Prg.A05 = 0L;
            c52688Prg.A03 = -1L;
            c52688Prg.A01 = -1;
            c52688Prg.A07 = false;
        }
        this.A01.BpC();
        unscheduleSelf(this.A04);
    }
}
