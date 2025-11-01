package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class CLX {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ CLX[] A01;
    public static final CLX A02;
    public static final CLX A03;
    public final EnumC25898CIw contactRowsType;
    public final int titleResId;

    static {
        CLX clx = new CLX(EnumC25898CIw.A03, "MEMBERS", 0, 2132023370);
        A03 = clx;
        CLX clx2 = new CLX(EnumC25898CIw.A02, "ADMINS", 1, 2132023378);
        A02 = clx2;
        CLX[] clxArr = {clx, clx2};
        A01 = clxArr;
        A00 = AbstractC269016z.A00(clxArr);
    }

    public CLX(EnumC25898CIw enumC25898CIw, String str, int i, int i2) {
        this.titleResId = i2;
        this.contactRowsType = enumC25898CIw;
    }

    public static CLX valueOf(String str) {
        return (CLX) Enum.valueOf(CLX.class, str);
    }

    public static CLX[] values() {
        return (CLX[]) A01.clone();
    }
}
