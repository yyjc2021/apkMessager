package p000X;

import android.content.Context;
import android.os.Handler;
import android.os.SystemClock;
import com.facebook.video.heroplayer.setting.HeroPlayerSetting;

/* renamed from: X.OtQ */
/* loaded from: classes10.dex */
public final class C51443OtQ extends C132386Kr {
    public float A00;
    public long A01;
    public long A02;
    public final HeroPlayerSetting A03;
    public final C6KW A04;

    public C51443OtQ(Context context, Handler handler, InterfaceC164977n4 interfaceC164977n4, InterfaceC56025RuW interfaceC56025RuW, InterfaceC55601RlO interfaceC55601RlO, C6KA c6ka, C6KE c6ke, C6K7 c6k7, C6K2 c6k2, HeroPlayerSetting heroPlayerSetting, boolean z) {
        super(context, handler, interfaceC164977n4, interfaceC56025RuW, interfaceC55601RlO, c6ka, c6ke, c6k7, z, heroPlayerSetting.isAudioDataSummaryEnabled, heroPlayerSetting.onlyCheckForDecoderSupport);
        this.A01 = -9223372036854775807L;
        this.A03 = heroPlayerSetting;
        this.A04 = new C6KW(handler, c6k2);
    }

    @Override // p000X.C132386Kr, p000X.AbstractC50896Oga
    public void A0c() {
        super.A0c();
        this.A01 = -9223372036854775807L;
    }

    @Override // p000X.C132386Kr, p000X.AbstractC50901Ogf, p000X.AbstractC50896Oga
    public void A0g(long j, boolean z) {
        long jA0I;
        if (z) {
            long j2 = this.A03.audioLazyLoadSetting.allowJoiningTimeMs;
            jA0I = AbstractC50896Oga.A0I((j2 > 0L ? 1 : (j2 == 0L ? 0 : -1)), j2);
        } else {
            jA0I = -9223372036854775807L;
        }
        this.A01 = jA0I;
        super.A0g(j, z);
    }

    @Override // p000X.C132386Kr, p000X.AbstractC50901Ogf, p000X.AbstractC50896Oga
    public void A0h(boolean z, boolean z2) throws IllegalStateException {
        long jA0I;
        if (z) {
            long j = this.A03.audioLazyLoadSetting.allowJoiningTimeMs;
            jA0I = AbstractC50896Oga.A0I((j > 0L ? 1 : (j == 0L ? 0 : -1)), j);
        } else {
            jA0I = -9223372036854775807L;
        }
        this.A01 = jA0I;
        super.A0h(z, z2);
    }

    @Override // p000X.C132386Kr, p000X.AbstractC50896Oga, p000X.InterfaceC55597RlK
    public void BQT(int i, Object obj) {
        if (i == 2) {
            float fA00 = C18N.A00(obj);
            this.A00 = fA00;
            if (fA00 > 0.0f) {
                this.A02 = SystemClock.elapsedRealtime();
            }
            C115375bk c115375bk = this.A03.audioLazyLoadSetting;
            if (c115375bk.allowJoiningOnSetVolume) {
                long j = c115375bk.allowJoiningTimeMs;
                this.A01 = AbstractC50896Oga.A0I((j > 0L ? 1 : (j == 0L ? 0 : -1)), j);
            }
        }
        super.BQT(i, obj);
    }

    @Override // p000X.C132386Kr, p000X.InterfaceC56110RwA
    public boolean BX2() {
        HeroPlayerSetting heroPlayerSetting = this.A03;
        return (heroPlayerSetting.audioLazyLoadSetting.fixClockSwitchJump && BaO() && !heroPlayerSetting.audioLazyLoadSetting.fixClockSwitchJumpEnableFbEnded) ? super.BX2() : this.A00 <= 0.0f || SystemClock.elapsedRealtime() - this.A02 < ((long) heroPlayerSetting.audioLazyLoadSetting.maxLoadTimeBeforeStallMs) || super.BX2();
    }

    @Override // p000X.C132386Kr, p000X.AbstractC50901Ogf, p000X.InterfaceC56110RwA
    public boolean BaO() {
        long j = this.A01;
        if (j == -9223372036854775807L || SystemClock.elapsedRealtime() >= j) {
            return super.BaO();
        }
        return true;
    }
}
