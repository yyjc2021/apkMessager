package p000X;

import java.util.List;

/* renamed from: X.5Ag, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C109115Ag implements InterfaceC163557ke {
    public int A00;
    public int A01;
    public long A02;
    public C27003CnF A03;
    public List A04;

    @Override // p000X.InterfaceC163557ke
    public boolean Bak(InterfaceC163557ke interfaceC163557ke) {
        if (!C24750yX.areEqual(AbstractC93754aD.A0i(interfaceC163557ke), C109115Ag.class)) {
            return false;
        }
        C24750yX.A0K(interfaceC163557ke, "null cannot be cast to non-null type com.facebook.messaging.threadsettings.components.advancedcryptosharedcontent.SharedContentRowListItem");
        C109115Ag c109115Ag = (C109115Ag) interfaceC163557ke;
        return this.A02 == c109115Ag.A02 && this.A00 == c109115Ag.A00 && this.A04.size() == c109115Ag.A04.size() && this.A01 == c109115Ag.A01;
    }

    @Override // p000X.InterfaceC163557ke
    public long getId() {
        return this.A02;
    }
}
