package p000X;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;

/* renamed from: X.2et, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C56062et implements InterfaceC89954Hn, InterfaceC883149n {
    public final List A01 = new ArrayList(20);
    public final Queue A02 = new LinkedList();
    public final C0M4 A00 = new C271818c(67292);

    @Override // p000X.InterfaceC89954Hn
    public synchronized void A84(C48442Bl c48442Bl) {
        Queue queue;
        String strA00 = AbstractC56232fB.A00(c48442Bl.A03, c48442Bl.A02);
        if (strA00 != null) {
            queue = this.A02;
        } else {
            queue = this.A02;
            strA00 = "";
        }
        queue.add(strA00);
        while (queue.size() > 10) {
            queue.remove();
        }
    }

    @Override // p000X.InterfaceC883149n
    public String AwP() {
        return "BugReporterNavigationListener";
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003a A[Catch: all -> 0x0041, LOOP:0: B:12:0x0032->B:14:0x003a, LOOP_END, TRY_LEAVE, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x000b, B:8:0x0011, B:10:0x0019, B:11:0x002d, B:12:0x0032, B:14:0x003a), top: B:20:0x0003 }] */
    @Override // p000X.InterfaceC883149n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized void CGr(String str, String str2, Map map) {
        Object obj;
        List list;
        if (map != null) {
            if (map.containsKey("dest_module_class") && (obj = map.get("dest_module_class")) != null && String.class.isInstance(obj)) {
                StringBuilder sb = new StringBuilder();
                sb.append(obj);
                sb.append(":");
                sb.append(str2);
                str2 = sb.toString();
            }
            list = this.A01;
            list.add(str2);
            while (list.size() > 10) {
                list.remove(0);
            }
        } else {
            list = this.A01;
            list.add(str2);
            while (list.size() > 10) {
            }
        }
    }
}
