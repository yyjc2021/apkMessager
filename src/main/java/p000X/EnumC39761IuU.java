package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.IuU, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39761IuU {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39761IuU[] A01;
    public static final EnumC39761IuU A02;
    public static final EnumC39761IuU A03;
    public static final EnumC39761IuU A04;

    static {
        EnumC39761IuU enumC39761IuU = new EnumC39761IuU("MESSAGE_THREAD", 0);
        A02 = enumC39761IuU;
        EnumC39761IuU enumC39761IuU2 = new EnumC39761IuU("NEWS_FEED", 1);
        A03 = enumC39761IuU2;
        EnumC39761IuU enumC39761IuU3 = new EnumC39761IuU("STORY", 2);
        A04 = enumC39761IuU3;
        EnumC39761IuU[] enumC39761IuUArr = {enumC39761IuU, enumC39761IuU2, enumC39761IuU3};
        A01 = enumC39761IuUArr;
        A00 = AbstractC269016z.A00(enumC39761IuUArr);
    }

    public EnumC39761IuU(String str, int i) {
    }

    public static EnumC39761IuU valueOf(String str) {
        return (EnumC39761IuU) Enum.valueOf(EnumC39761IuU.class, str);
    }

    public static EnumC39761IuU[] values() {
        return (EnumC39761IuU[]) A01.clone();
    }
}
