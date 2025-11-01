package p000X;

import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import dalvik.annotation.optimization.NeverInline;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.2i8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class EnumC57652i8 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC57652i8[] A01;
    public static final EnumC57652i8 A02;
    public static final EnumC57652i8 A03;
    public static final EnumC57652i8 A04;
    public static final EnumC57652i8 A05;
    public static final EnumC57652i8 A06;
    public static final EnumC57652i8 A07;

    static {
        EnumC57652i8 enumC57652i8 = new EnumC57652i8("DEGRADED", 0);
        A02 = enumC57652i8;
        EnumC57652i8 enumC57652i82 = new EnumC57652i8("POOR", 1);
        A06 = enumC57652i82;
        EnumC57652i8 enumC57652i83 = new EnumC57652i8("MODERATE", 2);
        A05 = enumC57652i83;
        EnumC57652i8 enumC57652i84 = new EnumC57652i8("GOOD", 3);
        A04 = enumC57652i84;
        EnumC57652i8 enumC57652i85 = new EnumC57652i8("EXCELLENT", 4);
        A03 = enumC57652i85;
        EnumC57652i8 enumC57652i86 = new EnumC57652i8(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, 5);
        A07 = enumC57652i86;
        EnumC57652i8[] enumC57652i8Arr = {enumC57652i8, enumC57652i82, enumC57652i83, enumC57652i84, enumC57652i85, enumC57652i86};
        A01 = enumC57652i8Arr;
        A00 = AbstractC269016z.A00(enumC57652i8Arr);
    }

    public EnumC57652i8(String str, int i) {
    }

    @NeverInline
    public static EnumC57652i8 valueOf(String str) {
        return (EnumC57652i8) Enum.valueOf(EnumC57652i8.class, str);
    }

    public static EnumC57652i8[] values() {
        return (EnumC57652i8[]) A01.clone();
    }
}
