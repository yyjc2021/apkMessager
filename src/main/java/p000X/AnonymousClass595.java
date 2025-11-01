package p000X;

import com.google.common.base.Objects;

/* renamed from: X.595, reason: invalid class name */
/* loaded from: classes4.dex */
public final class AnonymousClass595 implements InterfaceC163557ke {
    public C31757Es4 A00;

    @Override // p000X.InterfaceC163557ke
    public boolean Bak(InterfaceC163557ke interfaceC163557ke) {
        if (interfaceC163557ke instanceof AnonymousClass595) {
            return Objects.equal(this.A00, ((AnonymousClass595) interfaceC163557ke).A00);
        }
        return false;
    }

    @Override // p000X.InterfaceC163557ke
    public long getId() {
        return C31757Es4.class.hashCode() + 31;
    }
}
