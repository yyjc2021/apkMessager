package p000X;

import java.util.concurrent.TimeUnit;
import redex.C$StoreFenceHelper;

/* renamed from: X.JUn, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C40836JUn {
    public final RunnableC43039KVn A00(C104974wB c104974wB) {
        C0M4 c0m4 = c104974wB.A01.A00;
        c0m4.get();
        C1BN.A0A();
        if (C18N.A0B(C1CO.A08(), 36603648326835107L) <= 0) {
            return null;
        }
        c0m4.get();
        C1BN.A0A();
        if (C18N.A0B(C1CO.A08(), 36603648326900644L) <= 0) {
            return null;
        }
        C56332fO c56332fO = new C56332fO(C18O.A0A(C273418w.A03(c104974wB.A02), "mobile_uitracker_events"), 153);
        if (!C0JZ.A00(c56332fO)) {
            return null;
        }
        AbstractC28731Ga.A00 = true;
        RunnableC43039KVn runnableC43039KVn = new RunnableC43039KVn();
        runnableC43039KVn.A01 = c104974wB;
        runnableC43039KVn.A00 = c56332fO;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        c0m4.get();
        C1BN.A0A();
        AbstractC93754aD.A0I(runnableC43039KVn.A01.A05).postDelayed(runnableC43039KVn, timeUnit.toMillis(C18N.A0B(C1CO.A08(), 36603648326835107L)));
        return runnableC43039KVn;
    }
}
