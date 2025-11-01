package p000X;

import com.google.common.base.Function;

/* loaded from: classes9.dex */
public final class O4I implements Function {
    public static final O4I A00 = new O4I();

    @Override // com.google.common.base.Function
    public /* bridge */ /* synthetic */ Object apply(Object obj) {
        InterfaceC50777Oe7 interfaceC50777Oe7A9t;
        InterfaceC50776Oe6 interfaceC50776Oe6AqA;
        InterfaceC50778Oe8 interfaceC50778Oe8 = (InterfaceC50778Oe8) obj;
        if (interfaceC50778Oe8 == null || (interfaceC50777Oe7A9t = interfaceC50778Oe8.A9t()) == null || (interfaceC50776Oe6AqA = interfaceC50777Oe7A9t.AqA()) == null) {
            throw new OKO(0, "", "No server key response.");
        }
        return interfaceC50776Oe6AqA.BLE();
    }
}
