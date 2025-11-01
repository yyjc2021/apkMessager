package p000X;

import com.facebook.privacy.zone.policy.ZonePolicy;

/* loaded from: classes9.dex */
public final /* synthetic */ class OI9 implements InterfaceC09210Jk, InterfaceC44245KtR {
    public final /* synthetic */ C46911MVy A00;

    public OI9(C46911MVy c46911MVy) {
        this.A00 = c46911MVy;
    }

    @Override // p000X.InterfaceC44245KtR
    public final void C16(AbstractC42488K9m abstractC42488K9m) {
        C24750yX.A0G(abstractC42488K9m, 0);
        C46911MVy c46911MVy = this.A00;
        c46911MVy.A02.A06(C18N.A0G(), ZonePolicy.A03, "CALL_EXTENSION_TABS_IN_OVERFLOW_MENU_TOOLTIP_DISMISSED", AbstractC93754aD.A0y("iaw_session_id", c46911MVy.A07, C18N.A17("action", "ACTION_TABS_IN_OVERFLOW_MENU_TOOLTIP_DISMISSED")));
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof InterfaceC44245KtR) && (obj instanceof InterfaceC09210Jk)) {
            return C24750yX.areEqual(getFunctionDelegate(), ((InterfaceC09210Jk) obj).getFunctionDelegate());
        }
        return false;
    }

    @Override // p000X.InterfaceC09210Jk
    public final C0RO getFunctionDelegate() {
        return new C0L1(1, this.A00, C46911MVy.class, "onDismiss", "onDismiss(Lcom/facebook/fds/tooltip/FDSTooltip;)Z", 0);
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }
}
