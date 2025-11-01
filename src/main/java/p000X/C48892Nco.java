package p000X;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.fbpay.w3c.CardDetails;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* renamed from: X.Nco, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48892Nco implements Observer {
    public final /* synthetic */ long A00;
    public final /* synthetic */ LiveData A01;
    public final /* synthetic */ EnumC46598MHg A02;
    public final /* synthetic */ NG9 A03;
    public final /* synthetic */ C17980lP A04;
    public final /* synthetic */ BTK A05;
    public final /* synthetic */ CardDetails A06;
    public final /* synthetic */ C48372N0p A07;

    public C48892Nco(LiveData liveData, EnumC46598MHg enumC46598MHg, NG9 ng9, C17980lP c17980lP, BTK btk, CardDetails cardDetails, C48372N0p c48372N0p, long j) {
        this.A01 = liveData;
        this.A03 = ng9;
        this.A04 = c17980lP;
        this.A00 = j;
        this.A06 = cardDetails;
        this.A02 = enumC46598MHg;
        this.A05 = btk;
        this.A07 = c48372N0p;
    }

    @Override // androidx.lifecycle.Observer
    public /* bridge */ /* synthetic */ void onChanged(Object obj) {
        String message;
        C46812MRc c46812MRc = (C46812MRc) obj;
        C24750yX.A0G(c46812MRc, 0);
        this.A01.removeObserver(this);
        Throwable th = c46812MRc.A01;
        boolean zA1T = AnonymousClass001.A1T(th);
        NG9 ng9 = this.A03;
        int iCurrentTimeMillis = (int) (System.currentTimeMillis() - this.A00);
        C48213Mw2 c48213Mw2 = ng9.A07;
        MHL mhl = c48213Mw2.A05.A04;
        if (zA1T) {
            C24750yX.A0G(mhl, 2);
            String str = mhl == MHL.A03 ? "SUCCEEDED_SAVE_NEW_CARD" : "SUCCEEDED_SAVE_PAYMENT_OPT_IN_DATA";
            C48213Mw2 c48213Mw22 = ng9.A07;
            Map mapA0y = AbstractC93754aD.A0y("presented_end_of_session", String.valueOf(c48213Mw22.A03.A07), C18N.A17("is_payment_save_retry", String.valueOf(c48213Mw22.A09.A06)));
            NEQ neq = NEQ.A00;
            Integer numValueOf = Integer.valueOf(iCurrentTimeMillis);
            LinkedHashMap linkedHashMapA05 = C05A.A05(mapA0y, neq.A00(ng9, numValueOf));
            Integer num = C0RG.A01;
            EnumC99524kr enumC99524krA00 = NNm.A00(c48213Mw22, num);
            NMR.A00(new C46101LqC(numValueOf, null, null, null, null, null, null, null, null, enumC99524krA00 != null ? enumC99524krA00.value : null, linkedHashMapA05, false), ng9, str);
            C99434ki c99434ki = ng9.A0J;
            String str2 = c48213Mw2.A03.A03;
            EnumC99524kr enumC99524kr = EnumC99524kr.A06;
            NMS.A02(enumC99524kr, this.A02, c99434ki, this.A05, num, str2, (String) c46812MRc.A00, AbstractC48419N4h.A00(this.A06), false);
            AbstractC99534ks.A01(enumC99524kr, c99434ki, str2);
            this.A07.A01();
            return;
        }
        C24750yX.A0G(mhl, 2);
        if (th == null || (message = th.getMessage()) == null) {
            message = "Card save failed with empty error message";
        }
        String str3 = mhl == MHL.A03 ? "FAILED_SAVE_NEW_CARD" : "FAILED_SAVE_PAYMENT_OPT_IN_DATA";
        C48213Mw2 c48213Mw23 = ng9.A07;
        LinkedHashMap linkedHashMapA052 = C05A.A05(AbstractC165637oT.A0z("SAVE_CARD_ERRORS", message, C18N.A17("is_payment_save_retry", String.valueOf(c48213Mw23.A09.A06)), C18N.A17("presented_end_of_session", String.valueOf(c48213Mw23.A03.A07))), NEQ.A00.A00(ng9, Integer.valueOf(iCurrentTimeMillis)));
        Integer num2 = C0RG.A01;
        EnumC99524kr enumC99524krA002 = NNm.A00(c48213Mw23, num2);
        String message2 = null;
        NMR.A00(new C46101LqC(null, null, null, null, null, null, null, null, null, enumC99524krA002 != null ? enumC99524krA002.value : null, linkedHashMapA052, false), ng9, str3);
        C99434ki c99434ki2 = ng9.A0J;
        String str4 = c48213Mw2.A03.A03;
        EnumC99524kr enumC99524kr2 = EnumC99524kr.A06;
        List listA00 = AbstractC48419N4h.A00(this.A06);
        if (th != null) {
            message2 = th.getMessage();
        }
        NMS.A00(enumC99524kr2, this.A02, c99434ki2, this.A05, null, null, num2, str4, null, message2, listA00);
    }
}
