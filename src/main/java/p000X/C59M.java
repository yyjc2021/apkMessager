package p000X;

/* renamed from: X.59M, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C59M implements InterfaceC163557ke {
    public C32998Fgy A00;
    public UBW A01;

    @Override // p000X.InterfaceC163557ke
    public boolean Bak(InterfaceC163557ke interfaceC163557ke) {
        if (!C24750yX.areEqual(AbstractC93754aD.A0i(interfaceC163557ke), C59M.class)) {
            return false;
        }
        C24750yX.A0K(interfaceC163557ke, "null cannot be cast to non-null type com.facebook.messaging.search.lists.item.searchsuggestedreellist.SearchReelListItem");
        return ((C59M) interfaceC163557ke).A00.hashCode() == this.A00.hashCode();
    }

    @Override // p000X.InterfaceC163557ke
    public long getId() {
        return this.A00.hashCode();
    }
}
