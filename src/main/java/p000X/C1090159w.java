package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.59w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1090159w implements InterfaceC163557ke {
    public FbUserSession A00;
    public E8B A01;
    public CXp A02;
    public MigColorScheme A03;

    @Override // p000X.InterfaceC163557ke
    public boolean Bak(InterfaceC163557ke interfaceC163557ke) {
        if (!C24750yX.areEqual(AbstractC93754aD.A0i(interfaceC163557ke), C1090159w.class)) {
            return false;
        }
        C24750yX.A0K(interfaceC163557ke, "null cannot be cast to non-null type com.facebook.messaging.storagemanagement.setting.component.mediamanager.MediaManagerListItem");
        C1090159w c1090159w = (C1090159w) interfaceC163557ke;
        return C24750yX.areEqual(this.A00, c1090159w.A00) && C24750yX.areEqual(this.A02, c1090159w.A02) && C24750yX.areEqual(this.A03, c1090159w.A03) && C24750yX.areEqual(this.A01, c1090159w.A01);
    }

    @Override // p000X.InterfaceC163557ke
    public long getId() {
        return C1090159w.class.hashCode();
    }
}
