package p000X;

/* loaded from: classes7.dex */
public final class HC1 implements Runnable {
    public static final String __redex_internal_original_name = "MessengerPointOfInterestRepository$2";
    public final /* synthetic */ InterfaceC36416HRw A00;
    public final /* synthetic */ C34967GiK A01;

    public HC1(InterfaceC36416HRw interfaceC36416HRw, C34967GiK c34967GiK) {
        this.A01 = c34967GiK;
        this.A00 = interfaceC36416HRw;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.A00.onSuccess();
    }
}
