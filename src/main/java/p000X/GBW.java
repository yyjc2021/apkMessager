package p000X;

import android.content.Context;
import android.content.DialogInterface;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.prefs.shared.FbSharedPreferences;
import java.util.concurrent.ExecutorService;

/* loaded from: classes7.dex */
public final class GBW {
    public final Context A00;
    public final C39E A01;
    public final FbUserSession A02;
    public final C273418w A03;
    public final C273418w A04;
    public final String A05;
    public final ExecutorService A06;
    public final DialogInterface.OnDismissListener A07;
    public final HT8 A08;
    public final C82653sT A09;
    public final MigColorScheme A0A;

    public GBW(Context context, DialogInterface.OnDismissListener onDismissListener, C39E c39e, FbUserSession fbUserSession, MigColorScheme migColorScheme, String str) {
        C18Q.A0W(context, migColorScheme, fbUserSession);
        C24750yX.A0G(str, 5);
        this.A00 = context;
        this.A0A = migColorScheme;
        this.A02 = fbUserSession;
        this.A07 = onDismissListener;
        this.A05 = str;
        this.A01 = c39e;
        ECG.A19(68401);
        C23061AwO c23061AwO = new C23061AwO(context, migColorScheme);
        this.A08 = c23061AwO;
        this.A04 = C273518x.A00(99605);
        this.A03 = C18N.A0L();
        this.A06 = ECI.A19();
        this.A09 = (C82653sT) AbstractC272018e.A05(99588);
        AbstractC22354AkF.A12(context, c23061AwO, 2132029087);
        AbstractC22354AkF.A11(context, c23061AwO, 2132029086);
        GUS.A01(c23061AwO, context.getString(2132029088), this, 66);
        c23061AwO.A0E(GUS.A00(this, 67), context.getString(2132029085));
        c23061AwO.A0H(onDismissListener);
    }

    public final void A00() {
        if (AbstractC33223Flz.A00(this.A02)) {
            C0M4 c0m4 = this.A04.A00;
            GQW gqw = (GQW) c0m4.get();
            C28051Cd c28051Cd = GQW.A08;
            FbSharedPreferences fbSharedPreferencesA0B = C273418w.A0B(gqw.A02);
            C28051Cd c28051Cd2 = GQW.A08;
            C18O.A1H(C273418w.A0B(gqw.A02).edit(), c28051Cd2, C18N.A05(fbSharedPreferencesA0B, c28051Cd2));
            ((GQW) c0m4.get()).A00++;
            this.A08.A03();
            C82653sT.A03(this.A01, this.A05);
        }
    }
}
