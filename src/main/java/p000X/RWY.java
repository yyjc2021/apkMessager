package p000X;

/* loaded from: classes10.dex */
public final class RWY implements Runnable, InterfaceC55779RpF {
    public static final String __redex_internal_original_name = "AsyncPoster";
    public C54054QnB A00;
    public QPP A01;

    @Override // p000X.InterfaceC55779RpF
    public void ARe(Object obj, C52823Pu2 c52823Pu2) {
        this.A01.A01(C53682QWp.A00(obj, c52823Pu2));
        this.A00.A04.execute(this);
    }

    @Override // java.lang.Runnable
    public void run() {
        C53682QWp c53682QWpA00 = this.A01.A00();
        if (c53682QWpA00 == null) {
            throw AnonymousClass001.A0P("No pending post available");
        }
        this.A00.A08(c53682QWpA00);
    }
}
