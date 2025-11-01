package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.LinkedHashMap;

/* renamed from: X.Mzs */
/* loaded from: classes9.dex */
public final class C48354Mzs {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C48407N3n A01;
    public final /* synthetic */ String A02;

    public C48354Mzs(FbUserSession fbUserSession, C48407N3n c48407N3n, String str) {
        this.A01 = c48407N3n;
        this.A02 = str;
        this.A00 = fbUserSession;
    }

    public void A00(Throwable th) {
        C48407N3n c48407N3n = this.A01;
        C0M4 c0m4 = c48407N3n.A03;
        AbstractC44810L6p.A0R(c0m4).A0B("Could not fetch purchases", null, true);
        NPc nPcA0R = AbstractC44810L6p.A0R(c0m4);
        C24750yX.A0G(this.A00, 0);
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        AbstractC48715NMr.A02(th, linkedHashMapA10);
        NPc.A06(nPcA0R, linkedHashMapA10);
        c48407N3n.A07.C4g(this.A02, "Could not fetch purchases", C0RG.A0N, "NETWORK_FAILURE");
    }
}
