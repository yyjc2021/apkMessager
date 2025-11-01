package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class MFX {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ MFX[] A01;
    public static final MFX A02;
    public static final MFX A03;

    static {
        MFX mfx = new MFX("NEW_OCOE_TAB", 0);
        A02 = mfx;
        MFX mfx2 = new MFX("TABS_NUX", 1);
        A03 = mfx2;
        MFX[] mfxArr = {mfx, mfx2};
        A01 = mfxArr;
        A00 = AbstractC269016z.A00(mfxArr);
    }

    public MFX(String str, int i) {
    }

    public static MFX valueOf(String str) {
        return (MFX) Enum.valueOf(MFX.class, str);
    }

    public static MFX[] values() {
        return (MFX[]) A01.clone();
    }
}
