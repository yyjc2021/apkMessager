package p000X;

import android.content.Intent;
import android.os.Bundle;
import com.facebook.zero.optin.activity.ZeroOptinInterstitialActivityBase;

/* renamed from: X.KTb */
/* loaded from: classes8.dex */
public final class RunnableC42975KTb implements Runnable {
    public static final String __redex_internal_original_name = "ZeroOptinInterstitialActivityBase$3$1";
    public final /* synthetic */ KIO A00;

    public RunnableC42975KTb(KIO kio) {
        this.A00 = kio;
    }

    @Override // java.lang.Runnable
    public void run() {
        KIO kio = this.A00;
        ZeroOptinInterstitialActivityBase zeroOptinInterstitialActivityBase = kio.A01;
        String str = kio.A02;
        Bundle bundle = kio.A00;
        if (!AbstractC29281Ij.A0A(str)) {
            Intent intentAu1 = ((HQV) zeroOptinInterstitialActivityBase.A04.get()).Au1(zeroOptinInterstitialActivityBase.getApplicationContext(), str);
            if (intentAu1 == null) {
                intentAu1 = new Intent();
                AbstractC36436HSr.A12(intentAu1, str);
            }
            intentAu1.putExtras(bundle);
            intentAu1.setFlags(335544320);
            AbstractC10200Or.A09(zeroOptinInterstitialActivityBase.getApplicationContext(), intentAu1);
        }
        zeroOptinInterstitialActivityBase.finish();
    }
}
