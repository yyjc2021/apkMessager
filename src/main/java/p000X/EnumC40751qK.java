package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.1qK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class EnumC40751qK {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC40751qK[] A01;
    public static final EnumC40751qK A02;
    public static final EnumC40751qK A03;
    public static final EnumC40751qK A04;

    static {
        EnumC40751qK enumC40751qK = new EnumC40751qK("COMPACT", 0);
        A02 = enumC40751qK;
        EnumC40751qK enumC40751qK2 = new EnumC40751qK("MEDIUM", 1);
        A04 = enumC40751qK2;
        EnumC40751qK enumC40751qK3 = new EnumC40751qK("EXPANDED", 2);
        A03 = enumC40751qK3;
        EnumC40751qK[] enumC40751qKArr = {enumC40751qK, enumC40751qK2, enumC40751qK3};
        A01 = enumC40751qKArr;
        A00 = AbstractC269016z.A00(enumC40751qKArr);
    }

    public EnumC40751qK(String str, int i) {
    }

    public static EnumC40751qK valueOf(String str) {
        return (EnumC40751qK) Enum.valueOf(EnumC40751qK.class, str);
    }

    public static EnumC40751qK[] values() {
        return (EnumC40751qK[]) A01.clone();
    }
}
