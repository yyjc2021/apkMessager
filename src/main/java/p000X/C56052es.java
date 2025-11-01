package p000X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.2es */
/* loaded from: classes2.dex */
public final class C56052es implements InterfaceC89954Hn, InterfaceC883149n {
    public volatile String A01 = "";
    public final ArrayList A00 = new ArrayList();

    private final synchronized void A00(String str, String str2) {
        String strA00 = AbstractC56232fB.A00(str, str2);
        if (strA00 == null) {
            strA00 = "";
        }
        this.A01 = strA00;
        Iterator it = this.A00.iterator();
        C24750yX.A0C(it);
        while (it.hasNext()) {
            Object next = it.next();
            C24750yX.A0C(next);
            ((C59442mh) next).A00.onEndpointChangedNative(strA00);
        }
    }

    @Override // p000X.InterfaceC89954Hn
    public void A84(C48442Bl c48442Bl) {
        C24750yX.A0G(c48442Bl, 0);
        A00(c48442Bl.A03, c48442Bl.A02);
    }

    @Override // p000X.InterfaceC883149n
    public String AwP() {
        return "TigonEndpointProvider";
    }

    @Override // p000X.InterfaceC883149n
    public void CGr(String str, String str2, Map map) {
        A00(str2, map != null ? (String) map.get("dest_module_class") : null);
    }
}
