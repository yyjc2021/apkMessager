package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.PdZ, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class EnumC52149PdZ {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC52149PdZ[] A01;
    public static final EnumC52149PdZ A02;

    static {
        EnumC52149PdZ enumC52149PdZ = new EnumC52149PdZ("CIRCLE", 0);
        A02 = enumC52149PdZ;
        EnumC52149PdZ[] enumC52149PdZArr = {enumC52149PdZ, new EnumC52149PdZ("SQUARE", 1)};
        A01 = enumC52149PdZArr;
        A00 = AbstractC269016z.A00(enumC52149PdZArr);
    }

    public EnumC52149PdZ(String str, int i) {
    }

    public static EnumC52149PdZ valueOf(String str) {
        return (EnumC52149PdZ) Enum.valueOf(EnumC52149PdZ.class, str);
    }

    public static EnumC52149PdZ[] values() {
        return (EnumC52149PdZ[]) A01.clone();
    }
}
