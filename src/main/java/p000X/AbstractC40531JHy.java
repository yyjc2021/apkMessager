package p000X;

/* renamed from: X.JHy, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC40531JHy {
    public static final void A00(C48M c48m) {
        C24750yX.A0G(c48m, 0);
        if (c48m.BYt()) {
            try {
                c48m.DGa(null);
            } catch (IllegalMonitorStateException | IllegalStateException e) {
                C39705ItX.A00.mo5w("Extensions", AnonymousClass001.A0Z(c48m, "Failed to unlock mutex ", AnonymousClass001.A0k()), e);
            }
        }
    }
}
