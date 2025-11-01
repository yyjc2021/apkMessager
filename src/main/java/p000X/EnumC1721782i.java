package p000X;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.82i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class EnumC1721782i {
    public static final Map A00;
    public static final /* synthetic */ EnumEntries A01;
    public static final /* synthetic */ EnumC1721782i[] A02;
    public static final EnumC1721782i A03;
    public static final EnumC1721782i A04;
    public static final EnumC1721782i A05;
    public static final EnumC1721782i A06;
    public final int warningStyle;

    static {
        EnumC1721782i enumC1721782i = new EnumC1721782i("COMPOSER_BLOCK_FOLLOWED_BY_STRAP", 0, 3);
        A05 = enumC1721782i;
        EnumC1721782i enumC1721782i2 = new EnumC1721782i("COMPOSER_BLOCK", 1, 1);
        A04 = enumC1721782i2;
        EnumC1721782i enumC1721782i3 = new EnumC1721782i("BANNER", 2, 0);
        A03 = enumC1721782i3;
        EnumC1721782i enumC1721782i4 = new EnumC1721782i("INVALID", 3, -1);
        A06 = enumC1721782i4;
        EnumC1721782i[] enumC1721782iArr = {enumC1721782i, enumC1721782i2, enumC1721782i3, enumC1721782i4};
        A02 = enumC1721782iArr;
        A01 = AbstractC269016z.A00(enumC1721782iArr);
        EnumC1721782i[] enumC1721782iArrValues = values();
        int iA00 = C03S.A00(enumC1721782iArrValues.length);
        LinkedHashMap linkedHashMap = new LinkedHashMap(iA00 < 16 ? 16 : iA00);
        for (EnumC1721782i enumC1721782i5 : enumC1721782iArrValues) {
            linkedHashMap.put(Integer.valueOf(enumC1721782i5.warningStyle), enumC1721782i5);
        }
        A00 = C0NO.A0I(linkedHashMap, C1721882j.A00);
    }

    public EnumC1721782i(String str, int i, int i2) {
        this.warningStyle = i2;
    }

    public static EnumC1721782i valueOf(String str) {
        return (EnumC1721782i) Enum.valueOf(EnumC1721782i.class, str);
    }

    public static EnumC1721782i[] values() {
        return (EnumC1721782i[]) A02.clone();
    }
}
