package p000X;

import android.content.Context;

/* renamed from: X.KKc */
/* loaded from: classes8.dex */
public final class C42755KKc implements InterfaceC44798L6c {
    public final EnumC40033Iyx A00;
    public final EnumC40028Iys A01;
    public final String A02;

    public C42755KKc(EnumC40033Iyx enumC40033Iyx, EnumC40028Iys enumC40028Iys, String str) {
        C18P.A1I(enumC40028Iys, enumC40033Iyx);
        this.A01 = enumC40028Iys;
        this.A00 = enumC40033Iyx;
        this.A02 = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0019  */
    @Override // p000X.InterfaceC44386Kvp
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object CsN(Context context, InterfaceC44222Kt4 interfaceC44222Kt4) {
        InterfaceC44637Kzw interfaceC44637KzwA00;
        C03R c03r;
        C24750yX.A0I(context, interfaceC44222Kt4);
        String str = this.A02;
        if (str == null || (c03r = C82K.A00) == null) {
            interfaceC44637KzwA00 = C41837JqI.A00(interfaceC44222Kt4);
        } else {
            Object obj = c03r.first;
            interfaceC44637KzwA00 = (InterfaceC44637Kzw) c03r.second;
            if (!C24750yX.areEqual(obj, str) || interfaceC44637KzwA00 == null) {
            }
        }
        int iA00 = InterfaceC44637Kzw.A00(interfaceC44222Kt4, interfaceC44637KzwA00, this.A00);
        C2I2 c2i2DGH = interfaceC44637KzwA00.DGH(this.A01);
        return AbstractC41133Jci.A01(c2i2DGH, ((InterfaceC879647w) c2i2DGH.A04).getValue(), JC1.A00(c2i2DGH.A03), iA00);
    }
}
