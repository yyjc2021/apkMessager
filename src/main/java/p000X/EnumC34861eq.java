package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.1eq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class EnumC34861eq {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC34861eq[] A01;
    public static final EnumC34861eq A02;
    public static final EnumC34861eq A03;
    public static final EnumC34861eq A04;
    public static final EnumC34861eq A05;
    public final String appId;

    static {
        EnumC34861eq enumC34861eq = new EnumC34861eq("M4A", 0, "com.facebook.orca");
        A05 = enumC34861eq;
        EnumC34861eq enumC34861eq2 = new EnumC34861eq("FB_BLUE", 1, "com.facebook.katana");
        A02 = enumC34861eq2;
        EnumC34861eq enumC34861eq3 = new EnumC34861eq("FB_BLUE_DEBUG", 2, "com.facebook.wakizashi");
        A03 = enumC34861eq3;
        EnumC34861eq enumC34861eq4 = new EnumC34861eq("FB_LITE", 3, "com.facebook.lite");
        A04 = enumC34861eq4;
        EnumC34861eq[] enumC34861eqArr = {enumC34861eq, enumC34861eq2, enumC34861eq3, enumC34861eq4};
        A01 = enumC34861eqArr;
        A00 = AbstractC269016z.A00(enumC34861eqArr);
    }

    public EnumC34861eq(String str, int i, String str2) {
        this.appId = str2;
    }

    public static EnumC34861eq valueOf(String str) {
        return (EnumC34861eq) Enum.valueOf(EnumC34861eq.class, str);
    }

    public static EnumC34861eq[] values() {
        return (EnumC34861eq[]) A01.clone();
    }
}
