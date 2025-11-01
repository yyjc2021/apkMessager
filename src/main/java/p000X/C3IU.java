package p000X;

import com.google.common.base.Optional;
import java.nio.ByteBuffer;

/* renamed from: X.3IU, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C3IU {
    public InterfaceC17960lN A00;
    public InterfaceC056402f A01;
    public C273418w A02;
    public C273418w A03;
    public String A04;

    public static final void A00(C3IU c3iu, AnonymousClass381 anonymousClass381, Optional optional, int i, int i2, long j) {
        C679837z c679837z = new C679837z();
        int iA08 = anonymousClass381.A08(6);
        if (iA08 != 0) {
            int i3 = iA08 + anonymousClass381.A00;
            int i4 = i3 + anonymousClass381.A01.getInt(i3);
            ByteBuffer byteBuffer = anonymousClass381.A01;
            c679837z.A00 = i4;
            c679837z.A01 = byteBuffer;
        } else {
            c679837z = null;
        }
        C24750yX.A0C(c679837z);
        int iA05 = c679837z.A05();
        String strA0i = iA05 != 0 ? C18O.A0i(c679837z, iA05) : null;
        C24750yX.A0C(strA0i);
        int iA082 = c679837z.A08(6);
        String strA0i2 = iA082 != 0 ? C18O.A0i(c679837z, iA082) : null;
        C24750yX.A0C(strA0i2);
        String strA0k = AbstractC10760Rg.A0k(strA0i, "::", strA0i2);
        long j2 = c3iu.A01.getLong(strA0k, -1L);
        if (j2 == -1 || j - j2 > 14400000) {
            int iA052 = anonymousClass381.A05();
            String strA0i3 = iA052 != 0 ? C18O.A0i(anonymousClass381, iA052) : null;
            C24750yX.A0C(strA0i3);
            C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c3iu.A03), "fb_qt_exposure_log");
            if (c62112rgA0A.isSampled()) {
                c62112rgA0A.A7f(AbstractC50862Ofx.A00(6), strA0i);
                c62112rgA0A.A7f(ECE.A00(163), strA0i2);
                c62112rgA0A.A7f("resource_value", strA0i3);
                c62112rgA0A.A7f("user_id", c3iu.A04);
                c62112rgA0A.A7f("viewer_gender", C1CW.A01(i2));
                c62112rgA0A.A7f("resource_id", String.valueOf(i));
                if (optional.isPresent()) {
                    c62112rgA0A.A7f("plural_category", optional.get().toString());
                }
                c62112rgA0A.Beo();
                C06F c06fAQD = c3iu.A01.AQD();
                c06fAQD.A09(strA0k, j);
                c06fAQD.A05();
            }
        }
    }
}
