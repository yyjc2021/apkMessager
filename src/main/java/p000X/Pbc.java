package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class Pbc extends AbstractC51233Onv {
    public Throwable A00;

    public Pbc() {
        super(false);
        this.A00 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Disconnected(exception=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
