package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.1iu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class EnumC37081iu {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC37081iu[] A01;
    public static final EnumC37081iu A02;
    public static final EnumC37081iu A03;
    public static final EnumC37081iu A04;
    public static final EnumC37081iu A05;

    static {
        EnumC37081iu enumC37081iu = new EnumC37081iu("LOAD_MORE_AUTOMATICALLY_DISABLED", 0);
        A03 = enumC37081iu;
        EnumC37081iu enumC37081iu2 = new EnumC37081iu("LOAD_MORE_AUTOMATICALLY_ENABLED", 1);
        A04 = enumC37081iu2;
        EnumC37081iu enumC37081iu3 = new EnumC37081iu("LOADING", 2);
        A02 = enumC37081iu3;
        EnumC37081iu enumC37081iu4 = new EnumC37081iu("NO_MORE_DATA", 3);
        A05 = enumC37081iu4;
        EnumC37081iu[] enumC37081iuArr = {enumC37081iu, enumC37081iu2, enumC37081iu3, enumC37081iu4};
        A01 = enumC37081iuArr;
        A00 = AbstractC269016z.A00(enumC37081iuArr);
    }

    public EnumC37081iu(String str, int i) {
    }

    public static EnumC37081iu valueOf(String str) {
        return (EnumC37081iu) Enum.valueOf(EnumC37081iu.class, str);
    }

    public static EnumC37081iu[] values() {
        return (EnumC37081iu[]) A01.clone();
    }
}
