package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.59y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1090359y implements InterfaceC163557ke {
    public FbUserSession A00;
    public CXp A01;
    public MigColorScheme A02;

    @Override // p000X.InterfaceC163557ke
    public boolean Bak(InterfaceC163557ke interfaceC163557ke) {
        if (!C24750yX.areEqual(AbstractC93754aD.A0i(interfaceC163557ke), C1090359y.class)) {
            return false;
        }
        C24750yX.A0K(interfaceC163557ke, "null cannot be cast to non-null type com.facebook.messaging.storagemanagement.setting.component.storageindicator.StorageIndicatorListItem");
        C1090359y c1090359y = (C1090359y) interfaceC163557ke;
        return C24750yX.areEqual(this.A02, c1090359y.A02) && C24750yX.areEqual(this.A01, c1090359y.A01);
    }

    @Override // p000X.InterfaceC163557ke
    public long getId() {
        return C1090359y.class.hashCode();
    }
}
