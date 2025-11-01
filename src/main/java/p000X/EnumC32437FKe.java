package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.FKe, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class EnumC32437FKe {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC32437FKe[] A01;
    public static final EnumC32437FKe A02;
    public static final EnumC32437FKe A03;
    public static final EnumC32437FKe A04;

    static {
        EnumC32437FKe enumC32437FKe = new EnumC32437FKe("SUBMIT_FEEDBACK", 0);
        A03 = enumC32437FKe;
        EnumC32437FKe enumC32437FKe2 = new EnumC32437FKe("FETCH_MESSAGES", 1);
        A02 = enumC32437FKe2;
        EnumC32437FKe enumC32437FKe3 = new EnumC32437FKe("SUBMIT_REPORT", 2);
        A04 = enumC32437FKe3;
        EnumC32437FKe[] enumC32437FKeArr = {enumC32437FKe, enumC32437FKe2, enumC32437FKe3};
        A01 = enumC32437FKeArr;
        A00 = AbstractC269016z.A00(enumC32437FKeArr);
    }

    public EnumC32437FKe(String str, int i) {
    }

    public static EnumC32437FKe valueOf(String str) {
        return (EnumC32437FKe) Enum.valueOf(EnumC32437FKe.class, str);
    }

    public static EnumC32437FKe[] values() {
        return (EnumC32437FKe[]) A01.clone();
    }
}
