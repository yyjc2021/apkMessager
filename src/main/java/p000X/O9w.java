package p000X;

/* loaded from: classes9.dex */
public final class O9w implements Runnable {
    public static final String __redex_internal_original_name = "BKBloksActionDispatchAsyncImpl$evaluate$1";
    public final /* synthetic */ C36624HaZ A00;
    public final /* synthetic */ InterfaceC44543KyP A01;

    public O9w(C36624HaZ c36624HaZ, InterfaceC44543KyP interfaceC44543KyP) {
        this.A00 = c36624HaZ;
        this.A01 = interfaceC44543KyP;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C118825ig c118825ig;
        C36624HaZ c36624HaZ = this.A00;
        if (!C2IO.A03() || (c118825ig = (C118825ig) c36624HaZ.A0C.get()) == null) {
            return;
        }
        InterfaceC44543KyP interfaceC44543KyP = this.A01;
        AbstractC36680HbT.A00(AbstractC36765Hcv.A00(c118825ig, interfaceC44543KyP, c36624HaZ.A0D), C44871L9k.A01, interfaceC44543KyP);
    }
}
