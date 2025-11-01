package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class CLW {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ CLW[] A01;
    public static final CLW A02;
    public static final CLW A03;
    public final int requireCapability;
    public final int titleRes;

    static {
        CLW clw = new CLW("THEMES", 0, 2132034257, 6);
        A03 = clw;
        CLW clw2 = new CLW("QUICK_REACTION", 1, 2132034256, 7);
        A02 = clw2;
        CLW[] clwArr = {clw, clw2, new CLW("WORD_EFFECTS", 2, 2132034259, 80)};
        A01 = clwArr;
        A00 = AbstractC269016z.A00(clwArr);
    }

    public CLW(String str, int i, int i2, int i3) {
        this.titleRes = i2;
        this.requireCapability = i3;
    }

    public static CLW valueOf(String str) {
        return (CLW) Enum.valueOf(CLW.class, str);
    }

    public static CLW[] values() {
        return (CLW[]) A01.clone();
    }
}
