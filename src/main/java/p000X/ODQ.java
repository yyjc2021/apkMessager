package p000X;

import android.content.Context;

/* loaded from: classes9.dex */
public final class ODQ implements Runnable {
    public static final String __redex_internal_original_name = "AccountLoginAutoIdentificationOauthContinueAsFragment$3$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ Context A01;
    public final /* synthetic */ C49550NqR A02;

    public ODQ(Context context, C49550NqR c49550NqR, int i) {
        this.A02 = c49550NqR;
        this.A01 = context;
        this.A00 = i;
    }

    @Override // java.lang.Runnable
    public void run() {
        C125865w9 c125865w9 = (C125865w9) ((C46185Lsv) this.A02.A00).A03.get();
        GD1 gd1A00 = GRP.A00(this.A01);
        gd1A00.A00(this.A00);
        GRP.A01(gd1A00, c125865w9);
    }
}
