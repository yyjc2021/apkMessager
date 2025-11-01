package p000X;

import android.content.Intent;
import android.preference.Preference;
import android.widget.Toast;
import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes11.dex */
public final class TXh implements Preference.OnPreferenceClickListener {

    /* renamed from: $t */
    public final int f3339$t;
    public final Object A00;

    public TXh(Object obj, int i) {
        this.f3339$t = i;
        this.A00 = obj;
    }

    @Override // android.preference.Preference.OnPreferenceClickListener
    public final boolean onPreferenceClick(Preference preference) {
        C49Y c49y;
        Intent intentA08;
        String str;
        String strA00;
        switch (this.f3339$t) {
            case 0:
                final S34 s34 = (S34) this.A00;
                FbUserSession fbUserSessionA08 = C1BN.A08(AbstractC272018e.A06(65552));
                C48D c48d = s34.A03;
                if (c48d == null) {
                    c48d = new C48D() { // from class: X.Tml
                        @Override // p000X.C48D
                        public final void onUpdateUnknownState(FbUserSession fbUserSession, boolean z, String str2) {
                            C48D c48d2;
                            final S34 s342 = s34;
                            final String strA0Z = AbstractC10760Rg.A0Z(z ? "Entered" : "Exited", " unknown state ");
                            s342.A00.post(new Runnable() { // from class: X.TvI
                                public static final String __redex_internal_original_name = "EnterUnknownStatePreference$$ExternalSyntheticLambda0";

                                @Override // java.lang.Runnable
                                public final void run() {
                                    S34 s343 = s342;
                                    Toast.makeText(s343.getContext(), strA0Z, 0).show();
                                }
                            });
                            if (z || (c48d2 = s342.A03) == null) {
                                return;
                            }
                            s342.A02.A03.remove(c48d2);
                        }
                    };
                    s34.A03 = c48d;
                }
                C59282m8 c59282m8 = s34.A02;
                c59282m8.A03.add(c48d);
                c59282m8.A01(fbUserSessionA08, "debug");
                return true;
            case 1:
                c49y = ((S31) this.A00).A00;
                intentA08 = AnonymousClass001.A08(C18M.A00(21));
                str = "zero_token_request_reason";
                strA00 = C18M.A00(1206);
                break;
            case 2:
                c49y = ((S32) this.A00).A00;
                intentA08 = AnonymousClass001.A08(C18M.A00(21));
                str = "zero_token_request_reason";
                strA00 = "debug_graphql_verification";
                break;
            case 3:
                S35 s35 = (S35) this.A00;
                s35.A01.Cur(AnonymousClass001.A08(C18M.A00(21)).putExtra("zero_token_request_reason", "debug"));
                InterfaceC879347t kih = s35.A03;
                if (kih == null) {
                    kih = new KIH(s35, 0);
                    s35.A03 = kih;
                }
                s35.A04.A05(kih);
                return true;
            default:
                S33 s33 = (S33) this.A00;
                FbUserSession fbUserSessionA0F = ECI.A0F(s33.A00);
                s33.A02.A01 = true;
                s33.A01.onUpdateUnknownState(fbUserSessionA0F, true, "debug");
                return true;
        }
        c49y.Cur(intentA08.putExtra(str, strA00));
        return true;
    }
}
