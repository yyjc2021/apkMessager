package p000X;

/* renamed from: X.0cD */
/* loaded from: classes.dex */
public final class C13660cD implements InterfaceC13520by, InterfaceC09170Jg {
    public InterfaceC24090wu A00;
    public C04O A01;
    public C04O A02;
    public C04O A03;

    @Override // p000X.InterfaceC13520by
    public void AEK(AbstractC13570c4 abstractC13570c4, StackTraceElement[] stackTraceElementArr) {
        if (abstractC13570c4 instanceof C13620c9) {
            C13620c9 c13620c9 = (C13620c9) abstractC13570c4;
            C04O c04o = this.A02;
            if (c04o != null) {
                c13620c9.A06 = c04o.name();
            }
            C04O c04o2 = this.A03;
            if (c04o2 != null) {
                c13620c9.A0C = c04o2.name();
            }
            C04O c04o3 = this.A01;
            if (c04o3 != null) {
                c13620c9.A04 = c04o3.name();
            }
        }
    }

    @Override // p000X.InterfaceC13520by
    public void DHL() {
    }

    @Override // p000X.InterfaceC13520by
    public String getName() {
        return "memory_red";
    }

    @Override // p000X.InterfaceC09840My
    public void BoP(C04O c04o) {
        this.A01 = c04o;
    }

    @Override // p000X.C0JR
    public void CAh(C04O c04o) {
        this.A02 = c04o;
    }

    @Override // p000X.C0KZ
    public void CZ6(C04O c04o) {
        this.A03 = c04o;
    }
}
