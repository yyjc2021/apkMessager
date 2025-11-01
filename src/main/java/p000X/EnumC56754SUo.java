package p000X;

import kotlin.enums.EnumEntries;

/* renamed from: X.SUo */
/* loaded from: classes11.dex */
public final class EnumC56754SUo extends Enum {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC56754SUo[] A01;
    public static final EnumC56754SUo A02;
    public static final EnumC56754SUo A03;
    public static final EnumC56754SUo A04;
    public static final EnumC56754SUo A05;
    public static final EnumC56754SUo A06;
    public static final EnumC56754SUo A07;
    public static final EnumC56754SUo A08;
    public static final EnumC56754SUo A09;
    public static final EnumC56754SUo A0A;
    public static final EnumC56754SUo A0B;
    public static final EnumC56754SUo A0C;
    public static final EnumC56754SUo A0D;
    public static final EnumC56754SUo A0E;
    public static final EnumC56754SUo A0F;

    static {
        EnumC56754SUo enumC56754SUo = new EnumC56754SUo("SmallPrimaryFilled", 0);
        A07 = enumC56754SUo;
        EnumC56754SUo enumC56754SUo2 = new EnumC56754SUo("SmallPrimaryFilledDestructive", 1);
        A08 = enumC56754SUo2;
        EnumC56754SUo enumC56754SUo3 = new EnumC56754SUo("SmallPrimaryFlat", 2);
        A09 = enumC56754SUo3;
        EnumC56754SUo enumC56754SUo4 = new EnumC56754SUo("SmallPrimaryCard", 3);
        A06 = enumC56754SUo4;
        EnumC56754SUo enumC56754SUo5 = new EnumC56754SUo("SmallSecondaryFilled", 4);
        A0A = enumC56754SUo5;
        EnumC56754SUo enumC56754SUo6 = new EnumC56754SUo("SmallSecondaryFilledDestructive", 5);
        A0B = enumC56754SUo6;
        EnumC56754SUo enumC56754SUo7 = new EnumC56754SUo("SmallSecondaryFlat", 6);
        A0C = enumC56754SUo7;
        EnumC56754SUo enumC56754SUo8 = new EnumC56754SUo("SmallTertiaryFilled", 7);
        A0D = enumC56754SUo8;
        EnumC56754SUo enumC56754SUo9 = new EnumC56754SUo("SmallTertiaryFilledDestructive", 8);
        A0E = enumC56754SUo9;
        EnumC56754SUo enumC56754SUo10 = new EnumC56754SUo("SmallTertiaryFlat", 9);
        A0F = enumC56754SUo10;
        EnumC56754SUo enumC56754SUo11 = new EnumC56754SUo("LargePrimaryFilled", 10);
        A02 = enumC56754SUo11;
        EnumC56754SUo enumC56754SUo12 = new EnumC56754SUo("LargePrimaryFilledDestructive", 11);
        A03 = enumC56754SUo12;
        EnumC56754SUo enumC56754SUo13 = new EnumC56754SUo("LargePrimaryFlat", 12);
        A04 = enumC56754SUo13;
        EnumC56754SUo enumC56754SUo14 = new EnumC56754SUo("LargeSecondaryFilled", 13);
        A05 = enumC56754SUo14;
        EnumC56754SUo[] enumC56754SUoArr = {enumC56754SUo, enumC56754SUo2, enumC56754SUo3, enumC56754SUo4, enumC56754SUo5, enumC56754SUo6, enumC56754SUo7, enumC56754SUo8, enumC56754SUo9, enumC56754SUo10, enumC56754SUo11, enumC56754SUo12, enumC56754SUo13, enumC56754SUo14, new EnumC56754SUo("LargeSecondaryFilledDestructive", 14)};
        A01 = enumC56754SUoArr;
        A00 = AbstractC269016z.A00(enumC56754SUoArr);
    }

    public EnumC56754SUo(String str, int i) {
        super(str, i);
    }

    public static EnumC56754SUo valueOf(String str) {
        return (EnumC56754SUo) Enum.valueOf(EnumC56754SUo.class, str);
    }

    public static EnumC56754SUo[] values() {
        return (EnumC56754SUo[]) A01.clone();
    }

    public final long A00(InterfaceC10960Sg interfaceC10960Sg, boolean z) {
        C11000Sk c11000Sk;
        long j;
        if (z) {
            interfaceC10960Sg.DCf(-2133894547);
            c11000Sk = (C11000Sk) interfaceC10960Sg;
            C11000Sk.A0p(c11000Sk, false);
            switch (ordinal()) {
                case 0:
                case 1:
                case 10:
                case 11:
                    j = TUZ.A01(interfaceC10960Sg, c11000Sk, 1039549114).A0e;
                    break;
                case 2:
                case 6:
                case 9:
                case 12:
                    j = TUZ.A01(interfaceC10960Sg, c11000Sk, 1039553309).A0J;
                    break;
                case 3:
                case 4:
                case 7:
                case 13:
                    j = TUZ.A01(interfaceC10960Sg, c11000Sk, 1039557856).A0O;
                    break;
                case 5:
                case 8:
                case 14:
                    j = TUZ.A01(interfaceC10960Sg, c11000Sk, 1039562718).A0E;
                    break;
                default:
                    interfaceC10960Sg.DCf(1039544405);
                    C11000Sk.A0p(c11000Sk, false);
                    throw C18N.A16();
            }
        } else {
            interfaceC10960Sg.DCf(-2133945480);
            c11000Sk = (C11000Sk) interfaceC10960Sg;
            j = TUZ.A02(c11000Sk, AbstractC57789SvB.A00).A0C;
        }
        C11000Sk.A0p(c11000Sk, false);
        return j;
    }
}
