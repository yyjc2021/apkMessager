package p000X;

import com.facebook.orca.R$dimen.C01882;
import kotlin.Deprecated;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.1zD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class EnumC45451zD {
    public static final EnumC45451zD[] A00;
    public static final /* synthetic */ EnumEntries A01;
    public static final /* synthetic */ EnumC45451zD[] A02;
    public static final EnumC45451zD A03;
    public static final EnumC45451zD A04;
    public static final EnumC45451zD A05;
    public static final EnumC45451zD A06;
    public static final EnumC45451zD A07;
    public static final EnumC45451zD A08;

    @Deprecated(message = "")
    public static final EnumC45451zD A09;
    public final int sizeRes;

    static {
        EnumC45451zD enumC45451zD = new EnumC45451zD("XXLARGE", 0, C01882._name_removed__res_0x7f190020);
        A08 = enumC45451zD;
        EnumC45451zD enumC45451zD2 = new EnumC45451zD("XLARGE", 1, C01882._name_removed__res_0x7f190014);
        A06 = enumC45451zD2;
        EnumC45451zD enumC45451zD3 = new EnumC45451zD("LARGE", 2, C01882._name_removed__res_0x7f19000e);
        A03 = enumC45451zD3;
        EnumC45451zD enumC45451zD4 = new EnumC45451zD("MEDIUM", 3, C01882._name_removed__res_0x7f19001b);
        A04 = enumC45451zD4;
        EnumC45451zD enumC45451zD5 = new EnumC45451zD("SMALL", 4, 2132344837);
        A05 = enumC45451zD5;
        EnumC45451zD enumC45451zD6 = new EnumC45451zD("XSMALL", 5, 2132344832);
        A07 = enumC45451zD6;
        EnumC45451zD enumC45451zD7 = new EnumC45451zD("XXSMALL", 6, C01882._name_removed__res_0x7f190008);
        A09 = enumC45451zD7;
        EnumC45451zD[] enumC45451zDArr = {enumC45451zD, enumC45451zD2, enumC45451zD3, enumC45451zD4, enumC45451zD5, enumC45451zD6, enumC45451zD7};
        A02 = enumC45451zDArr;
        C268916y c268916yA00 = AbstractC269016z.A00(enumC45451zDArr);
        A01 = c268916yA00;
        A00 = (EnumC45451zD[]) c268916yA00.toArray(new EnumC45451zD[0]);
    }

    public EnumC45451zD(String str, int i, int i2) {
        this.sizeRes = i2;
    }

    public static EnumC45451zD valueOf(String str) {
        return (EnumC45451zD) Enum.valueOf(EnumC45451zD.class, str);
    }

    public static EnumC45451zD[] values() {
        return (EnumC45451zD[]) A02.clone();
    }

    public final int A00() {
        Integer num;
        AbstractC45461zE abstractC45461zE = AbstractC45461zE.$redex_init_class;
        int iOrdinal = ordinal();
        if (iOrdinal == 6) {
            return 2;
        }
        AbstractC45471zF abstractC45471zF = AbstractC45471zF.$redex_init_class;
        switch (iOrdinal) {
            case 0:
                num = C0RG.A0j;
                break;
            case 1:
                num = C0RG.A0N;
                break;
            case 2:
                num = C0RG.A00;
                break;
            case 3:
                num = C0RG.A01;
                break;
            case 4:
                num = C0RG.A0C;
                break;
            case 5:
                num = C0RG.A0Y;
                break;
            default:
                throw C18N.A16();
        }
        C24750yX.A0G(num, 0);
        Integer numA00 = C41041qo.A00();
        C24750yX.A0G(numA00, 0);
        return (int) C41051qp.A00(numA00).DBY(num);
    }
}
