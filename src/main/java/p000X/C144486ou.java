package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.6ou */
/* loaded from: classes4.dex */
public final class C144486ou implements C4EP {
    @Override // p000X.C4EP
    public /* bridge */ /* synthetic */ C1GB ANH(C1GB c1gb, C41681s6 c41681s6, Object obj, Object obj2) {
        InterfaceC161587hM interfaceC161587hM = (InterfaceC161587hM) obj;
        C18P.A1I(c1gb, interfaceC161587hM);
        boolean z = interfaceC161587hM instanceof C140656i3 ? ((C140656i3) interfaceC161587hM).A00 : true;
        C174098Az c174098Az = new C174098Az();
        c174098Az.A00 = c1gb;
        c174098Az.A01 = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c174098Az;
    }
}
