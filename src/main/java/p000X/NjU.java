package p000X;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

@Deprecated
/* loaded from: classes9.dex */
public final class NjU implements C0NH {
    public static C0NH A00;
    public static final NjU A01 = new NjU();

    public static final C0NH A00() {
        ExecutorService threadPoolExecutor;
        C0NH c060704n = A00;
        if (c060704n == null) {
            synchronized (C47543Mk9.class) {
                threadPoolExecutor = C47543Mk9.A00;
                if (threadPoolExecutor == null) {
                    TimeUnit timeUnit = TimeUnit.SECONDS;
                    LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
                    OHX ohx = new OHX();
                    ohx.A00 = "ErrorReportingThread-";
                    ohx.A01 = new AtomicInteger(1);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    threadPoolExecutor = new ThreadPoolExecutor(0, 1, 60L, timeUnit, linkedBlockingQueue, ohx);
                    C47543Mk9.A00 = threadPoolExecutor;
                }
            }
            c060704n = new C060704n(threadPoolExecutor);
            A00 = c060704n;
        }
        if (c060704n != null) {
            return c060704n;
        }
        C24750yX.A0O("_reporter");
        throw C0RU.createAndThrow();
    }

    @Deprecated
    public static final void A01(EnumC46603MHl enumC46603MHl, String str, Throwable th) {
        C0NH c0nhA00 = A00();
        EnumC16870jG enumC16870jG = enumC46603MHl.fbErrorReportImpact;
        if (enumC16870jG == null) {
            enumC16870jG = EnumC16870jG.LOGGING;
        }
        c0nhA00.CqN(enumC16870jG, "ClipsVoiceoverStitchingHelper", str, th);
    }

    @Override // p000X.C0NH
    @Deprecated
    public void Ck2() {
    }

    @Override // p000X.C0NH
    @Deprecated
    public void CkA() {
    }

    @Override // p000X.C0NH
    @Deprecated
    public void CqM(EnumC16870jG enumC16870jG, String str, String str2) {
        AbstractC93754aD.A1K(enumC16870jG, str2);
        A00().CqM(enumC16870jG, str, str2);
    }

    @Override // p000X.C0NH
    @Deprecated
    public void CqN(EnumC16870jG enumC16870jG, String str, String str2, Throwable th) {
        AbstractC93764aE.A13(enumC16870jG, str, str2);
        A00().CqN(enumC16870jG, str, str2, th);
    }

    @Override // p000X.C0NH
    public void Cqp(Throwable th) {
        A00().Cqp(th);
    }

    @Override // p000X.C0NH
    @Deprecated
    public void DBH(C09D c09d) {
        C24750yX.A0G(c09d, 0);
        A00().DBH(c09d);
    }

    @Override // p000X.C0NH
    @Deprecated
    public void DBI(String str, String str2) {
        C24750yX.A0I(str, str2);
        A00().DBI(str, str2);
    }

    @Override // p000X.C0NH
    @Deprecated
    public void DBJ(String str, String str2, int i) {
        C24750yX.A0I(str, str2);
        A00().DBJ(str, str2, i);
    }

    @Override // p000X.C0NH
    @Deprecated
    public void DBK(String str, String str2, Throwable th, int i) {
        C24750yX.A0I(str, str2);
        A00().DBK(str, str2, th, i);
    }

    @Override // p000X.C0NH
    @Deprecated
    public void DBL(String str, Throwable th) {
        A00().DBL(str, th);
    }

    @Override // p000X.C0NH
    @Deprecated
    public void DBN(C09D c09d) {
        A00().DBN(c09d);
    }

    @Override // p000X.C0NH
    @Deprecated
    public void DBR(String str, String str2) {
        C24750yX.A0I(str, str2);
        A00().DBR(str, str2);
    }

    @Override // p000X.C0NH
    @Deprecated
    public void DBS(String str, String str2, Throwable th) {
        C24750yX.A0I(str, str2);
        A00().DBS(str, str2, th);
    }

    @Override // p000X.C0NH
    @Deprecated
    public void DBT(String str, Throwable th) {
        A00().DBT(str, th);
    }

    @Override // p000X.C0NH
    @Deprecated
    public void softReport(String str, Throwable th) {
        C24750yX.A0G(str, 0);
        A00().softReport(str, th);
    }

    @Override // p000X.C0NH
    @Deprecated
    public void softReport(String str, String str2, Throwable th) {
        C24750yX.A0I(str, str2);
        A00().softReport(str, str2, th);
    }
}
