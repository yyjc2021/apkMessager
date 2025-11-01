package p000X;

import com.facebook.video.heroplayer.setting.HeroPlayerSetting;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Map;

/* renamed from: X.6Mn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C132866Mn {
    public final C132016Je A00;
    public final C132896Mq A01;
    public final C116755eB A02;
    public final C115785cW A03;
    public final Deque A04 = new ArrayDeque();
    public final boolean A05;
    public final boolean A06;
    public final C132876Mo A07;
    public final HeroPlayerSetting A08;

    /* JADX WARN: Removed duplicated region for block: B:15:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0067  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C132866Mn(C132016Je c132016Je, C116755eB c116755eB, HeroPlayerSetting heroPlayerSetting) {
        Map map;
        EnumC132886Mp enumC132886Mp;
        boolean z;
        boolean z2;
        boolean z3;
        C115785cW c115785cW = C115785cW.A02;
        this.A03 = c115785cW;
        this.A08 = heroPlayerSetting;
        this.A02 = c116755eB;
        this.A00 = c132016Je;
        C132876Mo c132876Mo = new C132876Mo(c132016Je, heroPlayerSetting);
        this.A07 = c132876Mo;
        C132016Je c132016Je2 = c132876Mo.A00;
        if (!c132016Je2.A01()) {
            map = c132876Mo.A02;
            enumC132886Mp = EnumC132886Mp.VOD;
        } else if (!c132876Mo.A01.enableLiveTierSpecificRebuffer) {
            map = c132876Mo.A02;
            enumC132886Mp = EnumC132886Mp.LIVE_DEFAULT;
        } else if (c132016Je2.A0u) {
            map = c132876Mo.A02;
            enumC132886Mp = EnumC132886Mp.LIVE_PREMIUM_TIER;
        } else if (c132016Je2.A0q) {
            map = c132876Mo.A02;
            enumC132886Mp = EnumC132886Mp.LIVE_API_TIER;
        }
        C132896Mq c132896Mq = (C132896Mq) map.get(enumC132886Mp);
        this.A01 = c132896Mq;
        if (!heroPlayerSetting.enableDynamicMinRebufferMsController || c132016Je.A0R == null) {
            z = false;
        } else {
            z = true;
            if (c132896Mq == null) {
            }
        }
        this.A05 = z;
        if (heroPlayerSetting.enableGlobalStallMonitor) {
            synchronized (c115785cW) {
                z3 = C115785cW.A01;
            }
            z2 = z3 && heroPlayerSetting.globalStallCountsToUpdateDynamicRebuffer > 0 && !c132016Je.A01();
        }
        this.A06 = z2;
    }
}
