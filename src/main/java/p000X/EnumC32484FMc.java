package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.FMc, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class EnumC32484FMc {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC32484FMc[] A01;
    public static final EnumC32484FMc A02;
    public static final EnumC32484FMc A03;
    public final String stringValue;

    static {
        EnumC32484FMc enumC32484FMc = new EnumC32484FMc("SINGLE", 0, "SINGLE");
        A03 = enumC32484FMc;
        EnumC32484FMc enumC32484FMc2 = new EnumC32484FMc("AGGREGATE", 1, "AGGREGATE");
        A02 = enumC32484FMc2;
        EnumC32484FMc[] enumC32484FMcArr = {enumC32484FMc, enumC32484FMc2};
        A01 = enumC32484FMcArr;
        A00 = AbstractC269016z.A00(enumC32484FMcArr);
    }

    public EnumC32484FMc(String str, int i, String str2) {
        this.stringValue = str2;
    }

    public static EnumC32484FMc valueOf(String str) {
        return (EnumC32484FMc) Enum.valueOf(EnumC32484FMc.class, str);
    }

    public static EnumC32484FMc[] values() {
        return (EnumC32484FMc[]) A01.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.stringValue;
    }
}
