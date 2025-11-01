package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.5A0, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5A0 implements InterfaceC163557ke {
    public CXp A00;
    public MigColorScheme A01;

    @Override // p000X.InterfaceC163557ke
    public boolean Bak(InterfaceC163557ke interfaceC163557ke) {
        if (!C24750yX.areEqual(AbstractC93754aD.A0i(interfaceC163557ke), C5A0.class)) {
            return false;
        }
        C24750yX.A0K(interfaceC163557ke, "null cannot be cast to non-null type com.facebook.messaging.storagemanagement.setting.component.threadmanager.ThreadManagerSettingComponentListItem");
        C5A0 c5a0 = (C5A0) interfaceC163557ke;
        return C24750yX.areEqual(this.A01, c5a0.A01) && C24750yX.areEqual(this.A00, c5a0.A00);
    }

    @Override // p000X.InterfaceC163557ke
    public long getId() {
        return C5A0.class.hashCode();
    }
}
