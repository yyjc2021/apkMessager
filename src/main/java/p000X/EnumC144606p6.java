package p000X;

import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.6p6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class EnumC144606p6 {
    public static final Map A00;
    public static final /* synthetic */ EnumEntries A01;
    public static final /* synthetic */ EnumC144606p6[] A02;
    public static final EnumC144606p6 A03;
    public static final EnumC144606p6 A04;
    public static final EnumC144606p6 A05;
    public static final EnumC144606p6 A06;
    public final int value;

    static {
        EnumC144606p6 enumC144606p6 = new EnumC144606p6(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, 0, -1);
        A06 = enumC144606p6;
        EnumC144606p6 enumC144606p62 = new EnumC144606p6("OFF", 1, 0);
        A03 = enumC144606p62;
        EnumC144606p6 enumC144606p63 = new EnumC144606p6("ON", 2, 1);
        A04 = enumC144606p63;
        EnumC144606p6 enumC144606p64 = new EnumC144606p6("SYSTEM", 3, 2);
        A05 = enumC144606p64;
        EnumC144606p6[] enumC144606p6Arr = {enumC144606p6, enumC144606p62, enumC144606p63, enumC144606p64};
        A02 = enumC144606p6Arr;
        A01 = AbstractC269016z.A00(enumC144606p6Arr);
        EnumC144606p6[] enumC144606p6ArrValues = values();
        int iA00 = C03S.A00(enumC144606p6ArrValues.length);
        LinkedHashMap linkedHashMap = new LinkedHashMap(iA00 < 16 ? 16 : iA00);
        for (EnumC144606p6 enumC144606p65 : enumC144606p6ArrValues) {
            linkedHashMap.put(Integer.valueOf(enumC144606p65.value), enumC144606p65);
        }
        A00 = linkedHashMap;
    }

    public EnumC144606p6(String str, int i, int i2) {
        this.value = i2;
    }

    public static EnumC144606p6 valueOf(String str) {
        return (EnumC144606p6) Enum.valueOf(EnumC144606p6.class, str);
    }

    public static EnumC144606p6[] values() {
        return (EnumC144606p6[]) A02.clone();
    }
}
