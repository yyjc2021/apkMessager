package p000X;

/* renamed from: X.593, reason: invalid class name */
/* loaded from: classes4.dex */
public final class AnonymousClass593 implements InterfaceC163557ke {
    public CharSequence A00;

    @Override // p000X.InterfaceC163557ke
    public boolean Bak(InterfaceC163557ke interfaceC163557ke) {
        if (!C24750yX.areEqual(AbstractC93754aD.A0i(interfaceC163557ke), AnonymousClass593.class)) {
            return false;
        }
        C24750yX.A0K(interfaceC163557ke, "null cannot be cast to non-null type com.facebook.messaging.ui.header.HeaderListItem");
        return C24750yX.areEqual(this.A00, ((AnonymousClass593) interfaceC163557ke).A00);
    }

    @Override // p000X.InterfaceC163557ke
    public long getId() {
        return C0CV.A01(this.A00, null, null);
    }
}
