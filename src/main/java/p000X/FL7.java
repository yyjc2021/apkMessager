package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class FL7 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ FL7[] A01;
    public static final FL7 A02;
    public static final FL7 A03;
    public static final FL7 A04;
    public static final FL7 A05;
    public static final FL7 A06;
    public static final FL7 A07;
    public static final FL7 A08;
    public static final FL7 A09;
    public static final FL7 A0A;

    static {
        FL7 fl7 = new FL7("ALL_FRIENDS", 0);
        A02 = fl7;
        FL7 fl72 = new FL7("MUTUAL_FRIENDS", 1);
        A06 = fl72;
        FL7 fl73 = new FL7("RECENTLY_ADDED_FRIENDS", 2);
        A09 = fl73;
        FL7 fl74 = new FL7("SUGGESTIONS", 3);
        A0A = fl74;
        FL7 fl75 = new FL7("FLYOUT_LIKER", 4);
        A03 = fl75;
        FL7 fl76 = new FL7("REACTORS", 5);
        A08 = fl76;
        FL7 fl77 = new FL7("FOLLOWERS", 6);
        A04 = fl77;
        FL7 fl78 = new FL7("FOLLOWING", 7);
        A05 = fl78;
        FL7 fl79 = new FL7("PROFILE_FRIENDS", 8);
        A07 = fl79;
        FL7[] fl7Arr = {fl7, fl72, fl73, fl74, fl75, fl76, fl77, fl78, fl79, new FL7("THINGS_IN_COMMON", 9)};
        A01 = fl7Arr;
        A00 = AbstractC269016z.A00(fl7Arr);
    }

    public FL7(String str, int i) {
    }

    public static FL7 valueOf(String str) {
        return (FL7) Enum.valueOf(FL7.class, str);
    }

    public static FL7[] values() {
        return (FL7[]) A01.clone();
    }
}
