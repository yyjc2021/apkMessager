package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.5AS, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5AS implements InterfaceC163557ke {
    public S2B A00;
    public MigColorScheme A01;
    public CharSequence A02;
    public boolean A03;

    @Override // p000X.InterfaceC163557ke
    public boolean Bak(InterfaceC163557ke interfaceC163557ke) {
        if (interfaceC163557ke instanceof C5AS) {
            if (interfaceC163557ke != this) {
                C5AS c5as = (C5AS) interfaceC163557ke;
                if (!C24750yX.areEqual(this.A02, c5as.A02) || this.A03 != c5as.A03 || !C24750yX.areEqual(this.A01, c5as.A01)) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // p000X.InterfaceC163557ke
    public long getId() {
        return C0CV.A02(C5AS.class, this.A02, Boolean.valueOf(this.A03), this.A01);
    }
}
