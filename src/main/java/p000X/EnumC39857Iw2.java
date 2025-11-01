package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Iw2, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39857Iw2 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39857Iw2[] A01;
    public static final EnumC39857Iw2 A02;
    public static final EnumC39857Iw2 A03;
    public final EnumC39877IwM horizontalAlignment;

    static {
        EnumC39857Iw2 enumC39857Iw2 = new EnumC39857Iw2(EnumC39877IwM.A03, "DEFAULT", 0);
        A02 = enumC39857Iw2;
        EnumC39857Iw2 enumC39857Iw22 = new EnumC39857Iw2(EnumC39877IwM.A04, "RIGHT", 1);
        A03 = enumC39857Iw22;
        EnumC39857Iw2[] enumC39857Iw2Arr = {enumC39857Iw2, enumC39857Iw22};
        A01 = enumC39857Iw2Arr;
        A00 = AbstractC269016z.A00(enumC39857Iw2Arr);
    }

    public EnumC39857Iw2(EnumC39877IwM enumC39877IwM, String str, int i) {
        this.horizontalAlignment = enumC39877IwM;
    }

    public static EnumC39857Iw2 valueOf(String str) {
        return (EnumC39857Iw2) Enum.valueOf(EnumC39857Iw2.class, str);
    }

    public static EnumC39857Iw2[] values() {
        return (EnumC39857Iw2[]) A01.clone();
    }
}
