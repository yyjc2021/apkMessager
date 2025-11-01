package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.rtc.tab.viewdata.calllogs.api.CallLog;
import com.google.common.base.Function;
import java.util.Collection;
import java.util.Date;
import java.util.HashSet;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Predicate;
import java.util.stream.Collectors;

/* renamed from: X.Gcp */
/* loaded from: classes7.dex */
public final class C34639Gcp implements CallerContextable {
    public static final String __redex_internal_original_name = "StellaThreadsHelper";
    public FbUserSession A00;
    public C0M4 A01;
    public C0M4 A02;
    public Executor A03;

    public long A00() {
        long jA0B = C18N.A0B(C1CO.A08(), 36594594558052726L);
        if (jA0B != -1) {
            long time = new Date().getTime() - TimeUnit.MILLISECONDS.convert(jA0B, TimeUnit.DAYS);
            if (time >= 0) {
                return time;
            }
        }
        return 0L;
    }

    public C2AH A01(final boolean z, final boolean z2) {
        final AtomicInteger atomicInteger = new AtomicInteger();
        final HashSet hashSetA0x = AnonymousClass001.A0x();
        final long jA00 = A00();
        GzE gzE = (GzE) this.A01.get();
        FbUserSession fbUserSession = this.A00;
        C24750yX.A0G(fbUserSession, 0);
        C273418w.A0G(gzE.A00);
        GzF gzF = (GzF) C273418w.A0D(gzE.A01);
        GzF.A01(fbUserSession, gzF);
        C479529d c479529d = new C479529d();
        C32247F7y c32247F7y = gzF.A00;
        if (c32247F7y != null) {
            C0M4 c0m4 = gzF.A02.A00;
            Integer numValueOf = Integer.valueOf(((C51462Po) c0m4.get()).A00() + 1);
            Boolean boolA0b = C18P.A0b(AbstractC93744aC.A0L(((C51462Po) c0m4.get()).A00), 36314974989591825L);
            ECr eCr = new ECr(c479529d.A00(new C22477AmH(32, gzF, fbUserSession), false, false), 119);
            InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c32247F7y, 0);
            MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0P, eCr);
            C18P.A1A(mailboxFutureImplA06, interfaceExecutorC879147rA0P, new C30265EFs(0, mailboxFutureImplA06, boolA0b, c32247F7y, numValueOf), false);
        }
        return C2AA.A02(new Function() { // from class: X.H7F
            @Override // com.google.common.base.Function
            public final Object apply(Object obj) {
                C34639Gcp c34639Gcp = this.A01;
                long j = jA00;
                final boolean z3 = z;
                final boolean z4 = z2;
                return ((Collection) obj).stream().filter(new HGX(j, 1)).filter(new Predicate() { // from class: X.HGW
                    @Override // java.util.function.Predicate
                    public final boolean test(Object obj2) {
                        boolean z5 = z3;
                        boolean z6 = z4;
                        CallLog callLog = (CallLog) obj2;
                        if (z5 && callLog.A01.A1F()) {
                            return true;
                        }
                        return z6 && callLog.A01.A1C();
                    }
                }).sorted(new C36129HFt(7)).map(new HGV(c34639Gcp, 1)).filter(new C50220OHg(hashSetA0x, 2)).collect(Collectors.toMap(new HGU(2), new HGV(atomicInteger, 2)));
            }
        }, c479529d.A00, this.A03);
    }
}
