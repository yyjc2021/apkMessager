package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class COE implements InterfaceC30086E7x {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ COE[] A01;
    public static final COE A02;
    public static final COE A03;
    public final boolean isShowing;

    static {
        COE coe = new COE("OPEN", 0, true);
        A03 = coe;
        COE coe2 = new COE("CLOSED", 1, false);
        A02 = coe2;
        COE[] coeArr = {coe, coe2};
        A01 = coeArr;
        A00 = AbstractC269016z.A00(coeArr);
    }

    public COE(String str, int i, boolean z) {
        this.isShowing = z;
    }

    public static COE valueOf(String str) {
        return (COE) Enum.valueOf(COE.class, str);
    }

    public static COE[] values() {
        return (COE[]) A01.clone();
    }

    @Override // p000X.InterfaceC30086E7x
    public boolean BbF() {
        return this.isShowing;
    }
}
