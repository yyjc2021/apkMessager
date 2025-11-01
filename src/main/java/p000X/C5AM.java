package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.5AM */
/* loaded from: classes4.dex */
public final class C5AM implements InterfaceC163557ke {
    public MigColorScheme A00;
    public String A01;

    @Override // p000X.InterfaceC163557ke
    public boolean Bak(InterfaceC163557ke interfaceC163557ke) {
        if (!C24750yX.areEqual(AbstractC93754aD.A0i(interfaceC163557ke), C5AM.class)) {
            return false;
        }
        C24750yX.A0K(interfaceC163557ke, "null cannot be cast to non-null type com.facebook.messaging.settings.mesettings.model.MessengerMeHeaderListItem");
        C5AM c5am = (C5AM) interfaceC163557ke;
        return C24750yX.areEqual(c5am.A01, this.A01) && C24750yX.areEqual(this.A00, c5am.A00);
    }

    @Override // p000X.InterfaceC163557ke
    public long getId() {
        return C5AM.class.hashCode();
    }
}
