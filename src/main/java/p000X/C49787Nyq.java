package p000X;

import android.content.Intent;
import android.content.pm.PackageManager;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.games.dmaconsent.optoutbottomsheet.FBGamingDMAOptoutSheetActivity;
import com.facebook.quicksilver.model.QuicksilverIntentExtras;
import com.facebook.quicksilver.webviewservice.QuicksilverErrorOverlayActivity;
import com.facebook.quicksilver.webviewservice.QuicksilverWebviewService;
import com.facebook.quicksilver.webviewservice.QuicksilverZeroRatedInterstitialActivity;

/* renamed from: X.Nyq, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49787Nyq implements OYC {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ QuicksilverWebviewService A01;

    public C49787Nyq(FbUserSession fbUserSession, QuicksilverWebviewService quicksilverWebviewService) {
        this.A01 = quicksilverWebviewService;
        this.A00 = fbUserSession;
    }

    @Override // p000X.OYC
    public void C7I() {
        String str;
        C48382N1l c48382N1l;
        QuicksilverWebviewService quicksilverWebviewService = this.A01;
        NH0 nh0 = quicksilverWebviewService.A0E;
        if (nh0 == null || (str = nh0.A0G) == null || str.length() == 0 || (c48382N1l = quicksilverWebviewService.A0D) == null) {
            return;
        }
        c48382N1l.A01(this.A00, new C49783Nym(quicksilverWebviewService, 2), str);
    }

    @Override // p000X.OYC
    public void C7K(N3O n3o, String str) {
        Class cls;
        QuicksilverIntentExtras quicksilverIntentExtras;
        QuicksilverWebviewService quicksilverWebviewService = this.A01;
        quicksilverWebviewService.A0J = n3o;
        NH0 nh0 = quicksilverWebviewService.A0E;
        C48215Mw4 c48215Mw4 = nh0 != null ? nh0.A09 : null;
        ((NP2) C273418w.A0D(quicksilverWebviewService.A12)).A0E(n3o, str);
        String strA00 = n3o.A00();
        boolean zEquals = "SUPPORTED".equals(strA00);
        boolean zEquals2 = "UNSUPPORTED_BLACKLISTED_CARRIER".equals(strA00);
        boolean zEquals3 = "USER_CAN_ONLY_PLAY_ON_FB".equals(strA00);
        boolean zA1X = AbstractC22359AkK.A1X(n3o.A03);
        boolean zA1X2 = AbstractC22359AkK.A1X(n3o.A02);
        Boolean bool = n3o.A04;
        boolean zBooleanValue = bool != null ? bool.booleanValue() : true;
        boolean z = zEquals || (quicksilverWebviewService.A0E() && zEquals3);
        if (c48215Mw4 == null || !z) {
            NP2 np2 = (NP2) C273418w.A0D(quicksilverWebviewService.A12);
            if (zEquals2) {
                NP2.A03(np2, n3o, true, z, true, true, false);
                if (((C79Y) C273418w.A0D(quicksilverWebviewService.A1B)).A08("instant_games_interstitial")) {
                    ((NP2) C273418w.A0D(quicksilverWebviewService.A12)).A0A(EnumC46668MKu.A09);
                }
                cls = QuicksilverZeroRatedInterstitialActivity.class;
            } else {
                NP2.A03(np2, n3o, false, z, false, true, false);
                if (quicksilverWebviewService.A0E() || quicksilverWebviewService.A0F()) {
                    quicksilverWebviewService.A0A();
                    return;
                }
                if (zA1X) {
                    MXX mxx = quicksilverWebviewService.A09;
                    if (mxx != null) {
                        mxx.A00(new C49356Nmg(quicksilverWebviewService), "gaming_player_spp", zBooleanValue);
                    }
                } else if (!zA1X2) {
                    cls = QuicksilverErrorOverlayActivity.class;
                } else if (AbstractC48587NBc.A00()) {
                    Intent intentA0E = C18N.A0E(quicksilverWebviewService, FBGamingDMAOptoutSheetActivity.class);
                    intentA0E.setFlags(1342242816);
                    AbstractC10200Or.A09(quicksilverWebviewService, intentA0E);
                    N6M.A00(quicksilverWebviewService);
                }
                N6M.A00(quicksilverWebviewService);
            }
            Intent intentA0E2 = C18N.A0E(quicksilverWebviewService, cls);
            intentA0E2.setFlags(268500992);
            AbstractC10200Or.A09(quicksilverWebviewService, intentA0E2);
            return;
        }
        boolean z2 = c48215Mw4.A0u;
        NP2 np22 = (NP2) C273418w.A0D(quicksilverWebviewService.A12);
        if (!z2) {
            NP2.A03(np22, n3o, true, true, zEquals2, true, false);
            ((C49151Nhb) C273418w.A0D(quicksilverWebviewService.A10)).A01 = false;
            quicksilverWebviewService.A0A();
            FbUserSession fbUserSession = this.A00;
            QuicksilverWebviewService.A03(fbUserSession, c48215Mw4, quicksilverWebviewService);
            if (quicksilverWebviewService.A0E() || quicksilverWebviewService.A0F()) {
                return;
            }
            C02S c02s = (C02S) C273418w.A0D(quicksilverWebviewService.A0n);
            C41724JmU.A01(fbUserSession, (C41724JmU) C273418w.A0D(quicksilverWebviewService.A0h), String.valueOf(((NP2) C273418w.A0D(quicksilverWebviewService.A12)).A06()), (c02s != null ? c02s.A02 : null) == C02P.A0D || (!quicksilverWebviewService.A0X && ((quicksilverIntentExtras = quicksilverWebviewService.A0K) == null || !quicksilverIntentExtras.A0T)));
            return;
        }
        NP2.A03(np22, n3o, false, true, zEquals2, true, false);
        ((NP2) C273418w.A0D(quicksilverWebviewService.A12)).A0J("webview_service_start_fail", "Cloud game not supported");
        ((C49151Nhb) C273418w.A0D(quicksilverWebviewService.A10)).A01 = true;
        quicksilverWebviewService.stopSelf();
    }

    @Override // p000X.OYC
    public void C7L(Throwable th) {
        QuicksilverWebviewService quicksilverWebviewService = this.A01;
        NP2 np2 = (NP2) C273418w.A0D(quicksilverWebviewService.A12);
        String message = th.getMessage();
        if (message == null) {
            message = "No message";
        }
        np2.A0I("error_message", message);
        ((NP2) C273418w.A0D(quicksilverWebviewService.A12)).A0I("error_type", AnonymousClass001.A0Y(th));
        ((NP2) C273418w.A0D(quicksilverWebviewService.A12)).A0A(EnumC46668MKu.A0I);
        ((NP2) C273418w.A0D(quicksilverWebviewService.A12)).A0J("webview_service_start_fail", "Game info load failed");
        N6M.A00(quicksilverWebviewService);
        quicksilverWebviewService.stopSelf();
    }

    @Override // p000X.OYC
    public void C7R(String str, String str2, String str3) throws PackageManager.NameNotFoundException {
        QuicksilverIntentExtras quicksilverIntentExtras;
        QuicksilverWebviewService quicksilverWebviewService = this.A01;
        NH0 nh0 = quicksilverWebviewService.A0E;
        C46852MSw c46852MSwA00 = null;
        if (nh0 != null && (quicksilverIntentExtras = nh0.A0A) != null) {
            c46852MSwA00 = AbstractC47359Mgo.A00(quicksilverIntentExtras, nh0.A0B, AnonymousClass001.A1S(nh0.A06));
        }
        ((NP2) C273418w.A0D(quicksilverWebviewService.A12)).A09();
        C41911Jra c41911Jra = (C41911Jra) C273418w.A0D(quicksilverWebviewService.A0q);
        FbUserSession fbUserSession = this.A00;
        c41911Jra.A03(fbUserSession);
        NH0 nh02 = quicksilverWebviewService.A0E;
        if (nh02 != null) {
            nh02.A04();
        }
        NH0 nh03 = quicksilverWebviewService.A0E;
        if (nh03 != null) {
            nh03.A06 = c46852MSwA00;
            if (c46852MSwA00 != null) {
                nh03.A0B = c46852MSwA00.A00;
            }
            QuicksilverIntentExtras quicksilverIntentExtras2 = nh03.A0A;
            if (quicksilverIntentExtras2 != null) {
                NP2 np2 = (NP2) C273418w.A0D(quicksilverWebviewService.A12);
                C24750yX.A0C(quicksilverWebviewService.getPackageName());
                np2.A0D(fbUserSession, quicksilverIntentExtras2, str, str2, str3);
                ((NP2) C273418w.A0D(quicksilverWebviewService.A12)).A0K(str, str2);
            }
        }
    }
}
