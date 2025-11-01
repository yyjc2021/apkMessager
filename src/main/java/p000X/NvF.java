package p000X;

import java.util.Map;

/* loaded from: classes9.dex */
public final class NvF implements InterfaceC162697jC {
    public final /* synthetic */ C46840MSf A00;
    public final /* synthetic */ C104794vW A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ Map A03;
    public final /* synthetic */ InterfaceC89104Dm A04;

    public NvF(C46840MSf c46840MSf, C104794vW c104794vW, String str, Map map, InterfaceC89104Dm interfaceC89104Dm) {
        this.A04 = interfaceC89104Dm;
        this.A02 = str;
        this.A03 = map;
        this.A00 = c46840MSf;
        this.A01 = c104794vW;
    }

    @Override // p000X.InterfaceC162697jC
    public final void CU3(MI9 mi9) {
        String str;
        C24750yX.A0G(mi9, 0);
        InterfaceC89104Dm interfaceC89104Dm = this.A04;
        if (interfaceC89104Dm.BV1()) {
            if (mi9.isError) {
                boolean zAreEqual = C24750yX.areEqual(this.A02, "FETCH_PRICE");
                Map map = this.A03;
                if (zAreEqual) {
                    map.put("status", "ERROR_IN_FETCH");
                    map.put("fetch_status_error_code", mi9.name());
                    str = "fetch_status_error_description";
                } else {
                    map.put("status", "PURCHASE_FAILURE");
                    map.put("purchase_status_error_code", mi9.name());
                    str = "purchase_product_status_error_description";
                }
                map.put(str, mi9.resultMessage);
            }
            C104794vW c104794vW = null;
            if (!mi9.isError) {
                C46840MSf c46840MSf = this.A00;
                c104794vW = this.A01;
                c46840MSf.A01 = c104794vW;
            }
            interfaceC89104Dm.resumeWith(C18N.A17(c104794vW, MHD.A02));
        }
    }
}
