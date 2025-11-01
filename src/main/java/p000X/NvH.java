package p000X;

import java.util.Map;

/* loaded from: classes9.dex */
public final class NvH implements InterfaceC30130E9q {
    public final /* synthetic */ Map A00;
    public final /* synthetic */ InterfaceC89104Dm A01;

    public NvH(Map map, InterfaceC89104Dm interfaceC89104Dm) {
        this.A00 = map;
        this.A01 = interfaceC89104Dm;
    }

    @Override // p000X.InterfaceC30130E9q
    public void CNP(MI9 mi9) {
        Map map = this.A00;
        map.put("purchase_product_status", "FAILURE");
        map.put("purchase_product_status_error_code", mi9.name());
        map.put("purchase_product_status_error_description", mi9.resultMessage);
        map.put("status", "PURCHASE_FAILURE");
        InterfaceC89104Dm interfaceC89104Dm = this.A01;
        if (interfaceC89104Dm.BV1()) {
            interfaceC89104Dm.resumeWith(false);
        }
    }

    @Override // p000X.InterfaceC30130E9q
    public void CNR(BTM btm) {
        C24750yX.A0G(btm, 0);
        Map map = this.A00;
        map.put("purchase_product_status", "SUCCESS");
        map.put("purchase_product_status_error_code", "SUCCESSFUL");
        map.put("purchase_product_status_error_description", MI9.A0P.resultMessage);
        map.put("status", "PURCHASE_SUCCESS");
        String str = btm.A01;
        if (str == null) {
            str = "";
        }
        map.put(AbstractC93724aA.A00(366), str);
        String str2 = btm.A03;
        map.put("external_transaction_id", str2 != null ? str2 : "");
        InterfaceC89104Dm interfaceC89104Dm = this.A01;
        if (interfaceC89104Dm.BV1()) {
            interfaceC89104Dm.resumeWith(AnonymousClass001.A0K());
        }
    }
}
