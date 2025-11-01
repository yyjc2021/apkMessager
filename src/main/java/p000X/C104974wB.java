package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.Random;

/* renamed from: X.4wB */
/* loaded from: classes4.dex */
public final class C104974wB implements InterfaceC163517ka {
    public RunnableC43039KVn A00;
    public volatile boolean A08;
    public final C273418w A07 = C273318u.A00(65552);
    public final C273418w A02 = AbstractC93734aB.A0X();
    public final C273418w A03 = C273518x.A00(16795);
    public final C273418w A05 = C273318u.A00(16396);
    public final C273418w A06 = C273318u.A00(114738);
    public final C273418w A01 = C273318u.A00(114756);
    public final C273418w A04 = C273318u.A00(131137);

    @Override // p000X.InterfaceC163517ka
    public void BpK() {
        this.A08 = false;
        RunnableC43039KVn runnableC43039KVn = this.A00;
        if (runnableC43039KVn != null) {
            AbstractC93754aD.A0I(runnableC43039KVn.A01.A05).removeCallbacks(runnableC43039KVn);
        }
        this.A00 = null;
    }

    @Override // p000X.InterfaceC163517ka
    public void BpM() {
        this.A08 = true;
        C0M4 c0m4 = this.A01.A00;
        if (((C104964wA) c0m4.get()).A01()) {
            long jA00 = ((C104964wA) c0m4.get()).A00();
            if (jA00 <= 0 || jA00 > 2147483647L || ((Random) this.A04.A00.get()).nextInt((int) jA00) != 0) {
                return;
            }
            FbUserSession fbUserSession = C19p.A07;
            AbstractC93754aD.A1E(this.A07);
            this.A00 = RunnableC43039KVn.A02.A00(this);
        }
    }
}
