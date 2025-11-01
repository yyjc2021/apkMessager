package p000X;

import java.util.Map;

/* renamed from: X.2FK */
/* loaded from: classes2.dex */
public final class C2FK implements InterfaceC90054Ia {
    public InterfaceC90054Ia A00;
    public boolean A01;

    public C2FK(int i) {
    }

    private boolean A00() {
        if (!this.A01) {
            synchronized (this) {
                if (!this.A01) {
                    this.A00 = (InterfaceC90054Ia) C272118f.A01(32831);
                    this.A01 = true;
                }
            }
        }
        return this.A00 != null;
    }

    @Override // p000X.InterfaceC876145y
    public void CMZ(String str, String str2, String str3) {
        InterfaceC90054Ia interfaceC90054Ia;
        if (!A00() || (interfaceC90054Ia = this.A00) == null) {
            return;
        }
        interfaceC90054Ia.CMZ(str, str2, str3);
    }

    @Override // p000X.InterfaceC876145y
    public void CMb(String str, String str2, Map map) {
        InterfaceC90054Ia interfaceC90054Ia;
        if (!A00() || (interfaceC90054Ia = this.A00) == null) {
            return;
        }
        interfaceC90054Ia.CMb(str, str2, map);
    }

    @Override // p000X.InterfaceC876145y
    public void CMd(String str, String str2, Throwable th, Map map) {
        InterfaceC90054Ia interfaceC90054Ia;
        if (!A00() || (interfaceC90054Ia = this.A00) == null) {
            return;
        }
        interfaceC90054Ia.CMd(str, str2, th, map);
    }

    @Override // p000X.InterfaceC876145y
    public void CMf(String str, String str2, Map map) {
        InterfaceC90054Ia interfaceC90054Ia;
        if (!A00() || (interfaceC90054Ia = this.A00) == null) {
            return;
        }
        interfaceC90054Ia.CMf(str, str2, map);
    }

    @Override // p000X.InterfaceC876145y
    public void CMh(String str, String str2) {
        InterfaceC90054Ia interfaceC90054Ia;
        if (!A00() || (interfaceC90054Ia = this.A00) == null) {
            return;
        }
        interfaceC90054Ia.CMh(str, str2);
    }

    @Override // p000X.InterfaceC90054Ia
    public void CPX(String str) {
        InterfaceC90054Ia interfaceC90054Ia;
        if (!A00() || (interfaceC90054Ia = this.A00) == null) {
            return;
        }
        interfaceC90054Ia.CPX(str);
    }

    @Override // p000X.InterfaceC90054Ia
    public void CPj(C2CD c2cd, String str, Throwable th, boolean z) {
        InterfaceC90054Ia interfaceC90054Ia;
        if (!A00() || (interfaceC90054Ia = this.A00) == null) {
            return;
        }
        interfaceC90054Ia.CPj(c2cd, str, th, z);
    }

    @Override // p000X.InterfaceC90054Ia
    public void CPq(C2CD c2cd, Object obj, String str, boolean z) {
        InterfaceC90054Ia interfaceC90054Ia;
        if (!A00() || (interfaceC90054Ia = this.A00) == null) {
            return;
        }
        interfaceC90054Ia.CPq(c2cd, obj, str, z);
    }

    @Override // p000X.InterfaceC90054Ia
    public void CPs(C2CD c2cd, String str, boolean z) {
        InterfaceC90054Ia interfaceC90054Ia;
        if (!A00() || (interfaceC90054Ia = this.A00) == null) {
            return;
        }
        interfaceC90054Ia.CPs(c2cd, str, z);
    }

    @Override // p000X.InterfaceC876145y
    public void Cbt(String str, String str2, boolean z) {
        InterfaceC90054Ia interfaceC90054Ia;
        if (!A00() || (interfaceC90054Ia = this.A00) == null) {
            return;
        }
        interfaceC90054Ia.Cbt(str, str2, z);
    }

    @Override // p000X.InterfaceC876145y
    public boolean Cri(String str) {
        InterfaceC90054Ia interfaceC90054Ia;
        if (!A00() || (interfaceC90054Ia = this.A00) == null) {
            return false;
        }
        return interfaceC90054Ia.Cri(str);
    }

    public C2FK() {
    }
}
