package p000X;

import android.os.Build;
import android.view.SurfaceControl;

/* renamed from: X.Qar, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53775Qar {
    public boolean A00;
    public final SurfaceControl.Transaction A01;
    public final C50968Oho A02;

    public C53775Qar(C50968Oho c50968Oho) {
        C24750yX.A0G(c50968Oho, 1);
        this.A02 = c50968Oho;
        this.A01 = new SurfaceControl.Transaction();
        this.A00 = true;
    }

    public static final void A00(C53775Qar c53775Qar, Exception exc) throws Exception {
        if (!(exc instanceof NullPointerException) && ((!(exc instanceof IllegalStateException) || !c53775Qar.A02.A0O) && !c53775Qar.A02.A0N)) {
            throw exc;
        }
        c53775Qar.A00 = false;
    }

    public final void A01(SurfaceControl surfaceControl) {
        C24750yX.A0G(surfaceControl, 0);
        if (!this.A00 || !surfaceControl.isValid()) {
            this.A01.close();
            return;
        }
        try {
            this.A01.apply();
        } catch (Exception unused) {
        } catch (Throwable th) {
            this.A01.close();
            throw th;
        }
        this.A01.close();
    }

    public final void A02(SurfaceControl surfaceControl) throws Exception {
        C24750yX.A0G(surfaceControl, 0);
        try {
            if (Build.VERSION.SDK_INT >= 31) {
                this.A01.setFrameRate(surfaceControl, 0.0f, 1, 0);
            }
        } catch (Exception e) {
            A00(this, e);
        }
    }

    public final void A03(SurfaceControl surfaceControl, int i, int i2) throws Exception {
        C24750yX.A0G(surfaceControl, 0);
        try {
            C24750yX.A0F(this.A01.setBufferSize(surfaceControl, i, i2));
        } catch (Exception e) {
            A00(this, e);
        }
    }

    public final void A04(SurfaceControl surfaceControl, SurfaceControl surfaceControl2) throws Exception {
        C24750yX.A0G(surfaceControl, 0);
        try {
            C24750yX.A0F(this.A01.reparent(surfaceControl, surfaceControl2));
        } catch (Exception e) {
            A00(this, e);
        }
    }

    public final void A05(SurfaceControl surfaceControl, boolean z) throws Exception {
        C24750yX.A0G(surfaceControl, 0);
        try {
            C24750yX.A0F(this.A01.setVisibility(surfaceControl, z));
        } catch (Exception e) {
            A00(this, e);
        }
    }
}
