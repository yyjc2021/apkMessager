package p000X;

import android.content.Context;

/* renamed from: X.7wc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C169837wc implements InterfaceC22233AiB {
    public final Integer A00;

    public C169837wc(EnumC78663l7 enumC78663l7, boolean z) {
        this.A00 = C0RG.A0F;
    }

    @Override // p000X.InterfaceC22233AiB
    public boolean Adm() {
        return false;
    }

    @Override // p000X.InterfaceC22233AiB
    public Integer Av2() {
        return this.A00;
    }

    @Override // p000X.InterfaceC22233AiB
    public EnumC78663l7 Avx() {
        return null;
    }

    @Override // p000X.InterfaceC22233AiB
    public /* synthetic */ int BEc(Context context, InterfaceC22179Ah8 interfaceC22179Ah8, InterfaceC164647mX interfaceC164647mX) {
        C18P.A1J(context, interfaceC22179Ah8);
        return interfaceC22179Ah8.BEe(context);
    }

    @Override // p000X.InterfaceC22233AiB
    public /* bridge */ /* synthetic */ CharSequence BEd(InterfaceC21908AcS interfaceC21908AcS) {
        InterfaceC118405he interfaceC118405heB09 = AbstractC165627oS.A11(interfaceC21908AcS).A00.B09(C68M.A00);
        if (interfaceC118405heB09 != null) {
            return ((C9IO) interfaceC118405heB09).A00;
        }
        throw C18N.A0j();
    }

    @Override // p000X.InterfaceC22233AiB
    public boolean BVO(InterfaceC21908AcS interfaceC21908AcS) {
        C24750yX.A0G(interfaceC21908AcS, 0);
        InterfaceC164647mX interfaceC164647mX = ((C131016Ek) interfaceC21908AcS).A00;
        C68M c68m = C68M.A00;
        if (interfaceC164647mX.B09(c68m) == null) {
            return false;
        }
        InterfaceC118405he interfaceC118405heB09 = interfaceC164647mX.B09(c68m);
        if (interfaceC118405heB09 == null) {
            throw C18N.A0j();
        }
        String str = ((C9IO) interfaceC118405heB09).A00;
        return (str == null || AbstractC18130li.A0Q(str)) ? false : true;
    }

    @Override // p000X.InterfaceC22233AiB
    public /* synthetic */ void C7B() {
    }

    public C169837wc() {
        this(null, false);
    }
}
