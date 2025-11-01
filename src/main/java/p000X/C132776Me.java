package p000X;

/* renamed from: X.6Me, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C132776Me {
    public final /* synthetic */ C118845ii A00;

    public C132776Me(C118845ii c118845ii) {
        this.A00 = c118845ii;
    }

    public void A00(int i, boolean z) {
        C0T6.A01("HeroServicePlayer.exolistener.onPlayerStateChanged", -677688744);
        try {
            C118845ii c118845ii = this.A00;
            C118845ii.A0E(c118845ii.A0B.obtainMessage(9, new Object[]{Integer.valueOf(z ? 1 : 0), Integer.valueOf(i), Long.valueOf(C118845ii.A01(c118845ii)), false}), c118845ii);
            C0T6.A00(720459182);
        } catch (Throwable th) {
            C0T6.A00(1997197124);
            throw th;
        }
    }
}
