package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.CJw, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class EnumC25924CJw {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC25924CJw[] A01;
    public static final EnumC25924CJw A02;
    public static final EnumC25924CJw A03;
    public static final EnumC25924CJw A04;
    public static final EnumC25924CJw A05;

    static {
        EnumC25924CJw enumC25924CJw = new EnumC25924CJw("EMPTY", 0);
        A02 = enumC25924CJw;
        EnumC25924CJw enumC25924CJw2 = new EnumC25924CJw("ERROR", 1);
        A03 = enumC25924CJw2;
        EnumC25924CJw enumC25924CJw3 = new EnumC25924CJw("LOADING", 2);
        A05 = enumC25924CJw3;
        EnumC25924CJw enumC25924CJw4 = new EnumC25924CJw("LOADED", 3);
        A04 = enumC25924CJw4;
        EnumC25924CJw[] enumC25924CJwArr = {enumC25924CJw, enumC25924CJw2, enumC25924CJw3, enumC25924CJw4};
        A01 = enumC25924CJwArr;
        A00 = AbstractC269016z.A00(enumC25924CJwArr);
    }

    public EnumC25924CJw(String str, int i) {
    }

    public static EnumC25924CJw valueOf(String str) {
        return (EnumC25924CJw) Enum.valueOf(EnumC25924CJw.class, str);
    }

    public static EnumC25924CJw[] values() {
        return (EnumC25924CJw[]) A01.clone();
    }
}
