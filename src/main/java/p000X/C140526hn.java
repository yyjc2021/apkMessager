package p000X;

import android.content.Context;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.6hn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public class C140526hn implements InterfaceC22233AiB {
    public final Integer A00 = C0RG.A01;

    @NeverInline
    public C140526hn(EnumC78663l7 enumC78663l7, EnumC78663l7 enumC78663l72, boolean z) {
    }

    @Override // p000X.InterfaceC22233AiB
    public boolean Adm() {
        return true;
    }

    @Override // p000X.InterfaceC22233AiB
    public Integer Av2() {
        return this instanceof C140546hp ? ((C140546hp) this).A00 : this instanceof C140536ho ? ((C140536ho) this).A01 : this.A00;
    }

    @Override // p000X.InterfaceC22233AiB
    public EnumC78663l7 Avx() {
        return null;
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
        C5W0 c5w0 = ((AbstractC187088rA) ((C131016Ek) interfaceC21908AcS).A00).A05;
        String str = c5w0.A08;
        String str2 = c5w0.A0A;
        if (str != null && !AbstractC18130li.A0Q(str)) {
            return str;
        }
        if (str2 != null && !AbstractC18130li.A0Q(str2)) {
            return str2;
        }
        String str3 = c5w0.A07;
        C24750yX.A0C(str3);
        return str3;
    }

    @Override // p000X.InterfaceC22233AiB
    public boolean BVO(InterfaceC21908AcS interfaceC21908AcS) {
        C24750yX.A0G(interfaceC21908AcS, 0);
        C131016Ek c131016Ek = (C131016Ek) interfaceC21908AcS;
        InterfaceC164647mX interfaceC164647mX = c131016Ek.A00;
        if (((AbstractC187088rA) interfaceC164647mX).A0F || (interfaceC164647mX instanceof C113935Wc)) {
            return false;
        }
        C6ER c6er = c131016Ek.A01.A02;
        return (c6er == C6ER.A02 || c6er == C6ER.A05) && !AbstractC18130li.A0Q(BEd(interfaceC21908AcS));
    }

    @Override // p000X.InterfaceC22233AiB
    public /* synthetic */ void C7B() {
    }

    public C140526hn() {
    }
}
