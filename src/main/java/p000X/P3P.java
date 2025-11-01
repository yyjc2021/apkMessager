package p000X;

import java.util.Map;

/* loaded from: classes10.dex */
public final class P3P extends C54488R7v {
    public final C174348Cb A00;

    /* JADX WARN: Illegal instructions before constructor call */
    public P3P(C174348Cb c174348Cb, InterfaceC55913RsF interfaceC55913RsF, Map map) {
        PfD pfD = PfD.HIGH;
        super(pfD, pfD, new C54486R7t(), interfaceC55913RsF, false, false, false);
        this.A00 = c174348Cb;
        A00(InterfaceC56101Rvr.A0P, AnonymousClass001.A0K());
        A00(InterfaceC56101Rvr.A0I, (Object) false);
        A00(InterfaceC56101Rvr.A02, map);
    }

    @Override // p000X.C54488R7v, p000X.InterfaceC56101Rvr
    public Object AWK(QHj qHj) {
        return qHj.A00 != 10 ? super.AWK(qHj) : Boolean.valueOf(this.A00.A01.BXU(174));
    }
}
