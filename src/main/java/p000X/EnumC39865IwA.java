package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.IwA, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39865IwA {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39865IwA[] A01;
    public static final EnumC39865IwA A02;
    public static final EnumC39865IwA A03;
    public final EnumC41571rt iconColor;

    static {
        EnumC39865IwA enumC39865IwA = new EnumC39865IwA(EnumC41571rt.A1x, "SECONDARY_ICON", 0);
        A03 = enumC39865IwA;
        EnumC39865IwA enumC39865IwA2 = new EnumC39865IwA(EnumC41571rt.A01, "ACCENT", 1);
        A02 = enumC39865IwA2;
        EnumC39865IwA[] enumC39865IwAArr = {enumC39865IwA, enumC39865IwA2, new EnumC39865IwA(EnumC41571rt.A0z, "NEGATIVE", 2)};
        A01 = enumC39865IwAArr;
        A00 = AbstractC269016z.A00(enumC39865IwAArr);
    }

    public EnumC39865IwA(EnumC41571rt enumC41571rt, String str, int i) {
        this.iconColor = enumC41571rt;
    }

    public static EnumC39865IwA valueOf(String str) {
        return (EnumC39865IwA) Enum.valueOf(EnumC39865IwA.class, str);
    }

    public static EnumC39865IwA[] values() {
        return (EnumC39865IwA[]) A01.clone();
    }
}
