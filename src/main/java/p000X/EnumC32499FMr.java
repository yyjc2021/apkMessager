package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.FMr, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class EnumC32499FMr {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC32499FMr[] A01;
    public static final EnumC32499FMr A02;
    public static final EnumC32499FMr A03;
    public static final EnumC32499FMr A04;
    public static final EnumC32499FMr A05;
    public String serializedName;

    static {
        EnumC32499FMr enumC32499FMr = new EnumC32499FMr("UNDEFINED", 0, "undefined");
        A05 = enumC32499FMr;
        EnumC32499FMr enumC32499FMr2 = new EnumC32499FMr("DEEPLINK", 1, "deeplink");
        A02 = enumC32499FMr2;
        EnumC32499FMr enumC32499FMr3 = new EnumC32499FMr("MESSENGER_SETTINGS", 2, "messenger_settings");
        A04 = enumC32499FMr3;
        EnumC32499FMr enumC32499FMr4 = new EnumC32499FMr("MESSENGER_BLOCK_ALERT", 3, "messenger_block_alert");
        A03 = enumC32499FMr4;
        EnumC32499FMr[] enumC32499FMrArr = {enumC32499FMr, enumC32499FMr2, enumC32499FMr3, enumC32499FMr4};
        A01 = enumC32499FMrArr;
        A00 = AbstractC269016z.A00(enumC32499FMrArr);
    }

    public EnumC32499FMr(String str, int i, String str2) {
        this.serializedName = str2;
    }

    public static EnumC32499FMr valueOf(String str) {
        return (EnumC32499FMr) Enum.valueOf(EnumC32499FMr.class, str);
    }

    public static EnumC32499FMr[] values() {
        return (EnumC32499FMr[]) A01.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serializedName;
    }
}
