package p000X;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import com.facebook.common.dextricks.Constants;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.privacyflowtrigger.messenger.MessengerPrivacyFlowActivity;
import com.google.common.base.Preconditions;
import com.google.gson.Gson;
import java.util.List;

/* renamed from: X.O8c */
/* loaded from: classes9.dex */
public final class RunnableC50008O8c implements Runnable {
    public static final String __redex_internal_original_name = "DelayedLaunchPrivacyFlowTriggerFetcher$1";
    public final /* synthetic */ C46391LzJ A00;

    public RunnableC50008O8c(C46391LzJ c46391LzJ) {
        this.A00 = c46391LzJ;
    }

    /* JADX WARN: Removed duplicated region for block: B:124:0x01af A[Catch: all -> 0x01c5, TryCatch #0 {all -> 0x01c5, blocks: (B:103:0x0137, B:105:0x0158, B:107:0x0162, B:109:0x0168, B:112:0x0170, B:122:0x0189, B:117:0x017b, B:120:0x0183, B:124:0x01af, B:123:0x019a), top: B:129:0x0137 }] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void run() {
        C47831Moy c47831Moy;
        List list;
        C48146Muf c48146Muf;
        C46391LzJ c46391LzJ = this.A00;
        C46849MSt c46849MSt = (C46849MSt) C1C7.A04(((C19p) c46391LzJ.A02.get()).A02(), 131553);
        String str = ((LD1) c46391LzJ).A00;
        C0M4 c0m4 = c46849MSt.A00;
        if (c0m4 != null) {
            if (!C18N.A1X(C1CO.A08(), 36315009344742730L)) {
                MRE mre = (MRE) c0m4.get();
                long jA0D = C18P.A0D(c46849MSt.A01);
                long jA06 = C18O.A06(C18N.A0Q(mre.A00), C18N.A0S(AbstractC96454fT.A01, mre.A01));
                if (jA0D >= jA06) {
                    if (jA0D < jA06 + C18N.A0Q(mre.A00).Atr(C18N.A0S(AbstractC96454fT.A02, mre.A01), 0)) {
                        return;
                    }
                }
            }
            MRE mre2 = (MRE) c0m4.get();
            String strBGI = C18N.A0Q(mre2.A00).BGI(C18N.A0S(AbstractC96454fT.A00, mre2.A01), null);
            if (AbstractC29281Ij.A0A(strBGI) || (c47831Moy = (C47831Moy) new Gson().A06(strBGI, C47831Moy.class)) == null || (list = c47831Moy.A00) == null || list.isEmpty() || (c48146Muf = (C48146Muf) list.get(0)) == null) {
                return;
            }
            C97244gu c97244gu = (C97244gu) AbstractC272018e.A05(49452);
            if (c48146Muf.A04) {
                int i = c48146Muf.A00;
                C0M4 c0m42 = c46849MSt.A00;
                if (c0m42 != null) {
                    MRE mre3 = (MRE) c0m42.get();
                    long jA0D2 = C18P.A0D(c46849MSt.A01);
                    String str2 = mre3.A01;
                    C28051Cd c28051CdA0S = C18N.A0S(AbstractC96454fT.A02, str2);
                    C28051Cd c28051CdA0S2 = C18N.A0S(AbstractC96454fT.A01, str2);
                    C48c c48cA0V = C18P.A0V(mre3.A00);
                    c48cA0V.Ck8(c28051CdA0S, i);
                    c48cA0V.CkB(c28051CdA0S2, jA0D2);
                    c48cA0V.commit();
                }
            }
            C0M4 c0m43 = c97244gu.A03;
            AbstractC44812L6r.A1G(AbstractC93754aD.A0B(c0m43));
            EnumC97304h1 enumC97304h1 = c48146Muf.A01;
            Preconditions.checkNotNull(enumC97304h1, AbstractC93724aA.A00(1707));
            Activity activityA0B = AbstractC93754aD.A0B(c0m43);
            if (((C97284gy) c97244gu.A06.get()).A00(activityA0B, null, str)) {
                int iOrdinal = enumC97304h1.ordinal();
                if (iOrdinal != 2 && iOrdinal != 4) {
                    AbstractC97294h0.A01((InterfaceC12540aG) c97244gu.A04.get(), EnumC96704fv.CLIENT_ERROR, null, str, StringFormatUtil.formatStrLocaleSafe(AbstractC93724aA.A00(619), enumC97304h1.toString()), C97244gu.A00(c97244gu));
                    return;
                }
                try {
                    C47966MrH c47966MrH = (C47966MrH) c97244gu.A05.get();
                    C24750yX.A0H(activityA0B, 0, str);
                    AbstractC44810L6p.A1I(AbstractC272018e.A07(activityA0B, 65552));
                    if (((C97284gy) C273418w.A0D(c47966MrH.A00)).A01(activityA0B, null, str)) {
                        Intent intentA0E = C18N.A0E(activityA0B, MessengerPrivacyFlowActivity.class);
                        String str3 = c48146Muf.A03;
                        if (str3 == null) {
                            intentA0E.putExtra("privacy_flow_mobile_web_uri", str3);
                            intentA0E.putExtra("client_state_json", str);
                            intentA0E.putExtra("flow_name", c48146Muf.A02);
                            AbstractC44814L6t.A10(intentA0E, activityA0B);
                        } else {
                            Uri uriA04 = C0C4.A04(str3);
                            String scheme = uriA04 != null ? uriA04.getScheme() : null;
                            if (scheme == null || !scheme.equalsIgnoreCase("fb-messenger")) {
                                String scheme2 = uriA04 != null ? uriA04.getScheme() : null;
                                if (scheme2 == null || !scheme2.equalsIgnoreCase("fb-messenger-secure")) {
                                }
                            }
                            Intent intentAddFlags = AbstractC93734aB.A0D(uriA04).addFlags(Constants.LOAD_RESULT_PGO);
                            C24750yX.A0C(intentAddFlags);
                            AbstractC10200Or.A09(activityA0B, intentAddFlags);
                        }
                    }
                    AbstractC97294h0.A01((InterfaceC12540aG) c97244gu.A04.get(), EnumC96704fv.CLIENT_FLOW_LAUNCH, null, str, null, C97244gu.A00(c97244gu));
                } catch (Throwable th) {
                    AbstractC97294h0.A01((InterfaceC12540aG) c97244gu.A04.get(), EnumC96704fv.CLIENT_ERROR, null, str, AbstractC10760Rg.A1C("Launcher failure: ", th), C97244gu.A00(c97244gu));
                    throw th;
                }
            }
        }
    }
}
