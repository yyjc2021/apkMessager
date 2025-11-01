package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.Mzr */
/* loaded from: classes9.dex */
public final class C48353Mzr {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C48407N3n A01;
    public final /* synthetic */ String A02;

    public C48353Mzr(FbUserSession fbUserSession, C48407N3n c48407N3n, String str) {
        this.A01 = c48407N3n;
        this.A02 = str;
        this.A00 = fbUserSession;
    }

    public void A00() {
        this.A01.A07.C4g(this.A02, "Failed to fetch catalog", C0RG.A01, "NETWORK_FAILURE");
    }
}
