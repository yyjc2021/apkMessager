package p000X;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import dalvik.annotation.optimization.NeverInline;
import redex.C$StoreFenceHelper;

/* renamed from: X.6F9 */
/* loaded from: classes4.dex */
public final class C6F9 extends Drawable implements Animatable, InterfaceC44220Kt2 {
    public static final InterfaceC164437mA A0F = new C22544AnO();
    public int A00;
    public long A01;
    public InterfaceC56121RwM A02;
    public int A03;
    public int A04;
    public long A05;
    public long A06;
    public long A07;
    public long A08;
    public C111615Le A09;
    public C50911Ogr A0A;
    public final Runnable A0B;
    public final C47716Mn1 A0C;
    public volatile InterfaceC164437mA A0D;
    public volatile boolean A0E;

    public C6F9(InterfaceC56121RwM interfaceC56121RwM) {
        C50911Ogr c50911Ogr;
        this.A02 = interfaceC56121RwM;
        this.A05 = 8L;
        this.A0D = A0F;
        C47716Mn1 c47716Mn1 = new C47716Mn1(this);
        this.A0C = c47716Mn1;
        this.A0B = new HUW(this);
        InterfaceC56121RwM interfaceC56121RwM2 = this.A02;
        if (interfaceC56121RwM2 == null) {
            c50911Ogr = null;
        } else {
            c50911Ogr = new C50911Ogr();
            c50911Ogr.A01 = interfaceC56121RwM2;
            c50911Ogr.A00 = -1L;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
        this.A0A = c50911Ogr;
        if (interfaceC56121RwM2 != null) {
            interfaceC56121RwM2.CwB(c47716Mn1);
        }
    }

    public final long A00() {
        InterfaceC56121RwM interfaceC56121RwM = this.A02;
        if (interfaceC56121RwM == null) {
            return 0L;
        }
        C50911Ogr c50911Ogr = this.A0A;
        if (c50911Ogr != null) {
            return c50911Ogr.A01();
        }
        int frameCount = interfaceC56121RwM.getFrameCount();
        int iApt = 0;
        for (int i = 0; i < frameCount; i++) {
            InterfaceC56121RwM interfaceC56121RwM2 = this.A02;
            C24750yX.A0F(interfaceC56121RwM2);
            iApt += interfaceC56121RwM2.Apt(i);
        }
        return iApt;
    }

    @NeverInline
    public final void A01() {
        if (this.A02 == null || this.A0A == null) {
            return;
        }
        this.A06 = 0L;
        this.A04 = 0;
        this.A08 = 0L;
        this.A07 = 0L;
        this.A01 = SystemClock.uptimeMillis();
        invalidateSelf();
    }

    public final void A02(InterfaceC56121RwM interfaceC56121RwM) {
        C50911Ogr c50911Ogr;
        InterfaceC56121RwM interfaceC56121RwM2 = this.A02;
        if (interfaceC56121RwM2 != null) {
            interfaceC56121RwM2.CwB(null);
        }
        this.A02 = interfaceC56121RwM;
        C50911Ogr c50911Ogr2 = new C50911Ogr();
        c50911Ogr2.A01 = interfaceC56121RwM;
        c50911Ogr2.A00 = -1L;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0A = c50911Ogr2;
        interfaceC56121RwM.CwB(this.A0C);
        InterfaceC56121RwM interfaceC56121RwM3 = this.A02;
        C24750yX.A0F(interfaceC56121RwM3);
        interfaceC56121RwM3.Cwj(getBounds());
        C111615Le c111615Le = this.A09;
        if (c111615Le != null) {
            c111615Le.A01(this);
        }
        InterfaceC56121RwM interfaceC56121RwM4 = this.A02;
        if (interfaceC56121RwM4 == null) {
            c50911Ogr = null;
        } else {
            c50911Ogr = new C50911Ogr();
            c50911Ogr.A01 = interfaceC56121RwM4;
            c50911Ogr.A00 = -1L;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
        this.A0A = c50911Ogr;
        stop();
    }

    @Override // p000X.InterfaceC44220Kt2
    public void APu() {
        InterfaceC56121RwM interfaceC56121RwM = this.A02;
        if (interfaceC56121RwM != null) {
            interfaceC56121RwM.clear();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        C50909Ogp c50909Ogp;
        C27803D5d c27803D5d;
        C24750yX.A0G(canvas, 0);
        if (this.A02 == null || this.A0A == null) {
            return;
        }
        long jUptimeMillis = this.A0E ? SystemClock.uptimeMillis() - this.A01 : (long) Math.max(this.A06, 0.0d);
        C50911Ogr c50911Ogr = this.A0A;
        if (c50911Ogr == null) {
            C24750yX.A0F(c50911Ogr);
        }
        int iA00 = c50911Ogr.A00(jUptimeMillis);
        if (iA00 == -1) {
            InterfaceC56121RwM interfaceC56121RwM = this.A02;
            C24750yX.A0F(interfaceC56121RwM);
            iA00 = interfaceC56121RwM.getFrameCount() - 1;
            InterfaceC56121RwM interfaceC56121RwM2 = this.A02;
            if (!(interfaceC56121RwM2 instanceof C50909Ogp) || (c50909Ogp = (C50909Ogp) interfaceC56121RwM2) == null || (c27803D5d = c50909Ogp.A0G) == null || !c27803D5d.A00()) {
                this.A0D.BpC();
                this.A0E = false;
            }
        }
        InterfaceC56121RwM interfaceC56121RwM3 = this.A02;
        if (interfaceC56121RwM3 == null) {
            C24750yX.A0F(interfaceC56121RwM3);
        }
        if (interfaceC56121RwM3.APh(canvas, this, iA00)) {
            this.A0D.Bp9(this, iA00);
            this.A03 = iA00;
        } else {
            this.A00++;
        }
        long jUptimeMillis2 = SystemClock.uptimeMillis();
        if (this.A0E) {
            C50911Ogr c50911Ogr2 = this.A0A;
            if (c50911Ogr2 == null) {
                C24750yX.A0F(c50911Ogr2);
            }
            long jA02 = c50911Ogr2.A02(jUptimeMillis2 - this.A01);
            if (jA02 != -1) {
                scheduleSelf(this.A0B, this.A01 + this.A05 + jA02);
            } else {
                this.A0D.BpC();
                this.A0E = false;
            }
        }
        this.A06 = jUptimeMillis;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        InterfaceC56121RwM interfaceC56121RwM = this.A02;
        return interfaceC56121RwM != null ? interfaceC56121RwM.AuK() : super.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        InterfaceC56121RwM interfaceC56121RwM = this.A02;
        return interfaceC56121RwM != null ? interfaceC56121RwM.AuN() : super.getIntrinsicWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.A0E;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        C24750yX.A0G(rect, 0);
        super.onBoundsChange(rect);
        InterfaceC56121RwM interfaceC56121RwM = this.A02;
        if (interfaceC56121RwM != null) {
            interfaceC56121RwM.Cwj(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLevelChange(int i) {
        if (this.A0E) {
            return false;
        }
        long j = i;
        if (this.A06 == j) {
            return false;
        }
        this.A06 = j;
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        C111615Le c111615Le = this.A09;
        if (c111615Le == null) {
            c111615Le = new C111615Le();
            this.A09 = c111615Le;
        }
        c111615Le.A00 = i;
        InterfaceC56121RwM interfaceC56121RwM = this.A02;
        if (interfaceC56121RwM != null) {
            interfaceC56121RwM.Cw8(i);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        C111615Le c111615Le = this.A09;
        if (c111615Le == null) {
            c111615Le = new C111615Le();
            this.A09 = c111615Le;
        }
        c111615Le.A00(colorFilter);
        InterfaceC56121RwM interfaceC56121RwM = this.A02;
        if (interfaceC56121RwM != null) {
            interfaceC56121RwM.setColorFilter(colorFilter);
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        InterfaceC56121RwM interfaceC56121RwM;
        if (this.A0E || (interfaceC56121RwM = this.A02) == null || interfaceC56121RwM.getFrameCount() <= 1) {
            return;
        }
        this.A0E = true;
        long jUptimeMillis = SystemClock.uptimeMillis();
        this.A01 = jUptimeMillis - this.A08;
        this.A06 = jUptimeMillis - this.A07;
        this.A03 = this.A04;
        invalidateSelf();
        this.A0D.BpB();
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        if (this.A0E) {
            long jUptimeMillis = SystemClock.uptimeMillis();
            this.A08 = jUptimeMillis - this.A01;
            this.A07 = jUptimeMillis - this.A06;
            this.A04 = this.A03;
            this.A0E = false;
            this.A01 = 0L;
            this.A06 = -1L;
            this.A03 = -1;
            unscheduleSelf(this.A0B);
            this.A0D.BpC();
        }
    }

    public C6F9() {
        this(null);
    }
}
