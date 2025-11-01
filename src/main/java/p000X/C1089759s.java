package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.59s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1089759s implements InterfaceC163557ke {
    public int A00;
    public int A01;
    public int A02;
    public MigColorScheme A03;

    @Override // p000X.InterfaceC163557ke
    public boolean Bak(InterfaceC163557ke interfaceC163557ke) {
        if (!C24750yX.areEqual(AbstractC93754aD.A0i(interfaceC163557ke), C1089759s.class)) {
            return false;
        }
        C24750yX.A0K(interfaceC163557ke, "null cannot be cast to non-null type com.facebook.messaging.encryptedbackups.setting.infiniteretroactivebackups.component.EbIrbBackupStatusSettingRowListItem");
        C1089759s c1089759s = (C1089759s) interfaceC163557ke;
        return C24750yX.areEqual(this.A03, c1089759s.A03) && this.A02 == c1089759s.A02 && this.A00 == c1089759s.A00 && this.A01 == c1089759s.A01;
    }

    @Override // p000X.InterfaceC163557ke
    public long getId() {
        return AbstractC066106z.A00().hashCode();
    }
}
