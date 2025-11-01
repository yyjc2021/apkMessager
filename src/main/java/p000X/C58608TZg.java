package p000X;

/* renamed from: X.TZg */
/* loaded from: classes11.dex */
public final class C58608TZg implements U7T {

    /* renamed from: $t */
    public final int f3347$t;
    public final Object A00;
    public final Object A01;

    public C58608TZg(Object obj, Object obj2, int i) {
        this.f3347$t = i;
        this.A00 = obj2;
        this.A01 = obj;
    }

    @Override // p000X.U7T
    public void dispose() {
        switch (this.f3347$t) {
            case 0:
                C57258Sjq c57258Sjq = (C57258Sjq) this.A00;
                c57258Sjq.A03.A0G(this.A01);
                break;
            case 1:
                ((C58630Ta3) this.A01).A00.A0A(this.A00);
                break;
            default:
                ((C58426TEu) this.A01).A01.remove(this.A00);
                break;
        }
    }
}
