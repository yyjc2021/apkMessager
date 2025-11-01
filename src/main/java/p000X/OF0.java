package p000X;

import java.util.concurrent.Callable;

/* loaded from: classes9.dex */
public final class OF0 implements Runnable {
    public static final String __redex_internal_original_name = "QuicksilverSdkInfoQueryHelper$getSignedPlayerInfo$1";
    public final /* synthetic */ C45I A00;
    public final /* synthetic */ C47973MrO A01;
    public final /* synthetic */ C46877MUb A02;
    public final /* synthetic */ Callable A03;

    public OF0(C45I c45i, C47973MrO c47973MrO, C46877MUb c46877MUb, Callable callable) {
        this.A02 = c46877MUb;
        this.A03 = callable;
        this.A00 = c45i;
        this.A01 = c47973MrO;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (ECH.A0d(this.A02.A04).A08(this.A00, "quicksilver_sdk_signed_player_info_mutation", this.A03)) {
            return;
        }
        C47973MrO c47973MrO = this.A01;
        NQ6.A06(c47973MrO.A00, c47973MrO.A01, "Existing request pending", "PENDING_REQUEST");
    }
}
