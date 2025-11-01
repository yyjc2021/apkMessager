package p000X;

/* renamed from: X.0Sh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C10970Sh implements InterfaceC60168UBy {
    public final C10980Si A00;

    public final C10980Si A00() {
        return this.A00;
    }

    @Override // p000X.UA7
    public void onAbandoned() {
        this.A00.A0P();
    }

    @Override // p000X.UA7
    public void onForgotten() {
        this.A00.A0P();
    }

    @Override // p000X.UA7
    public void onRemembered() {
    }

    public C10970Sh(C10980Si c10980Si) {
        this.A00 = c10980Si;
    }
}
