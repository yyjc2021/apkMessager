package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.business.common.calltoaction.CallToActionContextParams;
import com.facebook.messaging.business.common.calltoaction.model.AdCallToAction;
import com.facebook.messaging.business.common.calltoaction.model.CallToAction;
import com.facebook.messaging.business.montageads.models.MontageAdsMediaInfo;
import com.facebook.messaging.business.montageads.models.SingleMontageAd;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.viewer.MontageViewerFragment;
import com.google.common.collect.ImmutableList;
import org.json.JSONException;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class GDI {
    public final /* synthetic */ EWA A00;
    public final /* synthetic */ SingleMontageAd A01;

    public GDI(EWA ewa, SingleMontageAd singleMontageAd) {
        this.A00 = ewa;
        this.A01 = singleMontageAd;
    }

    public void A00() {
        int i;
        EWA ewa = this.A00;
        if (ewa.A0N && (i = ewa.A00) > 0) {
            ewa.A00 = i - 1;
            ewa.A1X();
        } else {
            FhG fhG = ewa.A0L;
            if (fhG != null) {
                MontageViewerFragment.A0h((MontageViewerFragment) ((EHS) fhG).A00, true);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void A01(NMA nma, Integer num, Integer num2, String str) throws JSONException {
        FhG fhG;
        NMA nma2 = nma;
        C18P.A1I(num, num2);
        EWA ewa = this.A00;
        C32804FcJ c32804FcJ = ewa.A0I;
        if (c32804FcJ != null) {
            SingleMontageAd singleMontageAd = this.A01;
            int i = ewa.A00;
            ImmutableList immutableList = singleMontageAd.A04;
            AdCallToAction adCallToAction = ((MontageAdsMediaInfo) immutableList.get(i)).A03;
            if (adCallToAction != null) {
                GQH gqh = (GQH) C273418w.A0D(c32804FcJ.A05);
                FbUserSession fbUserSession = c32804FcJ.A02;
                String str2 = singleMontageAd.A08;
                String strValueOf = String.valueOf(((CallToAction) adCallToAction).A00);
                int i2 = singleMontageAd.A00;
                String str3 = ((MontageAdsMediaInfo) immutableList.get(i)).A06;
                if (nma == null) {
                    HTL htl = gqh.A00;
                    gqh.A07.get();
                    AbstractC272018e.A0F(htl);
                    try {
                        C47645Mlo c47645Mlo = new C47645Mlo((Ft6) AbstractC93744aC.A0a(101265));
                        AbstractC272018e.A0D();
                        C77173i9 c77173i9A00 = C41644Jl0.A00(str2);
                        nma2 = new NMA(c47645Mlo, null, c77173i9A00, "LCF");
                        nma2.A05(c77173i9A00);
                    } catch (Throwable th) {
                        AbstractC272018e.A0D();
                        throw th;
                    }
                }
                AbstractC47004MaQ.A00(nma2, "cta_click".equals(str) ? 86 : 321, -2);
                if (strValueOf != null) {
                    try {
                        if (AnonymousClass001.A1Q(C0C4.A04(strValueOf), "fbrpc")) {
                            ((C48331MzR) gqh.A01.get()).A00(nma2);
                        }
                    } catch (Exception unused) {
                    }
                }
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C48331MzR c48331MzR = (C48331MzR) gqh.A01.get();
                if (nma2 != null) {
                    nma2.A06("ALv1.1");
                    if (nma2.A03 != null && nma2.A00 != null) {
                        String strA00 = C55872ea.A00();
                        ((C55872ea) c48331MzR.A00.get()).A0D(strValueOf);
                        nma2.A06("ALv1.2");
                        NMA.A00(nma2, strValueOf, "message_montage_ads", strValueOf, "url", strA00);
                        ((NFQ) c48331MzR.A01.get()).A01(nma2, C1BN.A01(), Long.valueOf(AnonymousClass001.A06()));
                    }
                }
                C62112rg c62112rgA0K = AbstractC93734aB.A0K(C1OD.A03, GQH.A00(gqh), C18M.A00(1801));
                if (c62112rgA0K.isSampled()) {
                    ECF.A1N(c62112rgA0K, str2);
                    c62112rgA0K.A7f(AbstractC165597oP.A00(42), str);
                    c62112rgA0K.A7f(AbstractC36434HSp.A00(25), num2.intValue() != 0 ? "business_profile" : "story_ads");
                    c62112rgA0K.A7f(AbstractC93724aA.A00(50), FiI.A00(num));
                    c62112rgA0K.A6X("ad_position", C18N.A0l(i2));
                    c62112rgA0K.A7f("item_id", str3);
                    c62112rgA0K.Beo();
                }
                if (singleMontageAd.A05.contains("MESSENGER_DESTINATION") && (fhG = c32804FcJ.A06) != null) {
                    ((C41895JrG) c32804FcJ.A03.get()).A04(fbUserSession, singleMontageAd.A0A, singleMontageAd.A0B, str2, i, false, false);
                    fhG.A03();
                    return;
                }
                ThreadKey threadKeyA02 = ((C51S) c32804FcJ.A04.get()).A02(AbstractC93734aB.A09(singleMontageAd.A0B));
                GJL gjl = new GJL();
                gjl.A01 = c32804FcJ.A01;
                gjl.A06 = threadKeyA02;
                gjl.A03 = EnumC32459FLb.A0S;
                ((C34411GQb) c32804FcJ.A07.get()).A03(fbUserSession, new CallToActionContextParams(gjl), adCallToAction);
            }
        }
    }

    public void A02(Integer num) {
        C24750yX.A0G(num, 0);
        EWA ewa = this.A00;
        if (ewa.A0N && ewa.A00 < ECF.A06(this.A01.A04)) {
            ewa.A00++;
            ewa.A1X();
        } else {
            if (num == C0RG.A00) {
                ewa.By1();
                return;
            }
            FhG fhG = ewa.A0L;
            if (fhG != null) {
                MontageViewerFragment.A0h((MontageViewerFragment) ((EHS) fhG).A00, false);
            }
        }
    }
}
