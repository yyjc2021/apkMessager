package p000X;

import android.content.Context;
import com.facebook.exoplayer.formatevaluator.configuration.AbrContextAwareConfiguration;
import com.facebook.video.heroplayer.setting.HeroPlayerSetting;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.5cl */
/* loaded from: classes4.dex */
public final class C115925cl {
    public int A00;
    public int A01;
    public C115995cu A02;
    public C116065d4 A03;
    public AbrContextAwareConfiguration A04;
    public C115825ca A05;
    public C115315be A06;
    public InterfaceC165427nw A07;
    public ExecutorService A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;
    public boolean A0E;
    public boolean A0F;
    public final Context A0G;
    public final C115915ck A0H;
    public final InterfaceC162137iF A0I;
    public final C115855cd A0L;
    public final BlockingQueue A0J = new LinkedBlockingDeque();
    public final AtomicBoolean A0K = new AtomicBoolean(false);
    public String A08 = "ExoService";

    public C115925cl(Context context, C115915ck c115915ck, C115825ca c115825ca, C115855cd c115855cd, C115315be c115315be, HeroPlayerSetting heroPlayerSetting, InterfaceC165427nw interfaceC165427nw) {
        this.A0G = context;
        this.A0H = c115915ck;
        this.A06 = c115315be;
        this.A05 = c115825ca;
        C115935cn c115935cn = new C115935cn();
        this.A0I = c115935cn;
        this.A02 = new C115995cu(new C115945co(c115915ck), null, EnumC115975cr.PREFETCH, EnumC115985cs.GENERAL, heroPlayerSetting);
        if (!c115315be.shouldUseFreshAbrEvaluatorPerLivePrefetch) {
            AbrContextAwareConfiguration abrContextAwareConfiguration = new AbrContextAwareConfiguration(c115315be, c115825ca, c115935cn, new C116015cw(), true, true);
            this.A04 = abrContextAwareConfiguration;
            this.A03 = new C116065d4(context, new C116035cz(interfaceC165427nw, abrContextAwareConfiguration), null, new C116015cw(), this.A02, null, this.A04, null, c115825ca, c115315be.forceUpdateFormatListIfFormatSizeChanged);
        }
        this.A05 = c115825ca;
        this.A07 = interfaceC165427nw;
        this.A0E = c115315be.liveShouldFilterHardwareCapabilities;
        this.A0L = c115855cd;
        this.A0F = heroPlayerSetting.shouldLogInbandTelemetryBweDebugString;
        this.A0D = heroPlayerSetting.enableVrlQplLoggingEvents;
        this.A0A = heroPlayerSetting.cancelOngoingRequest;
        this.A0B = heroPlayerSetting.enableCDNDebugHeaders;
        this.A01 = heroPlayerSetting.predictiveDashReadTimeoutMs;
        this.A00 = heroPlayerSetting.forceOneSemanticsWaveHandling;
        this.A0C = heroPlayerSetting.enableTransferListenerCallbackPerfFix;
    }
}
