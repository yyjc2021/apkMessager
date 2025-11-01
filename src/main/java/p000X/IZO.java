package p000X;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.prefs.shared.FbSharedPreferences;

/* loaded from: classes8.dex */
public final class IZO extends AbstractC41979JtA {
    public FbUserSession A00;
    public I04 A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;
    public C0M4 A05;
    public C0M4 A06;
    public C0M4 A07;
    public C0M4 A08;
    public C0M4 A09;
    public JVR A0A;
    public KDA A0B;
    public boolean A0C;
    public boolean A0D;

    public static void A00(IZO izo) {
        if (izo.A0C) {
            C42349K4c c42349K4c = izo.A0A.A00.A09.A00;
            CallerContext callerContext = C42349K4c.A1j;
            KDA kda = c42349K4c.A1L;
            FbUserSession fbUserSession = c42349K4c.A06;
            C24750yX.A0G(fbUserSession, 0);
            C41702Jm5 c41702Jm5 = kda.A0U;
            if (C41702Jm5.A01(c41702Jm5)) {
                C41702Jm5.A00(fbUserSession, c41702Jm5, C18N.A0d(c41702Jm5.A0A.B1E()));
            } else {
                c41702Jm5.A02(true);
            }
            C40903JXg c40903JXg = c41702Jm5.A06;
            if (c40903JXg.A01() == C6HV.A0S || c40903JXg.A01() == C6HV.A05 || c40903JXg.A01() == C6HV.A0x) {
                Context context = c41702Jm5.A00;
                C24750yX.A0K(context, C18M.A00(2));
                ((Activity) context).setResult(-1);
            }
            C41951JsL c41951JsL = (C41951JsL) c42349K4c.A0F.get();
            C6HV c6hv = c42349K4c.A16.A01.A0A;
            C42041JuR c42041JuR = c42349K4c.A11;
            Long lA07 = C42041JuR.A07(c42041JuR);
            C40994JaO c40994JaO = c42041JuR.A0n;
            long jA00 = C42349K4c.A00(c42349K4c);
            C18P.A1J(c6hv, c40994JaO);
            C41951JsL.A00(c41951JsL).A01(EnumC81693qi.A0C, C2KN.A0T, C2KO.A19, C2KS.A06, c6hv, C41951JsL.A02(c40994JaO, lA07, jA00));
            C0M4 c0m4 = izo.A07;
            AbstractC22359AkK.A1Q(C868642i.A00((C868642i) c0m4.get()).edit(), C57782iL.A08);
            C868642i c868642i = (C868642i) c0m4.get();
            C48c c48cEdit = C868642i.A00(c868642i).edit();
            C28051Cd c28051Cd = C57782iL.A0P;
            C18O.A1H(c48cEdit, c28051Cd, C868642i.A00(c868642i).Atr(c28051Cd, 0));
            A01(izo, false);
        }
    }

    public static void A01(IZO izo, boolean z) {
        View viewA04;
        if (izo.A0C == z || (viewA04 = izo.A04()) == null) {
            return;
        }
        TextView textViewA0D = ECF.A0D(viewA04, R.id._name_removed__res_0x7f0b00b0);
        ImageView imageViewA0k = AbstractC36435HSq.A0k(viewA04, R.id._name_removed__res_0x7f0b00af);
        if (textViewA0D == null || imageViewA0k == null) {
            return;
        }
        viewA04.setEnabled(z);
        C0M4 c0m4 = izo.A03;
        MigColorScheme migColorSchemeA0v = ECF.A0v(c0m4);
        textViewA0D.setTextColor(z ? migColorSchemeA0v.BOc() : migColorSchemeA0v.Ask());
        C45761zk c45761zkA0q = AbstractC36435HSq.A0q(izo.A04);
        EnumC34131dQ enumC34131dQ = EnumC34131dQ.A7I;
        MigColorScheme migColorSchemeA0v2 = ECF.A0v(c0m4);
        AbstractC36436HSr.A1H(imageViewA0k, enumC34131dQ, c45761zkA0q, z ? migColorSchemeA0v2.BOc() : migColorSchemeA0v2.Ask());
        izo.A0C = z;
    }

    @Override // p000X.AbstractC41979JtA
    public void A09() {
        super.A09();
        I04 i04 = this.A01;
        if (i04 != null) {
            i04.A07();
            this.A01 = null;
        }
        if (KD2.A00(super.A05).A00 == EnumC39799Iv6.A02) {
            this.A0D = false;
        }
    }

    @Override // p000X.AbstractC41979JtA
    public void A0C() {
        View viewA04;
        int i;
        super.A0C();
        View viewA042 = A04();
        if (viewA042 == null || viewA042.getVisibility() != 0 || this.A0D) {
            return;
        }
        I04 i04 = this.A01;
        if (i04 == null || !i04.A0Y) {
            J5C j5c = (J5C) this.A08.get();
            FbSharedPreferences fbSharedPreferencesA00 = C868642i.A00((C868642i) C273418w.A0D(j5c.A03));
            C28051Cd c28051Cd = C57782iL.A0R;
            if (fbSharedPreferencesA00.Atr(c28051Cd, 0) >= 3 || C868642i.A00((C868642i) C273418w.A0D(j5c.A03)).Ac7(C57782iL.A08, false) || C868642i.A00((C868642i) C273418w.A0D(j5c.A03)).Atr(C57782iL.A0W, 0) < 2 || (viewA04 = A04()) == null) {
                return;
            }
            Integer num = super.A05.A02.A0Q.A0S;
            Integer num2 = C0RG.A0C;
            J5C j5c2 = (J5C) this.A08.get();
            Context context = viewA04.getContext();
            if (num == num2) {
                C24750yX.A0G(context, 1);
                i = 2132027597;
            } else {
                C24750yX.A0G(context, 1);
                i = 2132027596;
            }
            String strA0t = C18N.A0t(context, i);
            I04 i04A01 = ((JWD) C273418w.A0D(j5c2.A02)).A01(context);
            i04A01.A0H(false);
            i04A01.A03 = -1;
            i04A01.A0G(C0RG.A00);
            i04A01.A0F(strA0t);
            this.A01 = i04A01;
            i04A01.A0C(viewA04);
            C868642i c868642i = (C868642i) this.A07.get();
            C18O.A1H(C868642i.A00(c868642i).edit(), c28051Cd, C868642i.A00(c868642i).Atr(c28051Cd, 0));
            this.A0D = true;
        }
    }
}
