package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.55i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class EnumC1080255i {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC1080255i[] A01;
    public static final EnumC1080255i A02;
    public static final EnumC1080255i A03;
    public static final EnumC1080255i A04;
    public static final EnumC1080255i A05;
    public static final EnumC1080255i A06;
    public static final EnumC1080255i A07;
    public static final EnumC1080255i A08;
    public static final EnumC1080255i A09;
    public static final EnumC1080255i A0A;
    public static final EnumC1080255i A0B;

    static {
        EnumC1080255i enumC1080255i = new EnumC1080255i("GAMES", 0);
        A05 = enumC1080255i;
        EnumC1080255i enumC1080255i2 = new EnumC1080255i("BOTS", 1);
        A02 = enumC1080255i2;
        EnumC1080255i enumC1080255i3 = new EnumC1080255i("DISCOVER_TAB", 2);
        A03 = enumC1080255i3;
        EnumC1080255i enumC1080255i4 = new EnumC1080255i("MESSAGE_SUBSCRIBE", 3);
        A06 = enumC1080255i4;
        EnumC1080255i enumC1080255i5 = new EnumC1080255i("MESSAGE_UNSUBSCRIBE", 4);
        A07 = enumC1080255i5;
        EnumC1080255i enumC1080255i6 = new EnumC1080255i("MESSENGER_KIDS_ENTRY", 5);
        A08 = enumC1080255i6;
        EnumC1080255i enumC1080255i7 = new EnumC1080255i("FORCED_FETCH_ADMINED_PAGES", 6);
        A04 = enumC1080255i7;
        EnumC1080255i enumC1080255i8 = new EnumC1080255i("PAGE_MESSAGES", 7);
        A0A = enumC1080255i8;
        EnumC1080255i enumC1080255i9 = new EnumC1080255i("PAGES_EXTENSIONS", 8);
        A09 = enumC1080255i9;
        EnumC1080255i enumC1080255i10 = new EnumC1080255i("UNKNOWN_OR_UNSET", 9);
        A0B = enumC1080255i10;
        EnumC1080255i[] enumC1080255iArr = {enumC1080255i, enumC1080255i2, enumC1080255i3, enumC1080255i4, enumC1080255i5, enumC1080255i6, enumC1080255i7, enumC1080255i8, enumC1080255i9, enumC1080255i10};
        A01 = enumC1080255iArr;
        A00 = AbstractC269016z.A00(enumC1080255iArr);
    }

    public EnumC1080255i(String str, int i) {
    }

    public static EnumC1080255i valueOf(String str) {
        return (EnumC1080255i) Enum.valueOf(EnumC1080255i.class, str);
    }

    public static EnumC1080255i[] values() {
        return (EnumC1080255i[]) A01.clone();
    }
}
