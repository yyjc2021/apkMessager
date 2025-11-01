package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.4lZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class EnumC99924lZ {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC99924lZ[] A01;
    public static final EnumC99924lZ A02;
    public static final EnumC99924lZ A03;

    static {
        EnumC99924lZ enumC99924lZ = new EnumC99924lZ("FirstParty", 0);
        A02 = enumC99924lZ;
        EnumC99924lZ enumC99924lZ2 = new EnumC99924lZ("ThirdParty", 1);
        A03 = enumC99924lZ2;
        EnumC99924lZ[] enumC99924lZArr = {enumC99924lZ, enumC99924lZ2};
        A01 = enumC99924lZArr;
        A00 = AbstractC269016z.A00(enumC99924lZArr);
    }

    public EnumC99924lZ(String str, int i) {
    }

    public static EnumC99924lZ valueOf(String str) {
        return (EnumC99924lZ) Enum.valueOf(EnumC99924lZ.class, str);
    }

    public static EnumC99924lZ[] values() {
        return (EnumC99924lZ[]) A01.clone();
    }
}
