package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.CJh, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class EnumC25909CJh {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC25909CJh[] A01;
    public static final EnumC25909CJh A02;
    public static final EnumC25909CJh A03;
    public static final EnumC25909CJh A04;
    public static final EnumC25909CJh A05;

    static {
        EnumC25909CJh enumC25909CJh = new EnumC25909CJh("RECTANGLE", 0);
        A03 = enumC25909CJh;
        EnumC25909CJh enumC25909CJh2 = new EnumC25909CJh("CIRCLE", 1);
        A02 = enumC25909CJh2;
        EnumC25909CJh enumC25909CJh3 = new EnumC25909CJh("ROUNDED_RECTANGLE", 2);
        A04 = enumC25909CJh3;
        EnumC25909CJh enumC25909CJh4 = new EnumC25909CJh("SQUOVAL", 3);
        A05 = enumC25909CJh4;
        EnumC25909CJh[] enumC25909CJhArr = {enumC25909CJh, enumC25909CJh2, enumC25909CJh3, enumC25909CJh4};
        A01 = enumC25909CJhArr;
        A00 = AbstractC269016z.A00(enumC25909CJhArr);
    }

    public EnumC25909CJh(String str, int i) {
    }

    public static EnumC25909CJh valueOf(String str) {
        return (EnumC25909CJh) Enum.valueOf(EnumC25909CJh.class, str);
    }

    public static EnumC25909CJh[] values() {
        return (EnumC25909CJh[]) A01.clone();
    }
}
