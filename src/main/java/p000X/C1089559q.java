package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.59q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1089559q implements InterfaceC163557ke {
    public C2CD A00;
    public MigColorScheme A01;
    public boolean A02;

    @Override // p000X.InterfaceC163557ke
    public boolean Bak(InterfaceC163557ke interfaceC163557ke) {
        if (!C24750yX.areEqual(AbstractC93754aD.A0i(interfaceC163557ke), C1089559q.class)) {
            return false;
        }
        C24750yX.A0K(interfaceC163557ke, "null cannot be cast to non-null type com.facebook.messaging.avatar.setting.preview.AvatarPreviewListItem");
        C1089559q c1089559q = (C1089559q) interfaceC163557ke;
        return C24750yX.areEqual(this.A00, c1089559q.A00) && this.A02 == c1089559q.A02;
    }

    @Override // p000X.InterfaceC163557ke
    public long getId() {
        return C1089559q.class.hashCode();
    }
}
