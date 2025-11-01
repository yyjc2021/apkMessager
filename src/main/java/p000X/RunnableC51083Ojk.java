package p000X;

import com.facebook.video.common.playerorigin.PlayerOrigin;

/* renamed from: X.Ojk, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class RunnableC51083Ojk implements Runnable {
    public static final String __redex_internal_original_name = "FbHeroPlayerLogger$notifySurfaceCreation$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ C51073Oja A01;

    public RunnableC51083Ojk(C51073Oja c51073Oja, int i) {
        this.A01 = c51073Oja;
        this.A00 = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C51073Oja c51073Oja = this.A01;
        c51073Oja.A0J = C0RG.A01;
        C52R c52r = c51073Oja.A0a;
        String str = c51073Oja.A0b.A0u;
        String strA03 = C51073Oja.A03(c51073Oja);
        if (strA03 == null) {
            strA03 = "";
        }
        PlayerOrigin playerOrigin = c51073Oja.A0F;
        C6I3 c6i3 = c51073Oja.A0D;
        int i = this.A00;
        String strA0B = c51073Oja.A0d.A0B();
        if (AbstractC152417Ay.A00(c6i3, playerOrigin, str, strA03) != 0) {
            C1BN.A09();
            C52R.A01(c6i3, c52r, playerOrigin, C0RG.A1G, str, strA03, String.valueOf(i), AbstractC51081Oji.A00(C0RG.A00), strA0B);
        }
    }
}
