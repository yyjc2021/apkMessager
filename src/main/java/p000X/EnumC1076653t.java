package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.53t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class EnumC1076653t implements InterfaceC161407h4 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC1076653t[] A01;
    public static final EnumC1076653t A02;
    public static final EnumC1076653t A03;
    public static final EnumC1076653t A04;
    public static final EnumC1076653t A05;

    static {
        EnumC1076653t enumC1076653t = new EnumC1076653t("DEFAULT", 0);
        A02 = enumC1076653t;
        EnumC1076653t enumC1076653t2 = new EnumC1076653t("FALLBACK_DISABLED", 1);
        A04 = enumC1076653t2;
        EnumC1076653t enumC1076653t3 = new EnumC1076653t("MAIN_THREAD", 2);
        A05 = enumC1076653t3;
        EnumC1076653t enumC1076653t4 = new EnumC1076653t("DISK_CACHE_TIMEOUT", 3);
        A03 = enumC1076653t4;
        EnumC1076653t[] enumC1076653tArr = {enumC1076653t, enumC1076653t2, enumC1076653t3, enumC1076653t4, new EnumC1076653t("VARIATION", 4)};
        A01 = enumC1076653tArr;
        A00 = AbstractC269016z.A00(enumC1076653tArr);
    }

    public EnumC1076653t(String str, int i) {
    }

    public static EnumC1076653t valueOf(String str) {
        return (EnumC1076653t) Enum.valueOf(EnumC1076653t.class, str);
    }

    public static EnumC1076653t[] values() {
        return (EnumC1076653t[]) A01.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return AbstractC10760Rg.A0Z("SmartFetchStrategy: ", name());
    }
}
