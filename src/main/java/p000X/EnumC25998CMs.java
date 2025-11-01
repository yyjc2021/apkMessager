package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.CMs, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class EnumC25998CMs {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC25998CMs[] A01;
    public static final EnumC25998CMs A02;
    public static final EnumC25998CMs A03;
    public static final EnumC25998CMs A04;

    static {
        EnumC25998CMs enumC25998CMs = new EnumC25998CMs("LAST_7_DAYS", 0);
        A04 = enumC25998CMs;
        EnumC25998CMs enumC25998CMs2 = new EnumC25998CMs("LAST_14_DAYS", 1);
        A02 = enumC25998CMs2;
        EnumC25998CMs enumC25998CMs3 = new EnumC25998CMs("LAST_30_DAYS", 2);
        A03 = enumC25998CMs3;
        EnumC25998CMs[] enumC25998CMsArr = {enumC25998CMs, enumC25998CMs2, enumC25998CMs3, new EnumC25998CMs("LAST_90_DAYS", 3)};
        A01 = enumC25998CMsArr;
        A00 = AbstractC269016z.A00(enumC25998CMsArr);
    }

    public EnumC25998CMs(String str, int i) {
    }

    public static EnumC25998CMs valueOf(String str) {
        return (EnumC25998CMs) Enum.valueOf(EnumC25998CMs.class, str);
    }

    public static EnumC25998CMs[] values() {
        return (EnumC25998CMs[]) A01.clone();
    }

    public final int A00() {
        int iOrdinal = ordinal();
        if (iOrdinal == 0) {
            return 7;
        }
        if (iOrdinal == 1) {
            return 14;
        }
        if (iOrdinal == 2) {
            return 30;
        }
        if (iOrdinal == 3) {
            return 90;
        }
        throw C18N.A16();
    }

    public final int A01() {
        int iOrdinal = ordinal();
        if (iOrdinal == 0) {
            return 2132018368;
        }
        if (iOrdinal == 1) {
            return 2132018366;
        }
        if (iOrdinal == 2) {
            return 2132018367;
        }
        if (iOrdinal == 3) {
            return 2132018369;
        }
        throw C18N.A16();
    }

    public final String A02() {
        int iOrdinal = ordinal();
        if (iOrdinal == 0) {
            return "L7";
        }
        if (iOrdinal == 1) {
            return "L14";
        }
        if (iOrdinal == 2) {
            return "L30";
        }
        if (iOrdinal == 3) {
            return "L90";
        }
        throw C18N.A16();
    }
}
