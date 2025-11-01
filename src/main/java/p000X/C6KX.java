package p000X;

import android.os.SystemClock;
import com.facebook.video.heroplayer.setting.HeroPlayerSetting;

/* renamed from: X.6KX, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6KX extends AbstractC50897Ogb {
    public final InterfaceC56110RwA A00;
    public final C6K7 A01;
    public final InterfaceC56023RuT A02;
    public final C6KC A03;
    public final C6KD A04;
    public final HeroPlayerSetting A05;
    public final boolean A06;
    public final C53751QaI A07;
    public final boolean A08;
    public final boolean A09;

    public C6KX(InterfaceC56110RwA interfaceC56110RwA, C6K7 c6k7, InterfaceC56023RuT interfaceC56023RuT, C6KC c6kc, C6KD c6kd, C53751QaI c53751QaI, HeroPlayerSetting heroPlayerSetting) {
        super(interfaceC56110RwA);
        this.A04 = c6kd;
        this.A07 = c53751QaI;
        C115445br c115445br = heroPlayerSetting.gen;
        this.A09 = c115445br.enable_m3m_live_relative_time_migration;
        this.A08 = c115445br.enable_stream_error_handling_migration;
        this.A06 = c115445br.enable_in_play_stall_negative_testing;
        this.A00 = interfaceC56110RwA;
        this.A03 = c6kc;
        this.A05 = heroPlayerSetting;
        this.A02 = interfaceC56023RuT;
        this.A01 = c6k7;
    }

    @Override // p000X.AbstractC50897Ogb, p000X.InterfaceC56110RwA
    public void AQM(C132636Lq c132636Lq, C132726Lz c132726Lz, InterfaceC133076Ni interfaceC133076Ni, C132756Mc[] c132756McArr, long j, long j2, long j3, boolean z, boolean z2) {
        super.AQM(c132636Lq, c132726Lz, interfaceC133076Ni, c132756McArr, j, j2, j3, z, z2);
    }

    @Override // p000X.AbstractC50897Ogb, p000X.InterfaceC56110RwA
    public boolean BaO() {
        return super.BaO();
    }

    @Override // p000X.AbstractC50897Ogb, p000X.InterfaceC56110RwA
    public void Bjl() throws OlL {
        if (!this.A08) {
            super.Bjl();
            return;
        }
        C6KD c6kd = this.A04;
        try {
            super.Bjl();
        } catch (OlL e) {
            if (e.getClass().equals(OlL.class)) {
                long j = c6kd.A01;
                if (j > 0) {
                    long j2 = c6kd.A00;
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    if (j2 == -9223372036854775807L) {
                        c6kd.A00 = jElapsedRealtime;
                        return;
                    } else if (jElapsedRealtime - j2 <= j) {
                        return;
                    }
                }
            }
            throw e;
        }
    }

    @Override // p000X.AbstractC50897Ogb, p000X.InterfaceC56110RwA
    public void Cpp(long j, long j2) {
        super.Cpp(j, j2);
    }

    @Override // p000X.AbstractC50897Ogb, p000X.InterfaceC56110RwA
    public void start() {
        C53751QaI c53751QaI;
        if (this.A09 && (c53751QaI = this.A07) != null) {
            synchronized (c53751QaI) {
                if (!c53751QaI.A03) {
                    c53751QaI.A00 = SystemClock.elapsedRealtime();
                    c53751QaI.A03 = true;
                }
            }
        }
        super.start();
    }

    @Override // p000X.AbstractC50897Ogb, p000X.InterfaceC56110RwA
    public void stop() {
        C53751QaI c53751QaI;
        if (this.A09 && (c53751QaI = this.A07) != null) {
            synchronized (c53751QaI) {
                if (c53751QaI.A03) {
                    c53751QaI.A01(c53751QaI.A00());
                    c53751QaI.A03 = false;
                }
            }
        }
        super.stop();
    }
}
