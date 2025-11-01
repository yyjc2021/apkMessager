package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.OBw, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class RunnableC50084OBw implements Runnable {
    public static final String __redex_internal_original_name = "PhotosUploadAuthOperationHandler$onBeforeLogoutInternal$1";
    public final /* synthetic */ C48087MtP A00;
    public final /* synthetic */ FbUserSession A01;

    public RunnableC50084OBw(C48087MtP c48087MtP, FbUserSession fbUserSession) {
        this.A01 = fbUserSession;
        this.A00 = c48087MtP;
    }

    @Override // java.lang.Runnable
    public void run() {
        OUZ ouz = (OUZ) C273518x.A01(196911);
        InterfaceC50523OWr interfaceC50523OWr = (InterfaceC50523OWr) C273518x.A01(196912);
        ouz.ABA(this.A01);
        interfaceC50523OWr.ABB();
    }
}
