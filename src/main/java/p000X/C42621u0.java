package p000X;

/* renamed from: X.1u0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C42621u0 extends AbstractC63382tr {
    public static final C42621u0 A00 = new C42621u0();

    @Override // p000X.AbstractC63382tr
    public void dispatch(InterfaceC09530Lf interfaceC09530Lf, Runnable runnable) {
        C43271vG c43271vG = (C43271vG) interfaceC09530Lf.get(C43271vG.A01);
        if (c43271vG == null) {
            throw AnonymousClass001.A0q("Dispatchers.Unconfined.dispatch function can only be used by the yield function. If you wrap Unconfined dispatcher in your code, make sure you properly delegate isDispatchNeeded and dispatch calls.");
        }
        c43271vG.A00 = true;
    }

    @Override // p000X.AbstractC63382tr
    public boolean isDispatchNeeded(InterfaceC09530Lf interfaceC09530Lf) {
        return false;
    }

    @Override // p000X.AbstractC63382tr
    public AbstractC63382tr limitedParallelism(int i, String str) {
        throw AnonymousClass001.A0q("limitedParallelism is not supported for Dispatchers.Unconfined");
    }

    @Override // p000X.AbstractC63382tr
    public String toString() {
        return "Dispatchers.Unconfined";
    }
}
