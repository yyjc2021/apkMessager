package p000X;

/* renamed from: X.Jaj, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC41012Jaj {
    public static final EnumC40022Iym A00(EnumC39791Iuy enumC39791Iuy) {
        int iA0D = AbstractC36436HSr.A0D(enumC39791Iuy, 0);
        if (iA0D == 0) {
            return EnumC40022Iym.A02;
        }
        if (iA0D == 1) {
            return EnumC40022Iym.A04;
        }
        if (iA0D == 2) {
            return EnumC40022Iym.A06;
        }
        if (iA0D == 3) {
            return EnumC40022Iym.A08;
        }
        throw AnonymousClass002.A05(enumC39791Iuy, "Invalid FDSHierarchyLevel Level: ", AnonymousClass001.A0k());
    }

    public static final EnumC40022Iym A01(EnumC39791Iuy enumC39791Iuy, Integer num) {
        String str;
        C24750yX.A0G(num, 1);
        int iOrdinal = enumC39791Iuy.ordinal();
        if (iOrdinal == 0) {
            return EnumC40022Iym.A0E;
        }
        if (iOrdinal == 1) {
            return EnumC40022Iym.A0F;
        }
        if (iOrdinal == 2) {
            int iIntValue = num.intValue();
            return iIntValue != 1 ? iIntValue != 2 ? EnumC40022Iym.A0G : EnumC40022Iym.A0H : EnumC40022Iym.A0I;
        }
        if (iOrdinal == 3) {
            int iIntValue2 = num.intValue();
            return iIntValue2 != 1 ? iIntValue2 != 2 ? EnumC40022Iym.A0J : EnumC40022Iym.A0K : EnumC40022Iym.A0L;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Invalid FDSHierarchyLevel Level: ");
        sbA0k.append(enumC39791Iuy);
        sbA0k.append(" Or FontWeight: ");
        switch (num.intValue()) {
            case 1:
                str = "EMPHASIZED";
                break;
            case 2:
                str = "DEEMPHASIZED";
                break;
            default:
                str = "DEFAULT";
                break;
        }
        throw AnonymousClass001.A0M(str, sbA0k);
    }
}
