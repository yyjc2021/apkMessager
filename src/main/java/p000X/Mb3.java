package p000X;

import androidx.lifecycle.MutableLiveData;
import com.facebook.browser.lite.extensions.autofill.base.model.data.contact.ContactEntryModel;
import com.fbpay.w3c.CardDetails;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public abstract class Mb3 {
    public static final void A00(ContactEntryModel contactEntryModel, NG9 ng9, BTP btp, CardDetails cardDetails) {
        C24750yX.A0G(ng9, 0);
        C18Q.A0W(cardDetails, contactEntryModel, btp);
        ContactEntryModel contactEntryModelA0L = NPe.A07(ng9, cardDetails) ? AbstractC44812L6r.A0L(AbstractC100254m8.A02(cardDetails.A00)) : contactEntryModel;
        Integer num = (Integer) btp.A00;
        C24750yX.A0G(num, 5);
        C45164LUg c45164LUg = new C45164LUg();
        c45164LUg.A03 = ng9;
        c45164LUg.A05 = cardDetails;
        c45164LUg.A02 = contactEntryModel;
        c45164LUg.A01 = contactEntryModelA0L;
        MutableLiveData mutableLiveDataA0B = AbstractC22352AkD.A0B(true);
        c45164LUg.A00 = mutableLiveDataA0B;
        boolean z = ng9.A07.A05.A08;
        c45164LUg.A06 = z;
        C50367OOd c50367OOdA01 = C50367OOd.A01(c45164LUg, 23);
        C50367OOd c50367OOdA012 = C50367OOd.A01(c45164LUg, 24);
        C46142Lrw c46142Lrw = new C46142Lrw();
        c46142Lrw.A03 = ng9;
        c46142Lrw.A04 = cardDetails;
        c46142Lrw.A02 = contactEntryModel;
        c46142Lrw.A01 = contactEntryModelA0L;
        c46142Lrw.A00 = mutableLiveDataA0B;
        c46142Lrw.A06 = c50367OOdA01;
        c46142Lrw.A07 = c50367OOdA012;
        c46142Lrw.A08 = z;
        c46142Lrw.A05 = num;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c45164LUg.A04 = c46142Lrw;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        MTP mtpA00 = AbstractC47066Mbk.A00(ng9, c45164LUg);
        if (mtpA00 == null) {
            NNj.A04(ng9, btp, C0RG.A0j);
            return;
        }
        AbstractC48413N3w.A02(mtpA00);
        EnumC99524kr enumC99524kr = EnumC99524kr.A04;
        NMP.A01(enumC99524kr, ng9, mtpA00, null, btp, null);
        C48389N2c c48389N2cA00 = N4O.A00(ng9, AbstractC47046MbQ.A00(AbstractC47062Mbg.A00(ng9, cardDetails)), "CONTACT_AND_PAYMENT_AUTOFILL");
        c48389N2cA00.A0K = !ng9.A07.A05.A06;
        Set setKeySet = AbstractC100254m8.A06(contactEntryModel.A00).keySet();
        if (setKeySet == null) {
            setKeySet = C18170lm.A00;
        }
        c48389N2cA00.A04 = AbstractC47057Mbb.A00(AbstractC061104s.A00(NMz.A0G, setKeySet));
        c48389N2cA00.A0A = enumC99524kr.value;
        AbstractC48422N4k.A00(ng9, c48389N2cA00);
    }
}
