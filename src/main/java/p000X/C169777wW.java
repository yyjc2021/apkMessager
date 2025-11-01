package p000X;

import android.content.Context;

/* renamed from: X.7wW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C169777wW implements InterfaceC22233AiB {
    public final EnumC78663l7 A00;
    public final Integer A01;

    public C169777wW(EnumC78663l7 enumC78663l7) {
        this.A00 = enumC78663l7;
        this.A01 = C0RG.A0D;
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
    public /* bridge */ /* synthetic */ CharSequence BEd(InterfaceC21908AcS interfaceC21908AcS) {
        C24750yX.A0G(interfaceC21908AcS, 0);
        InterfaceC118405he interfaceC118405heB09 = ((C131016Ek) interfaceC21908AcS).A00.B09(C1298169g.A00);
        if (interfaceC118405heB09 != null) {
            return ((C186408pw) interfaceC118405heB09).A01;
        }
        throw C18N.A0j();
    }

    @Override // p000X.InterfaceC22233AiB
    public boolean BVO(InterfaceC21908AcS interfaceC21908AcS) {
        C24750yX.A0G(interfaceC21908AcS, 0);
        InterfaceC164647mX interfaceC164647mX = ((C131016Ek) interfaceC21908AcS).A00;
        C1298169g c1298169g = C1298169g.A00;
        if (interfaceC164647mX.B09(c1298169g) == null) {
            return false;
        }
        InterfaceC118405he interfaceC118405heB09 = interfaceC164647mX.B09(c1298169g);
        if (interfaceC118405heB09 == null) {
            throw C18N.A0j();
        }
        String str = ((C186408pw) interfaceC118405heB09).A01;
        return (str == null || AbstractC18130li.A0Q(str)) ? false : true;
    }

    @Override // p000X.InterfaceC22233AiB
    public /* synthetic */ void C7B() {
    }

    public C169777wW() {
        this(null);
    }
}
