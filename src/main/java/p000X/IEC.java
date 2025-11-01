package p000X;

/* loaded from: classes8.dex */
public final class IEC extends C4M2 {
    public C0Js A00;
    public C54Z A01;

    @Override // p000X.C4M2, p000X.InterfaceC90054Ia
    public void CPX(String str) {
        C54Z c54z = this.A01;
        this.A00.now();
        c54z.A0M = str;
    }

    @Override // p000X.C4M2, p000X.InterfaceC90054Ia
    public void CPj(C2CD c2cd, String str, Throwable th, boolean z) {
        C54Z c54z = this.A01;
        this.A00.now();
        c54z.A0F = c2cd;
        c54z.A0M = str;
    }

    @Override // p000X.C4M2, p000X.InterfaceC90054Ia
    public void CPq(C2CD c2cd, Object obj, String str, boolean z) {
        C54Z c54z = this.A01;
        this.A00.now();
        c54z.A0F = c2cd;
        c54z.A0D = obj;
        c54z.A0M = str;
    }

    @Override // p000X.C4M2, p000X.InterfaceC90054Ia
    public void CPs(C2CD c2cd, String str, boolean z) {
        C54Z c54z = this.A01;
        this.A00.now();
        c54z.A0F = c2cd;
        c54z.A0M = str;
    }
}
