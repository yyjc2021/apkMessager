package p000X;

import android.view.View;

/* renamed from: X.Lu8, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46223Lu8 extends C7TS {
    public C0X0 A00;
    public InterfaceC161457h9 A01;

    @Override // p000X.C7TS
    public /* bridge */ /* synthetic */ InterfaceC164997nA A00() {
        return new C46229LuN();
    }

    @Override // p000X.C7TS
    public String A01() {
        return "ORDERS";
    }

    @Override // p000X.C7TS
    public String A02() {
        return "business_inbox_orders";
    }

    @Override // p000X.C7TS
    public String A03() {
        return "business_tools";
    }

    @Override // p000X.C7TS
    public /* bridge */ /* synthetic */ void A04(InterfaceC164997nA interfaceC164997nA) {
        AbstractC42536KBi abstractC42536KBi = (AbstractC42536KBi) interfaceC164997nA;
        C24750yX.A0G(abstractC42536KBi, 0);
        C0X0 c0x0 = this.A00;
        C24750yX.A0G(c0x0, 0);
        View view = abstractC42536KBi.A00;
        if (view == null) {
            throw AnonymousClass001.A0O();
        }
        ((C46226LuE) view).A00 = c0x0;
        InterfaceC161457h9 interfaceC161457h9 = this.A01;
        C24750yX.A0G(interfaceC161457h9, 0);
        View view2 = abstractC42536KBi.A00;
        if (view2 == null) {
            throw AnonymousClass001.A0O();
        }
        ((C46226LuE) view2).A04 = interfaceC161457h9;
    }
}
