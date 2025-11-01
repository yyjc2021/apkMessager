package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.FKz, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class EnumC32457FKz {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC32457FKz[] A01;
    public static final EnumC32457FKz A02;
    public static final EnumC32457FKz A03;
    public static final EnumC32457FKz A04;
    public static final EnumC32457FKz A05;
    public static final EnumC32457FKz A06;

    static {
        EnumC32457FKz enumC32457FKz = new EnumC32457FKz("START", 0);
        A06 = enumC32457FKz;
        EnumC32457FKz enumC32457FKz2 = new EnumC32457FKz("PRE_REQUEST", 1);
        A03 = enumC32457FKz2;
        EnumC32457FKz enumC32457FKz3 = new EnumC32457FKz("REQUEST_SUCCESS", 2);
        A05 = enumC32457FKz3;
        EnumC32457FKz enumC32457FKz4 = new EnumC32457FKz("REQUEST_FAILURE", 3);
        A04 = enumC32457FKz4;
        EnumC32457FKz enumC32457FKz5 = new EnumC32457FKz("ATTEMPT_FAILURE", 4);
        A02 = enumC32457FKz5;
        EnumC32457FKz[] enumC32457FKzArr = {enumC32457FKz, enumC32457FKz2, enumC32457FKz3, enumC32457FKz4, enumC32457FKz5};
        A01 = enumC32457FKzArr;
        A00 = AbstractC269016z.A00(enumC32457FKzArr);
    }

    public EnumC32457FKz(String str, int i) {
    }

    public static EnumC32457FKz valueOf(String str) {
        return (EnumC32457FKz) Enum.valueOf(EnumC32457FKz.class, str);
    }

    public static EnumC32457FKz[] values() {
        return (EnumC32457FKz[]) A01.clone();
    }
}
