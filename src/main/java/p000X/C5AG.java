package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.5AG, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5AG implements InterfaceC163557ke {
    public C27211Cqg A00;
    public MigColorScheme A01;
    public String A02;

    @Override // p000X.InterfaceC163557ke
    public boolean Bak(InterfaceC163557ke interfaceC163557ke) {
        C5AG c5ag = interfaceC163557ke instanceof C5AG ? (C5AG) interfaceC163557ke : null;
        return c5ag != null && C24750yX.areEqual(this.A01, c5ag.A01) && C24750yX.areEqual(this.A00, c5ag.A00);
    }

    @Override // p000X.InterfaceC163557ke
    public long getId() {
        return C5AG.class.hashCode();
    }
}
