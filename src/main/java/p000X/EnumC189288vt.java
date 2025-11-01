package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.8vt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class EnumC189288vt {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC189288vt[] A01;
    public static final EnumC189288vt A02;
    public static final EnumC189288vt A03;
    public static final EnumC189288vt A04;
    public static final EnumC189288vt A05;
    public static final EnumC189288vt A06;
    public static final EnumC189288vt A07;
    public static final EnumC189288vt A08;
    public static final EnumC189288vt A09;
    public static final EnumC189288vt A0A;

    static {
        EnumC189288vt enumC189288vt = new EnumC189288vt("URGENT_FRONT_WITH_H3_P0", 0);
        A07 = enumC189288vt;
        EnumC189288vt enumC189288vt2 = new EnumC189288vt("URGENT_WITH_H3_P0", 1);
        A09 = enumC189288vt2;
        EnumC189288vt enumC189288vt3 = new EnumC189288vt("URGENT_WITH_H3_P3", 2);
        A0A = enumC189288vt3;
        EnumC189288vt enumC189288vt4 = new EnumC189288vt("URGENT_FRONT_WITH_H3_P3", 3);
        A08 = enumC189288vt4;
        EnumC189288vt enumC189288vt5 = new EnumC189288vt("URGENT_FRONT", 4);
        A06 = enumC189288vt5;
        EnumC189288vt enumC189288vt6 = new EnumC189288vt("URGENT", 5);
        A05 = enumC189288vt6;
        EnumC189288vt enumC189288vt7 = new EnumC189288vt("FRONT", 6);
        A03 = enumC189288vt7;
        EnumC189288vt enumC189288vt8 = new EnumC189288vt("BACK", 7);
        A02 = enumC189288vt8;
        EnumC189288vt enumC189288vt9 = new EnumC189288vt("UNSPECIFIED", 8);
        A04 = enumC189288vt9;
        EnumC189288vt[] enumC189288vtArr = {enumC189288vt, enumC189288vt2, enumC189288vt3, enumC189288vt4, enumC189288vt5, enumC189288vt6, enumC189288vt7, enumC189288vt8, enumC189288vt9};
        A01 = enumC189288vtArr;
        A00 = AbstractC269016z.A00(enumC189288vtArr);
    }

    public EnumC189288vt(String str, int i) {
    }

    public static EnumC189288vt valueOf(String str) {
        return (EnumC189288vt) Enum.valueOf(EnumC189288vt.class, str);
    }

    public static EnumC189288vt[] values() {
        return (EnumC189288vt[]) A01.clone();
    }
}
