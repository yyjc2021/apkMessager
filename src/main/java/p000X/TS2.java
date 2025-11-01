package p000X;

/* loaded from: classes11.dex */
public final class TS2 {
    public static TS2 A01;
    public static final Object A02 = AnonymousClass001.A0S();
    public C32571aG A00;

    public static TS2 A00() {
        TS2 ts2;
        synchronized (A02) {
            C1ZW.A09(AnonymousClass001.A1S(A01), "MlKitContext has not been initialized");
            ts2 = A01;
            C1ZW.A02(ts2);
        }
        return ts2;
    }

    public Object A01(Class cls) {
        C1ZW.A09(C18O.A1W(A01, this), "MlKitContext has been deleted");
        C32571aG c32571aG = this.A00;
        C1ZW.A02(c32571aG);
        return c32571aG.A02(cls);
    }
}
