package p000X;

import com.google.common.collect.ImmutableList;
import java.util.Iterator;

/* renamed from: X.59O, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C59O implements InterfaceC163557ke {
    public int A00;
    public long A01;
    public C44811xz A02;
    public ImmutableList A03;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC163557ke
    public boolean Bak(InterfaceC163557ke interfaceC163557ke) {
        if (!C24750yX.areEqual(AbstractC93754aD.A0i(interfaceC163557ke), C59O.class)) {
            return false;
        }
        C24750yX.A0K(interfaceC163557ke, "null cannot be cast to non-null type com.facebook.messaging.search.lists.item.searchsuggestedreellist.SearchSuggestedReelGridListItem");
        C59O c59o = (C59O) interfaceC163557ke;
        if (this.A00 != c59o.A00) {
            return false;
        }
        Iterator<E> it = this.A03.iterator();
        int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                AbstractC16250gj.A1L();
                throw C0RU.createAndThrow();
            }
            C22777ArU c22777ArU = (C22777ArU) next;
            C22777ArU c22777ArU2 = (C22777ArU) c59o.A03.get(i);
            C24750yX.A0F(c22777ArU);
            if (!c22777ArU2.A00(c22777ArU)) {
                return false;
            }
            i = i2;
        }
        return true;
    }

    @Override // p000X.InterfaceC163557ke
    public long getId() {
        return this.A01;
    }
}
