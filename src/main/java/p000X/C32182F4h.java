package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* renamed from: X.F4h */
/* loaded from: classes7.dex */
public final class C32182F4h extends GSH {
    public final C0M4 A00 = ECG.A0C();

    @Override // p000X.GSH
    public ListenableFuture handleRequest(Context context, C32759Fb1 c32759Fb1, JSONObject jSONObject, FbUserSession fbUserSession) {
        if (jSONObject == null) {
            C18960nH.A02(C32182F4h.class, "No payload in the request");
            return GSH.A01();
        }
        int iMin = Math.min(50, Math.max(0, jSONObject.optInt("call_history_count", 20)));
        C32247F7y c32247F7y = new C32247F7y((C4GJ) C1C7.A04(fbUserSession, 16585));
        FY7 fy7 = new FY7();
        fy7.A02 = ECG.A0C();
        fy7.A01 = c32247F7y;
        fy7.A00 = context;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        SettableFuture settableFutureA0f = C18N.A0f();
        EDN edn = new EDN(31, settableFutureA0f, fy7, fbUserSession);
        Integer numValueOf = Integer.valueOf(iMin);
        Boolean boolA0K = AnonymousClass001.A0K();
        InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c32247F7y, 0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
        C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rA0P, new C30265EFs(0, mailboxFutureImplA04, boolA0K, c32247F7y, numValueOf), false);
        mailboxFutureImplA04.addResultCallback(C18N.A14(fy7.A02), edn);
        return ECI.A0o(this.A00, ECW.A00(this, 56), settableFutureA0f);
    }
}
