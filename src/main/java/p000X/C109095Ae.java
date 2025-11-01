package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.5Ae, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C109095Ae implements InterfaceC163557ke {
    public long A00;
    public C27313CsT A01;
    public MigColorScheme A02;
    public InterfaceC164647mX A03;

    @Override // p000X.InterfaceC163557ke
    public boolean Bak(InterfaceC163557ke interfaceC163557ke) {
        if (!(interfaceC163557ke instanceof C109095Ae)) {
            return false;
        }
        C109095Ae c109095Ae = (C109095Ae) interfaceC163557ke;
        return C24750yX.areEqual(this.A03, c109095Ae.A03) && C24750yX.areEqual(this.A02, c109095Ae.A02);
    }

    @Override // p000X.InterfaceC163557ke
    public long getId() {
        return this.A00;
    }
}
