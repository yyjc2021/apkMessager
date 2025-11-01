package p000X;

import android.net.Uri;
import com.facebook.proxygen.TraceFieldType;

/* renamed from: X.Nzx, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49819Nzx implements C0WD {
    public final InterfaceC12540aG A00;

    public C49819Nzx(InterfaceC12540aG interfaceC12540aG) {
        C24750yX.A0G(interfaceC12540aG, 1);
        this.A00 = interfaceC12540aG;
    }

    @Override // p000X.C0WD
    public void BhZ(Uri uri, Throwable th) {
        C62112rg c62112rgA0A = C18O.A0A(this.A00, "msf_mobile_fb_signed_url_signature_validation_failure");
        if (c62112rgA0A.isSampled()) {
            String strA00 = th instanceof C11790Vt ? "MISSING_KEY" : th instanceof C0US ? "USER_ID_DOES_NOT_MATCH" : th instanceof C11960Wm ? "EXPIRED" : th instanceof C11560Uu ? "UNSUPPORTED_SIGNATURE_ALGORITHM" : th instanceof C11550Ut ? AbstractC36434HSp.A00(251) : "SIGNATURE_DOES_NOT_MATCH";
            c62112rgA0A.A7f("details", th.toString());
            c62112rgA0A.A7f("reason", strA00);
            C0HY c0hy = AbstractC47491Mj0.A00;
            String strA002 = AnonymousClass089.A00(C0Ha.A00(C0C4.A04(uri.toString()), AbstractC47491Mj0.A00));
            C24750yX.A0C(strA002);
            c62112rgA0A.A7f(AnonymousClass000.A00(144), strA002);
            c62112rgA0A.Beo();
        }
    }

    @Override // p000X.C0WD
    public void Bha(Uri uri, long j) {
        C62112rg c62112rgA0A = C18O.A0A(this.A00, "msf_mobile_fb_signed_url_signature_validation_success");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A6X(TraceFieldType.Duration, Long.valueOf(j));
            C0HY c0hy = AbstractC47491Mj0.A00;
            String strA00 = AnonymousClass089.A00(C0Ha.A00(C0C4.A04(uri.toString()), AbstractC47491Mj0.A00));
            C24750yX.A0C(strA00);
            c62112rgA0A.A7f(AnonymousClass000.A00(144), strA00);
            c62112rgA0A.Beo();
        }
    }
}
