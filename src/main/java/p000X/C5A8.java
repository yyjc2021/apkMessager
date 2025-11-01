package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.base.Objects;
import java.util.List;

/* renamed from: X.5A8, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5A8 implements InterfaceC163557ke {
    public long A00;
    public MigColorScheme A01;
    public List A02;

    @Override // p000X.InterfaceC163557ke
    public boolean Bak(InterfaceC163557ke interfaceC163557ke) {
        if (!C24750yX.areEqual(AbstractC93754aD.A0i(interfaceC163557ke), C5A8.class)) {
            return false;
        }
        C24750yX.A0K(interfaceC163557ke, "null cannot be cast to non-null type com.facebook.messaging.threadsettings.components.headeractionbar.ui.M4ThreadHeaderActionBarListItem");
        C5A8 c5a8 = (C5A8) interfaceC163557ke;
        return this.A00 == c5a8.A00 && Objects.equal(this.A02, c5a8.A02) && Objects.equal(this.A01, c5a8.A01);
    }

    @Override // p000X.InterfaceC163557ke
    public long getId() {
        return this.A00;
    }
}
