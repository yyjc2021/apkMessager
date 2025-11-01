package p000X;

import android.graphics.Rect;
import android.os.SystemClock;

/* renamed from: X.R8r */
/* loaded from: classes10.dex */
public final class C54508R8r implements InterfaceC55985Rtm {
    public long A00;
    public long A01;
    public boolean A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;
    public boolean A06;
    public int A07;
    public int A08;
    public int A09;
    public int A0A;
    public final Rect A0D = AbstractC36435HSq.A0Y();
    public final Rect A0B = AbstractC36435HSq.A0Y();
    public final Rect A0C = AbstractC36435HSq.A0Y();
    public final Rect A0F = AbstractC36435HSq.A0Y();
    public final Rect A0E = AbstractC36435HSq.A0Y();

    @Override // p000X.InterfaceC55985Rtm
    public void Anl(Rect rect) {
        C24750yX.A0G(rect, 0);
        rect.set(this.A0B);
    }

    @Override // p000X.InterfaceC55985Rtm
    public void Anm(Rect rect) {
        C24750yX.A0G(rect, 0);
        rect.set(this.A0C);
    }

    @Override // p000X.InterfaceC55985Rtm
    public void Ann(Rect rect) {
        C24750yX.A0G(rect, 0);
        rect.set(this.A0D);
    }

    @Override // p000X.InterfaceC55985Rtm
    public boolean BXN() {
        return this.A02;
    }

    @Override // p000X.InterfaceC55985Rtm
    public boolean BXO() {
        return this.A03;
    }

    @Override // p000X.InterfaceC55985Rtm
    public boolean BXP() {
        return this.A04;
    }

    @Override // p000X.InterfaceC55985Rtm
    public boolean BXQ() {
        return this.A05;
    }

    @Override // p000X.InterfaceC55985Rtm
    public void C4D(Rect rect) {
        if (rect == null) {
            if (this.A06) {
                long jElapsedRealtime = this.A00;
                if (jElapsedRealtime == 0) {
                    jElapsedRealtime = SystemClock.elapsedRealtime();
                    this.A00 = jElapsedRealtime;
                }
                if (AbstractC50863Ofy.A0I(jElapsedRealtime) <= 2000) {
                    return;
                }
            }
            this.A05 = false;
            this.A02 = false;
            this.A03 = false;
            this.A04 = false;
            this.A06 = false;
            this.A00 = 0L;
            this.A01 = 0L;
            return;
        }
        this.A05 = true;
        AbstractC54009Qli.A03(rect, this.A0A, this.A09, this.A08, this.A07);
        Rect rect2 = this.A0B;
        rect2.set(rect);
        Rect rect3 = this.A0C;
        rect3.left = rect2.left;
        rect3.right = rect2.right;
        rect3.top = rect2.top;
        rect3.bottom = rect2.bottom;
        QT2.A00(rect3, 0.2f, 0.15f, 0.15f);
        float fHeight = rect3.height() / this.A0E.height();
        if (this.A06) {
            if (this.A0F.contains(rect3)) {
                this.A00 = 0L;
                this.A02 = true;
            } else {
                long jElapsedRealtime2 = this.A00;
                if (jElapsedRealtime2 == 0) {
                    jElapsedRealtime2 = SystemClock.elapsedRealtime();
                    this.A00 = jElapsedRealtime2;
                }
                if (AbstractC50863Ofy.A0I(jElapsedRealtime2) > 2000) {
                    this.A06 = false;
                    this.A00 = 0L;
                    this.A02 = false;
                }
            }
            this.A04 = false;
            this.A03 = false;
            return;
        }
        boolean zContains = this.A0D.contains(rect3);
        boolean zA1S = AbstractC93754aD.A1S((fHeight > 0.9f ? 1 : (fHeight == 0.9f ? 0 : -1)));
        boolean zA1T = C18O.A1T((fHeight > 1.2f ? 1 : (fHeight == 1.2f ? 0 : -1)));
        if (this.A01 == 0) {
            this.A01 = SystemClock.elapsedRealtime();
        }
        if (SystemClock.elapsedRealtime() - this.A00 < 2000) {
            this.A04 = false;
            this.A03 = false;
        } else if (zA1T) {
            this.A04 = false;
            this.A03 = true;
        } else {
            if (zContains) {
                this.A00 = 0L;
                this.A04 = zA1S;
                this.A03 = false;
                this.A02 = !zA1S;
                if (zA1S) {
                    return;
                }
                this.A06 = true;
                return;
            }
            this.A04 = false;
            this.A03 = false;
        }
        this.A02 = false;
    }

    @Override // p000X.InterfaceC55985Rtm
    public void CMF(int i, int i2, int i3, int i4) {
        float f;
        float f2;
        if (this.A08 == i && this.A07 == i2 && this.A0A == i3 && this.A09 == i4) {
            return;
        }
        this.A08 = i;
        this.A07 = i2;
        this.A0A = i3;
        this.A09 = i4;
        QT2.A01(this.A0D, i3, i4);
        this.A0F.set(0, 0, this.A0A, this.A09);
        Rect rect = this.A0E;
        float fMax = Math.max(0.416f, 0.61959654f) * 1.2f;
        float f3 = i3;
        float f4 = f3 * fMax;
        float f5 = i4;
        float f6 = f5 * fMax;
        if (f4 / f6 > 0.7255814f) {
            f2 = 0.7255814f * f6;
            f = f6;
        } else {
            f = f4 / 0.7255814f;
            f2 = f4;
        }
        float f7 = ((f3 - f4) / 2.0f) + ((f4 - f2) / 2.0f);
        float f8 = ((f5 - f6) / 2.0f) + ((f6 - f) / 2.0f);
        rect.set((int) f7, (int) f8, (int) (f7 + f2), (int) (f8 + f));
    }
}
