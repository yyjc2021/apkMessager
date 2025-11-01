package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Iu2, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39733Iu2 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39733Iu2[] A01;
    public static final EnumC39733Iu2 A02;
    public static final EnumC39733Iu2 A03;

    static {
        EnumC39733Iu2 enumC39733Iu2 = new EnumC39733Iu2("DEFAULT", 0);
        A02 = enumC39733Iu2;
        EnumC39733Iu2 enumC39733Iu22 = new EnumC39733Iu2("EXPANDED", 1);
        A03 = enumC39733Iu22;
        EnumC39733Iu2[] enumC39733Iu2Arr = {enumC39733Iu2, enumC39733Iu22};
        A01 = enumC39733Iu2Arr;
        A00 = AbstractC269016z.A00(enumC39733Iu2Arr);
    }

    public EnumC39733Iu2(String str, int i) {
    }

    public static EnumC39733Iu2 valueOf(String str) {
        return (EnumC39733Iu2) Enum.valueOf(EnumC39733Iu2.class, str);
    }

    public static EnumC39733Iu2[] values() {
        return (EnumC39733Iu2[]) A01.clone();
    }
}
