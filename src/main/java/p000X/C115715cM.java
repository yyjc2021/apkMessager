package p000X;

import android.os.Handler;
import com.facebook.exoplayer.formatevaluator.configuration.AbrContextAwareConfiguration;
import com.facebook.quicklog.dataproviders.IoStatsProvider;
import com.facebook.traffic.tasossignalsinterface.TasosSignalsInterfaceImpl;
import com.facebook.traffic.tasossignalsinterface.TasosSignalsInterfaceImplFactory;
import com.facebook.traffic.tasosvideobwe.TasosVideoBandwidthMeterFactory;
import com.facebook.video.heroplayer.setting.HeroPlayerSetting;
import java.util.List;

/* renamed from: X.5cM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C115715cM extends AbstractC51026Oik {
    public static final C115725cN A00 = new InterfaceC162127iE() { // from class: X.5cN
        public final TasosVideoBandwidthMeterFactory A00 = TasosVideoBandwidthMeterFactory.INSTANCE;

        @Override // p000X.InterfaceC162127iE
        public InterfaceC56114RwE create(InterfaceC161577hL interfaceC161577hL, AbrContextAwareConfiguration abrContextAwareConfiguration, HeroPlayerSetting heroPlayerSetting) {
            C24750yX.A0G(interfaceC161577hL, 0);
            return heroPlayerSetting.bandwidthEstimationSetting.enableTasosBwe ? this.A00.create(interfaceC161577hL, abrContextAwareConfiguration, heroPlayerSetting) : new C116035cz((InterfaceC165427nw) interfaceC161577hL, abrContextAwareConfiguration);
        }
    };
    public static final C115735cP A01 = new InterfaceC162147iG() { // from class: X.5cP
        public final TasosSignalsInterfaceImplFactory A00 = TasosSignalsInterfaceImplFactory.INSTANCE;

        @Override // p000X.InterfaceC162147iG
        public InterfaceC162137iF create(HeroPlayerSetting heroPlayerSetting) {
            return heroPlayerSetting.enableTasosSignalsInterface ? new TasosSignalsInterfaceImpl(heroPlayerSetting) : new C115935cn();
        }
    };

    public C115715cM() {
        super(null);
    }

    @Override // p000X.AbstractC51026Oik
    public InterfaceC162127iE A00() {
        return A00;
    }

    @Override // p000X.AbstractC51026Oik
    public InterfaceC162147iG A01() {
        return A01;
    }

    @Override // p000X.AbstractC51026Oik
    public InterfaceC56068RvI A03() {
        return new InterfaceC56068RvI() { // from class: X.3Ty
            public final C31151Rk A00;
            public final IoStatsProvider A01;
            public final C72333Tz A02 = new C72333Tz();

            {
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
                List list = ((C3GH) C272118f.A01(67175)).A00;
                if (list.contains(this)) {
                    return;
                }
                list.add(this);
            }

            @Override // p000X.InterfaceC56068RvI
            public boolean BWT(Handler handler, HeroPlayerSetting heroPlayerSetting) {
                C1Ty c1Ty;
                C24750yX.A0G(handler, 1);
                if (!heroPlayerSetting.gen.enable_scroll_delta_hardware_stress) {
                    return this.A02.BWT(handler, heroPlayerSetting);
                }
                C31151Rk c31151Rk = this.A00;
                return (c31151Rk == null || (c1Ty = (C1Ty) c31151Rk.A02()) == null || !"true".equals(c1Ty.A04)) ? false : true;
            }
        };
    }

    @Override // p000X.AbstractC51026Oik
    public C152197Ab A07() {
        return new C116235dL();
    }

    @Override // p000X.AbstractC51026Oik
    public C51017Oib A08() {
        return new C132936Mu();
    }

    @Override // p000X.AbstractC51026Oik
    public C116425de A09() {
        C116425de c116425de = new C116425de();
        c116425de.A01 = A05();
        c116425de.A02 = A06();
        c116425de.A00 = A04();
        return c116425de;
    }

    @Override // p000X.AbstractC51026Oik
    public void A0A() {
    }

    @Override // p000X.AbstractC51026Oik
    public void A0B() {
    }
}
