package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.FLe, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class EnumC32462FLe {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC32462FLe[] A01;
    public static final EnumC32462FLe A02;
    public static final EnumC32462FLe A03;
    public static final EnumC32462FLe A04;
    public static final EnumC32462FLe A05;
    public static final EnumC32462FLe A06;
    public static final EnumC32462FLe A07;
    public static final EnumC32462FLe A08;
    public static final EnumC32462FLe A09;
    public final String namee;
    public final int priority;

    static {
        EnumC32462FLe enumC32462FLe = new EnumC32462FLe("UNSET", 0, -1, "unset");
        A09 = enumC32462FLe;
        EnumC32462FLe enumC32462FLe2 = new EnumC32462FLe("BUZZ", 1, 0, "buzz");
        A02 = enumC32462FLe2;
        EnumC32462FLe enumC32462FLe3 = new EnumC32462FLe("SILENT", 2, 1, "silent");
        A06 = enumC32462FLe3;
        EnumC32462FLe enumC32462FLe4 = new EnumC32462FLe("SUPPRESS", 3, 2, "supress");
        A07 = enumC32462FLe4;
        EnumC32462FLe enumC32462FLe5 = new EnumC32462FLe("FORCE_BUZZ", 4, 3, "f_buzz");
        A03 = enumC32462FLe5;
        EnumC32462FLe enumC32462FLe6 = new EnumC32462FLe("FORCE_SILENT", 5, 4, "f_silent");
        A04 = enumC32462FLe6;
        EnumC32462FLe enumC32462FLe7 = new EnumC32462FLe("FORCE_SUPPRESS", 6, 5, "f_suppress");
        A05 = enumC32462FLe7;
        EnumC32462FLe enumC32462FLe8 = new EnumC32462FLe("SUPPRESS_SELF_SENT", 7, 6, "suppress_self_sent");
        A08 = enumC32462FLe8;
        EnumC32462FLe[] enumC32462FLeArr = {enumC32462FLe, enumC32462FLe2, enumC32462FLe3, enumC32462FLe4, enumC32462FLe5, enumC32462FLe6, enumC32462FLe7, enumC32462FLe8};
        A01 = enumC32462FLeArr;
        A00 = AbstractC269016z.A00(enumC32462FLeArr);
    }

    public EnumC32462FLe(String str, int i, int i2, String str2) {
        this.priority = i2;
        this.namee = str2;
    }

    public static EnumC32462FLe valueOf(String str) {
        return (EnumC32462FLe) Enum.valueOf(EnumC32462FLe.class, str);
    }

    public static EnumC32462FLe[] values() {
        return (EnumC32462FLe[]) A01.clone();
    }
}
