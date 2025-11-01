package p000X;

import com.google.common.base.Function;

/* loaded from: classes5.dex */
public final class AO6 implements Function {
    public final /* synthetic */ int A00;
    public final /* synthetic */ C8LM A01;
    public final /* synthetic */ String A02;

    public AO6(C8LM c8lm, String str, int i) {
        this.A01 = c8lm;
        this.A00 = i;
        this.A02 = str;
    }

    @Override // com.google.common.base.Function
    public /* bridge */ /* synthetic */ Object apply(Object obj) {
        InterfaceC22266Aim interfaceC22266Aim = (InterfaceC22266Aim) obj;
        if (interfaceC22266Aim != null) {
            int i = this.A00;
            String str = this.A02;
            C8LA c8la = (C8LA) interfaceC22266Aim;
            if ("Cancelled delayed group call".equals(str) || "Cancelled group call from safety warning interstitial".equals(str)) {
                c8la.A07.A0g(c8la, str, i, false);
            }
            c8la.A00.ARD(i, str);
            C24750yX.A0C(C1FJ.A01);
        }
        return null;
    }
}
