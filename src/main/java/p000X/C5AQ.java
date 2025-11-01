package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.5AQ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5AQ implements InterfaceC163557ke {
    public MigColorScheme A00;
    public CharSequence A01;
    public CharSequence A02;

    @Override // p000X.InterfaceC163557ke
    public boolean Bak(InterfaceC163557ke interfaceC163557ke) {
        if (!(interfaceC163557ke instanceof C5AQ)) {
            return false;
        }
        C5AQ c5aq = (C5AQ) interfaceC163557ke;
        return C24750yX.areEqual(this.A02, c5aq.A02) && C24750yX.areEqual(this.A01, c5aq.A01) && C24750yX.areEqual(this.A00, c5aq.A00);
    }

    @Override // p000X.InterfaceC163557ke
    public long getId() {
        return C0CV.A01(this.A02, this.A01, this.A00);
    }
}
