package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.5Ac, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C109075Ac implements InterfaceC163557ke {
    public C23948BRz A00;
    public C27010CnM A01;
    public MigColorScheme A02;

    @Override // p000X.InterfaceC163557ke
    public boolean Bak(InterfaceC163557ke interfaceC163557ke) {
        if (!(interfaceC163557ke instanceof C109075Ac)) {
            return false;
        }
        C109075Ac c109075Ac = (C109075Ac) interfaceC163557ke;
        return C24750yX.areEqual(this.A00, c109075Ac.A00) && C24750yX.areEqual(this.A02, c109075Ac.A02);
    }

    @Override // p000X.InterfaceC163557ke
    public long getId() {
        return this.A00.A03.hashCode();
    }
}
