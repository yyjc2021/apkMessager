package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.1Dd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class EnumC28211Dd {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC28211Dd[] A01;
    public static final EnumC28211Dd A02;
    public static final EnumC28211Dd A03;
    public static final EnumC28211Dd A04;
    public static final EnumC28211Dd A05;

    static {
        EnumC28211Dd enumC28211Dd = new EnumC28211Dd("PREFER_CACHE_IF_UP_TO_DATE", 0);
        A04 = enumC28211Dd;
        EnumC28211Dd enumC28211Dd2 = new EnumC28211Dd("CHECK_SERVER_FOR_NEW_DATA", 1);
        A02 = enumC28211Dd2;
        EnumC28211Dd enumC28211Dd3 = new EnumC28211Dd("DO_NOT_CHECK_SERVER", 2);
        A03 = enumC28211Dd3;
        EnumC28211Dd enumC28211Dd4 = new EnumC28211Dd("STALE_DATA_OKAY", 3);
        A05 = enumC28211Dd4;
        EnumC28211Dd[] enumC28211DdArr = {enumC28211Dd, enumC28211Dd2, enumC28211Dd3, enumC28211Dd4};
        A01 = enumC28211DdArr;
        A00 = AbstractC269016z.A00(enumC28211DdArr);
    }

    public EnumC28211Dd(String str, int i) {
    }

    public static EnumC28211Dd valueOf(String str) {
        return (EnumC28211Dd) Enum.valueOf(EnumC28211Dd.class, str);
    }

    public static EnumC28211Dd[] values() {
        return (EnumC28211Dd[]) A01.clone();
    }
}
