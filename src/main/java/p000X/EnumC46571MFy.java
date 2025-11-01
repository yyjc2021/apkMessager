package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.MFy, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class EnumC46571MFy {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC46571MFy[] A01;
    public static final EnumC46571MFy A02;
    public static final EnumC46571MFy A03;
    public static final EnumC46571MFy A04;

    static {
        EnumC46571MFy enumC46571MFy = new EnumC46571MFy("RAGE_SHAKE", 0);
        A03 = enumC46571MFy;
        EnumC46571MFy enumC46571MFy2 = new EnumC46571MFy("THREAD_SETTINGS", 1);
        A04 = enumC46571MFy2;
        EnumC46571MFy enumC46571MFy3 = new EnumC46571MFy("ME_SETTING", 2);
        A02 = enumC46571MFy3;
        EnumC46571MFy[] enumC46571MFyArr = {enumC46571MFy, enumC46571MFy2, enumC46571MFy3};
        A01 = enumC46571MFyArr;
        A00 = AbstractC269016z.A00(enumC46571MFyArr);
    }

    public EnumC46571MFy(String str, int i) {
    }

    public static EnumC46571MFy valueOf(String str) {
        return (EnumC46571MFy) Enum.valueOf(EnumC46571MFy.class, str);
    }

    public static EnumC46571MFy[] values() {
        return (EnumC46571MFy[]) A01.clone();
    }
}
