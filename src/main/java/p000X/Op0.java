package p000X;

import kotlin.enums.EnumEntries;

/* loaded from: classes10.dex */
public final class Op0 extends Enum {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ Op0[] A01;
    public static final Op0 A02;
    public static final Op0 A03;

    static {
        Op0 op0 = new Op0("NONE", 0);
        A03 = op0;
        Op0 op02 = new Op0("MIRROR_HORIZONTALLY", 1);
        A02 = op02;
        Op0[] op0Arr = {op0, op02};
        A01 = op0Arr;
        A00 = AbstractC269016z.A00(op0Arr);
    }

    public Op0(String str, int i) {
        super(str, i);
    }

    public static Op0 valueOf(String str) {
        return (Op0) Enum.valueOf(Op0.class, str);
    }

    public static Op0[] values() {
        return (Op0[]) A01.clone();
    }
}
