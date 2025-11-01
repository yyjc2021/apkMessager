package p000X;

import android.os.Handler;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.business.montageads.models.SingleMontageAd;

/* loaded from: classes7.dex */
public final class GD4 {
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public boolean A08;
    public long A09;
    public String A0A;

    public static String A00(C62112rg c62112rg, GQH gqh, int i) {
        c62112rg.A69("ad_position", Integer.valueOf(i));
        C0M4 c0m4 = gqh.A02;
        if (((C2TX) c0m4.get()).A00().isPresent()) {
            return ((C2TX) c0m4.get()).A00().get().toString();
        }
        return null;
    }

    public final void A01(SingleMontageAd singleMontageAd) {
        if (this.A08) {
            return;
        }
        this.A08 = true;
        this.A0A = singleMontageAd.A08;
        this.A09 = C273418w.A01(this.A02);
        GQH gqh = (GQH) C273418w.A0D(this.A06);
        String str = this.A0A;
        C24750yX.A0F(str);
        int i = singleMontageAd.A00;
        C62112rg c62112rgA0K = AbstractC93734aB.A0K(C1OD.A03, GQH.A00(gqh), C18M.A00(1798));
        if (c62112rgA0K.isSampled()) {
            ECF.A1N(c62112rgA0K, str);
            c62112rgA0K.A7f("end_point", A00(c62112rgA0K, gqh, i));
            GQH.A01(c62112rgA0K, gqh);
        }
        C32733FaI c32733FaI = (C32733FaI) C273418w.A0D(this.A04);
        String str2 = singleMontageAd.A0A;
        C48c c48cA0V = C18P.A0V(c32733FaI.A02);
        c48cA0V.CkB(C18N.A0S(((C29051Hk) C273418w.A0D(((C33715FuP) c32733FaI.A03.get()).A00)).A05(AbstractC28041Cc.A0B, "messenger_story_ads_impression_cache/", true), str2), C18P.A0D(c32733FaI.A01));
        c48cA0V.commit();
        C34600GcC c34600GcC = (C34600GcC) C273418w.A0D(this.A03);
        C24750yX.A0C(str2);
        synchronized (c34600GcC) {
            c34600GcC.A00 = str2;
        }
        ((C208589vf) C273418w.A0D(this.A05)).A00(this.A00, C18M.A00(136));
    }

    public final void A02(SingleMontageAd singleMontageAd) {
        String str = singleMontageAd.A08;
        if (str.equals(this.A0A)) {
            int iA01 = (int) (C273418w.A01(this.A02) - this.A09);
            GQH gqh = (GQH) C273418w.A0D(this.A06);
            int i = singleMontageAd.A00;
            Integer numValueOf = Integer.valueOf(iA01);
            C62112rg c62112rgA0K = AbstractC93734aB.A0K(C1OD.A03, GQH.A00(gqh), C18M.A00(1799));
            if (c62112rgA0K.isSampled()) {
                ECF.A1N(c62112rgA0K, str);
                c62112rgA0K.A69("time_on_screen_in_milliseconds", numValueOf);
                c62112rgA0K.A7f("end_point", A00(c62112rgA0K, gqh, i));
                GQH.A01(c62112rgA0K, gqh);
            }
            this.A0A = null;
            Handler handlerA0I = AbstractC93754aD.A0I(this.A01);
            H9e h9e = new H9e(this);
            C273418w.A0G(this.A07);
            FbUserSession fbUserSession = this.A00;
            handlerA0I.postDelayed(h9e, C1Vd.A00(AbstractC33568Frm.A01, C1CO.A0A(fbUserSession), 500));
            ((C208589vf) C273418w.A0D(this.A05)).A00(fbUserSession, AbstractC10760Rg.A0V("Impression End, Time: ", iA01));
        }
    }
}
