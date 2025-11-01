package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.resources.p103ui.FbTextView;
import com.facebook.widget.FbImageView;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IZM extends AbstractC41979JtA {
    public Context A00;
    public FbUserSession A01;
    public C64X A02;
    public C0M4 A03;
    public C0M4 A04;
    public C0M4 A05;
    public C0M4 A06;
    public C0M4 A07;
    public LithoView A08;
    public JVR A09;
    public KDA A0A;
    public FbTextView A0B;
    public FbImageView A0C;

    public static C24291BdQ A00(final IZM izm, Boolean bool) {
        C41681s6 c41681s6A0L = AbstractC22352AkD.A0L(izm.A00);
        C89744Gn c89744Gn = new C89744Gn(new C1GF(c41681s6A0L, new C4AQ() { // from class: X.K9i
            @Override // p000X.C4AQ
            public final C44F Amq() {
                return new C42478K9c(this.A00);
            }
        }), C1GE.A02, null, -1);
        boolean zBooleanValue = bool.booleanValue();
        MigColorScheme migColorSchemeA0v = ECF.A0v(izm.A05);
        C24750yX.A0G(migColorSchemeA0v, 3);
        C24291BdQ c24291BdQ = new C24291BdQ();
        c24291BdQ.A02 = zBooleanValue;
        c24291BdQ.A00 = c89744Gn;
        c24291BdQ.A01 = migColorSchemeA0v;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c24291BdQ;
    }

    public static void A01(IZM izm) {
        View viewA04 = izm.A04();
        if (viewA04 != null) {
            boolean z = izm.A0A.A0W.A01;
            FbImageView fbImageView = izm.A0C;
            if (fbImageView != null) {
                AbstractC36436HSr.A1H(fbImageView, EnumC34131dQ.A7q, AbstractC36435HSq.A0q(izm.A06), ECF.A0v(izm.A04).AYk());
            }
            Boolean boolValueOf = Boolean.valueOf(z);
            MigColorScheme migColorSchemeA0v = ECF.A0v(izm.A04);
            FbTextView fbTextView = izm.A0B;
            if (fbTextView != null) {
                fbTextView.setText(boolValueOf.booleanValue() ? 2132027257 : 2132027259);
                izm.A0B.setTextColor(migColorSchemeA0v.AYk());
            }
            boolean z2 = izm.A0A.A0W.A01;
            viewA04.setFocusable(true);
            AbstractC165607oQ.A1E(viewA04.getContext(), viewA04, AbstractC36437HSs.A1b(z2) ? 2132027257 : 2132027259);
        }
    }
}
