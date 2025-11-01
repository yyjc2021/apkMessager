package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.8jA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class EnumC182918jA {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC182918jA[] A01;
    public static final EnumC182918jA A02;
    public static final EnumC182918jA A03;
    public static final EnumC182918jA A04;
    public static final EnumC182918jA A05;
    public static final EnumC182918jA A06;
    public static final EnumC182918jA A07;
    public final int value;

    static {
        EnumC182918jA enumC182918jA = new EnumC182918jA("IN_COMMUNITY", 0, 0);
        A04 = enumC182918jA;
        EnumC182918jA enumC182918jA2 = new EnumC182918jA("INVITED", 1, 1);
        A03 = enumC182918jA2;
        EnumC182918jA enumC182918jA3 = new EnumC182918jA("REQUEST_PENDING", 2, 2);
        A05 = enumC182918jA3;
        EnumC182918jA enumC182918jA4 = new EnumC182918jA("UNREQUESTED", 3, 3);
        A07 = enumC182918jA4;
        EnumC182918jA enumC182918jA5 = new EnumC182918jA("UNENGAGED_MEMBER", 4, 4);
        A06 = enumC182918jA5;
        EnumC182918jA enumC182918jA6 = new EnumC182918jA("ADDED_BUT_UNCONFIRMED", 5, 5);
        A02 = enumC182918jA6;
        EnumC182918jA[] enumC182918jAArr = {enumC182918jA, enumC182918jA2, enumC182918jA3, enumC182918jA4, enumC182918jA5, enumC182918jA6};
        A01 = enumC182918jAArr;
        A00 = AbstractC269016z.A00(enumC182918jAArr);
    }

    public EnumC182918jA(String str, int i, int i2) {
        this.value = i2;
    }

    public static EnumC182918jA valueOf(String str) {
        return (EnumC182918jA) Enum.valueOf(EnumC182918jA.class, str);
    }

    public static EnumC182918jA[] values() {
        return (EnumC182918jA[]) A01.clone();
    }
}
