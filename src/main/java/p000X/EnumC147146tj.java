package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.6tj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class EnumC147146tj {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC147146tj[] A01;
    public static final EnumC147146tj A02;
    public static final EnumC147146tj A03;
    public static final EnumC147146tj A04;
    public static final EnumC147146tj A05;
    public static final EnumC147146tj A06;
    public static final EnumC147146tj A07;
    public static final EnumC147146tj A08;
    public static final EnumC147146tj A09;
    public static final EnumC147146tj A0A;
    public static final EnumC147146tj A0B;

    static {
        EnumC147146tj enumC147146tj = new EnumC147146tj("MESSENGER", 0);
        A06 = enumC147146tj;
        EnumC147146tj enumC147146tj2 = new EnumC147146tj("MESSENGER_TINCAN", 1);
        A07 = enumC147146tj2;
        EnumC147146tj enumC147146tj3 = new EnumC147146tj("COMMENTS", 2);
        A02 = enumC147146tj3;
        EnumC147146tj enumC147146tj4 = new EnumC147146tj("COMPOSER", 3);
        A05 = enumC147146tj4;
        EnumC147146tj enumC147146tj5 = new EnumC147146tj("POSTS", 4);
        A0A = enumC147146tj5;
        EnumC147146tj enumC147146tj6 = new EnumC147146tj("SMS", 5);
        A0B = enumC147146tj6;
        EnumC147146tj enumC147146tj7 = new EnumC147146tj("MONTAGE", 6);
        A08 = enumC147146tj7;
        EnumC147146tj enumC147146tj8 = new EnumC147146tj("NEO", 7);
        A09 = enumC147146tj8;
        EnumC147146tj enumC147146tj9 = new EnumC147146tj("COMMENTS_DRAWER", 8);
        A03 = enumC147146tj9;
        EnumC147146tj enumC147146tj10 = new EnumC147146tj("COMMENTS_WITH_VISUALS", 9);
        A04 = enumC147146tj10;
        EnumC147146tj[] enumC147146tjArr = {enumC147146tj, enumC147146tj2, enumC147146tj3, enumC147146tj4, enumC147146tj5, enumC147146tj6, enumC147146tj7, enumC147146tj8, enumC147146tj9, enumC147146tj10, new EnumC147146tj("STORY_VIEWER_FUN_FORMATS", 10)};
        A01 = enumC147146tjArr;
        A00 = AbstractC269016z.A00(enumC147146tjArr);
    }

    public EnumC147146tj(String str, int i) {
    }

    public static EnumC147146tj valueOf(String str) {
        return (EnumC147146tj) Enum.valueOf(EnumC147146tj.class, str);
    }

    public static EnumC147146tj[] values() {
        return (EnumC147146tj[]) A01.clone();
    }
}
