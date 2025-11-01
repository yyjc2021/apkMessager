package p000X;

import com.facebook.tigon.fbtigon.FBTigonConfig;
import com.facebook.tigon.fbtigon.FBTigonService;
import com.facebook.tigon.video.MainTigonDataSourceFactory;
import java.util.concurrent.ScheduledExecutorService;

/* renamed from: X.7Ac, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC152207Ac {
    public static AbstractC152207Ac A00;
    public static AbstractC152207Ac A01;
    public static final AbstractC152207Ac A02;

    static {
        AbstractC152207Ac abstractC152207Ac = new AbstractC152207Ac() { // from class: X.5cp
        };
        A02 = abstractC152207Ac;
        A00 = abstractC152207Ac;
        A01 = abstractC152207Ac;
    }

    public InterfaceC165157nS A01(InterfaceC55897Rrz interfaceC55897Rrz, InterfaceC161377h1 interfaceC161377h1, C139526g2 c139526g2, String str, int i, int i2) {
        if (!(this instanceof MainTigonDataSourceFactory)) {
            C24750yX.A0G(str, 0);
            C133106Nl c133106Nl = new C133106Nl(new C133096Nk(), str, i, i2);
            if (interfaceC55897Rrz != null) {
                c133106Nl.A7p(interfaceC55897Rrz);
            }
            return new C139696gJ(c133106Nl);
        }
        MainTigonDataSourceFactory mainTigonDataSourceFactory = (MainTigonDataSourceFactory) this;
        FBTigonService fBTigonService = (FBTigonService) mainTigonDataSourceFactory.A06.get();
        ScheduledExecutorService scheduledExecutorService = mainTigonDataSourceFactory.A04;
        C58822kk c58822kk = (C58822kk) mainTigonDataSourceFactory.A03.get();
        return new C139556g5(interfaceC55897Rrz, interfaceC161377h1, (C61572qm) mainTigonDataSourceFactory.A00.get(), (C61562ql) mainTigonDataSourceFactory.A02.get(), (C60252oL) mainTigonDataSourceFactory.A05.get(), c58822kk, (FBTigonConfig) mainTigonDataSourceFactory.A01.get(), fBTigonService, str, scheduledExecutorService, i, i2);
    }

    public String A02() {
        return this instanceof MainTigonDataSourceFactory ? "Tigon" : "Apache";
    }
}
