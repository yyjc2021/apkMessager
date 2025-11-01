package p000X;

import androidx.lifecycle.LiveData;

/* renamed from: X.599, reason: invalid class name */
/* loaded from: classes4.dex */
public final class AnonymousClass599 implements InterfaceC163557ke {
    public LiveData A00;
    public CharSequence A01;
    public String A02;

    @Override // p000X.InterfaceC163557ke
    public boolean Bak(InterfaceC163557ke interfaceC163557ke) {
        if (!C24750yX.areEqual(AbstractC93754aD.A0i(interfaceC163557ke), AnonymousClass599.class)) {
            return false;
        }
        C24750yX.A0K(interfaceC163557ke, "null cannot be cast to non-null type com.facebook.messaging.search.lists.item.card.CardListItem");
        AnonymousClass599 anonymousClass599 = (AnonymousClass599) interfaceC163557ke;
        return anonymousClass599.A02.hashCode() == this.A02.hashCode() && anonymousClass599.A01.hashCode() == this.A01.hashCode();
    }

    @Override // p000X.InterfaceC163557ke
    public long getId() {
        return this.A02.hashCode() + this.A01.hashCode();
    }
}
