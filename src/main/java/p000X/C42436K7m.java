package p000X;

import android.os.Bundle;
import com.facebook.games.dmaconsent.optoutbottomsheet.FBGamingDMAOptoutSheetActivity;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.K7m, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42436K7m implements EA2 {
    public final /* synthetic */ FBGamingDMAOptoutSheetActivity A00;
    public final /* synthetic */ C46797MQj A01;

    public C42436K7m(FBGamingDMAOptoutSheetActivity fBGamingDMAOptoutSheetActivity, C46797MQj c46797MQj) {
        this.A00 = fBGamingDMAOptoutSheetActivity;
        this.A01 = c46797MQj;
    }

    @Override // p000X.EA2
    public void C1H(boolean z) {
        this.A00.finish();
    }

    @Override // p000X.EA2
    public void CIb() {
        this.A00.finish();
    }

    @Override // p000X.EA2
    public void CMS() {
        FBGamingDMAOptoutSheetActivity fBGamingDMAOptoutSheetActivity = this.A00;
        Bundle bundleA0B = AbstractC22356AkH.A0B(fBGamingDMAOptoutSheetActivity);
        if (bundleA0B == null || bundleA0B.getString("app_id") == null) {
            return;
        }
        C1BN.A0A();
        boolean zA1X = C18N.A1X(C1CO.A08(), 36320429594591567L);
        if (Boolean.valueOf(zA1X) == null || !zA1X) {
            if (fBGamingDMAOptoutSheetActivity.A00 == null) {
                C18N.A1A();
                throw C0RU.createAndThrow();
            }
            double dAkJ = ((MobileConfigUnsafeContext) C1CO.A08()).AkJ(37164854524641925L);
            if (Double.valueOf(dAkJ) == null) {
                dAkJ = 0.0d;
            }
            AnonymousClass001.A09().postDelayed(new KWJ(bundleA0B, fBGamingDMAOptoutSheetActivity, this.A01), (long) (dAkJ * 1000.0d));
        }
    }
}
