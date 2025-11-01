package p000X;

import java.util.concurrent.Callable;

/* renamed from: X.OEu, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class RunnableC50160OEu implements Runnable {
    public static final String __redex_internal_original_name = "InstantGameContextPlayersQueryHelper$queryContextPlayers$1";
    public final /* synthetic */ C45I A00;
    public final /* synthetic */ C47974MrP A01;
    public final /* synthetic */ C47975MrQ A02;
    public final /* synthetic */ Callable A03;

    public RunnableC50160OEu(C45I c45i, C47974MrP c47974MrP, C47975MrQ c47975MrQ, Callable callable) {
        this.A02 = c47975MrQ;
        this.A03 = callable;
        this.A00 = c45i;
        this.A01 = c47974MrP;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (ECH.A0d(this.A02.A01).A08(this.A00, "quicksilver_context_players_query", this.A03)) {
            return;
        }
        C47974MrP c47974MrP = this.A01;
        NQ6.A06(c47974MrP.A00, c47974MrP.A01, "Existing request pending", "PENDING_REQUEST");
    }
}
