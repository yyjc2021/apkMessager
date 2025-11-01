package p000X;

/* loaded from: classes10.dex */
public abstract class P38 extends AbstractC54466R6z implements InterfaceC56160Rwz {
    public final InterfaceC56103Rvt A00;

    public P38(InterfaceC56103Rvt interfaceC56103Rvt) {
        this.A00 = interfaceC56103Rvt;
    }

    public final InterfaceC56160Rwz A0D(P3F p3f) {
        C06D.A06(super.A00, "Component not initialized.");
        return this.A00.AfJ(p3f);
    }

    public Object A0E(QSt qSt) {
        Object objAfr = this.A00.Afr(qSt);
        if (objAfr != null) {
            return objAfr;
        }
        throw AnonymousClass002.A05(qSt, "Configuration is not available: ", AnonymousClass001.A0k());
    }
}
