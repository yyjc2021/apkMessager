package p000X;

/* loaded from: classes10.dex */
public final class QWR {
    public InterfaceC56020RuQ A00;
    public InterfaceC56020RuQ A01;

    public static InterfaceC56020RuQ A00(C54043Qmt c54043Qmt) {
        InterfaceC56020RuQ interfaceC56020RuQ;
        QWR qwr = c54043Qmt.A0S;
        if (c54043Qmt.A0T) {
            interfaceC56020RuQ = qwr.A00;
            if (interfaceC56020RuQ == null) {
                R8J r8j = new R8J(new R8K(), qwr);
                qwr.A00 = r8j;
                return r8j;
            }
        } else {
            interfaceC56020RuQ = qwr.A01;
            if (interfaceC56020RuQ == null) {
                R8J r8j2 = new R8J(new R8I(null), qwr);
                qwr.A01 = r8j2;
                return r8j2;
            }
        }
        return interfaceC56020RuQ;
    }
}
