package p000X;

import java.util.Iterator;
import java.util.List;

/* loaded from: classes6.dex */
public final class DWj implements InterfaceC30101E8n {
    public final /* synthetic */ InterfaceC30100E8m A00;
    public final /* synthetic */ String A01;

    public DWj(InterfaceC30100E8m interfaceC30100E8m, String str) {
        this.A00 = interfaceC30100E8m;
        this.A01 = str;
    }

    @Override // p000X.InterfaceC30101E8n
    public final void Bqg(List list, boolean z) {
        Object next;
        C24750yX.A0G(list, 0);
        InterfaceC30100E8m interfaceC30100E8m = this.A00;
        String str = this.A01;
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (C24750yX.areEqual(((BWS) next).emoji.A00(), str)) {
                    break;
                }
            }
        }
        interfaceC30100E8m.Bqf((BWS) next, str, z);
    }
}
