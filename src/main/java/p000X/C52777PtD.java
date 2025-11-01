package p000X;

import android.os.Handler;
import kotlin.jvm.functions.Function0;

/* renamed from: X.PtD */
/* loaded from: classes10.dex */
public final class C52777PtD {
    public long A00;
    public Handler A01;
    public RNF A02;
    public Function0 A03;
    public boolean A04;

    public final void A00() {
        if (this.A04) {
            this.A04 = false;
            this.A01.removeCallbacks(this.A02);
        }
    }
}
