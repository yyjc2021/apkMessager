package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Iuu, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39787Iuu {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39787Iuu[] A01;
    public static final EnumC39787Iuu A02;
    public static final EnumC39787Iuu A03;
    public static final EnumC39787Iuu A04;

    static {
        EnumC39787Iuu enumC39787Iuu = new EnumC39787Iuu("UNCERTAIN_CONNECTION", 0);
        A04 = enumC39787Iuu;
        EnumC39787Iuu enumC39787Iuu2 = new EnumC39787Iuu("DISCONNECTED", 1);
        A03 = enumC39787Iuu2;
        EnumC39787Iuu enumC39787Iuu3 = new EnumC39787Iuu("CONNECTED", 2);
        A02 = enumC39787Iuu3;
        EnumC39787Iuu[] enumC39787IuuArr = {enumC39787Iuu, enumC39787Iuu2, enumC39787Iuu3};
        A01 = enumC39787IuuArr;
        A00 = AbstractC269016z.A00(enumC39787IuuArr);
    }

    public EnumC39787Iuu(String str, int i) {
    }

    public static EnumC39787Iuu valueOf(String str) {
        return (EnumC39787Iuu) Enum.valueOf(EnumC39787Iuu.class, str);
    }

    public static EnumC39787Iuu[] values() {
        return (EnumC39787Iuu[]) A01.clone();
    }
}
