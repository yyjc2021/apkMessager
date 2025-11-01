package p000X;

import kotlin.jvm.functions.Function1;

/* renamed from: X.1ft, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C35391ft implements InterfaceC875945w {
    public boolean A00;
    public final C0K4 A01;

    public C35391ft(Function1 function1) {
        this.A01 = AnonymousClass016.A00(C0RG.A00, new C61862rG(25, function1, this));
    }

    @Override // p000X.InterfaceC875945w
    public void Cjl(InterfaceC872644c interfaceC872644c) {
        C24750yX.A0G(interfaceC872644c, 0);
        if (this.A00) {
            throw AnonymousClass001.A0P("Cannot call publish() inside the provider method");
        }
        ((InterfaceC875945w) this.A01.getValue()).Cjl(interfaceC872644c);
    }
}
