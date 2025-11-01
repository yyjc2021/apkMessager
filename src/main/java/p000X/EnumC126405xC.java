package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.5xC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class EnumC126405xC {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC126405xC[] A01;
    public static final EnumC126405xC A02;
    public static final EnumC126405xC A03;
    public static final EnumC126405xC A04;
    public static final EnumC126405xC A05;
    public static final EnumC126405xC A06;
    public static final EnumC126405xC A07;
    public static final EnumC126405xC A08;
    public static final EnumC126405xC A09;
    public static final EnumC126405xC A0A;
    public final String value;

    static {
        EnumC126405xC enumC126405xC = new EnumC126405xC("SUPPRESSED", 0, "suppressed");
        A0A = enumC126405xC;
        EnumC126405xC enumC126405xC2 = new EnumC126405xC("PUSHED", 1, "pushed");
        A09 = enumC126405xC2;
        EnumC126405xC enumC126405xC3 = new EnumC126405xC("PROCESSED", 2, "processed");
        A08 = enumC126405xC3;
        EnumC126405xC enumC126405xC4 = new EnumC126405xC("LOGGED", 3, "logged");
        A06 = enumC126405xC4;
        EnumC126405xC enumC126405xC5 = new EnumC126405xC("ASYNC", 4, "async");
        A02 = enumC126405xC5;
        EnumC126405xC enumC126405xC6 = new EnumC126405xC("DISABLED", 5, "disabled");
        A03 = enumC126405xC6;
        EnumC126405xC enumC126405xC7 = new EnumC126405xC("INVALID_PAYLOAD", 6, "invalid_payload");
        A05 = enumC126405xC7;
        EnumC126405xC enumC126405xC8 = new EnumC126405xC("FAILED", 7, "failed");
        A04 = enumC126405xC8;
        EnumC126405xC enumC126405xC9 = new EnumC126405xC("NOT_HANDLED_FOR_APP", 8, "not_handled_for_app");
        A07 = enumC126405xC9;
        EnumC126405xC[] enumC126405xCArr = {enumC126405xC, enumC126405xC2, enumC126405xC3, enumC126405xC4, enumC126405xC5, enumC126405xC6, enumC126405xC7, enumC126405xC8, enumC126405xC9};
        A01 = enumC126405xCArr;
        A00 = AbstractC269016z.A00(enumC126405xCArr);
    }

    public EnumC126405xC(String str, int i, String str2) {
        this.value = str2;
    }

    public static EnumC126405xC valueOf(String str) {
        return (EnumC126405xC) Enum.valueOf(EnumC126405xC.class, str);
    }

    public static EnumC126405xC[] values() {
        return (EnumC126405xC[]) A01.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.value;
    }
}
