package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.FKh, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class EnumC32440FKh {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC32440FKh[] A01;
    public static final EnumC32440FKh A02;
    public static final EnumC32440FKh A03;
    public static final EnumC32440FKh A04;

    static {
        EnumC32440FKh enumC32440FKh = new EnumC32440FKh("REQUEST", 0);
        A03 = enumC32440FKh;
        EnumC32440FKh enumC32440FKh2 = new EnumC32440FKh("TRANSFER", 1);
        A04 = enumC32440FKh2;
        EnumC32440FKh enumC32440FKh3 = new EnumC32440FKh("P2M_GENERIC", 2);
        A02 = enumC32440FKh3;
        EnumC32440FKh[] enumC32440FKhArr = {enumC32440FKh, enumC32440FKh2, enumC32440FKh3};
        A01 = enumC32440FKhArr;
        A00 = AbstractC269016z.A00(enumC32440FKhArr);
    }

    public EnumC32440FKh(String str, int i) {
    }

    public static EnumC32440FKh valueOf(String str) {
        return (EnumC32440FKh) Enum.valueOf(EnumC32440FKh.class, str);
    }

    public static EnumC32440FKh[] values() {
        return (EnumC32440FKh[]) A01.clone();
    }
}
