package p000X;

import java.util.Iterator;

/* renamed from: X.RBg, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54571RBg implements InterfaceC55731RnW {
    public final /* synthetic */ C54094Qom A00;

    public C54571RBg(C54094Qom c54094Qom) {
        this.A00 = c54094Qom;
    }

    @Override // p000X.InterfaceC55731RnW
    public final void CEU(String str) {
        C54094Qom c54094Qom = this.A00;
        long j = C54094Qom.A0r;
        Iterator itA12 = AnonymousClass001.A12(c54094Qom.A0U.A0D);
        while (itA12.hasNext()) {
            ((C54578RBn) C18P.A0g(itA12)).AQh(str);
        }
        c54094Qom.A0a.put(str, C18N.A10());
    }
}
