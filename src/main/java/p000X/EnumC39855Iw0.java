package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Iw0, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39855Iw0 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39855Iw0[] A01;
    public static final EnumC39855Iw0 A02;
    public static final EnumC39855Iw0 A03;
    public final EnumC41571rt usageColor;

    static {
        EnumC39855Iw0 enumC39855Iw0 = new EnumC39855Iw0(EnumC41571rt.A29, "DEFAULT", 0);
        A03 = enumC39855Iw0;
        EnumC39855Iw0 enumC39855Iw02 = new EnumC39855Iw0(EnumC41571rt.A0G, "DEEMPHASIZED", 1);
        A02 = enumC39855Iw02;
        EnumC39855Iw0[] enumC39855Iw0Arr = {enumC39855Iw0, enumC39855Iw02};
        A01 = enumC39855Iw0Arr;
        A00 = AbstractC269016z.A00(enumC39855Iw0Arr);
    }

    public EnumC39855Iw0(EnumC41571rt enumC41571rt, String str, int i) {
        this.usageColor = enumC41571rt;
    }

    public static EnumC39855Iw0 valueOf(String str) {
        return (EnumC39855Iw0) Enum.valueOf(EnumC39855Iw0.class, str);
    }

    public static EnumC39855Iw0[] values() {
        return (EnumC39855Iw0[]) A01.clone();
    }
}
