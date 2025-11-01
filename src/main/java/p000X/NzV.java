package p000X;

/* loaded from: classes9.dex */
public abstract class NzV implements InterfaceC93444Ze {
    @Override // p000X.InterfaceC93444Ze
    public boolean Ac3(String str, String str2, boolean z) {
        return AqI(str2, z);
    }

    @Override // p000X.InterfaceC93444Ze
    public double AkP(String str, String str2, double d) {
        return d;
    }

    @Override // p000X.InterfaceC93444Ze
    public boolean AqI(String str, boolean z) {
        if (this instanceof M0U) {
            M0U m0u = (M0U) this;
            C24750yX.A0G(str, 0);
            if (str.equals("shouldEnableInitialThroughUnderlyingService")) {
                return m0u.A00;
            }
            if (str.equals("shouldEnableWriteIntsAsLongs")) {
                return false;
            }
        }
        return z;
    }

    @Override // p000X.InterfaceC93444Ze
    public int AqJ(String str, int i) {
        return i;
    }

    @Override // p000X.InterfaceC93444Ze
    public String AqK(String str, String str2) {
        return str2;
    }

    @Override // p000X.InterfaceC93444Ze
    public int Att(String str, String str2, int i) {
        return i;
    }

    @Override // p000X.InterfaceC93444Ze
    public String BGN(String str, String str2, String str3) {
        return str3;
    }
}
