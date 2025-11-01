package p000X;

import java.util.Map;
import java.util.TimerTask;

/* loaded from: classes9.dex */
public final class OLE extends TimerTask {
    public static final String __redex_internal_original_name = "AESelfieViewProvider$onSelfieCaptured$$inlined$schedule$1";
    public final /* synthetic */ N3K A00;
    public final /* synthetic */ Map A01;

    public OLE(N3K n3k, Map map) {
        this.A00 = n3k;
        this.A01 = map;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public void run() {
        N3K n3k = this.A00;
        C47889Mpz c47889Mpz = n3k.A02;
        Map map = this.A01;
        C24750yX.A0G(map, 0);
        Ma9.A00(c47889Mpz.A00, c47889Mpz.A01, map, 40);
        n3k.A02(null);
    }
}
