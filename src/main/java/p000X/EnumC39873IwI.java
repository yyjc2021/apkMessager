package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.IwI, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39873IwI {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39873IwI[] A01;
    public static final EnumC39873IwI A02;
    public static final EnumC39873IwI A03;
    public final C175458Gz DEFAULT_SPRING_CONFIG;

    static {
        EnumC39873IwI enumC39873IwI = new EnumC39873IwI(0, "PAGING", 40.0d);
        A02 = enumC39873IwI;
        EnumC39873IwI enumC39873IwI2 = new EnumC39873IwI(1, "WHEEL_OF_FORTUNE", 30.0d);
        A03 = enumC39873IwI2;
        EnumC39873IwI[] enumC39873IwIArr = {enumC39873IwI, enumC39873IwI2};
        A01 = enumC39873IwIArr;
        A00 = AbstractC269016z.A00(enumC39873IwIArr);
    }

    public EnumC39873IwI(int i, String str, double d) {
        this.DEFAULT_SPRING_CONFIG = C175458Gz.A00(d, 9.2d);
    }

    public static EnumC39873IwI valueOf(String str) {
        return (EnumC39873IwI) Enum.valueOf(EnumC39873IwI.class, str);
    }

    public static EnumC39873IwI[] values() {
        return (EnumC39873IwI[]) A01.clone();
    }
}
