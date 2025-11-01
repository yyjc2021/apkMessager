package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.3jb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class EnumC77883jb {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC77883jb[] A01;
    public static final EnumC77883jb A02;
    public static final EnumC77883jb A03;
    public final String text;

    static {
        EnumC77883jb enumC77883jb = new EnumC77883jb("NORMAL", 0, "NORMAL");
        A03 = enumC77883jb;
        EnumC77883jb enumC77883jb2 = new EnumC77883jb("LARGE_BUTTON", 1, "LARGE_BUTTON");
        A02 = enumC77883jb2;
        EnumC77883jb[] enumC77883jbArr = {enumC77883jb, enumC77883jb2};
        A01 = enumC77883jbArr;
        A00 = AbstractC269016z.A00(enumC77883jbArr);
    }

    public EnumC77883jb(String str, int i, String str2) {
        this.text = str2;
    }

    public static EnumC77883jb valueOf(String str) {
        return (EnumC77883jb) Enum.valueOf(EnumC77883jb.class, str);
    }

    public static EnumC77883jb[] values() {
        return (EnumC77883jb[]) A01.clone();
    }
}
