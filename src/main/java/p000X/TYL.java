package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class TYL implements InterfaceC60157UBm {
    public TYL() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.U7F
    public /* bridge */ /* synthetic */ InterfaceC60137UAc DKH(InterfaceC60042U5c interfaceC60042U5c) {
        TYY tyy = new TYY();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return tyy;
    }

    @Override // p000X.InterfaceC60157UBm
    public InterfaceC60158UBn DKI(InterfaceC60042U5c interfaceC60042U5c) {
        TYY tyy = new TYY();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return tyy;
    }

    public boolean equals(Object obj) {
        return obj instanceof TYL;
    }

    public int hashCode() {
        return 0;
    }
}
