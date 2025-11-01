package p000X;

import java.util.Iterator;
import java.util.Map;

/* loaded from: classes9.dex */
public final class NyG implements OYT {
    public C47339MgS A00;
    public InterfaceC09250Jq A01;
    public C0K4 A02;

    @Override // p000X.OYT
    public void A5t(Exception exc) {
        InterfaceC09250Jq interfaceC09250Jq = this.A01;
        if (interfaceC09250Jq != null) {
            interfaceC09250Jq.CxF(exc);
        }
    }

    @Override // p000X.OYT
    public void A6j(String str) {
    }

    @Override // p000X.OYT
    public void A8W(String str, String str2) {
        C24750yX.A0I(str, str2);
        InterfaceC09250Jq interfaceC09250Jq = this.A01;
        if (interfaceC09250Jq != null) {
            interfaceC09250Jq.A8c(str, str2);
        }
    }

    @Override // p000X.OYT
    public boolean isSampled() {
        InterfaceC09250Jq interfaceC09250Jq = this.A01;
        if (interfaceC09250Jq != null) {
            return interfaceC09250Jq.isSampled();
        }
        return false;
    }

    @Override // p000X.OYT
    public void report() {
        if (isSampled()) {
            Iterator it = C05A.A0E().entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(it);
                String strA0j = AnonymousClass001.A0j(entryA13);
                String strA0i = AnonymousClass001.A0i(entryA13);
                InterfaceC09250Jq interfaceC09250Jq = this.A01;
                if (interfaceC09250Jq != null) {
                    interfaceC09250Jq.A8c(strA0j, strA0i);
                }
            }
            InterfaceC09250Jq interfaceC09250Jq2 = this.A01;
            if (interfaceC09250Jq2 != null) {
                interfaceC09250Jq2.report();
            }
        }
    }
}
