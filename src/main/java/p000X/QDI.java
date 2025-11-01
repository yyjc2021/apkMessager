package p000X;

import android.os.Handler;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.util.Arrays;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicLong;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public abstract class QDI {
    public static C53454QIa A00;
    public static C53501QKk A01;
    public static Handler A02;
    public static P16 A03;

    public static final void A00(P16 p16) {
        boolean z = p16.A04;
        boolean z2 = p16.A05;
        A03 = p16;
        A02 = AnonymousClass001.A0A(AbstractC93744aC.A08("RelLithoDebugEventStore", 10));
        C53454QIa c53454QIa = new C53454QIa();
        c53454QIa.A02 = z;
        c53454QIa.A01 = AbstractC50863Ofy.A15();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A00 = c53454QIa;
        c53454QIa.A00 = AnonymousClass001.A0A(AbstractC93744aC.A08("RelLithoMainThreadWaitsWatchdog", -4));
        C1H9.A03(new P46(c53454QIa, new String[]{"Litho.TreeFuture.Wait", "Litho.TreeFuture.Resume", "Litho.TreeFuture.Get"}));
        if (z2) {
            Handler handler = A02;
            if (handler == null) {
                C24750yX.A0O("backgroundHandler");
                throw C0RU.createAndThrow();
            }
            C53501QKk c53501QKk = new C53501QKk();
            c53501QKk.A01 = p16;
            c53501QKk.A00 = handler;
            c53501QKk.A06 = new AtomicLong(0L);
            c53501QKk.A07 = new AtomicLong(0L);
            c53501QKk.A04 = new AtomicLong(0L);
            c53501QKk.A05 = new AtomicLong(0L);
            c53501QKk.A08 = new AtomicLong(0L);
            c53501QKk.A03 = new ConcurrentLinkedQueue();
            c53501QKk.A02 = new RLS(c53501QKk);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            A01 = c53501QKk;
            String str = c53501QKk.A01.A03;
            String[] strArrA1b = C18N.A1b(str.length() == 0 ? AbstractC16250gj.A1H(C18M.A00(773), C18M.A00(64), "Litho.TreeFuture.Interrupt", "Litho.TreeFuture.Resume", "Litho.TreeFuture.Run", "Litho.TreeFuture.Wait", "Litho.TreeFuture.Get", "Litho.TreeFuture.GetPartial") : C18O.A0w(str, InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, 0), 0);
            C1H9.A03(new P47(c53501QKk, Arrays.copyOf(strArrA1b, strArrA1b.length)));
        }
    }
}
