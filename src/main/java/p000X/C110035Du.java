package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.5Du, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C110035Du implements InterfaceC162297iV {
    public MigColorScheme A00;
    public String A01;
    public String A02;

    @Override // p000X.InterfaceC162297iV
    public boolean Bao(InterfaceC162297iV interfaceC162297iV) {
        if (interfaceC162297iV == null || !C24750yX.areEqual(interfaceC162297iV.getClass(), C110035Du.class)) {
            return false;
        }
        C110035Du c110035Du = (C110035Du) interfaceC162297iV;
        return C24750yX.areEqual(this.A02, c110035Du.A02) && C24750yX.areEqual(this.A01, c110035Du.A01) && C24750yX.areEqual(this.A00, c110035Du.A00);
    }
}
