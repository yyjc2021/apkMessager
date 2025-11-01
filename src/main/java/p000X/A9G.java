package p000X;

import java.util.Collections;

/* loaded from: classes5.dex */
public final class A9G implements InterfaceC22084AfR {
    public final /* synthetic */ InterfaceC22263Aij A00;
    public final /* synthetic */ C21135A9r A01;
    public final /* synthetic */ EnumC56729STm A02;

    public A9G(InterfaceC22263Aij interfaceC22263Aij, C21135A9r c21135A9r, EnumC56729STm enumC56729STm) {
        this.A01 = c21135A9r;
        this.A00 = interfaceC22263Aij;
        this.A02 = enumC56729STm;
    }

    @Override // p000X.InterfaceC22084AfR
    public /* bridge */ /* synthetic */ void CYM() {
        InterfaceC22263Aij interfaceC22263Aij = this.A00;
        if (interfaceC22263Aij.isOpen()) {
            interfaceC22263Aij.BkQ(new C53568QOk(null, null, null, this.A02 == EnumC56729STm.AutoFocus ? PeZ.A02 : PeZ.A04, null, null, null, null, null, null, null, Collections.emptyMap(), 0.0f, false, false));
        }
    }

    @Override // p000X.InterfaceC22084AfR
    public void onFailure(Throwable th) {
    }
}
