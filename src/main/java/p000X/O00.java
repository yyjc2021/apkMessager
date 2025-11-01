package p000X;

import com.facebook.proxygen.TraceFieldType;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

/* loaded from: classes9.dex */
public final class O00 implements C0TZ {
    public final InterfaceC12540aG A00;

    public O00(InterfaceC12540aG interfaceC12540aG) {
        C24750yX.A0G(interfaceC12540aG, 1);
        this.A00 = interfaceC12540aG;
    }

    @Override // p000X.C0TZ
    public void Bfy(C0U3 c0u3, Throwable th) {
        C24750yX.A0G(c0u3, 0);
        C62112rg c62112rgA0A = C18O.A0A(this.A00, "msf_mobile_fb_signed_url_key_cache_io_failure");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f("raw_key_id", c0u3.A02);
            c62112rgA0A.A7f("details", th.toString());
            c62112rgA0A.Beo();
        }
    }

    @Override // p000X.C0TZ
    public void Bfz(Throwable th) {
        C24750yX.A0G(th, 0);
        C62112rg c62112rgA0A = C18O.A0A(this.A00, C18M.A00(1823));
        String string = th.toString();
        if (c62112rgA0A.isSampled()) {
            String str = th instanceof C0UR ? "INVALID_KEYSET_FROM_SERVER" : th instanceof C79183m8 ? "GRAPHQL_OR_NETWORK_FAILURE" : "CLIENT_CACHE_IO_FAILURE";
            c62112rgA0A.A7f("details", string);
            c62112rgA0A.A7f("reason", str);
            c62112rgA0A.Beo();
        }
    }

    @Override // p000X.C0TZ
    public void Bg0(C0TK c0tk, long j) {
        C62112rg c62112rgA0A = C18O.A0A(this.A00, C18M.A00(1824));
        if (c62112rgA0A.isSampled()) {
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            ArrayList arrayListA0t2 = AnonymousClass001.A0t();
            ArrayList arrayListA0t3 = AnonymousClass001.A0t();
            Iterator it = Collections.unmodifiableSet(c0tk.A00).iterator();
            while (it.hasNext()) {
                String str = ((C0U3) it.next()).A02;
                C24750yX.A0C(str);
                arrayListA0t.add(str);
            }
            Iterator it2 = Collections.unmodifiableSet(c0tk.A02).iterator();
            while (it2.hasNext()) {
                String str2 = ((C0U3) it2.next()).A02;
                C24750yX.A0C(str2);
                arrayListA0t2.add(str2);
            }
            Iterator it3 = Collections.unmodifiableSet(c0tk.A01).iterator();
            while (it3.hasNext()) {
                String str3 = ((C0U3) it3.next()).A02;
                C24750yX.A0C(str3);
                arrayListA0t3.add(str3);
            }
            c62112rgA0A.A6X(TraceFieldType.Duration, Long.valueOf(j));
            c62112rgA0A.A6X("deleted_key_count", C18N.A0l(arrayListA0t2.size()));
            c62112rgA0A.A6X("downloaded_key_count", C18N.A0l(arrayListA0t.size()));
            c62112rgA0A.A6X("post_sync_key_count", C18N.A0l(arrayListA0t3.size()));
            c62112rgA0A.A7u("deleted_key_ids", arrayListA0t2);
            c62112rgA0A.A7u("downloaded_key_ids", arrayListA0t);
            c62112rgA0A.A7u("post_sync_key_ids", arrayListA0t3);
            c62112rgA0A.Beo();
        }
    }
}
