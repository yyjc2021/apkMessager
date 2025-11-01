package p000X;

import androidx.lifecycle.LiveData;

/* renamed from: X.59B, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C59B implements InterfaceC163557ke {
    public LiveData A00;
    public CharSequence A01;

    @Override // p000X.InterfaceC163557ke
    public boolean Bak(InterfaceC163557ke interfaceC163557ke) {
        if (!C24750yX.areEqual(AbstractC93754aD.A0i(interfaceC163557ke), C59B.class)) {
            return false;
        }
        C24750yX.A0K(interfaceC163557ke, "null cannot be cast to non-null type com.facebook.messaging.search.lists.item.messagerestorebanner.RestoreEntryPointItem");
        return ((C59B) interfaceC163557ke).A01.hashCode() == this.A01.hashCode();
    }

    @Override // p000X.InterfaceC163557ke
    public long getId() {
        return this.A01.hashCode();
    }
}
