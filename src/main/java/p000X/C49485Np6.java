package p000X;

import com.facebook.fos.headersv2.fb4aorca.HeadersV2ConfigurationRequestParams;
import java.util.ArrayList;
import org.apache.http.message.BasicNameValuePair;

/* renamed from: X.Np6 */
/* loaded from: classes9.dex */
public final class C49485Np6 implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "HeadersV2ConfigurationRequestMethod";
    public final C0M4 A00 = AbstractC93744aC.A0F();

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        HeadersV2ConfigurationRequestParams headersV2ConfigurationRequestParams = (HeadersV2ConfigurationRequestParams) obj;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        arrayListA0t.add(new BasicNameValuePair(ECE.A00(565), headersV2ConfigurationRequestParams.A03));
        arrayListA0t.add(new BasicNameValuePair("c", headersV2ConfigurationRequestParams.A02));
        arrayListA0t.add(new BasicNameValuePair("interface", headersV2ConfigurationRequestParams.A07));
        arrayListA0t.add(new BasicNameValuePair("reason", headersV2ConfigurationRequestParams.A08));
        int i = headersV2ConfigurationRequestParams.A00;
        if (i > 0) {
            arrayListA0t.add(new BasicNameValuePair("headwind_version", String.valueOf(i)));
        }
        String str = headersV2ConfigurationRequestParams.A05;
        if (!AbstractC29281Ij.A0A(str)) {
            arrayListA0t.add(new BasicNameValuePair("headwind_cursor", str));
        }
        arrayListA0t.add(new BasicNameValuePair("is_banner_seen", String.valueOf(headersV2ConfigurationRequestParams.A09)));
        arrayListA0t.add(new BasicNameValuePair(AbstractC93724aA.A00(378), String.valueOf(headersV2ConfigurationRequestParams.A0A)));
        if (C18N.A1W(C18N.A0Q(this.A00), C18N.A0T(((C28991He) AbstractC272018e.A05(69206)).A01))) {
            arrayListA0t.add(new BasicNameValuePair("bypass_wifi_check", "true"));
        }
        String str2 = headersV2ConfigurationRequestParams.A01;
        if (!AbstractC29281Ij.A0A(str2)) {
            arrayListA0t.add(new BasicNameValuePair("consented_carriers", str2));
        }
        String str3 = headersV2ConfigurationRequestParams.A06;
        if (!AbstractC29281Ij.A0A(str3)) {
            arrayListA0t.add(new BasicNameValuePair("infra_flow_id", str3));
        }
        C864640t c864640tA0G = AbstractC44810L6p.A0G();
        AbstractC44810L6p.A1F(c864640tA0G, C18M.A00(453));
        return AbstractC44813L6s.A0E(c864640tA0G, AbstractC10760Rg.A0Z("zero_headers_ping_params_v2?fields=", headersV2ConfigurationRequestParams.A04), arrayListA0t);
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        return ECG.A0h(c867842a).toString();
    }
}
