package p000X;

import com.facebook.video.heroplayer.setting.HeroPlayerSetting;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* loaded from: classes10.dex */
public final class QXF {
    public final C115605cA A00;
    public final C115625cC A01;
    public final AbstractC51026Oik A02;
    public final HeroPlayerSetting A03;
    public final InterfaceC51028Oim A04;
    public final Map A05;
    public final Executor A06;
    public final ScheduledExecutorService A07;
    public final boolean A08;

    public QXF(C115605cA c115605cA, C115625cC c115625cC, AbstractC51026Oik abstractC51026Oik, HeroPlayerSetting heroPlayerSetting, InterfaceC51028Oim interfaceC51028Oim, Map map, Executor executor, ScheduledExecutorService scheduledExecutorService, boolean z) {
        C18P.A1I(map, heroPlayerSetting);
        this.A05 = map;
        this.A03 = heroPlayerSetting;
        this.A04 = interfaceC51028Oim;
        this.A08 = z;
        this.A07 = scheduledExecutorService;
        this.A06 = executor;
        this.A00 = c115605cA;
        this.A01 = c115625cC;
        this.A02 = abstractC51026Oik;
    }

    public QXF() {
        this(null, null, null, HeroPlayerSetting.A01, new C54516R9d(), AnonymousClass001.A0w(), null, null, true);
    }
}
