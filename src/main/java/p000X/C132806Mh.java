package p000X;

import android.os.SystemClock;
import com.facebook.acra.anr.processmonitor.detector.ProcessErrorMonitorANRDetector;
import com.facebook.tigon.tigonhuc.HucClient;
import com.facebook.video.heroplayer.setting.HeroPlayerSetting;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: X.6Mh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C132806Mh {
    public long A00;
    public EnumC132816Mi A01;
    public final C115875cf A02;
    public final HeroPlayerSetting A03;
    public final C132016Je A07;
    public final Map A06 = new HashMap();
    public final List A04 = new ArrayList();
    public final List A05 = new ArrayList();

    public C132806Mh(C132016Je c132016Je, C115875cf c115875cf, HeroPlayerSetting heroPlayerSetting) {
        SystemClock.elapsedRealtime();
        this.A00 = -9223372036854775807L;
        this.A03 = heroPlayerSetting;
        this.A02 = c115875cf;
        this.A07 = c132016Je;
        A00(this);
    }

    public static void A00(C132806Mh c132806Mh) {
        Map map = c132806Mh.A06;
        EnumC132816Mi enumC132816Mi = EnumC132816Mi.A05;
        C115825ca c115825ca = c132806Mh.A02.A03;
        boolean zA02 = c115825ca.A02();
        int i = HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS;
        if (zA02) {
            i = 6000;
        }
        Integer num = C0RG.A01;
        C132826Mj c132826Mj = new C132826Mj(c132806Mh, num, i);
        int i2 = c115825ca.A02() ? 20000 : 25000;
        Integer num2 = C0RG.A00;
        map.put(enumC132816Mi, Arrays.asList(c132826Mj, new C132826Mj(c132806Mh, num2, i2)));
        map.put(EnumC132816Mi.A04, Arrays.asList(new C132826Mj(c132806Mh, num, 6000), new C132826Mj(c132806Mh, num2, 20000)));
        map.put(EnumC132816Mi.A06, Collections.singletonList(new C132826Mj(c132806Mh, num, 4200)));
        map.put(EnumC132816Mi.A03, Collections.singletonList(new C132826Mj(c132806Mh, num, ProcessErrorMonitorANRDetector.START_DELAY_MS)));
    }
}
