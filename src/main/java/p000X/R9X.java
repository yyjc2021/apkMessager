package p000X;

/* loaded from: classes10.dex */
public final class R9X implements InterfaceC162897jZ {
    public static final R9X A00 = new R9X();

    @Override // p000X.InterfaceC162897jZ
    public final void logWarning(String str) {
        C24750yX.A0G(str, 0);
        C132086Jm c132086Jm = C132796Mg.A0c;
        if (c132086Jm == null) {
            C24750yX.A0O("heroServicePlayerCallbackStatic");
            throw C0RU.createAndThrow();
        }
        c132086Jm.Cej("MANIFEST", "FALLBACK_TRIGGERED", str);
    }
}
