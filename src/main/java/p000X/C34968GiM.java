package p000X;

/* renamed from: X.GiM, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34968GiM implements InterfaceC163557ke {
    public CharSequence A00;

    @Override // p000X.InterfaceC163557ke
    public boolean Bak(InterfaceC163557ke interfaceC163557ke) {
        if (!C24750yX.areEqual(interfaceC163557ke != null ? interfaceC163557ke.getClass() : null, C34968GiM.class)) {
            return false;
        }
        C24750yX.A0K(interfaceC163557ke, "null cannot be cast to non-null type com.facebook.messaging.ui.header.HeaderListItemWithProgressSpinner");
        return C24750yX.areEqual(this.A00, ((C34968GiM) interfaceC163557ke).A00);
    }

    @Override // p000X.InterfaceC163557ke
    public long getId() {
        return C0CV.A00(this.A00, C18N.A0g());
    }
}
