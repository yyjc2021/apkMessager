package p000X;

import java.util.concurrent.TimeUnit;

/* renamed from: X.KVn */
/* loaded from: classes8.dex */
public final class RunnableC43039KVn implements Runnable {
    public static final C40836JUn A02 = new C40836JUn();
    public static final String __redex_internal_original_name = "SessionBasedLoggingStrategy$LoggingRunnable";
    public C56332fO A00;
    public C104974wB A01;

    @Override // java.lang.Runnable
    public void run() {
        C104974wB c104974wB = this.A01;
        if (c104974wB.A08) {
            C56332fO c56332fO = this.A00;
            if (c56332fO != null) {
                ((C48305Myy) C273418w.A0D(c104974wB.A06)).A00(c56332fO, (C2TX) C273418w.A0D(c104974wB.A03), (int) ((C104964wA) C273418w.A0D(c104974wB.A01)).A00(), 0);
            }
            C56332fO c56332fO2 = new C56332fO(C18O.A0A(C273418w.A03(c104974wB.A02), "mobile_uitracker_events"), 153);
            if (!C0JZ.A00(c56332fO2)) {
                c56332fO2 = null;
            }
            this.A00 = c56332fO2;
            TimeUnit timeUnit = TimeUnit.SECONDS;
            C273418w.A0D(this.A01.A01);
            C1BN.A0A();
            AbstractC93754aD.A0I(this.A01.A05).postDelayed(this, timeUnit.toMillis(C18N.A0B(C1CO.A08(), 36603648326900644L)));
        }
    }
}
