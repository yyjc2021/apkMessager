package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.5Dw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C110055Dw extends C0JW implements InterfaceC162297iV {
    public C32825Fcs A00;
    public MigColorScheme A01;
    public String A02;

    @Override // p000X.InterfaceC162297iV
    public boolean Bao(InterfaceC162297iV interfaceC162297iV) {
        if (!(interfaceC162297iV instanceof C110055Dw)) {
            return false;
        }
        C110055Dw c110055Dw = (C110055Dw) interfaceC162297iV;
        return C24750yX.areEqual(c110055Dw.A01, this.A01) && C24750yX.areEqual(c110055Dw.A02, this.A02);
    }
}
