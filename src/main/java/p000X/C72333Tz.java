package p000X;

import android.os.Handler;
import com.facebook.quicklog.dataproviders.IoStatsProvider;
import com.facebook.video.heroplayer.setting.HeroPlayerSetting;
import com.google.common.util.concurrent.ListenableFuture;

/* renamed from: X.3Tz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C72333Tz implements InterfaceC56068RvI {
    public final C31151Rk A00;
    public final IoStatsProvider A01;
    public volatile boolean A02;

    public C72333Tz() {
        C31151Rk c31151Rk;
        IoStatsProvider ioStatsProvider = null;
        try {
            c31151Rk = new C31151Rk();
        } catch (Exception unused) {
            c31151Rk = null;
        }
        try {
            ioStatsProvider = new IoStatsProvider();
        } catch (Exception unused2) {
        }
        this.A00 = c31151Rk;
        this.A01 = ioStatsProvider;
    }

    public static final boolean A00(C1U4 c1u4, HeroPlayerSetting heroPlayerSetting) {
        if (c1u4 != null) {
            C115445br c115445br = heroPlayerSetting.gen;
            long j = c115445br.preload_alloc_stall_threshold;
            long j2 = c115445br.preload_page_steal_threshold;
            long j3 = c115445br.preload_major_fault_threshold;
            long j4 = c115445br.preload_min_disk_space_kb;
            if (c1u4.A01 <= j && c1u4.A02 <= j2 && c1u4.A05 <= j3) {
                if (c1u4.A09 != null) {
                    C06o c06o = AbstractC065306n.A00;
                    c06o.A00.block();
                    if (c06o.A03.get() < j4) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    @Override // p000X.InterfaceC56068RvI
    public boolean BWT(Handler handler, HeroPlayerSetting heroPlayerSetting) {
        boolean zA00;
        C24750yX.A0G(handler, 1);
        try {
            C31151Rk c31151Rk = this.A00;
            if (c31151Rk != null) {
                Object objA02 = c31151Rk.A02();
                C24750yX.A0C(objA02);
                if ("true".equals(((C1Ty) objA02).A04)) {
                    return true;
                }
            }
            IoStatsProvider ioStatsProvider = this.A01;
            if (ioStatsProvider == null) {
                return false;
            }
            Object objA022 = ioStatsProvider.A02();
            C24750yX.A0C(objA022);
            ListenableFuture listenableFuture = (ListenableFuture) objA022;
            if (listenableFuture.isDone()) {
                zA00 = A00((C1U4) listenableFuture.get(), heroPlayerSetting);
                this.A02 = zA00;
            } else {
                C1E6.A0E(new C90X(heroPlayerSetting, this, 13), listenableFuture, new ExecutorC63692uV(handler, 3));
                zA00 = this.A02;
            }
            return zA00;
        } catch (Exception unused) {
            return false;
        }
    }
}
