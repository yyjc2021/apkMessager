package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Iue, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39771Iue {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39771Iue[] A01;
    public static final EnumC39771Iue A02;
    public static final EnumC39771Iue A03;
    public static final EnumC39771Iue A04;

    static {
        EnumC39771Iue enumC39771Iue = new EnumC39771Iue("WIFI", 0);
        A04 = enumC39771Iue;
        EnumC39771Iue enumC39771Iue2 = new EnumC39771Iue("OTHER", 1);
        A03 = enumC39771Iue2;
        EnumC39771Iue enumC39771Iue3 = new EnumC39771Iue("NONE", 2);
        A02 = enumC39771Iue3;
        EnumC39771Iue[] enumC39771IueArr = {enumC39771Iue, enumC39771Iue2, enumC39771Iue3};
        A01 = enumC39771IueArr;
        A00 = AbstractC269016z.A00(enumC39771IueArr);
    }

    public EnumC39771Iue(String str, int i) {
    }

    public static EnumC39771Iue valueOf(String str) {
        return (EnumC39771Iue) Enum.valueOf(EnumC39771Iue.class, str);
    }

    public static EnumC39771Iue[] values() {
        return (EnumC39771Iue[]) A01.clone();
    }
}
