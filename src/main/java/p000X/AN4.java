package p000X;

import android.content.Context;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import java.util.List;

/* loaded from: classes5.dex */
public final class AN4 implements InterfaceC22152Agc {
    public final AnonymousClass709 A00;
    public final InterfaceC22051Aen A01;
    public final InterfaceC22290AjA A02;
    public final C167857tH A03;
    public final C0K4 A04;
    public final boolean A05;
    public final boolean A06;

    public /* synthetic */ AN4(InterfaceC22290AjA interfaceC22290AjA, boolean z, boolean z2) {
        C169277vg c169277vg = new C169277vg();
        C24750yX.A0G(interfaceC22290AjA, 2);
        this.A06 = z;
        this.A02 = interfaceC22290AjA;
        this.A01 = c169277vg;
        this.A05 = z2;
        this.A04 = AnonymousClass016.A00(C0RG.A01, AZS.A00);
        this.A00 = AnonymousClass709.A0Q;
        this.A03 = new C167857tH();
    }

    @Override // p000X.InterfaceC22152Agc
    public /* bridge */ /* synthetic */ InterfaceC21903AcN B9o() {
        return this.A00;
    }

    @Override // p000X.InterfaceC22152Agc
    public C1GB Cq3(C44101wk c44101wk, C6BA c6ba, InterfaceC21908AcS interfaceC21908AcS, List list, int i) {
        C186288pk c186288pk;
        CharSequence charSequenceA0u;
        int i2;
        C24750yX.A0G(c44101wk, 0);
        AbstractC165637oT.A1P(c6ba, interfaceC21908AcS, list);
        if (this.A03.BZY(interfaceC21908AcS, i)) {
            C131016Ek c131016Ek = (C131016Ek) interfaceC21908AcS;
            AbstractC187088rA abstractC187088rA = (AbstractC187088rA) c131016Ek.A00;
            C131036Em c131036Em = (C131036Em) abstractC187088rA.B09(C5WK.A00);
            if (c131036Em != null && (c186288pk = (C186288pk) abstractC187088rA.B09(C1298569k.A00)) != null && (charSequenceA0u = (CharSequence) c186288pk.A00) != null && charSequenceA0u.length() > 0) {
                Capabilities capabilities = c131016Ek.A01.A00;
                boolean zA00 = capabilities.A00(59);
                if (zA00 && !this.A06) {
                    EnumC113145Sj enumC113145Sj = c131036Em.A01;
                    AbstractC57697StX abstractC57697StX = AbstractC57697StX.$redex_init_class;
                    int iOrdinal = enumC113145Sj.ordinal();
                    if (iOrdinal == 9) {
                        i2 = 2132032843;
                    } else if (iOrdinal == 10) {
                        i2 = 2132032840;
                    } else if (iOrdinal == 12) {
                        i2 = 2132032841;
                    } else if (iOrdinal == 11) {
                        i2 = 2132032842;
                    }
                    charSequenceA0u = AbstractC165617oR.A0u(c44101wk, charSequenceA0u, i2);
                }
                C113905Vz c113905Vz = new C113905Vz();
                c113905Vz.A02 = charSequenceA0u;
                c113905Vz.A03(abstractC187088rA.A08);
                c113905Vz.A0A = abstractC187088rA.A0A;
                c113905Vz.A02(abstractC187088rA.A05);
                c113905Vz.A0G = abstractC187088rA.A0F;
                ((AbstractC187598s8) c113905Vz).A02 = abstractC187088rA.A02;
                ((AbstractC187598s8) c113905Vz).A01 = abstractC187088rA.A01;
                c113905Vz.A07 = abstractC187088rA.A07;
                C2ZY c2zy = abstractC187088rA.A04;
                C24750yX.A0G(c2zy, 0);
                c113905Vz.A04 = c2zy;
                C5W1 c5w1 = abstractC187088rA.A03;
                C24750yX.A0G(c5w1, 0);
                ((AbstractC187598s8) c113905Vz).A03 = c5w1;
                c113905Vz.A04(abstractC187088rA.A0C);
                ((AbstractC187598s8) c113905Vz).A00 = abstractC187088rA.A00;
                c113905Vz.A09 = abstractC187088rA.A09;
                C5W2 c5w2 = new C5W2(c113905Vz);
                Context context = c44101wk.A0C;
                return C169337vm.A00(AbstractC165637oT.A0G(context), c44101wk, c6ba, null, capabilities, c5w2, (C169337vm) this.A04.getValue(), null, AnonymousClass277.VERTICAL, null, null, Integer.valueOf(this.A01.AzN(abstractC187088rA)), 2132344837, null, c5w2.A08, Integer.MAX_VALUE, (zA00 && this.A06) ? AbstractC204029mN.A00(c44101wk).CsH(C0RG.A0l) : this.A02.BIY(context, c5w2), false, this.A05, false, false, false, false, false, false, false);
            }
        }
        return null;
    }
}
