package p000X;

import java.lang.ref.WeakReference;

/* loaded from: classes10.dex */
public final class R4M implements InterfaceC21937Acw {
    public WeakReference A00;

    @Override // p000X.InterfaceC21937Acw
    public void CvW(InterfaceC55820RqG interfaceC55820RqG, InterfaceC55821RqH interfaceC55821RqH) {
        boolean z;
        R4H r4h = (R4H) this.A00.get();
        if (r4h != null) {
            if (interfaceC55821RqH != null) {
                C52831PuA c52831PuA = r4h.A08;
                synchronized (c52831PuA.A05) {
                    z = c52831PuA.A06;
                }
                if (z) {
                    InterfaceC56148Rwn interfaceC56148Rwn = r4h.A03;
                    if (interfaceC56148Rwn != null) {
                        interfaceC56148Rwn.CPI(interfaceC55820RqG, interfaceC55821RqH);
                        return;
                    }
                    return;
                }
            }
            r4h.A08.A00("failed to renderer event");
        }
    }
}
