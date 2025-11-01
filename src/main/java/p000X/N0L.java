package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes9.dex */
public final class N0L {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C48407N3n A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ String A03;

    public N0L(FbUserSession fbUserSession, C48407N3n c48407N3n, String str, String str2) {
        this.A01 = c48407N3n;
        this.A03 = str;
        this.A02 = str2;
        this.A00 = fbUserSession;
    }

    public void A00(Throwable th) {
        C48407N3n c48407N3n = this.A01;
        C0M4 c0m4 = c48407N3n.A03;
        c0m4.get();
        th.getMessage();
        c0m4.get();
        c48407N3n.A07.C4g(this.A02, "Could not consume purchase", C0RG.A0j, "NETWORK_FAILURE");
    }
}
