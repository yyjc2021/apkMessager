package p000X;

/* loaded from: classes10.dex */
public final class RQ0 implements Runnable {
    public static final String __redex_internal_original_name = "CallbackWrapper$2";
    public final /* synthetic */ P3S A00;
    public final /* synthetic */ Exception A01;

    public RQ0(P3S p3s, Exception exc) {
        this.A00 = p3s;
        this.A01 = exc;
    }

    @Override // java.lang.Runnable
    public void run() {
        P3S p3s = this.A00;
        Exception exc = this.A01;
        InterfaceC22084AfR interfaceC22084AfR = p3s.A01;
        if (interfaceC22084AfR != null) {
            interfaceC22084AfR.onFailure(exc);
        }
    }
}
