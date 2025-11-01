package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.TvX */
/* loaded from: classes11.dex */
public final class RunnableC59686TvX implements Runnable {
    public static final String __redex_internal_original_name = "DatabaseConnectionStore$DiskConnectionStoreChangeCallbacks$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ TAK A01;
    public final /* synthetic */ InterfaceC60210UDp A02;

    public RunnableC59686TvX(FbUserSession fbUserSession, TAK tak, InterfaceC60210UDp interfaceC60210UDp) {
        this.A01 = tak;
        this.A02 = interfaceC60210UDp;
        this.A00 = fbUserSession;
    }

    @Override // java.lang.Runnable
    public void run() throws ClassNotFoundException {
        C58565TSt c58565TSt = this.A01.A00;
        c58565TSt.A0H.incrementAndGet();
        if (c58565TSt.A0N || c58565TSt.A0K == null) {
            this.A02.close();
            return;
        }
        C58565TSt.A01(this.A00, null, c58565TSt, this.A02, C0RG.A00, null, 1);
    }
}
