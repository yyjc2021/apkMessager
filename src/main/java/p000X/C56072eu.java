package p000X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: X.2eu */
/* loaded from: classes2.dex */
public final class C56072eu implements InterfaceC89954Hn, InterfaceC883149n {
    public final List A03 = new ArrayList();
    public final Object A02 = new Object();
    public String A01 = "";
    public String A00 = "";

    @Override // p000X.InterfaceC89954Hn
    public void A84(C48442Bl c48442Bl) {
        C24750yX.A0G(c48442Bl, 0);
        synchronized (this.A02) {
            String str = c48442Bl.A05;
            String str2 = c48442Bl.A03;
            this.A01 = str;
            this.A00 = str2;
            Iterator it = this.A03.iterator();
            while (it.hasNext()) {
                ((C50926Oh8) it.next()).A00(this.A01, this.A00);
            }
        }
    }

    @Override // p000X.InterfaceC883149n
    public String AwP() {
        return "PrefetchNavigationEventProvider";
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x004d A[Catch: all -> 0x005d, LOOP:0: B:57:0x0047->B:59:0x004d, LOOP_END, TRY_LEAVE, TryCatch #0 {, blocks: (B:40:0x0007, B:42:0x000d, B:44:0x0013, B:46:0x0019, B:49:0x0024, B:51:0x002a, B:53:0x0030, B:55:0x0036, B:56:0x003d, B:57:0x0047, B:59:0x004d), top: B:65:0x0007 }] */
    @Override // p000X.InterfaceC883149n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CGr(String str, String str2, Map map) {
        Iterator it;
        synchronized (this.A02) {
            if (map != null) {
                if (!map.isEmpty() && map.containsKey("source_module_class") && map.get("source_module_class") != null) {
                    String.valueOf(map.get("source_module_class"));
                }
                if (map != null && !map.isEmpty() && map.containsKey("dest_module_class") && map.get("dest_module_class") != null) {
                    String.valueOf(map.get("dest_module_class"));
                }
                this.A01 = str;
                this.A00 = str2;
                it = this.A03.iterator();
                while (it.hasNext()) {
                    ((C50926Oh8) it.next()).A00(this.A01, this.A00);
                }
            } else {
                if (map != null) {
                    String.valueOf(map.get("dest_module_class"));
                }
                this.A01 = str;
                this.A00 = str2;
                it = this.A03.iterator();
                while (it.hasNext()) {
                }
            }
        }
    }
}
