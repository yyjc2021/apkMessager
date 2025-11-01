package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class SUO {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ SUO[] A01;
    public static final SUO A02;
    public static final SUO A03;
    public static final SUO A04;
    public static final SUO A05;
    public static final SUO A06;
    public static final SUO A07;

    static {
        SUO suo = new SUO("A", 0);
        A02 = suo;
        SUO suo2 = new SUO("B", 1);
        A03 = suo2;
        SUO suo3 = new SUO("C", 2);
        A04 = suo3;
        SUO suo4 = new SUO("D", 3);
        A05 = suo4;
        SUO suo5 = new SUO("E", 4);
        A07 = suo5;
        SUO suo6 = new SUO("Drawable", 5);
        A06 = suo6;
        SUO[] suoArr = {suo, suo2, suo3, suo4, suo5, suo6};
        A01 = suoArr;
        A00 = AbstractC269016z.A00(suoArr);
    }

    public SUO(String str, int i) {
    }

    public static SUO valueOf(String str) {
        return (SUO) Enum.valueOf(SUO.class, str);
    }

    public static SUO[] values() {
        return (SUO[]) A01.clone();
    }
}
