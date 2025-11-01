package p000X;

import java.util.Map;

/* loaded from: classes9.dex */
public final class NvC implements InterfaceC162697jC {
    public final /* synthetic */ C104794vW A00;
    public final /* synthetic */ String A01;
    public final /* synthetic */ Map A02;
    public final /* synthetic */ InterfaceC89104Dm A03;

    public NvC(C104794vW c104794vW, String str, Map map, InterfaceC89104Dm interfaceC89104Dm) {
        this.A03 = interfaceC89104Dm;
        this.A01 = str;
        this.A02 = map;
        this.A00 = c104794vW;
    }

    @Override // p000X.InterfaceC162697jC
    public final void CU3(MI9 mi9) {
        String str;
        C24750yX.A0G(mi9, 0);
        InterfaceC89104Dm interfaceC89104Dm = this.A03;
        if (interfaceC89104Dm.BV1()) {
            if (mi9.isError) {
                boolean zAreEqual = C24750yX.areEqual(this.A01, "FETCH_PRICE");
                Map map = this.A02;
                if (zAreEqual) {
                    map.put("status", "ERROR_IN_FETCH");
                    map.put("fetch_status_error_code", mi9.name());
                    str = "fetch_status_error_description";
                } else {
                    map.put("status", "PURCHASE_FAILURE");
                    String strName = mi9.name();
                    map.put("purchase_status_error_code", strName);
                    map.put("purchase_product_status_error_code", strName);
                    str = "purchase_product_status_error_description";
                }
                map.put(str, mi9.resultMessage);
            }
            interfaceC89104Dm.resumeWith(!mi9.isError ? this.A00 : null);
        }
    }
}
