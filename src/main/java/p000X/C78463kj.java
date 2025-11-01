package p000X;

import java.util.List;

/* renamed from: X.3kj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C78463kj extends C48U {
    public int A00;
    public List A01;
    public List A02;

    @Override // p000X.InterfaceC877646s
    public C29L Auj() {
        return C29L.A09;
    }

    @Override // p000X.InterfaceC877646s
    public String BO4() {
        return "COMBINED_ONLINE_NOW";
    }

    @Override // p000X.InterfaceC877646s
    public boolean Baq(InterfaceC877646s interfaceC877646s) {
        C24750yX.A0G(interfaceC877646s, 0);
        if (!(interfaceC877646s instanceof C78463kj)) {
            return false;
        }
        C78463kj c78463kj = (C78463kj) interfaceC877646s;
        return C24750yX.areEqual(this.A02, c78463kj.A02) && C24750yX.areEqual(this.A01, c78463kj.A01) && this.A00 == c78463kj.A00;
    }
}
