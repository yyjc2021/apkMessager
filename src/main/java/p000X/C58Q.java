package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.58Q, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C58Q implements InterfaceC163557ke {
    public EAY A00;
    public MigColorScheme A01;
    public String A02;

    @Override // p000X.InterfaceC163557ke
    public boolean Bak(InterfaceC163557ke interfaceC163557ke) {
        if (interfaceC163557ke != null && C24750yX.areEqual(interfaceC163557ke.getClass(), C58Q.class)) {
            if (this != interfaceC163557ke) {
                C58Q c58q = (C58Q) interfaceC163557ke;
                if (!C24750yX.areEqual(this.A02, c58q.A02) || !C24750yX.areEqual(this.A01, c58q.A01)) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // p000X.InterfaceC163557ke
    public long getId() {
        return C58Q.class.hashCode() + 31;
    }
}
