package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.Map;

/* renamed from: X.NFe */
/* loaded from: classes9.dex */
public final class C48662NFe {
    public final C273418w A00 = AbstractC93734aB.A0X();

    public static final C45091LOi A00(EnumC56832SXu enumC56832SXu, MKV mkv, FOL fol, MKQ mkq, EnumC46657MKj enumC46657MKj, Long l, Long l2, String str) {
        C45091LOi c45091LOi = new C45091LOi();
        c45091LOi.A01(enumC46657MKj, "use_case");
        if (l != null) {
            c45091LOi.A06("seller_id", l);
        }
        if (l2 != null) {
            c45091LOi.A06("buyer_id", l2);
        }
        if (fol != null) {
            c45091LOi.A01(fol, "target_name");
        }
        c45091LOi.A01(mkq, "view_name");
        c45091LOi.A01(mkv, "entry_point");
        if (enumC56832SXu != null) {
            c45091LOi.A01(enumC56832SXu, "business_service_provider");
        }
        if (str != null) {
            c45091LOi.A07("external_id", str);
        }
        return c45091LOi;
    }

    public final void A01(EnumC56832SXu enumC56832SXu, MKV mkv, FOL fol, MKQ mkq, EnumC46657MKj enumC46657MKj, FbUserSession fbUserSession, Long l, Long l2, String str, String str2, Map map) {
        String strA01 = str;
        C24750yX.A0I(fbUserSession, enumC46657MKj);
        C24750yX.A0G(map, 10);
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A00), C18M.A00(2217));
        if (c62112rgA0A.isSampled()) {
            C45091LOi c45091LOiA00 = A00(enumC56832SXu, mkv, fol, mkq, enumC46657MKj, l, l2, str2);
            if (str == null) {
                strA01 = AbstractC104534v3.A01();
            }
            AbstractC93734aB.A1L(c62112rgA0A, strA01);
            AbstractC22363AkO.A15(EnumC56835SXy.A0L, c45091LOiA00, c62112rgA0A);
            AbstractC44811L6q.A0y(c62112rgA0A, map);
        }
    }

    public final void A02(EnumC56832SXu enumC56832SXu, MKV mkv, MKQ mkq, EnumC46657MKj enumC46657MKj, Exception exc, Long l, Long l2, String str, String str2) {
        String strA01 = str;
        C24750yX.A0G(enumC46657MKj, 1);
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A00), C18M.A00(1113));
        if (c62112rgA0A.isSampled()) {
            C45091LOi c45091LOiA00 = A00(enumC56832SXu, mkv, null, mkq, enumC46657MKj, l, l2, str2);
            if (str == null) {
                strA01 = AbstractC104534v3.A01();
            }
            AbstractC93734aB.A1L(c62112rgA0A, strA01);
            AbstractC22363AkO.A15(EnumC56835SXy.A0L, c45091LOiA00, c62112rgA0A);
            String message = exc.getMessage();
            if (message == null) {
                message = "";
            }
            c62112rgA0A.A7f("error_message", message);
            c62112rgA0A.A7f("error_stacktrace", AbstractC22810u3.A00(exc));
            c62112rgA0A.Beo();
        }
    }
}
