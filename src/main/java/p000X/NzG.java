package p000X;

/* loaded from: classes9.dex */
public final class NzG implements InterfaceC44331Kur {

    /* renamed from: $t */
    public final int f2959$t;
    public final Object A00;
    public final String A01;

    public NzG(LT8 lt8, String str, int i) {
        this.f2959$t = i;
        this.A00 = lt8;
        this.A01 = str;
    }

    @Override // p000X.InterfaceC44331Kur
    public final void onFailure(Throwable th) {
        int i = this.f2959$t;
        LT8 lt8 = (LT8) this.A00;
        if (i != 0) {
            AbstractC44811L6q.A1N(lt8);
            NP2 np2 = lt8.A08;
            if (np2 != null) {
                np2.A0L("native_templates_error", AbstractC10760Rg.A0Z("Error rendering ", this.A01), th);
                return;
            }
            return;
        }
        AbstractC44811L6q.A1N(lt8);
        InterfaceC50565OYz interfaceC50565OYz = lt8.A0L;
        if (interfaceC50565OYz != null) {
            interfaceC50565OYz.Cmi(this.A01, "A network error has occurred", "NETWORK_FAILURE");
        }
        NP2 np22 = lt8.A08;
        if (np22 != null) {
            np22.A0L("native_templates_error", "Error rendering NT Generic Dialog", th);
        }
    }
}
