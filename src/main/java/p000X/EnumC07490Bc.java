package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.0Bc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC07490Bc {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC07490Bc[] A01;
    public static final EnumC07490Bc A02;
    public static final EnumC07490Bc A03;
    public static final EnumC07490Bc A04;

    static {
        EnumC07490Bc enumC07490Bc = new EnumC07490Bc("START", 0);
        A02 = enumC07490Bc;
        EnumC07490Bc enumC07490Bc2 = new EnumC07490Bc("STOP", 1);
        A03 = enumC07490Bc2;
        EnumC07490Bc enumC07490Bc3 = new EnumC07490Bc("STOP_AND_RESET_REPLAY_CACHE", 2);
        A04 = enumC07490Bc3;
        EnumC07490Bc[] enumC07490BcArr = {enumC07490Bc, enumC07490Bc2, enumC07490Bc3};
        A01 = enumC07490BcArr;
        A00 = AbstractC269016z.A00(enumC07490BcArr);
    }

    public static EnumC07490Bc valueOf(String str) {
        return (EnumC07490Bc) Enum.valueOf(EnumC07490Bc.class, str);
    }

    public static EnumC07490Bc[] values() {
        return (EnumC07490Bc[]) A01.clone();
    }

    public EnumC07490Bc(String str, int i) {
    }
}
