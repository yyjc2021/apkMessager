package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.6lP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class EnumC142416lP {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC142416lP[] A01;
    public static final EnumC142416lP A02;
    public static final EnumC142416lP A03;
    public static final EnumC142416lP A04;
    public static final EnumC142416lP A05;
    public final String fieldName;

    static {
        EnumC142416lP enumC142416lP = new EnumC142416lP("DOWNLOADED_PACKS", 0, "tray_packs");
        A03 = enumC142416lP;
        EnumC142416lP enumC142416lP2 = new EnumC142416lP("OWNED_PACKS", 1, "owned_packs");
        A04 = enumC142416lP2;
        EnumC142416lP enumC142416lP3 = new EnumC142416lP("STORE_PACKS", 2, "available_packs");
        A05 = enumC142416lP3;
        EnumC142416lP enumC142416lP4 = new EnumC142416lP("AUTODOWNLOADED_PACKS", 3, "available_packs");
        A02 = enumC142416lP4;
        EnumC142416lP[] enumC142416lPArr = {enumC142416lP, enumC142416lP2, enumC142416lP3, enumC142416lP4};
        A01 = enumC142416lPArr;
        A00 = AbstractC269016z.A00(enumC142416lPArr);
    }

    public EnumC142416lP(String str, int i, String str2) {
        this.fieldName = str2;
    }

    public static EnumC142416lP valueOf(String str) {
        return (EnumC142416lP) Enum.valueOf(EnumC142416lP.class, str);
    }

    public static EnumC142416lP[] values() {
        return (EnumC142416lP[]) A01.clone();
    }
}
