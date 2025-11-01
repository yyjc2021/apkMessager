package p000X;

/* loaded from: classes5.dex */
public final class AAJ implements InterfaceC162087iA {
    public final C58829TdN A00 = (C58829TdN) C272118f.A01(163946);

    @Override // p000X.InterfaceC162087iA
    public boolean CtB(C51K c51k) {
        if ((c51k.A03.A01.A0J() ? EnumC106114yl.FOREGROUND : EnumC106114yl.BACKGROUND) != EnumC106114yl.BACKGROUND) {
            return false;
        }
        this.A00.trimToMinimum();
        return true;
    }
}
