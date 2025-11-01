package p000X;

import android.content.Context;
import com.facebook.video.heroplayer.setting.HeroPlayerSetting;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.concurrent.ScheduledExecutorService;

/* renamed from: X.QWa */
/* loaded from: classes10.dex */
public final class C53670QWa {
    public static C53670QWa A02;
    public static boolean A03;
    public static final QQM A04 = new QQM();
    public QXF A00;
    public WeakReference A01;

    public static final C115635cD A00(C53670QWa c53670QWa) {
        QXF qxf = c53670QWa.A00;
        Map map = qxf.A05;
        HeroPlayerSetting heroPlayerSetting = qxf.A03;
        Context context = (Context) c53670QWa.A01.get();
        InterfaceC51028Oim interfaceC51028Oim = qxf.A04;
        ScheduledExecutorService scheduledExecutorService = qxf.A07;
        return C115635cD.A03(context, qxf.A00, qxf.A01, qxf.A02, heroPlayerSetting, interfaceC51028Oim, map, qxf.A06, scheduledExecutorService);
    }
}
