package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes7.dex */
public final class H6J implements InterfaceC30531Og {
    public final Context A00;
    public final FbUserSession A01;
    public final C273418w A02 = C273318u.A00(67032);
    public final C273418w A03 = C273518x.A00(67028);

    @NeverInline
    public H6J(FbUserSession fbUserSession, Context context) {
        this.A00 = context;
        this.A01 = fbUserSession;
    }

    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        C24750yX.A0G(str, 1);
        if (!str.equals(C18M.A00(367))) {
            throw C18P.A0c(str);
        }
        FbUserSession fbUserSession = this.A01;
        if (AbstractC119995lC.A01(fbUserSession)) {
            C32856FdT c32856FdT = (C32856FdT) AbstractC29061Hl.A06(fbUserSession, 99639);
            C1I7 c1i7 = (C1I7) C273418w.A0D(this.A02);
            c1i7.A01 = new RunnableC36018HBm(c32856FdT, this);
            c1i7.A03 = "GraphQL";
            c1i7.A03("BusinessCallingNUXImpressionQuery");
            ((C1IT) C273418w.A0D(this.A03)).A03(c1i7.A01(), C18M.A00(65));
        }
    }
}
