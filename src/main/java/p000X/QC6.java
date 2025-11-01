package p000X;

import java.util.concurrent.ScheduledExecutorService;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public abstract class QC6 {
    public static AbstractC63382tr A00;

    static {
        ScheduledExecutorService scheduledExecutorService = AbstractC53326QCi.A01;
        if (scheduledExecutorService == null) {
            synchronized (AbstractC53326QCi.A00) {
                ScheduledExecutorService scheduledExecutorService2 = AbstractC53326QCi.A01;
                scheduledExecutorService = scheduledExecutorService2;
                if (scheduledExecutorService2 == null) {
                    AbstractC63382tr abstractC63382tr = AbstractC42501to.A00;
                    C24750yX.A0G(abstractC63382tr, 1);
                    ScheduledExecutorServiceC51195OmO scheduledExecutorServiceC51195OmO = new ScheduledExecutorServiceC51195OmO();
                    scheduledExecutorServiceC51195OmO.A00 = abstractC63382tr;
                    scheduledExecutorServiceC51195OmO.A01 = AbstractC42831uN.A02(abstractC63382tr);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    AbstractC53326QCi.A01 = scheduledExecutorServiceC51195OmO;
                    scheduledExecutorService = scheduledExecutorServiceC51195OmO;
                }
            }
        }
        A00 = new C43051um(scheduledExecutorService);
    }
}
