package p000X;

/* renamed from: X.3ch, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C75233ch extends AbstractC63382tr {
    public static final C75233ch A00 = new C75233ch();
    public static final AbstractC63382tr A01 = AbstractC42501to.A00;

    @Override // p000X.AbstractC63382tr
    public void dispatch(InterfaceC09530Lf interfaceC09530Lf, Runnable runnable) {
        C24750yX.A0I(interfaceC09530Lf, runnable);
        A01.dispatch(interfaceC09530Lf, runnable);
    }

    @Override // p000X.AbstractC63382tr
    public boolean isDispatchNeeded(InterfaceC09530Lf interfaceC09530Lf) {
        C24750yX.A0G(interfaceC09530Lf, 0);
        return A01.isDispatchNeeded(interfaceC09530Lf);
    }
}
