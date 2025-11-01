package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.GuX, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35570GuX implements UBW {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public C273418w A03;
    public GCD A04;

    @Override // p000X.UBW
    public void onClick(View view) {
        C40321pS c40321pSA0Q = ECH.A0Q(this.A03);
        GCD gcd = this.A04;
        if (c40321pSA0Q.A02(gcd.A00()).A02()) {
            Integer num = C0RG.A0C;
            C24750yX.A0G(num, 0);
            gcd.A00 = num;
            gcd.A01(EnumC32452FKu.A03);
            return;
        }
        Fh8 fh8 = (Fh8) C273418w.A0D(this.A02);
        FbUserSession fbUserSession = this.A01;
        ThreadKey threadKeyA00 = gcd.A00();
        F4S f4s = gcd.A01;
        fh8.A00(fbUserSession, threadKeyA00, f4s.A04);
        f4s.A1d();
    }
}
