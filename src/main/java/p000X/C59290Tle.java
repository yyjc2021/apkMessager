package p000X;

/* renamed from: X.Tle */
/* loaded from: classes11.dex */
public final class C59290Tle implements InterfaceC78003jp {
    public InterfaceC78003jp A00;
    public TM3 A01;

    @Override // p000X.InterfaceC78003jp
    public void AGf() {
        this.A00.AGf();
    }

    @Override // p000X.InterfaceC78003jp, p000X.U8U
    public /* bridge */ /* synthetic */ void AOu(Object obj) {
        try {
            this.A00.AOu(obj);
        } catch (Throwable th) {
            this.A01.A01("ZeroDispatchError", AbstractC10760Rg.A0Z("Error on dispatching action ", AnonymousClass001.A0X(obj)), th);
        }
    }

    @Override // p000X.InterfaceC78003jp
    public Object BDG() {
        return this.A00.BDG();
    }

    @Override // p000X.InterfaceC78003jp
    public /* bridge */ /* synthetic */ Object getState() {
        return this.A00.getState();
    }
}
