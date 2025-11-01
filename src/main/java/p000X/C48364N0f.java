package p000X;

import android.app.Activity;
import com.facebook.auth.usersession.FbUserSession;
import java.util.LinkedHashMap;

/* renamed from: X.N0f */
/* loaded from: classes9.dex */
public final class C48364N0f {
    public final /* synthetic */ Activity A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ C48407N3n A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ String A05;

    public C48364N0f(Activity activity, FbUserSession fbUserSession, C48407N3n c48407N3n, String str, String str2, String str3) {
        this.A02 = c48407N3n;
        this.A04 = str;
        this.A01 = fbUserSession;
        this.A05 = str2;
        this.A00 = activity;
        this.A03 = str3;
    }

    public void A00(Throwable th) {
        C48407N3n c48407N3n = this.A02;
        C0M4 c0m4 = c48407N3n.A03;
        AbstractC44810L6p.A0R(c0m4).A07(null, this.A04, AbstractC10760Rg.A1C("Could not fetch product information, ", th), null);
        NPc nPcA0R = AbstractC44810L6p.A0R(c0m4);
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        AbstractC48715NMr.A02(th, linkedHashMapA10);
        NPc.A05(nPcA0R, linkedHashMapA10);
        c48407N3n.A07.C4g(this.A05, "Could not fetch product information", C0RG.A0Y, "NETWORK_FAILURE");
    }
}
