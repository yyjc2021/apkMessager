package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.3sp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class EnumC82853sp {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC82853sp[] A01;
    public static final EnumC82853sp A02;
    public static final EnumC82853sp A03;
    public static final EnumC82853sp A04;

    static {
        EnumC82853sp enumC82853sp = new EnumC82853sp("NOT_CAPTIVE_PORTAL", 0);
        A03 = enumC82853sp;
        EnumC82853sp enumC82853sp2 = new EnumC82853sp("CAPTIVE_PORTAL", 1);
        A02 = enumC82853sp2;
        EnumC82853sp enumC82853sp3 = new EnumC82853sp("NOT_CHECKED", 2);
        A04 = enumC82853sp3;
        EnumC82853sp[] enumC82853spArr = {enumC82853sp, enumC82853sp2, enumC82853sp3};
        A01 = enumC82853spArr;
        A00 = AbstractC269016z.A00(enumC82853spArr);
    }

    public EnumC82853sp(String str, int i) {
    }

    public static EnumC82853sp valueOf(String str) {
        return (EnumC82853sp) Enum.valueOf(EnumC82853sp.class, str);
    }

    public static EnumC82853sp[] values() {
        return (EnumC82853sp[]) A01.clone();
    }
}
