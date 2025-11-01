package p000X;

import android.content.Context;

/* loaded from: classes7.dex */
public final class GKB {
    public final C273418w A00 = C273518x.A00(98834);
    public final Context A01 = C18N.A0D();
    public volatile boolean A02;
    public volatile boolean A03;

    public static final boolean A00(GKB gkb) {
        AbstractC93754aD.A14(gkb.A01);
        if (!C18N.A1X(C1CO.A03(), 2378186081138058733L)) {
            return ((AbstractC18840mw) C273418w.A0D(((C33981FzK) C273418w.A0D(gkb.A00)).A00)).A01("com.facebook.orca", 0) == null;
        }
        if (gkb.A03) {
            return gkb.A02;
        }
        boolean z = !AnonymousClass001.A1S(((AbstractC18840mw) C273418w.A0D(((C33981FzK) C273418w.A0D(gkb.A00)).A00)).A01("com.facebook.orca", 0));
        gkb.A02 = z;
        gkb.A03 = true;
        return z;
    }

    public final boolean A01() {
        if (AnonymousClass001.A1N((C18N.A0A(C1DO.A0A, C1CO.A05(AbstractC93754aD.A0M(this.A01)), 72624546901657231L) > 0L ? 1 : (C18N.A0A(C1DO.A0A, C1CO.A05(AbstractC93754aD.A0M(this.A01)), 72624546901657231L) == 0L ? 0 : -1))) || C18N.A1X(C1CO.A08(), 36311148172741410L)) {
            return true;
        }
        return A00(this);
    }
}
