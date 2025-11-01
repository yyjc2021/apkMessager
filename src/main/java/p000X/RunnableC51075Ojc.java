package p000X;

import com.facebook.video.common.playerorigin.PlayerOrigin;

/* renamed from: X.Ojc, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class RunnableC51075Ojc implements Runnable {
    public static final String __redex_internal_original_name = "FbHeroPlayerLogger$setPlayerOrigin$1";
    public final /* synthetic */ PlayerOrigin A00;
    public final /* synthetic */ C51073Oja A01;

    public RunnableC51075Ojc(PlayerOrigin playerOrigin, C51073Oja c51073Oja) {
        this.A01 = c51073Oja;
        this.A00 = playerOrigin;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A01.A0F = this.A00;
    }
}
