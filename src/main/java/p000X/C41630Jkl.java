package p000X;

/* renamed from: X.Jkl, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41630Jkl {
    public float A00;
    public float A01;
    public int A02;
    public C40782JSb A03;
    public C38288IEy A04;
    public InterfaceC44439Kwh A05;
    public C113475Ty A06;
    public boolean A07;

    public static final void A00(C41630Jkl c41630Jkl) {
        C113475Ty c113475Ty = c41630Jkl.A06;
        if (!c113475Ty.A0C()) {
            c113475Ty.A02();
        }
        C40782JSb c40782JSb = c41630Jkl.A03;
        c40782JSb.A02.cancel();
        c40782JSb.A01.cancel();
    }

    public static final void A01(C41630Jkl c41630Jkl) {
        InterfaceC44439Kwh interfaceC44439Kwh = c41630Jkl.A05;
        C38288IEy c38288IEy = c41630Jkl.A04;
        interfaceC44439Kwh.CVT(c38288IEy.A02, c38288IEy.A03, c38288IEy.A00);
    }
}
