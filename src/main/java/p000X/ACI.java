package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.photos.service.MediaMessageItem;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes5.dex */
public final class ACI implements InterfaceC44554Kya {
    public FbUserSession A00;
    public ThreadKey A01;

    @Override // p000X.InterfaceC44554Kya
    public ImmutableList AWC() {
        ImmutableList immutableListReverse = BB1().reverse();
        C24750yX.A0C(immutableListReverse);
        return immutableListReverse;
    }

    @Override // p000X.InterfaceC44554Kya
    public ImmutableList BB1() {
        C1738489v c1738489v = (C1738489v) AbstractC29061Hl.A06(this.A00, 66938);
        if (!C24750yX.areEqual(c1738489v.A01, this.A01)) {
            return C18N.A0c();
        }
        ImmutableList immutableListM410of = c1738489v.A02;
        if (immutableListM410of == null) {
            immutableListM410of = ImmutableList.m410of();
        }
        C24750yX.A0F(immutableListM410of);
        return AbstractC202779jZ.A00(immutableListM410of);
    }

    @Override // p000X.InterfaceC44554Kya
    public InterfaceC44554Kya BM8(List list) {
        C1738489v c1738489v = (C1738489v) AbstractC29061Hl.A06(this.A00, 66938);
        if (C24750yX.areEqual(c1738489v.A01, this.A01)) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                c1738489v.A04((MediaMessageItem) it.next());
            }
        }
        return this;
    }

    @Override // p000X.InterfaceC44554Kya
    public boolean isEmpty() {
        return BB1().isEmpty();
    }
}
