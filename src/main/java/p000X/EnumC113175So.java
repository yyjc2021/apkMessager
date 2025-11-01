package p000X;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.5So, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class EnumC113175So {
    public static final Map A00;
    public static final /* synthetic */ EnumEntries A01;
    public static final /* synthetic */ EnumC113175So[] A02;
    public static final EnumC113175So A03;
    public static final EnumC113175So A04;
    public final int value;

    static {
        EnumC113175So enumC113175So = new EnumC113175So("NOT_HIDDEN", 0, 0);
        A03 = enumC113175So;
        EnumC113175So enumC113175So2 = new EnumC113175So("POST_SEND_FRICTION", 1, 1);
        A04 = enumC113175So2;
        EnumC113175So[] enumC113175SoArr = {enumC113175So, enumC113175So2};
        A02 = enumC113175SoArr;
        A01 = AbstractC269016z.A00(enumC113175SoArr);
        EnumC113175So[] enumC113175SoArrValues = values();
        int iA00 = C03S.A00(enumC113175SoArrValues.length);
        LinkedHashMap linkedHashMap = new LinkedHashMap(iA00 < 16 ? 16 : iA00);
        for (EnumC113175So enumC113175So3 : enumC113175SoArrValues) {
            linkedHashMap.put(Integer.valueOf(enumC113175So3.value), enumC113175So3);
        }
        A00 = linkedHashMap;
    }

    public EnumC113175So(String str, int i, int i2) {
        this.value = i2;
    }

    public static EnumC113175So valueOf(String str) {
        return (EnumC113175So) Enum.valueOf(EnumC113175So.class, str);
    }

    public static EnumC113175So[] values() {
        return (EnumC113175So[]) A02.clone();
    }
}
