package p000X;

import com.facebook.video.common.playerorigin.PlayerOrigin;

/* loaded from: classes10.dex */
public final class RRR implements Runnable {
    public static final String __redex_internal_original_name = "FbHeroPlayerLogger$notifySurfaceUnavailable$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ C51073Oja A01;

    public RRR(C51073Oja c51073Oja, int i) {
        this.A01 = c51073Oja;
        this.A00 = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C51073Oja c51073Oja = this.A01;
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
            C52R.A01(c6i3, c52r, playerOrigin, C0RG.A1O, str, strA03, String.valueOf(i), AbstractC51081Oji.A00(C0RG.A00), strA0B);
        }
    }
}
