package p000X;

import android.os.SystemClock;
import com.facebook.video.heroplayer.setting.HeroPlayerSetting;

/* renamed from: X.6Mk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C132836Mk implements UBU {
    public float A00;
    public long A01;
    public long A02 = -9223372036854775807L;
    public final int A03;
    public final int A04;
    public final HeroPlayerSetting A05;

    public C132836Mk(HeroPlayerSetting heroPlayerSetting) {
        this.A05 = heroPlayerSetting;
        this.A03 = heroPlayerSetting.scalingBufferErrorMs;
        this.A04 = heroPlayerSetting.timeBetweenPIDSamplesMs;
        this.A00 = heroPlayerSetting.pidParameterMultiplierInitial;
    }

    @Override // p000X.UBU
    public float B1p(C115525c0 c115525c0, float f, int i) {
        int i2;
        int i3 = c115525c0.desiredBuffer;
        int iMax = i3 - i;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (iMax > 0 && (i2 = this.A03) > 0) {
            iMax = (int) (iMax * Math.max(1.0d, i2 / i3));
        }
        long j = this.A02;
        if (j == -9223372036854775807L || j + this.A04 < jElapsedRealtime) {
            this.A02 = jElapsedRealtime;
            long j2 = this.A01 + iMax;
            this.A01 = j2;
            int i4 = c115525c0.pidIntegralBoundParamMs;
            if (i4 > 0) {
                this.A01 = Math.min(i4, Math.max(-i4, j2));
            }
        }
        double d = c115525c0.pidProportionalParam;
        float f2 = this.A00;
        double d2 = f2;
        double d3 = (1.0d - ((d * d2) * iMax)) - ((c115525c0.pidIntegralParam * d2) * this.A01);
        this.A00 = Math.max(this.A05.pidMultiplierFloor, f2 * 0.95f);
        return (float) d3;
    }
}
