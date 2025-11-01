package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.6rC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class EnumC145746rC {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC145746rC[] A01;
    public static final EnumC145746rC A02;
    public static final EnumC145746rC A03;

    static {
        EnumC145746rC enumC145746rC = new EnumC145746rC("NONE", 0);
        A03 = enumC145746rC;
        EnumC145746rC enumC145746rC2 = new EnumC145746rC("CONCURRENT", 1);
        A02 = enumC145746rC2;
        EnumC145746rC[] enumC145746rCArr = {enumC145746rC, enumC145746rC2};
        A01 = enumC145746rCArr;
        A00 = AbstractC269016z.A00(enumC145746rCArr);
    }

    public EnumC145746rC(String str, int i) {
    }

    public static EnumC145746rC valueOf(String str) {
        return (EnumC145746rC) Enum.valueOf(EnumC145746rC.class, str);
    }

    public static EnumC145746rC[] values() {
        return (EnumC145746rC[]) A01.clone();
    }
}
