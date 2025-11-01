package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.OEt */
/* loaded from: classes9.dex */
public final class RunnableC50159OEt implements Runnable {
    public static final String __redex_internal_original_name = "FcmRegistrar$obtainTokenMaybeRegisterToPushServer$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ InterfaceC50450OTf A01;
    public final /* synthetic */ C5JD A02;
    public final /* synthetic */ String A03;

    public RunnableC50159OEt(FbUserSession fbUserSession, InterfaceC50450OTf interfaceC50450OTf, C5JD c5jd, String str) {
        this.A02 = c5jd;
        this.A00 = fbUserSession;
        this.A03 = str;
        this.A01 = interfaceC50450OTf;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A01.CAi(C5JD.A02(this.A00, this.A02, this.A03));
    }
}
