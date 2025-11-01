package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.6lv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class EnumC142716lv {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC142716lv[] A01;
    public static final EnumC142716lv A02;
    public final String key = "memu_onboarding";

    static {
        EnumC142716lv enumC142716lv = new EnumC142716lv();
        A02 = enumC142716lv;
        EnumC142716lv[] enumC142716lvArr = {enumC142716lv};
        A01 = enumC142716lvArr;
        A00 = AbstractC269016z.A00(enumC142716lvArr);
    }

    public static EnumC142716lv valueOf(String str) {
        return (EnumC142716lv) Enum.valueOf(EnumC142716lv.class, str);
    }

    public static EnumC142716lv[] values() {
        return (EnumC142716lv[]) A01.clone();
    }
}
