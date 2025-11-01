package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.user.model.UserKey;
import java.util.HashMap;
import java.util.concurrent.Executor;

/* loaded from: classes8.dex */
public final class JB5 {
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C1737989p A04;
    public HashMap A05;
    public HashMap A06;
    public C119495kE A07;

    public final C119495kE A00(Context context) {
        C119495kE c119495kE = this.A07;
        return c119495kE == null ? A01(context, C273418w.A0E(this.A01), C273418w.A0E(this.A03)) : c119495kE;
    }

    public final C119495kE A01(Context context, Executor executor, Executor executor2) {
        AbstractC93764aE.A13(executor, executor2, context);
        C119495kE c119495kE = new C119495kE((C119485kD) AbstractC29061Hl.A04(context, this.A00, 82893), executor, executor2);
        this.A07 = c119495kE;
        return c119495kE;
    }

    public final C32127EzR A02(Context context, String str) {
        C24750yX.A0G(context, 1);
        HashMap map = this.A05;
        C32127EzR c32127EzR = (C32127EzR) map.get(str);
        if (c32127EzR != null) {
            return c32127EzR;
        }
        FbUserSession fbUserSession = this.A00;
        String str2 = ((UserKey) C273418w.A0D(this.A02)).f3830id;
        C24750yX.A0C(str2);
        C32127EzR c32127EzR2 = new C32127EzR(fbUserSession, A00(context), str, str2);
        map.put(str, c32127EzR2);
        return c32127EzR2;
    }

    public final C32129EzT A03(Context context, String str) {
        C24750yX.A0G(context, 1);
        HashMap map = this.A06;
        C32129EzT c32129EzT = (C32129EzT) map.get(str);
        if (c32129EzT != null) {
            return c32129EzT;
        }
        FbUserSession fbUserSession = this.A00;
        C1737989p c1737989p = this.A04;
        if (c1737989p == null) {
            c1737989p = new C1737989p(new KAS(), C273418w.A0E(this.A01), C273418w.A0E(this.A03));
            this.A04 = c1737989p;
        }
        C32129EzT c32129EzT2 = new C32129EzT(context, fbUserSession, c1737989p, str);
        map.put(str, c32129EzT2);
        return c32129EzT2;
    }
}
