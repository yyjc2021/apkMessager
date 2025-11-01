package p000X;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class LBJ implements InterfaceC50449OTe {
    public static final /* synthetic */ LBJ[] A00;
    public static final LBJ A01;
    public final String mValue = "p2p";

    static {
        LBJ lbj = new LBJ();
        A01 = lbj;
        A00 = new LBJ[]{lbj};
    }

    public static LBJ valueOf(String str) {
        return (LBJ) Enum.valueOf(LBJ.class, str);
    }

    public static LBJ[] values() {
        return (LBJ[]) A00.clone();
    }

    @Override // p000X.InterfaceC50449OTe
    public /* bridge */ /* synthetic */ Object getValue() {
        return this.mValue;
    }
}
