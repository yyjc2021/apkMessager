package p000X;

import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Iut, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39786Iut {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39786Iut[] A01;
    public static final EnumC39786Iut A02;
    public static final EnumC39786Iut A03;
    public static final EnumC39786Iut A04;

    static {
        EnumC39786Iut enumC39786Iut = new EnumC39786Iut(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, 0);
        A04 = enumC39786Iut;
        EnumC39786Iut enumC39786Iut2 = new EnumC39786Iut("ENABLED", 1);
        A03 = enumC39786Iut2;
        EnumC39786Iut enumC39786Iut3 = new EnumC39786Iut("DISABLED", 2);
        A02 = enumC39786Iut3;
        EnumC39786Iut[] enumC39786IutArr = {enumC39786Iut, enumC39786Iut2, enumC39786Iut3};
        A01 = enumC39786IutArr;
        A00 = AbstractC269016z.A00(enumC39786IutArr);
    }

    public EnumC39786Iut(String str, int i) {
    }

    public static EnumC39786Iut valueOf(String str) {
        return (EnumC39786Iut) Enum.valueOf(EnumC39786Iut.class, str);
    }

    public static EnumC39786Iut[] values() {
        return (EnumC39786Iut[]) A01.clone();
    }
}
