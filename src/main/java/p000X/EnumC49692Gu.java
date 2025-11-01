package p000X;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.2Gu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class EnumC49692Gu {
    public static final Map A00;
    public static final /* synthetic */ EnumEntries A01;
    public static final /* synthetic */ EnumC49692Gu[] A02;
    public static final EnumC49692Gu A03;
    public static final EnumC49692Gu A04;
    public static final EnumC49692Gu A05;
    public static final EnumC49692Gu A06;
    public final int asInt;

    static {
        EnumC49692Gu enumC49692Gu = new EnumC49692Gu("AUTO", 0, 0);
        A03 = enumC49692Gu;
        EnumC49692Gu enumC49692Gu2 = new EnumC49692Gu("YES", 1, 1);
        A06 = enumC49692Gu2;
        EnumC49692Gu enumC49692Gu3 = new EnumC49692Gu("NO", 2, 2);
        A04 = enumC49692Gu3;
        EnumC49692Gu enumC49692Gu4 = new EnumC49692Gu("NO_HIDE_DESCENDANTS", 3, 4);
        A05 = enumC49692Gu4;
        EnumC49692Gu[] enumC49692GuArr = {enumC49692Gu, enumC49692Gu2, enumC49692Gu3, enumC49692Gu4};
        A02 = enumC49692GuArr;
        A01 = AbstractC269016z.A00(enumC49692GuArr);
        EnumC49692Gu[] enumC49692GuArrValues = values();
        int iA00 = C03S.A00(enumC49692GuArrValues.length);
        LinkedHashMap linkedHashMap = new LinkedHashMap(iA00 < 16 ? 16 : iA00);
        for (EnumC49692Gu enumC49692Gu5 : enumC49692GuArrValues) {
            linkedHashMap.put(Integer.valueOf(enumC49692Gu5.asInt), enumC49692Gu5);
        }
        A00 = linkedHashMap;
    }

    public EnumC49692Gu(String str, int i, int i2) {
        this.asInt = i2;
    }

    public static EnumC49692Gu valueOf(String str) {
        return (EnumC49692Gu) Enum.valueOf(EnumC49692Gu.class, str);
    }

    public static EnumC49692Gu[] values() {
        return (EnumC49692Gu[]) A02.clone();
    }
}
