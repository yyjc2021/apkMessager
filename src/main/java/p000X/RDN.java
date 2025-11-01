package p000X;

import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;

/* loaded from: classes10.dex */
public final class RDN implements InterfaceC55559RkS {
    public InterfaceC55596RlJ A00;
    public InterfaceC55596RlJ A01;
    public InterfaceC55596RlJ A02;
    public InterfaceC55596RlJ A03;
    public InterfaceC55897Rrz A04;
    public R4C A05;
    public R4C A06;
    public C52748Psj A07;
    public C115825ca A08;
    public C132136Jr A09;
    public C132106Jo A0A;
    public C115755cT A0B;
    public boolean A0C;
    public boolean A0D;
    public final int A0E;
    public final InterfaceC55596RlJ A0F;
    public final InterfaceC55606RlT A0G;
    public final C52982Pwk A0H;
    public final InterfaceC55707Rn8 A0I;
    public final C52538Pp7 A0J;

    public RDN(InterfaceC55596RlJ interfaceC55596RlJ, InterfaceC55596RlJ interfaceC55596RlJ2, InterfaceC55596RlJ interfaceC55596RlJ3, InterfaceC55596RlJ interfaceC55596RlJ4, InterfaceC55596RlJ interfaceC55596RlJ5, InterfaceC55897Rrz interfaceC55897Rrz, InterfaceC55606RlT interfaceC55606RlT, C52982Pwk c52982Pwk, R4C r4c, R4C r4c2, C52748Psj c52748Psj, C115825ca c115825ca, InterfaceC55707Rn8 interfaceC55707Rn8, C132136Jr c132136Jr, C132106Jo c132106Jo, C52538Pp7 c52538Pp7, C115755cT c115755cT, int i, boolean z) {
        this.A0D = false;
        this.A0A = null;
        this.A0B = null;
        this.A09 = null;
        this.A08 = null;
        this.A06 = null;
        this.A05 = null;
        this.A07 = null;
        this.A0G = interfaceC55606RlT;
        this.A0F = interfaceC55596RlJ;
        this.A0E = i * SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
        this.A0H = c52982Pwk;
        this.A0J = c52538Pp7;
        this.A0I = interfaceC55707Rn8;
        this.A0D = true;
        this.A03 = interfaceC55596RlJ2;
        this.A00 = interfaceC55596RlJ3;
        this.A02 = interfaceC55596RlJ4;
        this.A01 = interfaceC55596RlJ5;
        this.A0C = z;
        this.A0A = c132106Jo;
        this.A0B = c115755cT;
        this.A09 = c132136Jr;
        this.A08 = c115825ca;
        this.A06 = r4c;
        this.A05 = r4c2;
        this.A07 = c52748Psj;
        this.A04 = interfaceC55897Rrz;
        if (interfaceC55707Rn8 == null) {
            throw AnonymousClass001.A0R("Use new DebugEventLoggerImpl(null) if you don't need to pass a logger.");
        }
    }
}
