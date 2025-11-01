package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.STv, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class EnumC56738STv {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC56738STv[] A01;
    public static final EnumC56738STv A02;
    public static final EnumC56738STv A03;

    static {
        EnumC56738STv enumC56738STv = new EnumC56738STv("Ltr", 0);
        A02 = enumC56738STv;
        EnumC56738STv enumC56738STv2 = new EnumC56738STv("Rtl", 1);
        A03 = enumC56738STv2;
        EnumC56738STv[] enumC56738STvArr = {enumC56738STv, enumC56738STv2};
        A01 = enumC56738STvArr;
        A00 = AbstractC269016z.A00(enumC56738STvArr);
    }

    public EnumC56738STv(String str, int i) {
    }

    public static EnumC56738STv valueOf(String str) {
        return (EnumC56738STv) Enum.valueOf(EnumC56738STv.class, str);
    }

    public static EnumC56738STv[] values() {
        return (EnumC56738STv[]) A01.clone();
    }
}
