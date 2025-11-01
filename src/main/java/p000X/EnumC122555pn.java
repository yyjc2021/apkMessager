package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.5pn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class EnumC122555pn {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC122555pn[] A01;
    public static final EnumC122555pn A02;
    public static final EnumC122555pn A03;
    public static final EnumC122555pn A04;
    public static final EnumC122555pn A05;
    public final int value;

    static {
        EnumC122555pn enumC122555pn = new EnumC122555pn("INVALID", 0, -1);
        A03 = enumC122555pn;
        EnumC122555pn enumC122555pn2 = new EnumC122555pn("OFF", 1, 0);
        A04 = enumC122555pn2;
        EnumC122555pn enumC122555pn3 = new EnumC122555pn("SAFE_WEBSITE_BROWSING", 2, 1);
        A05 = enumC122555pn3;
        EnumC122555pn enumC122555pn4 = new EnumC122555pn("ADVANCED_SAFE_WEBSITE_BROWSING", 3, 2);
        A02 = enumC122555pn4;
        EnumC122555pn[] enumC122555pnArr = {enumC122555pn, enumC122555pn2, enumC122555pn3, enumC122555pn4};
        A01 = enumC122555pnArr;
        A00 = AbstractC269016z.A00(enumC122555pnArr);
    }

    public EnumC122555pn(String str, int i, int i2) {
        this.value = i2;
    }

    public static EnumC122555pn valueOf(String str) {
        return (EnumC122555pn) Enum.valueOf(EnumC122555pn.class, str);
    }

    public static EnumC122555pn[] values() {
        return (EnumC122555pn[]) A01.clone();
    }
}
