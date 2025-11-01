package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;

/* renamed from: X.GuZ, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35572GuZ implements UBW {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public GCD A05;

    @Override // p000X.UBW
    public void onClick(View view) {
        GCD gcd = this.A05;
        ThreadKey threadKeyA00 = gcd.A00();
        F4S f4s = gcd.A01;
        ThreadSummary threadSummary = f4s.A04;
        EnumC28011By enumC28011By = threadSummary != null ? threadSummary.A0c : null;
        C40321pS c40321pSA0Q = ECH.A0Q(this.A04);
        FbUserSession fbUserSession = this.A01;
        if (c40321pSA0Q.A01(fbUserSession, threadKeyA00).A02()) {
            Integer num = C0RG.A0N;
            C24750yX.A0G(num, 0);
            gcd.A00 = num;
            AbstractC165617oR.A19(this.A02, fbUserSession, 0);
            if (C18N.A1X(C1CO.A08(), 36315559100688236L)) {
                ((C4HN) C273418w.A0D(this.A03)).Bkv(fbUserSession, enumC28011By, threadKeyA00, FL9.A08, EnumC32452FKu.A02, C0RG.A0j);
                return;
            } else {
                gcd.A01(EnumC32452FKu.A02);
                return;
            }
        }
        C4HN c4hn = (C4HN) C273418w.A0D(this.A03);
        FL9 fl9 = FL9.A08;
        GRc gRc = (GRc) ((C40301pQ) c4hn).A01.get();
        String strA0e = C18O.A0e();
        AbstractC93754aD.A1L(fbUserSession, strA0e);
        ((C34142G8t) C273418w.A0D(gRc.A07)).A00(threadKeyA00, null, fl9, EnumC32452FKu.A02, strA0e, C18O.A1W(enumC28011By, EnumC28011By.A09));
        GRc.A02(fbUserSession, threadKeyA00, null, gRc);
        f4s.A1d();
    }
}
