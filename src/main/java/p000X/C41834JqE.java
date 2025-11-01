package p000X;

import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.JqE, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41834JqE {
    public static final /* synthetic */ C41834JqE A00 = new C41834JqE();

    public static final C39412Ioc A00(Function0 function0, int i) {
        LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = (LightweightQuickPerformanceLogger) function0.invoke();
        C39413Iod c39413IodA00 = JGG.A00();
        C08540Fu c08540FuA0E = C05A.A0E();
        C24750yX.A0J(lightweightQuickPerformanceLogger, c08540FuA0E);
        C39412Ioc c39412Ioc = new C39412Ioc(lightweightQuickPerformanceLogger, c39413IodA00, null, c08540FuA0E, 88, false);
        c39412Ioc.A02 = c39413IodA00;
        C41585Jk1 c41585Jk1A00 = C41585Jk1.A00();
        C24750yX.A0C(c41585Jk1A00);
        c39412Ioc.A01 = c41585Jk1A00;
        c39412Ioc.A00 = new C39385Io6(new RunnableC42986KTm(c39412Ioc));
        C142196ky c142196ky = new C142196ky(485105812, "SLIDE_SNAPSHOT");
        EnumC142216l2 enumC142216l2 = EnumC142216l2.A02;
        Integer num = C0RG.A01;
        c39412Ioc.A03 = new C142236l4(null, PeX.A03, c142196ky, EnumC142226l3.A05, enumC142216l2, num, new ConcurrentHashMap(), i, true, false, false);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c39412Ioc;
    }
}
