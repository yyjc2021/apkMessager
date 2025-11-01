package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Izz, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC40085Izz implements InterfaceC44195Ksd {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC40085Izz[] A01;
    public static final EnumC40085Izz A02;
    public static final EnumC40085Izz A03;
    public static final EnumC40085Izz A04;
    public static final EnumC40085Izz A05;
    public static final EnumC40085Izz A06;
    public static final EnumC40085Izz A07;
    public final EnumC40033Iyx color;
    public final EnumC40032Iyw iconName;

    static {
        EnumC40085Izz enumC40085Izz = new EnumC40085Izz(EnumC40032Iyw.A0C, EnumC40033Iyx.A0l, "STATIC_TEXT", 0);
        A05 = enumC40085Izz;
        EnumC40085Izz enumC40085Izz2 = new EnumC40085Izz(EnumC40032Iyw.A0D, EnumC40033Iyx.A0m, "STATIC_VOICE", 1);
        A06 = enumC40085Izz2;
        EnumC40085Izz enumC40085Izz3 = new EnumC40085Izz(EnumC40032Iyw.A2N, EnumC40033Iyx.A0k, "STATIC_IMAGINE", 2);
        A04 = enumC40085Izz3;
        EnumC40085Izz enumC40085Izz4 = new EnumC40085Izz(EnumC40032Iyw.A0F, EnumC40033Iyx.A0n, "CULTURAL_TRENDS_AND_NEWS", 3);
        A02 = enumC40085Izz4;
        EnumC40085Izz enumC40085Izz5 = new EnumC40085Izz(EnumC40032Iyw.A0B, EnumC40033Iyx.A0j, "LEARN_GENERAL_KNOWLEDGE", 4);
        A03 = enumC40085Izz5;
        EnumC40085Izz enumC40085Izz6 = new EnumC40085Izz(EnumC40032Iyw.A0E, EnumC40033Iyx.A0i, "SUPPORT_AND_ADVICE", 5);
        A07 = enumC40085Izz6;
        EnumC40085Izz[] enumC40085IzzArr = {enumC40085Izz, enumC40085Izz2, enumC40085Izz3, enumC40085Izz4, enumC40085Izz5, enumC40085Izz6};
        A01 = enumC40085IzzArr;
        A00 = AbstractC269016z.A00(enumC40085IzzArr);
    }

    public EnumC40085Izz(EnumC40032Iyw enumC40032Iyw, EnumC40033Iyx enumC40033Iyx, String str, int i) {
        this.iconName = enumC40032Iyw;
        this.color = enumC40033Iyx;
    }

    public static EnumC40085Izz valueOf(String str) {
        return (EnumC40085Izz) Enum.valueOf(EnumC40085Izz.class, str);
    }

    public static EnumC40085Izz[] values() {
        return (EnumC40085Izz[]) A01.clone();
    }
}
