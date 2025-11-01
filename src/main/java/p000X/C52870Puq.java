package p000X;

import java.util.ArrayList;
import java.util.Map;

/* renamed from: X.Puq, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C52870Puq {
    public ArrayList A00;
    public Map A01;
    public Map A02;
    public boolean A03;
    public InterfaceC55936Rsn[] A04;

    public InterfaceC55689Rmq A00(Q6E q6e) {
        InterfaceC55689Rmq interfaceC55689Rmq = (InterfaceC55689Rmq) this.A01.get(q6e);
        if (interfaceC55689Rmq != null) {
            return interfaceC55689Rmq;
        }
        throw AnonymousClass001.A0L("CoreComponent not available. Did you add specify component dependency or the plugin configuration?");
    }

    public void A01(InterfaceC55689Rmq interfaceC55689Rmq) {
        this.A01.put(interfaceC55689Rmq.Aut(), interfaceC55689Rmq);
        this.A00.add(interfaceC55689Rmq);
    }

    public void A02(String str, String str2, String str3) {
        if (str != null) {
            ((InterfaceC56158Rwx) A00(InterfaceC56158Rwx.A00)).D3Z(str);
        }
        if (str2 != null) {
            ((InterfaceC56158Rwx) A00(InterfaceC56158Rwx.A00)).D3a(str2);
        }
        if (str3 != null) {
            ((InterfaceC56158Rwx) A00(InterfaceC56158Rwx.A00)).Cyk(str3);
        }
    }
}
