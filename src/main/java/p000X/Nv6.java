package p000X;

import com.facebook.proxygen.TraceFieldType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class Nv6 implements OUE {
    public final /* synthetic */ C48407N3n A00;
    public final /* synthetic */ String A01;
    public final /* synthetic */ Map A02;

    public Nv6(C48407N3n c48407N3n, String str, Map map) {
        this.A00 = c48407N3n;
        this.A01 = str;
        this.A02 = map;
    }

    @Override // p000X.OUE
    public void CQ2(InterfaceC50513OWf interfaceC50513OWf, MI9 mi9, Map map) throws JSONException {
        if (interfaceC50513OWf.BAn() != MGn.A0A) {
            String strA0Z = AbstractC10760Rg.A0Z("Failed to get DCP product details with Google Skus. ", interfaceC50513OWf.Aip());
            C48407N3n c48407N3n = this.A00;
            C0M4 c0m4 = c48407N3n.A03;
            AbstractC44810L6p.A0R(c0m4).A0A(strA0Z, null, true);
            c0m4.get();
            c48407N3n.A07.C4g(this.A01, "Failed to verify catalog", C0RG.A01, "NETWORK_FAILURE");
            return;
        }
        JSONArray jSONArrayA12 = AbstractC44810L6p.A12();
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Map map2 = this.A02;
        Iterator itA0v = C18O.A0v(map2);
        while (itA0v.hasNext()) {
            Object next = itA0v.next();
            OYk oYk = (OYk) map.get(next);
            List listA0y = AbstractC44810L6p.A0y(next, map2);
            if (oYk != null && listA0y != null && !listA0y.isEmpty()) {
                Iterator it = listA0y.iterator();
                while (it.hasNext()) {
                    HT4 ht4A0V = AbstractC93734aB.A0V(it);
                    try {
                        JSONObject jSONObjectA15 = AnonymousClass001.A15();
                        jSONObjectA15.put("productID", ht4A0V.A0t(1753008747));
                        jSONObjectA15.put("title", ht4A0V.A0q());
                        jSONObjectA15.put("description", ht4A0V.A0j());
                        jSONObjectA15.put("imageURI", ht4A0V.A0t(-877823864));
                        jSONObjectA15.put("price", oYk.B7H());
                        jSONObjectA15.put("priceCurrencyCode", oYk.B7J());
                        jSONObjectA15.put("priceAmount", N6A.A00(oYk.B7J(), oYk.B7I() / 1000000.0d));
                        jSONArrayA12.put(jSONObjectA15);
                        arrayListA0t.add(ht4A0V.A0t(1753008747));
                    } catch (JSONException e) {
                        AbstractC44810L6p.A0Q(this.A00.A04).A0L("javascript_interface_error", "fetchCatalogAsync JSON decoding error.", e);
                    }
                }
            }
        }
        HashMap mapA0w = AnonymousClass001.A0w();
        AbstractC93744aC.A1M(jSONArrayA12, "catalog", mapA0w);
        C48407N3n c48407N3n2 = this.A00;
        C0M4 c0m42 = c48407N3n2.A03;
        AbstractC44810L6p.A0R(c0m42).A0D(mapA0w, true);
        NPc nPcA0R = AbstractC44810L6p.A0R(c0m42);
        String string = arrayListA0t.toString();
        C24750yX.A0G(string, 0);
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(nPcA0R.A03), "client_verify_iapcatalog_success");
        if (c62112rgA0A.isSampled()) {
            String str = nPcA0R.A01;
            NPc.A04(c62112rgA0A, nPcA0R, str);
            LOU lou = new LOU();
            lou.A07(TraceFieldType.RequestID, str);
            AbstractC44810L6p.A1A(lou, c62112rgA0A);
            AbstractC44811L6q.A0y(c62112rgA0A, C18O.A0x(MJX.A0S.value, string));
        }
        c48407N3n2.A07.CYG(C0RG.A01, jSONArrayA12, this.A01);
    }
}
