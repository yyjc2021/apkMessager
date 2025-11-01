package p000X;

import java.util.concurrent.Callable;

/* renamed from: X.OEz, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class RunnableC50165OEz implements Runnable {
    public static final String __redex_internal_original_name = "QuicksilverConnectedPlayersQueryHelper$queryConnectedPlayers$1";
    public final /* synthetic */ C45I A00;
    public final /* synthetic */ C47972MrN A01;
    public final /* synthetic */ C46876MUa A02;
    public final /* synthetic */ Callable A03;

    public RunnableC50165OEz(C45I c45i, C47972MrN c47972MrN, C46876MUa c46876MUa, Callable callable) {
        this.A02 = c46876MUa;
        this.A03 = callable;
        this.A00 = c45i;
        this.A01 = c47972MrN;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (ECH.A0d(this.A02.A03).A08(this.A00, "quicksilver_connected_players_query", this.A03)) {
            return;
        }
        C47972MrN c47972MrN = this.A01;
        NQ6.A06(c47972MrN.A00, c47972MrN.A01, "Existing request pending", "PENDING_REQUEST");
    }
}
