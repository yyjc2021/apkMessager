package p000X;

import android.content.Context;

/* renamed from: X.7wZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C169807wZ implements InterfaceC22233AiB {
    public final EnumC78663l7 A00;
    public final Integer A01;

    public C169807wZ(EnumC78663l7 enumC78663l7) {
        this.A00 = enumC78663l7;
        this.A01 = C0RG.A1G;
    }

    @Override // p000X.InterfaceC22233AiB
    public boolean Adm() {
        return true;
    }

    @Override // p000X.InterfaceC22233AiB
    public Integer Av2() {
        return this.A01;
    }

    @Override // p000X.InterfaceC22233AiB
    public EnumC78663l7 Avx() {
        return this.A00;
    }

    @Override // p000X.InterfaceC22233AiB
    public /* synthetic */ int BEc(Context context, InterfaceC22179Ah8 interfaceC22179Ah8, InterfaceC164647mX interfaceC164647mX) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(interfaceC22179Ah8, 3);
        return interfaceC22179Ah8.BEe(context);
    }

    @Override // p000X.InterfaceC22233AiB
    public CharSequence BEd(InterfaceC21908AcS interfaceC21908AcS) {
        C24750yX.A0G(interfaceC21908AcS, 0);
        InterfaceC118405he interfaceC118405heB09 = ((C131016Ek) interfaceC21908AcS).A00.B09(C1299069p.A00);
        if (interfaceC118405heB09 != null) {
            return ((C130736Db) interfaceC118405heB09).A00;
        }
        throw C18N.A0j();
    }

    @Override // p000X.InterfaceC22233AiB
    public boolean BVO(InterfaceC21908AcS interfaceC21908AcS) {
        C24750yX.A0G(interfaceC21908AcS, 0);
        C130736Db c130736Db = (C130736Db) ((C131016Ek) interfaceC21908AcS).A00.B09(C1299069p.A00);
        return c130736Db != null && c130736Db.A04;
    }

    @Override // p000X.InterfaceC22233AiB
    public /* synthetic */ void C7B() {
    }

    public C169807wZ() {
        this(null);
    }
}
