package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.3lN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class EnumC78803lN {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC78803lN[] A01;
    public static final EnumC78803lN A02;
    public static final EnumC78803lN A03;
    public static final EnumC78803lN A04;
    public static final EnumC78803lN A05;
    public static final EnumC78803lN A06;

    static {
        EnumC78803lN enumC78803lN = new EnumC78803lN("NOTIFY_VIBRATE_DEFAULT", 0);
        A02 = enumC78803lN;
        EnumC78803lN enumC78803lN2 = new EnumC78803lN("NOTIFY_VIBRATE_SHORT", 1);
        A06 = enumC78803lN2;
        EnumC78803lN enumC78803lN3 = new EnumC78803lN("NOTIFY_VIBRATE_LONG", 2);
        A05 = enumC78803lN3;
        EnumC78803lN enumC78803lN4 = new EnumC78803lN("NOTIFY_VIBRATE_IMESSAGE", 3);
        A03 = enumC78803lN4;
        EnumC78803lN enumC78803lN5 = new EnumC78803lN("NOTIFY_VIBRATE_INCOMING_CALL", 4);
        A04 = enumC78803lN5;
        EnumC78803lN[] enumC78803lNArr = {enumC78803lN, enumC78803lN2, enumC78803lN3, enumC78803lN4, enumC78803lN5, new EnumC78803lN("INVALID_PATTERN", 5)};
        A01 = enumC78803lNArr;
        A00 = AbstractC269016z.A00(enumC78803lNArr);
    }

    public EnumC78803lN(String str, int i) {
    }

    public static EnumC78803lN valueOf(String str) {
        return (EnumC78803lN) Enum.valueOf(EnumC78803lN.class, str);
    }

    public static EnumC78803lN[] values() {
        return (EnumC78803lN[]) A01.clone();
    }
}
