package p000X;

/* loaded from: classes9.dex */
public final class OE1 implements Runnable {
    public static final String __redex_internal_original_name = "GameSessionContextManager$2";
    public final /* synthetic */ NH0 A00;
    public final /* synthetic */ N3O A01;
    public final /* synthetic */ String A02;

    public OE1(NH0 nh0, N3O n3o, String str) {
        this.A00 = nh0;
        this.A01 = n3o;
        this.A02 = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public void run() {
        N3O n3o = this.A01;
        C48215Mw4 c48215Mw4 = n3o.A01;
        if (c48215Mw4 != null) {
            NH0 nh0 = this.A00;
            nh0.A09 = c48215Mw4;
            nh0.A0P = AnonymousClass001.A1O(c48215Mw4.A11 ? !c48215Mw4.A0t : C0DB.A00(c48215Mw4.A0N));
        }
        NH0 nh02 = this.A00;
        OYC oyc = nh02.A07;
        if (oyc != null) {
            oyc.C7K(n3o, this.A02);
        }
        nh02.A0N = n3o.A0C;
    }
}
