package p000X;

import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.Iterator;

/* renamed from: X.59D, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C59D implements InterfaceC163557ke {
    public final int A00;
    public final long A01;
    public final C44811xz A02;
    public final ImmutableList A03;

    public C59D(C44811xz c44811xz, ImmutableList immutableList, long j) {
        this.A01 = j;
        this.A03 = immutableList;
        this.A02 = c44811xz;
        this.A00 = immutableList.size();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC163557ke
    public boolean Bak(InterfaceC163557ke interfaceC163557ke) {
        if (!C24750yX.areEqual(AbstractC93754aD.A0i(interfaceC163557ke), C59D.class)) {
            return false;
        }
        C24750yX.A0K(interfaceC163557ke, "null cannot be cast to non-null type com.facebook.messaging.search.lists.item.searchgrid.SearchGridListItem");
        C59D c59d = (C59D) interfaceC163557ke;
        int i = this.A00;
        int i2 = c59d.A00;
        if (i != i2) {
            return false;
        }
        Iterable iterableA09 = AbstractC066207a.A09(0, i2);
        if (!(iterableA09 instanceof Collection) || !((Collection) iterableA09).isEmpty()) {
            Iterator it = iterableA09.iterator();
            while (it.hasNext()) {
                int iA00 = ((AbstractC09700Me) it).A00();
                ImmutableList immutableList = c59d.A03;
                if (!((C22777ArU) immutableList.get(iA00)).A00((C22777ArU) AbstractC93744aC.A0g(immutableList, iA00))) {
                    return false;
                }
            }
        }
        return true;
    }

    @Override // p000X.InterfaceC163557ke
    public long getId() {
        return this.A01;
    }
}
