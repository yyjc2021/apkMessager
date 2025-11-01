package p000X;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.8kA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class EnumC183418kA {
    public static final Map A00;
    public static final /* synthetic */ EnumEntries A01;
    public static final /* synthetic */ EnumC183418kA[] A02;
    public static final EnumC183418kA A03;
    public static final EnumC183418kA A04;
    public static final EnumC183418kA A05;

    /* renamed from: id */
    public final long f395id;

    static {
        EnumC183418kA enumC183418kA = new EnumC183418kA("CSAM_SHARER", 0, 1L);
        A03 = enumC183418kA;
        EnumC183418kA enumC183418kA2 = new EnumC183418kA("NCII_STRIKES", 1, 2L);
        A05 = enumC183418kA2;
        EnumC183418kA enumC183418kA3 = new EnumC183418kA("MACSA_SCORE", 2, 3L);
        A04 = enumC183418kA3;
        EnumC183418kA[] enumC183418kAArr = {enumC183418kA, enumC183418kA2, enumC183418kA3};
        A02 = enumC183418kAArr;
        A01 = AbstractC269016z.A00(enumC183418kAArr);
        EnumC183418kA[] enumC183418kAArrValues = values();
        int iA00 = C03S.A00(enumC183418kAArrValues.length);
        LinkedHashMap linkedHashMap = new LinkedHashMap(iA00 < 16 ? 16 : iA00);
        for (EnumC183418kA enumC183418kA4 : enumC183418kAArrValues) {
            linkedHashMap.put(Long.valueOf(enumC183418kA4.f395id), enumC183418kA4);
        }
        A00 = linkedHashMap;
    }

    public EnumC183418kA(String str, int i, long j) {
        this.f395id = j;
    }

    public static EnumC183418kA valueOf(String str) {
        return (EnumC183418kA) Enum.valueOf(EnumC183418kA.class, str);
    }

    public static EnumC183418kA[] values() {
        return (EnumC183418kA[]) A02.clone();
    }
}
