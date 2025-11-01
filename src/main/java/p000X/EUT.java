package p000X;

import com.facebook.auth.component.listener.interfaces.AuthenticationResult;

/* loaded from: classes7.dex */
public final class EUT extends OGL {
    public static final String __redex_internal_original_name = "CollectiveAuthOperationListenerImpl$14";
    public final /* synthetic */ AuthenticationResult A00;
    public final /* synthetic */ N1A A01;
    public final /* synthetic */ C48087MtP A02;

    /* JADX WARN: Illegal instructions before constructor call */
    public EUT(AuthenticationResult authenticationResult, N1A n1a, C48087MtP c48087MtP, Class cls) {
        String strA00 = AbstractC44809L6o.A00(43);
        this.A01 = n1a;
        this.A00 = authenticationResult;
        this.A02 = c48087MtP;
        super(cls, "RemoteLogoutStateCleaner", strA00);
    }

    @Override // p000X.OGL
    public void A01() {
        C48c c48cA0A = C273418w.A0A(((C33798Fvt) this.A01.A0w.get()).A00);
        c48cA0A.Co4(AbstractC33587Fs5.A00);
        c48cA0A.commit();
    }
}
