package p000X;

import android.content.Context;
import android.net.NetworkInfo;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.network.FbNetworkManager;
import com.facebook.prefs.shared.FbSharedPreferences;

/* renamed from: X.HUy, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36481HUy {
    public long A00;
    public Context A01;
    public NetworkInfo A02;
    public C4GU A03;
    public HVR A04;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final C273418w A0B;
    public final C273418w A0D;
    public final C273418w A0E;
    public final C273418w A0F;
    public final C273418w A0G;
    public final C273418w A0H;
    public final C115585c8 A0J;
    public final C273418w A0I = C273318u.A00(65780);
    public final FbNetworkManager A05 = (FbNetworkManager) C272118f.A01(65824);
    public final C273418w A0C = C273518x.A00(16831);
    public final C273418w A0A = C273518x.A00(16809);

    public C36481HUy() {
        Context contextA0H = C18P.A0H();
        this.A01 = contextA0H;
        C24750yX.A0B(contextA0H);
        this.A0B = C27791Ba.A00(contextA0H, 65619);
        this.A09 = C273518x.A00(114771);
        this.A07 = C273518x.A00(115534);
        this.A0D = C273518x.A00(115054);
        this.A08 = AbstractC165607oQ.A0P();
        this.A0E = C18N.A0L();
        this.A0F = C273518x.A00(114769);
        this.A0H = C273518x.A00(147564);
        this.A0G = C273518x.A00(114770);
        C115585c8 c115585c8A00 = AbstractC203929mD.A00();
        C24750yX.A0C(c115585c8A00);
        this.A0J = c115585c8A00;
        this.A06 = C273518x.A00(115035);
        this.A02 = this.A05.A0B(null, false);
        A00();
        this.A03 = new DUF(this, 7);
        FbSharedPreferences fbSharedPreferencesA0B = C273418w.A0B(this.A0E);
        if (fbSharedPreferencesA0B == null) {
            throw AnonymousClass001.A0P("Shared preference is expected to be present in VideoAutoPlaySettingsChecker but was null");
        }
        C28051Cd c28051Cd = HVU.A07;
        C4GU c4gu = this.A03;
        if (c4gu == null) {
            throw AnonymousClass001.A0O();
        }
        fbSharedPreferencesA0B.CmX(c4gu, c28051Cd);
        AbstractC93734aB.A0N(C1Dq.A00(C273418w.A0D(this.A0B)), new HTU(this, 6), "com.facebook.orca.ACTION_NETWORK_CONNECTIVITY_CHANGED").Cm1();
    }

    public final HVR A00() {
        HVR hvr;
        FbUserSession fbUserSessionA03 = C1BN.A03();
        C24750yX.A0G(fbUserSessionA03, 0);
        if (((C79Y) C273418w.A0D(this.A0I)).A08("disable_video_autoplay") && C18N.A1X(C1CO.A08(), 36310632786494473L)) {
            return HVR.A03;
        }
        long jA01 = C273418w.A01(this.A08);
        synchronized (this) {
            hvr = this.A04;
            if (hvr == null || jA01 - this.A00 > 86400000) {
                HVS hvs = (HVS) C273418w.A0D(this.A0F);
                HVR hvr2 = (HVR) C273418w.A0D(this.A09);
                FbSharedPreferences fbSharedPreferencesA0B = C273418w.A0B(this.A0E);
                if (fbSharedPreferencesA0B == null) {
                    C24750yX.A0F(fbSharedPreferencesA0B);
                }
                C24750yX.A0H(hvr2, 1, fbSharedPreferencesA0B);
                String strA01 = HVV.A01(fbSharedPreferencesA0B, (HVT) C273418w.A0D(hvs.A03), hvr2);
                if (AbstractC18140lj.A0c(strA01, HVR.A02.toString(), true)) {
                    C18N.A1I(fbSharedPreferencesA0B.edit(), HVU.A08, false);
                    C48c c48cEdit = fbSharedPreferencesA0B.edit();
                    c48cEdit.CkF(HVU.A07, hvr2.toString());
                    c48cEdit.commit();
                } else {
                    HVR hvrValueOf = HVR.valueOf(strA01);
                    C28051Cd c28051Cd = HVU.A08;
                    if (!fbSharedPreferencesA0B.AcA(c28051Cd).isSet()) {
                        C48c c48cEdit2 = fbSharedPreferencesA0B.edit();
                        (hvrValueOf == hvr2 ? c48cEdit2.putBoolean(c28051Cd, false) : c48cEdit2.putBoolean(c28051Cd, true)).commit();
                    }
                    if (fbSharedPreferencesA0B.Ac7(c28051Cd, false) || hvrValueOf == hvr2) {
                        hvr2 = hvrValueOf;
                    } else {
                        HVV.A03(fbSharedPreferencesA0B, hvrValueOf);
                    }
                }
                hvs.A04 = hvr2;
                ((C28371Dz) C273418w.A0D(hvs.A01)).execute(new HVW(fbUserSessionA03, fbSharedPreferencesA0B, hvs));
                hvr = hvs.A04;
                this.A04 = hvr;
                this.A00 = jA01;
            }
        }
        return hvr;
    }
}
