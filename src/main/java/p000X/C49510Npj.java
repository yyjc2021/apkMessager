package p000X;

import android.net.Uri;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.apache.http.message.BasicNameValuePair;

/* renamed from: X.Npj */
/* loaded from: classes9.dex */
public final class C49510Npj implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "HeaderPrefillKickoffMethod";
    public final C0M4 A00 = AbstractC44811L6q.A0F();

    public static final C49510Npj A00() {
        return new C49510Npj();
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x004c  */
    @Override // p000X.InterfaceC93664a3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        BasicNameValuePair basicNameValuePair;
        C1NL c1nl = (C1NL) obj;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        if (c1nl != null) {
            Bundle bundle = c1nl.A00;
            if (AbstractC29281Ij.A0A(bundle.getString("hUrl"))) {
                basicNameValuePair = new BasicNameValuePair("d", AbstractC44812L6r.A12(this.A00));
            } else {
                Uri uriA04 = C0C4.A04(bundle.getString("hUrl"));
                Iterator<String> it = uriA04.getQueryParameterNames().iterator();
                while (it.hasNext()) {
                    String strA0h = AnonymousClass001.A0h(it);
                    List<String> queryParameters = uriA04.getQueryParameters(strA0h);
                    if (queryParameters != null && queryParameters.size() == 1) {
                        arrayListA0t.add(new BasicNameValuePair(strA0h, (String) C18N.A0p(queryParameters)));
                    }
                }
                basicNameValuePair = new BasicNameValuePair(MDo.__redex_internal_original_name, bundle.getString(MDo.__redex_internal_original_name));
            }
        }
        C864640t c864640tA0M = ECK.A0M(basicNameValuePair, arrayListA0t);
        AbstractC44810L6p.A1F(c864640tA0M, "headerPrefillKickoff");
        c864640tA0M.A0F = "hr/dc";
        c864640tA0M.A02();
        c864640tA0M.A0J = arrayListA0t;
        c864640tA0M.A0U = true;
        c864640tA0M.A06 = C0RG.A00;
        return c864640tA0M.A01();
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        c867842a.A03();
        return null;
    }
}
