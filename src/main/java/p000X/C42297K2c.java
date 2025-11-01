package p000X;

/* renamed from: X.K2c, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42297K2c implements InterfaceC161687hW {

    /* renamed from: $t */
    public final int f2346$t;
    public final Object A00;

    public C42297K2c(Object obj, int i) {
        this.f2346$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC161687hW
    public final void Bp6(C62D c62d, float f, float f2, boolean z) {
        switch (this.f2346$t) {
            case 0:
                ((S8v) this.A00).A05(f, z);
                break;
            case 1:
                ((InterfaceC44257Kte) this.A00).C5o(z);
                break;
            default:
                C08Q c08q = (C08Q) this.A00;
                C24750yX.A0F(c62d);
                c08q.invoke(c62d, Boolean.valueOf(z), Float.valueOf(f), Float.valueOf(f2));
                break;
        }
    }
}
