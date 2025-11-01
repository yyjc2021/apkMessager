package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function1;

/* renamed from: X.59m */
/* loaded from: classes4.dex */
public final class C1089159m implements InterfaceC163557ke {
    public MigColorScheme A00;
    public CharSequence A01;
    public CharSequence A02;
    public CharSequence A03;
    public Integer A04;
    public Function1 A05;

    @Override // p000X.InterfaceC163557ke
    public boolean Bak(InterfaceC163557ke interfaceC163557ke) {
        if (!C24750yX.areEqual(AbstractC93754aD.A0i(interfaceC163557ke), C1089159m.class)) {
            return false;
        }
        C24750yX.A0K(interfaceC163557ke, "null cannot be cast to non-null type com.facebook.messaging.messengerprefs.privacyshortcuts.checkup.components.PrivacyCheckupSettingsEntrypointListItem");
        C1089159m c1089159m = (C1089159m) interfaceC163557ke;
        return C24750yX.areEqual(this.A00, c1089159m.A00) && C24750yX.areEqual(this.A03, c1089159m.A03) && C24750yX.areEqual(this.A02, c1089159m.A02) && C24750yX.areEqual(this.A01, c1089159m.A01) && C24750yX.areEqual(this.A04, c1089159m.A04);
    }

    @Override // p000X.InterfaceC163557ke
    public long getId() {
        return C1089159m.class.hashCode();
    }
}
