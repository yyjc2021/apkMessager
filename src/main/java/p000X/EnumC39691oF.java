package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.1oF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class EnumC39691oF {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39691oF[] A01;
    public static final EnumC39691oF A02;
    public static final EnumC39691oF A03;
    public static final EnumC39691oF A04;
    public static final EnumC39691oF A05;

    static {
        EnumC39691oF enumC39691oF = new EnumC39691oF("EXCLUSIVE_BACKGROUND", 0);
        A02 = enumC39691oF;
        EnumC39691oF enumC39691oF2 = new EnumC39691oF("EXCLUSIVE_NORMAL", 1);
        A03 = enumC39691oF2;
        EnumC39691oF enumC39691oF3 = new EnumC39691oF("IDLE_BACKGROUND", 2);
        A04 = enumC39691oF3;
        EnumC39691oF enumC39691oF4 = new EnumC39691oF("NON_UI_THREAD", 3);
        A05 = enumC39691oF4;
        EnumC39691oF[] enumC39691oFArr = {enumC39691oF, enumC39691oF2, enumC39691oF3, enumC39691oF4};
        A01 = enumC39691oFArr;
        A00 = AbstractC269016z.A00(enumC39691oFArr);
    }

    public EnumC39691oF(String str, int i) {
    }

    public static EnumC39691oF valueOf(String str) {
        return (EnumC39691oF) Enum.valueOf(EnumC39691oF.class, str);
    }

    public static EnumC39691oF[] values() {
        return (EnumC39691oF[]) A01.clone();
    }
}
