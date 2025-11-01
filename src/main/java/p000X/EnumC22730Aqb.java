package p000X;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Aqb, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class EnumC22730Aqb {
    public static final Map A00;
    public static final /* synthetic */ EnumEntries A01;
    public static final /* synthetic */ EnumC22730Aqb[] A02;
    public static final EnumC22730Aqb A03;
    public final int value;

    static {
        EnumC22730Aqb enumC22730Aqb = new EnumC22730Aqb("INCOMPLETE", 0, 1);
        A03 = enumC22730Aqb;
        EnumC22730Aqb[] enumC22730AqbArr = {enumC22730Aqb, new EnumC22730Aqb("COMPLETED", 1, 2)};
        A02 = enumC22730AqbArr;
        A01 = AbstractC269016z.A00(enumC22730AqbArr);
        EnumC22730Aqb[] enumC22730AqbArrValues = values();
        LinkedHashMap linkedHashMapA0s = AbstractC22352AkD.A0s(AbstractC22361AkM.A01(enumC22730AqbArrValues.length));
        for (EnumC22730Aqb enumC22730Aqb2 : enumC22730AqbArrValues) {
            linkedHashMapA0s.put(Integer.valueOf(enumC22730Aqb2.value), enumC22730Aqb2);
        }
        A00 = linkedHashMapA0s;
    }

    public EnumC22730Aqb(String str, int i, int i2) {
        this.value = i2;
    }

    public static EnumC22730Aqb valueOf(String str) {
        return (EnumC22730Aqb) Enum.valueOf(EnumC22730Aqb.class, str);
    }

    public static EnumC22730Aqb[] values() {
        return (EnumC22730Aqb[]) A02.clone();
    }
}
