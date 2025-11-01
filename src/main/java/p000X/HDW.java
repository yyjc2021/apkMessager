package p000X;

/* loaded from: classes7.dex */
public final class HDW implements Runnable {
    public static final String __redex_internal_original_name = "ContactPickerDelayingListFilter$3";
    public final /* synthetic */ C34799GfW A00;
    public final /* synthetic */ InterfaceC36365HPq A01;
    public final /* synthetic */ CharSequence A02;

    public HDW(C34799GfW c34799GfW, InterfaceC36365HPq interfaceC36365HPq, CharSequence charSequence) {
        this.A00 = c34799GfW;
        this.A02 = charSequence;
        this.A01 = interfaceC36365HPq;
    }

    @Override // java.lang.Runnable
    public void run() {
        C34799GfW c34799GfW = this.A00;
        CharSequence charSequence = this.A02;
        c34799GfW.A04 = null;
        c34799GfW.A00.AU0(new C35869H5h(this, 0), charSequence);
    }
}
