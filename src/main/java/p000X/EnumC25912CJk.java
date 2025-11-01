package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.CJk, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class EnumC25912CJk {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC25912CJk[] A01;
    public static final EnumC25912CJk A02;
    public static final EnumC25912CJk A03;
    public static final EnumC25912CJk A04;
    public static final EnumC25912CJk A05;

    static {
        EnumC25912CJk enumC25912CJk = new EnumC25912CJk("DISCLAIMER", 0);
        A04 = enumC25912CJk;
        EnumC25912CJk enumC25912CJk2 = new EnumC25912CJk("SETTINGS", 1);
        A05 = enumC25912CJk2;
        EnumC25912CJk enumC25912CJk3 = new EnumC25912CJk("AVATAR_DETAIL", 2);
        A02 = enumC25912CJk3;
        EnumC25912CJk enumC25912CJk4 = new EnumC25912CJk("DEEPLINK", 3);
        A03 = enumC25912CJk4;
        EnumC25912CJk[] enumC25912CJkArr = {enumC25912CJk, enumC25912CJk2, enumC25912CJk3, enumC25912CJk4};
        A01 = enumC25912CJkArr;
        A00 = AbstractC269016z.A00(enumC25912CJkArr);
    }

    public EnumC25912CJk(String str, int i) {
    }

    public static EnumC25912CJk valueOf(String str) {
        return (EnumC25912CJk) Enum.valueOf(EnumC25912CJk.class, str);
    }

    public static EnumC25912CJk[] values() {
        return (EnumC25912CJk[]) A01.clone();
    }
}
