package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Iu3, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39734Iu3 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39734Iu3[] A01;
    public static final EnumC39734Iu3 A02;
    public static final EnumC39734Iu3 A03;

    static {
        EnumC39734Iu3 enumC39734Iu3 = new EnumC39734Iu3("NON_ACTOR", 0);
        A03 = enumC39734Iu3;
        EnumC39734Iu3 enumC39734Iu32 = new EnumC39734Iu3("ACTOR", 1);
        A02 = enumC39734Iu32;
        EnumC39734Iu3[] enumC39734Iu3Arr = {enumC39734Iu3, enumC39734Iu32};
        A01 = enumC39734Iu3Arr;
        A00 = AbstractC269016z.A00(enumC39734Iu3Arr);
    }

    public EnumC39734Iu3(String str, int i) {
    }

    public static EnumC39734Iu3 valueOf(String str) {
        return (EnumC39734Iu3) Enum.valueOf(EnumC39734Iu3.class, str);
    }

    public static EnumC39734Iu3[] values() {
        return (EnumC39734Iu3[]) A01.clone();
    }
}
