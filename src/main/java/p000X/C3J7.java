package p000X;

import com.facebook.privacy.acs.falco.FalcoACSProvider;
import java.util.Map;

/* renamed from: X.3J7 */
/* loaded from: classes2.dex */
public final class C3J7 {
    public final C273418w A00 = C273518x.A00(16518);

    public final void A00(Object obj, String str, Throwable th, Map map) {
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A00), "thread_list_loader_failure");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f("error", AbstractC059703u.A00(th));
            c62112rgA0A.A6Z("extra", map);
            c62112rgA0A.A7f("params", obj.toString());
            c62112rgA0A.A7f(FalcoACSProvider.TAG, str);
            c62112rgA0A.Beo();
        }
    }
}
