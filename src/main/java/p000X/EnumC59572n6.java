package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.2n6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class EnumC59572n6 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC59572n6[] A01;
    public static final EnumC59572n6 A02;
    public static final EnumC59572n6 A03;
    public static final EnumC59572n6 A04;

    static {
        EnumC59572n6 enumC59572n6 = new EnumC59572n6("LEGACY", 0);
        A02 = enumC59572n6;
        EnumC59572n6 enumC59572n62 = new EnumC59572n6("OMNISTORE", 1);
        A04 = enumC59572n62;
        EnumC59572n6 enumC59572n63 = new EnumC59572n6("MSYS", 2);
        A03 = enumC59572n63;
        EnumC59572n6[] enumC59572n6Arr = {enumC59572n6, enumC59572n62, enumC59572n63};
        A01 = enumC59572n6Arr;
        A00 = AbstractC269016z.A00(enumC59572n6Arr);
    }

    public EnumC59572n6(String str, int i) {
    }

    public static EnumC59572n6 valueOf(String str) {
        return (EnumC59572n6) Enum.valueOf(EnumC59572n6.class, str);
    }

    public static EnumC59572n6[] values() {
        return (EnumC59572n6[]) A01.clone();
    }
}
