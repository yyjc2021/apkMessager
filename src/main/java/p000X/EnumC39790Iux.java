package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Iux, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39790Iux {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39790Iux[] A01;
    public static final EnumC39790Iux A02;
    public static final EnumC39790Iux A03;
    public static final EnumC39790Iux A04;

    static {
        EnumC39790Iux enumC39790Iux = new EnumC39790Iux("APP_VERSION", 0);
        A02 = enumC39790Iux;
        EnumC39790Iux enumC39790Iux2 = new EnumC39790Iux("MWA_VERSION", 1);
        A04 = enumC39790Iux2;
        EnumC39790Iux enumC39790Iux3 = new EnumC39790Iux("FIRMWARE_VERSION", 2);
        A03 = enumC39790Iux3;
        EnumC39790Iux[] enumC39790IuxArr = {enumC39790Iux, enumC39790Iux2, enumC39790Iux3};
        A01 = enumC39790IuxArr;
        A00 = AbstractC269016z.A00(enumC39790IuxArr);
    }

    public EnumC39790Iux(String str, int i) {
    }

    public static EnumC39790Iux valueOf(String str) {
        return (EnumC39790Iux) Enum.valueOf(EnumC39790Iux.class, str);
    }

    public static EnumC39790Iux[] values() {
        return (EnumC39790Iux[]) A01.clone();
    }
}
