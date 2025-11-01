package p000X;

import java.lang.ref.WeakReference;

/* renamed from: X.AMa */
/* loaded from: classes5.dex */
public final class C21420AMa implements InterfaceC22073Af9 {
    public final WeakReference A00;

    public C21420AMa(WeakReference weakReference) {
        this.A00 = weakReference;
    }

    @Override // p000X.InterfaceC22073Af9
    public void CQm(InterfaceC21908AcS interfaceC21908AcS) {
        C24750yX.A0G(interfaceC21908AcS, 1);
        C4H5 c4h5 = (C4H5) this.A00.get();
        if (c4h5 != null) {
            AbstractC165647oU.A1C(c4h5, interfaceC21908AcS);
        }
    }
}
