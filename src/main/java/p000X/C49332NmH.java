package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbservice.service.OperationResult;

/* renamed from: X.NmH */
/* loaded from: classes9.dex */
public final class C49332NmH implements C4G0, InterfaceC50454OTk {
    public final C273418w A00 = C273318u.A00(65932);
    public final C273418w A01 = C273318u.A00(67419);
    public final C273418w A02 = AbstractC93754aD.A0Q(98833);

    @Override // p000X.InterfaceC50454OTk
    public boolean AEC(FbUserSession fbUserSession, String str) {
        C24750yX.A0G(fbUserSession, 0);
        C0M4 c0m4 = this.A00.A00;
        c0m4.get();
        return !AnonymousClass001.A1U(c0m4.get()) ? new OHQ(fbUserSession, str, 3).A00().booleanValue() : C273418w.A0K(this.A01) && ((MZQ) C273418w.A0D(this.A02)).A02(fbUserSession, C18N.A0B(C1CO.A08(), 36596256688966774L)) && new OHQ(fbUserSession, str, 3).A00().booleanValue();
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x004b, code lost:
    
        if (r3.A02(r4, p000X.C18N.A0B(p000X.C1CO.A08(), 36596256688966774L)) != false) goto L19;
     */
    @Override // p000X.C4G0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public OperationResult BQf(C1NL c1nl) {
        C24750yX.A0G(c1nl, 0);
        FbUserSession fbUserSession = c1nl.A01;
        C0M4 c0m4 = this.A00.A00;
        c0m4.get();
        if (AnonymousClass001.A1U(c0m4.get())) {
            if (C273418w.A0K(this.A01)) {
                MZQ mzq = (MZQ) C273418w.A0D(this.A02);
                C24750yX.A0F(fbUserSession);
            }
            OperationResult operationResultA02 = OperationResult.A02(EnumC37701k2.OTHER);
            C24750yX.A0F(operationResultA02);
            return operationResultA02;
        }
        C24750yX.A0F(fbUserSession);
        return new LAp(c1nl, 20).A08();
    }
}
