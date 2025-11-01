package p000X;

import android.content.Context;
import android.content.Intent;

/* renamed from: X.TjP, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59161TjP implements InterfaceC09450Kv {
    public final /* synthetic */ C57196SiS A00;

    public C59161TjP(C57196SiS c57196SiS) {
        this.A00 = c57196SiS;
    }

    @Override // p000X.InterfaceC09450Kv
    public void CO9(Context context, Intent intent, C0NL c0nl) {
        int i;
        int iA04 = C18P.A04(intent, -381295795);
        if (AnonymousClass001.A1W("intent_messenger_checkout_ended", intent)) {
            C57196SiS c57196SiS = this.A00;
            c57196SiS.A01 = null;
            C59165TjT.A00(null, c57196SiS.A06, c57196SiS);
            c57196SiS.A00.unregisterReceiver(c57196SiS.A02);
            i = 910749318;
        } else {
            i = -1385357208;
        }
        C0D8.A01(i, iA04);
    }
}
