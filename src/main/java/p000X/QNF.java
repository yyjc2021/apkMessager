package p000X;

import java.util.List;

/* loaded from: classes10.dex */
public final /* synthetic */ class QNF {
    public final /* synthetic */ P36 A00;
    public final /* synthetic */ C52766Pt1 A01;

    public /* synthetic */ QNF(P36 p36, C52766Pt1 c52766Pt1) {
        this.A01 = c52766Pt1;
        this.A00 = p36;
    }

    public final void A00(InterfaceC56163Rx2 interfaceC56163Rx2) {
        C52766Pt1 c52766Pt1 = this.A01;
        P36 p36 = this.A00;
        c52766Pt1.A00.put(interfaceC56163Rx2.Auu(), interfaceC56163Rx2);
        List list = p36.A00;
        if (list.contains(interfaceC56163Rx2)) {
            return;
        }
        list.add(interfaceC56163Rx2);
    }
}
