package p000X;

import java.util.Iterator;
import java.util.Map;

/* loaded from: classes10.dex */
public final class R9T implements InterfaceC162887jY {
    public final /* synthetic */ C0NX A00;

    public R9T(C0NX c0nx) {
        this.A00 = c0nx;
    }

    @Override // p000X.InterfaceC162887jY
    public final void C3V(String str, String str2, String str3, Throwable th, Map map) {
        InterfaceC09250Jq interfaceC09250JqACl = this.A00.ACl(AbstractC165597oP.A00(147), 817902319);
        interfaceC09250JqACl.CxF(th);
        interfaceC09250JqACl.A8c("errorcode", str2);
        interfaceC09250JqACl.A8c("errordomain", str);
        if (map != null) {
            Iterator itA12 = AnonymousClass001.A12(map);
            while (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                interfaceC09250JqACl.A8c(AnonymousClass001.A0j(entryA13), AnonymousClass001.A0i(entryA13));
            }
        }
        interfaceC09250JqACl.report();
    }
}
