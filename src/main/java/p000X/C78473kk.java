package p000X;

import java.util.List;
import java.util.Map;

/* renamed from: X.3kk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C78473kk extends C48U {
    public int A00;
    public List A01;
    public Map A02;
    public boolean A03;

    @Override // p000X.InterfaceC877646s
    public C29L Auj() {
        return C29L.A0A;
    }

    @Override // p000X.InterfaceC877646s
    public String BO4() {
        return "COMBINED_SEE_MORE";
    }

    @Override // p000X.InterfaceC877646s
    public boolean Baq(InterfaceC877646s interfaceC877646s) {
        C24750yX.A0G(interfaceC877646s, 0);
        if (!(interfaceC877646s instanceof C78473kk)) {
            return false;
        }
        C78473kk c78473kk = (C78473kk) interfaceC877646s;
        return C24750yX.areEqual(this.A01, c78473kk.A01) && C24750yX.areEqual(this.A02, c78473kk.A02) && this.A03 == c78473kk.A03 && this.A00 == c78473kk.A00;
    }
}
