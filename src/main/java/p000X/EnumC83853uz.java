package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.3uz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class EnumC83853uz {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC83853uz[] A01;
    public static final EnumC83853uz A02;
    public static final EnumC83853uz A03;
    public static final EnumC83853uz A04;
    public static final EnumC83853uz A05;
    public static final EnumC83853uz A06;

    static {
        EnumC83853uz enumC83853uz = new EnumC83853uz("APP_SET", 0);
        A02 = enumC83853uz;
        EnumC83853uz enumC83853uz2 = new EnumC83853uz("FBPERMISSION", 1);
        A03 = enumC83853uz2;
        EnumC83853uz enumC83853uz3 = new EnumC83853uz("SAME_APP", 2);
        A05 = enumC83853uz3;
        EnumC83853uz enumC83853uz4 = new EnumC83853uz("SAME_KEY", 3);
        A06 = enumC83853uz4;
        EnumC83853uz enumC83853uz5 = new EnumC83853uz("PUBLIC", 4);
        A04 = enumC83853uz5;
        EnumC83853uz[] enumC83853uzArr = {enumC83853uz, enumC83853uz2, enumC83853uz3, enumC83853uz4, enumC83853uz5, new EnumC83853uz("ALL_FAMILY", 5)};
        A01 = enumC83853uzArr;
        A00 = AbstractC269016z.A00(enumC83853uzArr);
    }

    public EnumC83853uz(String str, int i) {
    }

    public static EnumC83853uz valueOf(String str) {
        return (EnumC83853uz) Enum.valueOf(EnumC83853uz.class, str);
    }

    public static EnumC83853uz[] values() {
        return (EnumC83853uz[]) A01.clone();
    }
}
