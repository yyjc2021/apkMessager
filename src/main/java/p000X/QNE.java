package p000X;

import java.util.List;

/* loaded from: classes10.dex */
public final /* synthetic */ class QNE {
    public final /* synthetic */ P36 A00;
    public final /* synthetic */ C52766Pt1 A01;

    public /* synthetic */ QNE(P36 p36, C52766Pt1 c52766Pt1) {
        this.A01 = c52766Pt1;
        this.A00 = p36;
    }

    public final void A00(InterfaceC56159Rwy interfaceC56159Rwy) {
        C52766Pt1 c52766Pt1 = this.A01;
        P36 p36 = this.A00;
        c52766Pt1.A00.put(interfaceC56159Rwy.Auq(), interfaceC56159Rwy);
        List list = p36.A00;
        if (list.contains(interfaceC56159Rwy)) {
            return;
        }
        list.add(interfaceC56159Rwy);
    }
}
