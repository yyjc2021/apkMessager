package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class MFW {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ MFW[] A01;
    public static final MFW A02;
    public static final MFW A03;

    static {
        MFW mfw = new MFW("ALL", 0);
        A02 = mfw;
        MFW mfw2 = new MFW("SHOPPING", 1);
        A03 = mfw2;
        MFW[] mfwArr = {mfw, mfw2};
        A01 = mfwArr;
        A00 = AbstractC269016z.A00(mfwArr);
    }

    public MFW(String str, int i) {
    }

    public static MFW valueOf(String str) {
        return (MFW) Enum.valueOf(MFW.class, str);
    }

    public static MFW[] values() {
        return (MFW[]) A01.clone();
    }
}
