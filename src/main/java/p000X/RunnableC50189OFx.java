package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.OFx, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class RunnableC50189OFx implements Runnable {
    public static final String __redex_internal_original_name = "GameInfoFetcher$loadGame$taskCallback$1$onNonCancellationFailure$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ InterfaceC50527OWy A01;
    public final /* synthetic */ InterfaceC50473OUk A02;
    public final /* synthetic */ C48377N0v A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ boolean A06;

    public RunnableC50189OFx(FbUserSession fbUserSession, InterfaceC50527OWy interfaceC50527OWy, InterfaceC50473OUk interfaceC50473OUk, C48377N0v c48377N0v, String str, String str2, boolean z) {
        this.A03 = c48377N0v;
        this.A00 = fbUserSession;
        this.A04 = str;
        this.A05 = str2;
        this.A06 = z;
        this.A02 = interfaceC50473OUk;
        this.A01 = interfaceC50527OWy;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C48377N0v c48377N0v = this.A03;
        FbUserSession fbUserSession = this.A00;
        String str = this.A04;
        String str2 = this.A05;
        boolean z = this.A06;
        C48377N0v.A00(fbUserSession, this.A01, this.A02, c48377N0v, str, str2, z);
    }
}
