package p000X;

/* renamed from: X.Hdh, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36813Hdh implements C47K {
    public final long A01;
    public final C118825ig A02;
    public final Object A04 = AnonymousClass001.A0S();
    public final C44301x5 A03 = new C44301x5();
    public int A00 = -1;

    public C36813Hdh(C118825ig c118825ig, long j) {
        this.A02 = c118825ig;
        this.A01 = j;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    @Override // p000X.C47K
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CTw(int i, int i2, int i3, boolean z) {
        boolean z2;
        synchronized (this.A04) {
            if (this.A00 > i) {
                return;
            }
            this.A00 = i;
            if (z) {
                C44301x5 c44301x5 = this.A03;
                z2 = (c44301x5.A01 == i2 && c44301x5.A00 == i3) ? false : true;
                if (z2) {
                    return;
                }
                C39377Iny c39377Iny = new C39377Iny(this, 3);
                if (AbstractC42311tU.A01()) {
                    HYL.A04(this.A02).A0F(c39377Iny, this.A01);
                    return;
                } else {
                    AnonymousClass001.A09().post(new RunnableC43032KVg(this, c39377Iny));
                    return;
                }
            }
            C44301x5 c44301x52 = this.A03;
            c44301x52.A01 = i2;
            c44301x52.A00 = i3;
            if (z2) {
            }
        }
    }
}
