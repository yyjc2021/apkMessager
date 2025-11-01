package p000X;

import java.util.HashMap;

/* renamed from: X.3q4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C81303q4 implements InterfaceC873444p {
    public final HashMap A00 = new HashMap();
    public final C28371Dz A01;

    public C81303q4(C28371Dz c28371Dz) {
        this.A01 = c28371Dz;
    }

    @Override // p000X.InterfaceC873444p
    public boolean Bc3() {
        return false;
    }

    @Override // p000X.InterfaceC873444p
    public void Chm(Runnable runnable, String str) {
        HashMap map = this.A00;
        RunnableC86233zu runnableC86233zu = new RunnableC86233zu(runnable, map);
        map.put(runnable, runnableC86233zu);
        submit(runnableC86233zu);
    }

    @Override // p000X.InterfaceC873444p
    public void Chq(Runnable runnable, String str) {
        throw AnonymousClass001.A0P("postAtFront is not supported for IdleExecutorHandler");
    }

    @Override // p000X.InterfaceC873444p
    public void Co1(Runnable runnable) {
        RunnableC86233zu runnableC86233zu = (RunnableC86233zu) this.A00.remove(runnable);
        if (runnableC86233zu != null) {
            runnableC86233zu.A00 = null;
        }
    }
}
