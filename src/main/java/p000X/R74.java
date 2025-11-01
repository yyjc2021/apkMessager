package p000X;

import java.util.Map;

/* loaded from: classes10.dex */
public final class R74 implements InterfaceC22229Ai7 {
    public InterfaceC56158Rwx A00;

    @Override // p000X.InterfaceC22229Ai7
    public void A8h(String str, String str2) {
        InterfaceC56158Rwx interfaceC56158Rwx = this.A00;
        if (interfaceC56158Rwx != null) {
            interfaceC56158Rwx.BpH(19, str, str2);
        }
    }

    @Override // p000X.InterfaceC22229Ai7
    public InterfaceC56158Rwx Any() {
        InterfaceC56158Rwx interfaceC56158Rwx = this.A00;
        return interfaceC56158Rwx == null ? new C174988Ev() : interfaceC56158Rwx;
    }

    @Override // p000X.InterfaceC22229Ai7
    public void Bgh(String str) {
        InterfaceC56158Rwx interfaceC56158Rwx = this.A00;
        if (interfaceC56158Rwx != null) {
            interfaceC56158Rwx.C3f(19, str);
        }
    }

    @Override // p000X.InterfaceC22229Ai7
    public void Bgm(AbstractC52316PkX abstractC52316PkX, String str, String str2, String str3, String str4, Map map, long j) {
        InterfaceC56158Rwx interfaceC56158Rwx = this.A00;
        if (interfaceC56158Rwx != null) {
            interfaceC56158Rwx.Bgm(abstractC52316PkX, str, str2, str3, str4, map, j);
            if (abstractC52316PkX != null) {
                interfaceC56158Rwx.C3f(19, str);
            }
        }
    }

    @Override // p000X.InterfaceC22229Ai7
    public void Bgo(AbstractC52316PkX abstractC52316PkX, String str, String str2, String str3, String str4, String str5, long j) {
        InterfaceC56158Rwx interfaceC56158Rwx = this.A00;
        if (interfaceC56158Rwx != null) {
            interfaceC56158Rwx.Bgo(abstractC52316PkX, str, str2, str3, str4, str5, j);
        }
    }

    @Override // p000X.InterfaceC22229Ai7
    public void D3s(String str) {
        InterfaceC56158Rwx interfaceC56158Rwx = this.A00;
        if (interfaceC56158Rwx != null) {
            interfaceC56158Rwx.Adl().D6T(str);
        }
    }

    @Override // p000X.InterfaceC22229Ai7
    public void DBQ(String str, Throwable th) {
        InterfaceC56158Rwx interfaceC56158Rwx = this.A00;
        if (interfaceC56158Rwx != null) {
            interfaceC56158Rwx.DBO(str, th, false);
        }
    }
}
