package p000X;

import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.IvH, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39810IvH {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39810IvH[] A01;
    public static final EnumC39810IvH A02;
    public static final EnumC39810IvH A03;
    public static final EnumC39810IvH A04;
    public static final EnumC39810IvH A05;

    static {
        EnumC39810IvH enumC39810IvH = new EnumC39810IvH("CACHE", 0);
        A02 = enumC39810IvH;
        EnumC39810IvH enumC39810IvH2 = new EnumC39810IvH("NETWORK", 1);
        A04 = enumC39810IvH2;
        EnumC39810IvH enumC39810IvH3 = new EnumC39810IvH("INVALID", 2);
        A03 = enumC39810IvH3;
        EnumC39810IvH enumC39810IvH4 = new EnumC39810IvH(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, 3);
        A05 = enumC39810IvH4;
        EnumC39810IvH[] enumC39810IvHArr = {enumC39810IvH, enumC39810IvH2, enumC39810IvH3, enumC39810IvH4};
        A01 = enumC39810IvHArr;
        A00 = AbstractC269016z.A00(enumC39810IvHArr);
    }

    public EnumC39810IvH(String str, int i) {
    }

    public static EnumC39810IvH valueOf(String str) {
        return (EnumC39810IvH) Enum.valueOf(EnumC39810IvH.class, str);
    }

    public static EnumC39810IvH[] values() {
        return (EnumC39810IvH[]) A01.clone();
    }
}
