package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.privacy.e2ee.genericimpl.store.PublicKeyStoreImplKt;
import com.facebook.proxygen.TraceFieldType;
import java.util.List;
import java.util.Map;

/* renamed from: X.Mv5 */
/* loaded from: classes9.dex */
public final class C48165Mv5 {
    public FbUserSession A00;
    public C273418w A01;
    public MPK A02;
    public List A03;
    public List A04;
    public List A05;

    public static final void A00(C48165Mv5 c48165Mv5, String str, Map map) {
        Long lA0g;
        Long lA0g2;
        try {
            if (C18N.A1X(AbstractC93744aC.A0L(c48165Mv5.A01), 36322662976605453L)) {
                C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "on_device_iab_pixel");
                if (c62112rgA0A.isSampled()) {
                    String strA0c = AnonymousClass001.A0c("id", map);
                    long jLongValue = (strA0c == null || (lA0g2 = AbstractC18180ln.A0g(strA0c)) == null) ? -1L : lA0g2.longValue();
                    String strA0c2 = AnonymousClass001.A0c("ev", map);
                    if (strA0c2 == null) {
                        strA0c2 = "_error_";
                    }
                    String strA0c3 = AnonymousClass001.A0c(PublicKeyStoreImplKt.KEYS_UPDATE_TIMESTAMP, map);
                    long jLongValue2 = (strA0c3 == null || (lA0g = AbstractC18180ln.A0g(strA0c3)) == null) ? 0L : lA0g.longValue();
                    c62112rgA0A.A6X("pixel_id", Long.valueOf(jLongValue));
                    c62112rgA0A.A7f(TraceFieldType.AdhocEventName, strA0c2);
                    String strA0c4 = AnonymousClass001.A0c("cd", map);
                    if (strA0c4 == null) {
                        strA0c4 = "";
                    }
                    c62112rgA0A.A7f("cd", strA0c4);
                    String strA0c5 = AnonymousClass001.A0c("dpo", map);
                    if (strA0c5 == null) {
                        strA0c5 = "";
                    }
                    c62112rgA0A.A7f("dpo", strA0c5);
                    c62112rgA0A.A7f("error_message", AnonymousClass001.A0c("error_message", map));
                    c62112rgA0A.A7f("employee_debugging_link", str);
                    c62112rgA0A.A6X("client_ts", Long.valueOf(jLongValue2));
                    String strA0c6 = AnonymousClass001.A0c("fbc", map);
                    c62112rgA0A.A7f("fbc", strA0c6 != null ? strA0c6 : "");
                    c62112rgA0A.Beo();
                }
            }
        } catch (Exception unused) {
        }
    }
}
