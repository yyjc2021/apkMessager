package p000X;

import android.os.Handler;

/* renamed from: X.Ts8, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59548Ts8 implements UAz {
    public float A00;
    public long A01;
    public Handler A02;
    public TNG A03;
    public long A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;

    public static final void A00(C59548Ts8 c59548Ts8) {
        if (!c59548Ts8.A06 || c59548Ts8.A05) {
            return;
        }
        float fCurrentTimeMillis = 1.0f - ((System.currentTimeMillis() - c59548Ts8.A04) / c59548Ts8.A01);
        c59548Ts8.A00 = fCurrentTimeMillis;
        if (fCurrentTimeMillis > 0.0f) {
            c59548Ts8.A03.A04(fCurrentTimeMillis);
            c59548Ts8.A02.postDelayed(new TuD(c59548Ts8), 20L);
            return;
        }
        c59548Ts8.A07 = false;
        c59548Ts8.A06 = false;
        c59548Ts8.A05 = false;
        c59548Ts8.A00 = 0.0f;
        TNG tng = c59548Ts8.A03;
        if (tng.A06.B7m() == 0.0f) {
            TNG.A00(tng);
        }
    }

    @Override // p000X.UAz
    public float B7m() {
        return this.A00;
    }

    @Override // p000X.UAz
    public boolean BZr() {
        return this.A05;
    }

    @Override // p000X.UAz
    public boolean BbR() {
        return this.A07;
    }

    @Override // p000X.UAz
    public void D3b(float f) {
        this.A00 = f;
    }

    @Override // p000X.UAz
    public void cancel() {
        this.A07 = false;
        this.A06 = false;
        this.A05 = false;
        this.A02.removeCallbacksAndMessages(null);
        this.A03.A06.D3b(0.0f);
    }

    @Override // p000X.UAz
    public boolean isRunning() {
        return this.A06;
    }

    @Override // p000X.UAz
    public void pause() {
        if (this.A06) {
            this.A05 = true;
        }
    }

    @Override // p000X.UAz
    public void resume() {
        if (this.A06 && this.A05) {
            this.A04 = System.currentTimeMillis() - ((long) ((1.0f - this.A00) * this.A01));
            this.A05 = false;
            A00(this);
        }
    }

    @Override // p000X.UAz
    public void start() {
        if (this.A06) {
            return;
        }
        this.A04 = System.currentTimeMillis();
        this.A07 = true;
        this.A06 = true;
        this.A05 = false;
        A00(this);
    }
}
