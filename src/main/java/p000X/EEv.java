package p000X;

/* loaded from: classes7.dex */
public final class EEv {
    public final InterfaceC36423HSd A00;
    public final EnumC32535FOl A01;
    public final G3Q A02;
    public final C30246EEu A03;
    public final Integer A04;
    public static final InterfaceC36382HQh A07 = new C30243EEq(0);
    public static final InterfaceC36382HQh A06 = new C30243EEq(1);
    public static final InterfaceC36382HQh A05 = new C30243EEq(2);

    public EEv(InterfaceC36423HSd interfaceC36423HSd, EnumC32535FOl enumC32535FOl, G3Q g3q, C30246EEu c30246EEu, Integer num) {
        this.A00 = interfaceC36423HSd;
        this.A03 = c30246EEu;
        this.A04 = num;
        this.A02 = g3q;
        this.A01 = enumC32535FOl;
    }

    public static EEv A00(InterfaceC36423HSd interfaceC36423HSd, EnumC32535FOl enumC32535FOl, C30246EEu c30246EEu) {
        return new EEv(interfaceC36423HSd, enumC32535FOl, null, c30246EEu, null);
    }

    public static EEv A01(InterfaceC36423HSd interfaceC36423HSd, C30246EEu c30246EEu) {
        return new EEv(interfaceC36423HSd, null, null, c30246EEu, null);
    }

    public Object A02(InterfaceC36381HQg interfaceC36381HQg, Object obj) {
        C30246EEu c30246EEu = this.A03;
        if (c30246EEu != null) {
            return interfaceC36381HQg.DKu(c30246EEu, obj);
        }
        Integer num = this.A04;
        if (num != null) {
            return interfaceC36381HQg.DL4(num);
        }
        G3Q g3q = this.A02;
        if (g3q != null) {
            return interfaceC36381HQg.DKo(g3q, obj);
        }
        if (this.A01 != null) {
            return interfaceC36381HQg.DL8();
        }
        throw ECG.A0l();
    }

    public Object A03(InterfaceC36382HQh interfaceC36382HQh) {
        C30246EEu c30246EEu = this.A03;
        if (c30246EEu != null) {
            return interfaceC36382HQh.DKt(c30246EEu);
        }
        Integer num = this.A04;
        if (num != null) {
            return interfaceC36382HQh.DL3(num);
        }
        G3Q g3q = this.A02;
        if (g3q != null) {
            return interfaceC36382HQh.DKn(g3q);
        }
        if (this.A01 != null) {
            return interfaceC36382HQh.DL5();
        }
        throw ECG.A0l();
    }
}
