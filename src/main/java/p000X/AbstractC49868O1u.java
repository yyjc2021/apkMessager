package p000X;

import java.util.Observable;

/* renamed from: X.O1u, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC49868O1u implements OXD {
    public final Observable A00 = new OLD();

    @Override // p000X.OXD
    public void A6q(OVF ovf) {
        Observable observable = this.A00;
        C50208OGq c50208OGq = new C50208OGq();
        c50208OGq.A00 = ovf;
        observable.addObserver(c50208OGq);
    }

    @Override // p000X.OXD
    public void ANd(OVF ovf) {
        Observable observable = this.A00;
        C50208OGq c50208OGq = new C50208OGq();
        c50208OGq.A00 = ovf;
        observable.deleteObserver(c50208OGq);
    }
}
