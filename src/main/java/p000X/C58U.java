package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.58U, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C58U implements InterfaceC163557ke {
    public MigColorScheme A00;
    public CharSequence A01;

    @Override // p000X.InterfaceC163557ke
    public boolean Bak(InterfaceC163557ke interfaceC163557ke) {
        if (!(interfaceC163557ke instanceof C58U)) {
            return false;
        }
        C58U c58u = (C58U) interfaceC163557ke;
        return C24750yX.areEqual(this.A01, c58u.A01) && C24750yX.areEqual(this.A00, c58u.A00);
    }

    @Override // p000X.InterfaceC163557ke
    public long getId() {
        return C0CV.A01(C58U.class, this.A01, this.A00);
    }
}
