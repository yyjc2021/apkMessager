package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.MFr, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class EnumC46564MFr {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC46564MFr[] A01;
    public static final EnumC46564MFr A02;
    public static final EnumC46564MFr A03;

    static {
        EnumC46564MFr enumC46564MFr = new EnumC46564MFr("Bloks", 0);
        A02 = enumC46564MFr;
        EnumC46564MFr enumC46564MFr2 = new EnumC46564MFr("Native", 1);
        A03 = enumC46564MFr2;
        EnumC46564MFr[] enumC46564MFrArr = {enumC46564MFr, enumC46564MFr2};
        A01 = enumC46564MFrArr;
        A00 = AbstractC269016z.A00(enumC46564MFrArr);
    }

    public EnumC46564MFr(String str, int i) {
    }

    public static EnumC46564MFr valueOf(String str) {
        return (EnumC46564MFr) Enum.valueOf(EnumC46564MFr.class, str);
    }

    public static EnumC46564MFr[] values() {
        return (EnumC46564MFr[]) A01.clone();
    }
}
