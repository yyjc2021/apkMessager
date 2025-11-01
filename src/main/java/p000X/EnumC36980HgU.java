package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.HgU, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC36980HgU {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC36980HgU[] A01;
    public static final EnumC36980HgU A02;
    public static final EnumC36980HgU A03;
    public static final EnumC36980HgU A04;
    public final String value;

    static {
        EnumC36980HgU enumC36980HgU = new EnumC36980HgU("DEFAULT", 0, "default");
        A02 = enumC36980HgU;
        EnumC36980HgU enumC36980HgU2 = new EnumC36980HgU("FADE", 1, "fade");
        A03 = enumC36980HgU2;
        EnumC36980HgU enumC36980HgU3 = new EnumC36980HgU("NONE", 2, "none");
        A04 = enumC36980HgU3;
        EnumC36980HgU[] enumC36980HgUArr = {enumC36980HgU, enumC36980HgU2, enumC36980HgU3};
        A01 = enumC36980HgUArr;
        A00 = AbstractC269016z.A00(enumC36980HgUArr);
    }

    public EnumC36980HgU(String str, int i, String str2) {
        this.value = str2;
    }

    public static EnumC36980HgU valueOf(String str) {
        return (EnumC36980HgU) Enum.valueOf(EnumC36980HgU.class, str);
    }

    public static EnumC36980HgU[] values() {
        return (EnumC36980HgU[]) A01.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.value;
    }
}
