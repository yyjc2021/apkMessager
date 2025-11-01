package p000X;

/* renamed from: X.KUs, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC43018KUs implements Runnable {
    public static final String __redex_internal_original_name = "MessengerLiteCameraController$onTextEditComplete$1";
    public final /* synthetic */ C41793Jng A00;
    public final /* synthetic */ String A01;

    public RunnableC43018KUs(C41793Jng c41793Jng, String str) {
        this.A00 = c41793Jng;
        this.A01 = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        R3N r3n = this.A00.A0M;
        if (r3n != null) {
            String str = this.A01;
            InterfaceC44215Ksx interfaceC44215Ksx = r3n.A0C.A01;
            if (interfaceC44215Ksx != null) {
                interfaceC44215Ksx.onTextEditComplete(str);
            }
        }
    }
}
