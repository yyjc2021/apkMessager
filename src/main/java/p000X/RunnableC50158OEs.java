package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.OEs */
/* loaded from: classes9.dex */
public final class RunnableC50158OEs implements Runnable {
    public static final String __redex_internal_original_name = "FcmRegistrar$forceRefreshToken$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ InterfaceC50450OTf A01;
    public final /* synthetic */ C5JD A02;
    public final /* synthetic */ String A03;

    public RunnableC50158OEs(FbUserSession fbUserSession, InterfaceC50450OTf interfaceC50450OTf, C5JD c5jd, String str) {
        this.A02 = c5jd;
        this.A00 = fbUserSession;
        this.A03 = str;
        this.A01 = interfaceC50450OTf;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C5JD c5jd = this.A02;
        FbUserSession fbUserSession = this.A00;
        String str = this.A03;
        boolean zCpf = ((C4FF) C273418w.A0D(c5jd.A03)).Cpf(str);
        if (!zCpf) {
            c5jd.A04(fbUserSession, str);
        }
        this.A01.CAi(zCpf);
    }
}
