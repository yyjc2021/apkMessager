package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Iu1, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39732Iu1 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39732Iu1[] A01;
    public static final EnumC39732Iu1 A02;
    public static final EnumC39732Iu1 A03;

    static {
        EnumC39732Iu1 enumC39732Iu1 = new EnumC39732Iu1("DUAL_PROFILE", 0);
        A03 = enumC39732Iu1;
        EnumC39732Iu1 enumC39732Iu12 = new EnumC39732Iu1("CHAT", 1);
        A02 = enumC39732Iu12;
        EnumC39732Iu1[] enumC39732Iu1Arr = {enumC39732Iu1, enumC39732Iu12};
        A01 = enumC39732Iu1Arr;
        A00 = AbstractC269016z.A00(enumC39732Iu1Arr);
    }

    public EnumC39732Iu1(String str, int i) {
    }

    public static EnumC39732Iu1 valueOf(String str) {
        return (EnumC39732Iu1) Enum.valueOf(EnumC39732Iu1.class, str);
    }

    public static EnumC39732Iu1[] values() {
        return (EnumC39732Iu1[]) A01.clone();
    }
}
