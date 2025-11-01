package p000X;

/* loaded from: classes10.dex */
public final class ROH implements Runnable {
    public static final String __redex_internal_original_name = "ARFrameLiteRenderer$release$1";
    public final /* synthetic */ RBR A00;

    public ROH(RBR rbr) {
        this.A00 = rbr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC56156Rwv interfaceC56156Rwv = ((C51665OxI) this.A00.A0A).A07.A00;
        if (interfaceC56156Rwv instanceof InterfaceC56155Rwu) {
            ((InterfaceC56155Rwu) interfaceC56156Rwv).reset();
        }
    }
}
