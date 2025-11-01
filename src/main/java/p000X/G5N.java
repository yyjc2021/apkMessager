package p000X;

import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import java.util.concurrent.ScheduledExecutorService;

/* loaded from: classes7.dex */
public final class G5N {
    public final C2NS A00;
    public final C2NS A01;
    public final C2NS A02;
    public final C2NS A03;
    public final C273418w A04;
    public final Runnable A05;
    public final Runnable A06;
    public final InterfaceC90164Io A07;

    public G5N() {
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        this.A07 = interfaceC90164IoA08;
        this.A04 = C273318u.A00(100175);
        this.A05 = new HB9(this);
        this.A06 = new HBA(this);
        C273418w c273418wA00 = C273518x.A00(16429);
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) interfaceC90164IoA08;
        long jAxI = mobileConfigUnsafeContext.AxI(36594332543355053L);
        long jAxI2 = mobileConfigUnsafeContext.AxI(36594332543486127L);
        C0M4 c0m4 = c273418wA00.A00;
        this.A00 = new C2NS((ScheduledExecutorService) c0m4.get(), jAxI, jAxI2);
        this.A02 = new C2NS((ScheduledExecutorService) c0m4.get(), mobileConfigUnsafeContext.AxI(36594332543289516L), mobileConfigUnsafeContext.AxI(36594332543420590L));
        this.A01 = new C2NS((ScheduledExecutorService) c0m4.get(), 3 * mobileConfigUnsafeContext.AxI(36594332543355053L), 3 * mobileConfigUnsafeContext.AxI(36594332543486127L));
        this.A03 = new C2NS((ScheduledExecutorService) c0m4.get(), 3 * mobileConfigUnsafeContext.AxI(36594332543289516L), 3 * mobileConfigUnsafeContext.AxI(36594332543420590L));
    }
}
