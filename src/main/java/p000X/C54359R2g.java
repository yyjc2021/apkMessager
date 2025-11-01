package p000X;

import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.R2g, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54359R2g implements InterfaceC55629Rlr {
    public final ArrayList A00 = AnonymousClass001.A0t();

    @Override // p000X.InterfaceC55629Rlr
    public void DHq(Long l) {
        Iterator itA0z = C18N.A0z(this.A00);
        if (itA0z.hasNext()) {
            C24750yX.A0C(itA0z.next());
            throw AnonymousClass001.A0R("updateCurrentTimeNs");
        }
    }
}
