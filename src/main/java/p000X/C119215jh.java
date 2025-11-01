package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.5jh */
/* loaded from: classes4.dex */
public final class C119215jh {
    public final FbUserSession A00;
    public final C273418w A01 = C273518x.A00(49301);

    public C119215jh(FbUserSession fbUserSession) {
        this.A00 = fbUserSession;
    }

    public C119285jo A00(C119255jl c119255jl) {
        C24750yX.A0G(c119255jl, 0);
        FbUserSession fbUserSession = this.A00;
        AbstractC1519779e abstractC1519779eA00 = ((C119265jm) this.A01.A00.get()).A00(c119255jl.A00.type);
        if (abstractC1519779eA00 != null) {
            return new C119285jo(fbUserSession, abstractC1519779eA00);
        }
        return null;
    }
}
