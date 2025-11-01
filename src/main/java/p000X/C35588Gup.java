package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;

/* renamed from: X.Gup, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35588Gup implements UBW {
    public final C273418w A00;
    public final C273418w A01;
    public final Context A02;
    public final FbUserSession A03;
    public final ThreadSummary A04;
    public final GCD A05;

    public C35588Gup(Context context, FbUserSession fbUserSession, ThreadSummary threadSummary, GCD gcd) {
        C18P.A1J(context, gcd);
        this.A02 = context;
        this.A03 = fbUserSession;
        this.A05 = gcd;
        this.A04 = threadSummary;
        this.A00 = C273318u.A01(context, 101051);
        this.A01 = C273318u.A01(context, 16689);
    }

    @Override // p000X.UBW
    public void onClick(View view) {
        GCD gcd = this.A05;
        ThreadKey threadKeyA00 = gcd.A00();
        C0M4 c0m4 = this.A01.A00;
        C40321pS c40321pS = (C40321pS) c0m4.get();
        FbUserSession fbUserSession = this.A03;
        ThreadSummary threadSummary = this.A04;
        boolean zA0C = c40321pS.A0C(fbUserSession, threadSummary);
        boolean zA18 = threadKeyA00.A18();
        boolean z = true;
        C40321pS c40321pS2 = (C40321pS) c0m4.get();
        boolean zA1O = zA18 ? AnonymousClass001.A1O(c40321pS2.A0D(threadSummary) ? 1 : 0) : c40321pS2.A02(threadKeyA00).A02();
        boolean zA02 = ((C40321pS) c0m4.get()).A01(fbUserSession, threadKeyA00).A02();
        if (!zA1O && !zA02) {
            z = false;
        }
        if (zA0C) {
            zA1O = z;
        }
        if (!zA1O) {
            ((Fh8) C273418w.A0D(this.A00)).A00(fbUserSession, gcd.A00(), threadSummary);
            gcd.A01.A1d();
        } else {
            Integer num = C0RG.A01;
            C24750yX.A0G(num, 0);
            gcd.A00 = num;
            gcd.A01(zA0C ? EnumC32452FKu.A04 : EnumC32452FKu.A03);
        }
    }
}
