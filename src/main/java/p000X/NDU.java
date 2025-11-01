package p000X;

import android.R;
import com.facebook.quickpromotion.p100ui.QuickPromotionLoginInterstitialBloksActivityV2;
import java.util.Map;

/* loaded from: classes9.dex */
public final class NDU {
    public String A00;
    public String A01;
    public final Map A02 = C18N.A10();
    public final /* synthetic */ QuickPromotionLoginInterstitialBloksActivityV2 A03;

    public NDU(QuickPromotionLoginInterstitialBloksActivityV2 quickPromotionLoginInterstitialBloksActivityV2) {
        this.A03 = quickPromotionLoginInterstitialBloksActivityV2;
    }

    public static final void A00(NDU ndu, MU0 mu0) {
        String str = ndu.A00;
        String str2 = mu0.A03;
        if (C24750yX.areEqual(str, str2)) {
            return;
        }
        C0A7 c0a7A0F = AbstractC22357AkI.A0F(ndu.A03);
        c0a7A0F.A0P(mu0.A01, R.id.content);
        c0a7A0F.A06();
        ndu.A00 = str2;
    }
}
