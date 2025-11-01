package p000X;

/* loaded from: classes5.dex */
public final class APS implements Runnable {
    public static final String __redex_internal_original_name = "CameraDevice$10$2";
    public final /* synthetic */ A72 A00;

    public APS(A72 a72) {
        this.A00 = a72;
    }

    @Override // java.lang.Runnable
    public void run() {
        A72 a72 = this.A00;
        C175088Ff c175088Ff = a72.A02;
        if (c175088Ff.A07()) {
            InterfaceC22015AeD interfaceC22015AeD = c175088Ff.A08;
            if (interfaceC22015AeD != null) {
                interfaceC22015AeD.C6Q(null, C0RG.A01);
                c175088Ff.A08.C6Q(null, C0RG.A0C);
            }
            C175088Ff.A02(c175088Ff);
            c175088Ff.A0B = false;
            C54057QnH c54057QnH = a72.A03;
            c54057QnH.A0B(null);
            c54057QnH.A0C(null);
            String str = c175088Ff.A0A;
            if (str != null) {
                c54057QnH.A0A(str);
            }
            C175088Ff.A04(c175088Ff, true);
        }
    }
}
