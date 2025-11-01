package p000X;

/* renamed from: X.Myg, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48289Myg {
    public final /* synthetic */ NQ6 A00;

    public C48289Myg(NQ6 nq6) {
        this.A00 = nq6;
    }

    public void A00(Throwable th) {
        NQ6 nq6 = this.A00;
        nq6.A0I = C0RG.A0N;
        nq6.A0T = null;
        NQ6.A00(nq6).A0L("user_scope_fetch", "Failed to fetch player data", th);
        ECF.A0M(nq6.A01).A06(new RunnableC50018O8m(nq6));
    }
}
