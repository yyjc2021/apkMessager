package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.CKu, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class EnumC25948CKu {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC25948CKu[] A01;
    public static final EnumC25948CKu A02;
    public static final EnumC25948CKu A03;
    public final String displayName;

    static {
        EnumC25948CKu enumC25948CKu = new EnumC25948CKu("BOTTOM_SHEET", 0, "Bottom sheet");
        A02 = enumC25948CKu;
        EnumC25948CKu enumC25948CKu2 = new EnumC25948CKu("FULL_SCREEN_SLIDING_SHEET", 1, "Full screen sliding sheet");
        A03 = enumC25948CKu2;
        EnumC25948CKu[] enumC25948CKuArr = {enumC25948CKu, enumC25948CKu2, new EnumC25948CKu("FULL_SCREEN", 2, "Full screen")};
        A01 = enumC25948CKuArr;
        A00 = AbstractC269016z.A00(enumC25948CKuArr);
    }

    public EnumC25948CKu(String str, int i, String str2) {
        this.displayName = str2;
    }

    public static EnumC25948CKu valueOf(String str) {
        return (EnumC25948CKu) Enum.valueOf(EnumC25948CKu.class, str);
    }

    public static EnumC25948CKu[] values() {
        return (EnumC25948CKu[]) A01.clone();
    }
}
