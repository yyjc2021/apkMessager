package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.os.SystemClock;
import android.view.MotionEvent;
import com.facebook.orca.R$dimen.C01882;

/* loaded from: classes8.dex */
public final class JYQ {
    public float A00;
    public float A01;
    public float A02;
    public float A03;
    public float A04;
    public int A05;
    public long A06;
    public boolean A07;
    public float A08;
    public float A09;
    public float A0A;
    public float A0B;
    public float A0C;
    public float A0D;
    public int A0E;
    public final int A0F;
    public final Context A0G;
    public final InterfaceC44531KyD A0H;

    public JYQ(Context context, InterfaceC44531KyD interfaceC44531KyD) {
        this.A0G = context;
        this.A0H = interfaceC44531KyD;
        Resources resources = context.getResources();
        this.A0F = AbstractC36436HSr.A08(resources);
        this.A0E = resources.getDimensionPixelSize(C01882._name_removed__res_0x7f19009e);
    }

    public final float A00() {
        return AbstractC36439HSu.A00(this.A0D, this.A0C, this.A09, this.A08);
    }

    /* JADX WARN: Removed duplicated region for block: B:114:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x001f  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0155 A[PHI: r0
      0x0155: PHI (r0v14 boolean) = (r0v13 boolean), (r0v24 boolean) binds: [B:71:0x0142, B:75:0x014d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01ac  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A01(MotionEvent motionEvent) {
        boolean z;
        boolean z2;
        boolean z3;
        int actionIndex;
        int pointerCount;
        int i;
        int pointerCount2;
        boolean zA1S;
        int i2;
        int i3;
        float x;
        float y;
        boolean z4;
        boolean zCR5;
        int iSignum;
        int i4;
        motionEvent.getEventTime();
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 1 && actionMasked != 3) {
            z = false;
            if (actionMasked == 0) {
            }
            if (actionMasked != 0 || actionMasked == 6) {
                z2 = true;
            } else {
                z2 = false;
                if (actionMasked == 5) {
                }
            }
            if (actionMasked != 6) {
                z3 = true;
                actionIndex = motionEvent.getActionIndex();
            } else {
                z3 = false;
                actionIndex = -1;
            }
            pointerCount = motionEvent.getPointerCount();
            int i5 = pointerCount;
            if (z3) {
                i5 = pointerCount - 1;
            }
            float x2 = 0.0f;
            float y2 = 0.0f;
            for (i = 0; i < pointerCount; i++) {
                if (actionIndex != i) {
                    x2 += motionEvent.getX(i);
                    y2 += motionEvent.getY(i);
                }
            }
            float f = i5;
            float f2 = x2 / f;
            float f3 = y2 / f;
            long jUptimeMillis = SystemClock.uptimeMillis();
            pointerCount2 = motionEvent.getPointerCount();
            zA1S = C18O.A1S(((jUptimeMillis - this.A06) > 128L ? 1 : ((jUptimeMillis - this.A06) == 128L ? 0 : -1)));
            float f4 = 0.0f;
            int i6 = 0;
            for (i2 = 0; i2 < pointerCount2; i2++) {
                boolean zIsNaN = Float.isNaN(this.A02);
                int historySize = motionEvent.getHistorySize();
                int i7 = historySize + 1;
                int i8 = 0;
                while (i8 < i7) {
                    float historicalTouchMajor = i8 < historySize ? motionEvent.getHistoricalTouchMajor(i2, i8) : motionEvent.getTouchMajor(i2);
                    float f5 = this.A0F;
                    if (historicalTouchMajor < f5) {
                        historicalTouchMajor = f5;
                    }
                    f4 += historicalTouchMajor;
                    float f6 = this.A04;
                    if (Float.isNaN(f6) || historicalTouchMajor > f6) {
                        this.A04 = historicalTouchMajor;
                    }
                    float f7 = this.A03;
                    if (Float.isNaN(f7) || historicalTouchMajor < f7) {
                        this.A03 = historicalTouchMajor;
                    }
                    if (!zIsNaN && ((iSignum = (int) Math.signum(historicalTouchMajor - this.A02)) != (i4 = this.A05) || (iSignum == 0 && i4 == 0))) {
                        this.A05 = iSignum;
                        this.A06 = i8 < historySize ? motionEvent.getHistoricalEventTime(i8) : motionEvent.getEventTime();
                        zA1S = false;
                    }
                    i8++;
                }
                i6 += i7;
            }
            float f8 = f4 / i6;
            if (zA1S) {
                float f9 = this.A04;
                float f10 = this.A03;
                float f11 = ((f9 + f10) + f8) / 3.0f;
                this.A04 = (f9 + f11) / 2.0f;
                this.A03 = (f10 + f11) / 2.0f;
                this.A02 = f11;
                this.A05 = 0;
                this.A06 = motionEvent.getEventTime();
            }
            float fA01 = 0.0f;
            float fA012 = 0.0f;
            for (i3 = 0; i3 < pointerCount; i3++) {
                if (actionIndex != i3) {
                    float f12 = this.A02 / 2.0f;
                    fA01 += AbstractC165607oQ.A01(motionEvent.getX(i3), f2) + f12;
                    fA012 += AbstractC165607oQ.A01(motionEvent.getY(i3), f3) + f12;
                }
            }
            float f13 = fA01 / f;
            float f14 = fA012 / f;
            if (pointerCount <= 1) {
                x = motionEvent.getX(1) - motionEvent.getX(0);
                y = motionEvent.getY(1) - motionEvent.getY(0);
            } else {
                x = 0.0f;
                y = 0.0f;
            }
            float f15 = f13 * 2.0f;
            float f16 = f14 * 2.0f;
            float fSqrt = (float) Math.sqrt((f15 * f15) + (f16 * f16));
            z4 = this.A07;
            zCR5 = z4;
            this.A00 = f2;
            this.A01 = f3;
            if (z4) {
                if (fSqrt < this.A0E || z2) {
                    this.A0H.CR8();
                    this.A07 = false;
                    zCR5 = false;
                    if (z2) {
                    }
                }
            } else if (z2) {
                this.A08 = x;
                this.A0C = x;
                this.A0A = x;
                this.A09 = y;
                this.A0D = y;
                this.A0B = y;
            }
            int i9 = this.A0E;
            if (!zCR5 && fSqrt >= i9 && (z4 || Math.abs(AbstractC36439HSu.A00(this.A0B, this.A0A, y, x)) > 3.0f)) {
                this.A08 = x;
                this.A0C = x;
                this.A09 = y;
                this.A0D = y;
                zCR5 = this.A0H.CR5();
                this.A07 = zCR5;
            }
            if (actionMasked != 2) {
                this.A08 = x;
                this.A09 = y;
                if (!zCR5 || this.A0H.CR2(this)) {
                    this.A0C = this.A08;
                    this.A0D = this.A09;
                    return;
                }
                return;
            }
            return;
        }
        z = true;
        if (this.A07) {
            this.A0H.CR8();
            this.A07 = false;
        }
        if (z) {
            this.A04 = Float.NaN;
            this.A03 = Float.NaN;
            this.A02 = Float.NaN;
            this.A05 = 0;
            this.A06 = 0L;
            return;
        }
        if (actionMasked != 0) {
            z2 = true;
        }
        if (actionMasked != 6) {
        }
        pointerCount = motionEvent.getPointerCount();
        int i52 = pointerCount;
        if (z3) {
        }
        float x22 = 0.0f;
        float y22 = 0.0f;
        while (i < pointerCount) {
        }
        float f17 = i52;
        float f22 = x22 / f17;
        float f32 = y22 / f17;
        long jUptimeMillis2 = SystemClock.uptimeMillis();
        pointerCount2 = motionEvent.getPointerCount();
        zA1S = C18O.A1S(((jUptimeMillis2 - this.A06) > 128L ? 1 : ((jUptimeMillis2 - this.A06) == 128L ? 0 : -1)));
        float f42 = 0.0f;
        int i62 = 0;
        while (i2 < pointerCount2) {
        }
        float f82 = f42 / i62;
        if (zA1S) {
        }
        float fA013 = 0.0f;
        float fA0122 = 0.0f;
        while (i3 < pointerCount) {
        }
        float f132 = fA013 / f17;
        float f142 = fA0122 / f17;
        if (pointerCount <= 1) {
        }
        float f152 = f132 * 2.0f;
        float f162 = f142 * 2.0f;
        float fSqrt2 = (float) Math.sqrt((f152 * f152) + (f162 * f162));
        z4 = this.A07;
        zCR5 = z4;
        this.A00 = f22;
        this.A01 = f32;
        if (z4) {
        }
        int i92 = this.A0E;
        if (!zCR5) {
            this.A08 = x;
            this.A0C = x;
            this.A09 = y;
            this.A0D = y;
            zCR5 = this.A0H.CR5();
            this.A07 = zCR5;
        }
        if (actionMasked != 2) {
        }
    }
}
