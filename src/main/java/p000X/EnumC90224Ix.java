package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.4Ix, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class EnumC90224Ix {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC90224Ix[] A01;
    public static final EnumC90224Ix A02;
    public static final EnumC90224Ix A03;

    static {
        EnumC90224Ix enumC90224Ix = new EnumC90224Ix("NONE", 0);
        A03 = enumC90224Ix;
        EnumC90224Ix enumC90224Ix2 = new EnumC90224Ix("MIRROR_HORIZONTALLY", 1);
        A02 = enumC90224Ix2;
        EnumC90224Ix[] enumC90224IxArr = {enumC90224Ix, enumC90224Ix2};
        A01 = enumC90224IxArr;
        A00 = AbstractC269016z.A00(enumC90224IxArr);
    }

    public EnumC90224Ix(String str, int i) {
    }

    public static EnumC90224Ix valueOf(String str) {
        return (EnumC90224Ix) Enum.valueOf(EnumC90224Ix.class, str);
    }

    public static EnumC90224Ix[] values() {
        return (EnumC90224Ix[]) A01.clone();
    }
}
