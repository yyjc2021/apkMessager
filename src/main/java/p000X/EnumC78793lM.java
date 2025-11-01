package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.3lM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class EnumC78793lM {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC78793lM[] A01;
    public static final EnumC78793lM A02;
    public static final EnumC78793lM A03;

    static {
        EnumC78793lM enumC78793lM = new EnumC78793lM("DEFAULT_LIGHT", 0);
        A02 = enumC78793lM;
        EnumC78793lM enumC78793lM2 = new EnumC78793lM("INVALID_LIGHT", 1);
        A03 = enumC78793lM2;
        EnumC78793lM[] enumC78793lMArr = {enumC78793lM, enumC78793lM2};
        A01 = enumC78793lMArr;
        A00 = AbstractC269016z.A00(enumC78793lMArr);
    }

    public EnumC78793lM(String str, int i) {
    }

    public static EnumC78793lM valueOf(String str) {
        return (EnumC78793lM) Enum.valueOf(EnumC78793lM.class, str);
    }

    public static EnumC78793lM[] values() {
        return (EnumC78793lM[]) A01.clone();
    }
}
