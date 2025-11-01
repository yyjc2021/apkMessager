package p000X;

import android.animation.ValueAnimator;
import android.view.animation.LinearInterpolator;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class TNG {
    public boolean A01;
    public boolean A02;
    public boolean A03;
    public final UAz A06;
    public final Function0 A07;
    public final Function0 A08;
    public boolean A00 = true;
    public final C45441zC A05 = new C45441zC(AbstractC22355AkG.A0o());
    public final C273418w A04 = C273518x.A00(16424);

    /* JADX WARN: Multi-variable type inference failed */
    public TNG(Function0 function0, Function0 function02) {
        C59548Ts8 c59548Ts8;
        this.A08 = function0;
        this.A07 = function02;
        if (ValueAnimator.areAnimatorsEnabled()) {
            C59547Ts7 c59547Ts7 = new C59547Ts7();
            c59547Ts7.A01 = this;
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            valueAnimatorOfFloat.setDuration(7000L);
            valueAnimatorOfFloat.addUpdateListener(new TWP(c59547Ts7, 2));
            valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
            valueAnimatorOfFloat.addListener(new TWM(c59547Ts7, 1));
            valueAnimatorOfFloat.addListener(new TWM(c59547Ts7, 2));
            c59547Ts7.A00 = valueAnimatorOfFloat;
            c59548Ts8 = c59547Ts7;
        } else {
            C59548Ts8 c59548Ts82 = new C59548Ts8();
            c59548Ts82.A01 = 7000L;
            c59548Ts82.A03 = this;
            c59548Ts82.A02 = AnonymousClass001.A09();
            c59548Ts8 = c59548Ts82;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A06 = c59548Ts8;
    }

    public static final void A00(TNG tng) {
        if (tng.A01 || !tng.A00) {
            return;
        }
        tng.A01 = true;
        UAz uAz = tng.A06;
        if (uAz.isRunning() || uAz.B7m() > 0.0f) {
            uAz.cancel();
        }
        tng.A08.invoke();
    }

    public final void A01() {
        UAz uAz = this.A06;
        if (uAz.isRunning() || this.A01) {
            return;
        }
        this.A00 = true;
        this.A02 = true;
        this.A01 = false;
        uAz.D3b(1.0f);
        uAz.cancel();
        uAz.D3b(1.0f);
        uAz.start();
    }

    public final void A02() {
        this.A00 = false;
        this.A02 = false;
        UAz uAz = this.A06;
        if (uAz.isRunning() || uAz.B7m() > 0.0f) {
            uAz.cancel();
        }
    }

    public final void A03() {
        UAz uAz = this.A06;
        if (uAz.BZr() && uAz.B7m() > 0.0f) {
            this.A00 = true;
            uAz.resume();
        } else {
            if (!this.A00 || uAz.BbR()) {
                return;
            }
            uAz.D3b(1.0f);
            uAz.start();
        }
    }

    public void A04(float f) {
        UAz uAz = this.A06;
        uAz.D3b(f);
        ((C1CI) C273418w.A0D(this.A04)).A06(new TtR(this));
        float fB7m = uAz.B7m();
        if (this.A01 || !this.A02 || !uAz.BbR() || this.A03 || TimeUnit.MILLISECONDS.toSeconds(7000L) + fB7m > 1.0f) {
            return;
        }
        this.A03 = true;
    }
}
