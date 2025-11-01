package p000X;

import android.content.Context;

/* renamed from: X.7wd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C169847wd implements InterfaceC22233AiB {
    public final Integer A00;

    public C169847wd(boolean z) {
        this.A00 = C0RG.A03;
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
    public /* synthetic */ EnumC78663l7 Avx() {
        return null;
    }

    @Override // p000X.InterfaceC22233AiB
    public /* synthetic */ int BEc(Context context, InterfaceC22179Ah8 interfaceC22179Ah8, InterfaceC164647mX interfaceC164647mX) {
        C18P.A1J(context, interfaceC22179Ah8);
        return interfaceC22179Ah8.BEe(context);
    }

    @Override // p000X.InterfaceC22233AiB
    public CharSequence BEd(InterfaceC21908AcS interfaceC21908AcS) {
        InterfaceC164647mX interfaceC164647mX = AbstractC165627oS.A11(interfaceC21908AcS).A00;
        C24750yX.A0K(interfaceC164647mX, "null cannot be cast to non-null type com.facebook.xapp.messaging.threadview.model.hidden.HiddenMessage");
        CharSequence charSequence = ((C142646ln) interfaceC164647mX).A00;
        if (charSequence != null) {
            return charSequence;
        }
        throw C18N.A0j();
    }

    @Override // p000X.InterfaceC22233AiB
    public boolean BVO(InterfaceC21908AcS interfaceC21908AcS) {
        C24750yX.A0G(interfaceC21908AcS, 0);
        return ((C131016Ek) interfaceC21908AcS).A00 instanceof C142646ln;
    }

    @Override // p000X.InterfaceC22233AiB
    public /* synthetic */ void C7B() {
    }

    public C169847wd() {
        this(false);
    }
}
