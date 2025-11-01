package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.25z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class EnumC472825z {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC472825z[] A01;
    public static final EnumC472825z A02;
    public static final EnumC472825z A03;

    static {
        EnumC472825z enumC472825z = new EnumC472825z("DGW", 0);
        A03 = enumC472825z;
        EnumC472825z enumC472825z2 = new EnumC472825z("CHATD", 1);
        A02 = enumC472825z2;
        EnumC472825z[] enumC472825zArr = {enumC472825z, enumC472825z2};
        A01 = enumC472825zArr;
        A00 = AbstractC269016z.A00(enumC472825zArr);
    }

    public EnumC472825z(String str, int i) {
    }

    public static EnumC472825z valueOf(String str) {
        return (EnumC472825z) Enum.valueOf(EnumC472825z.class, str);
    }

    public static EnumC472825z[] values() {
        return (EnumC472825z[]) A01.clone();
    }
}
