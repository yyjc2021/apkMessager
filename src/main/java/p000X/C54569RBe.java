package p000X;

import java.util.Iterator;

/* renamed from: X.RBe, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54569RBe implements InterfaceC55730RnV {
    public final /* synthetic */ C54094Qom A00;

    public C54569RBe(C54094Qom c54094Qom) {
        this.A00 = c54094Qom;
    }

    @Override // p000X.InterfaceC55730RnV
    public final void CET(String str) {
        C54094Qom c54094Qom = this.A00;
        long j = C54094Qom.A0r;
        Iterator itA12 = AnonymousClass001.A12(c54094Qom.A0U.A0D);
        while (itA12.hasNext()) {
            ((C54578RBn) C18P.A0g(itA12)).AOV(str);
        }
        c54094Qom.A0a.remove(str);
    }
}
