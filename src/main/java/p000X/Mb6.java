package p000X;

import androidx.lifecycle.MutableLiveData;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public abstract class Mb6 {
    public static final void A00(NG9 ng9, BTP btp, List list, boolean z) {
        boolean zA1a = AbstractC22357AkI.A1a(btp);
        if (list.isEmpty()) {
            NHD.A02(ng9.A0N, "Cannot showCvvVerificationBottomsheet with empty list of CardDetails");
            return;
        }
        C45168LUk c45168LUk = new C45168LUk();
        c45168LUk.A08 = ng9;
        c45168LUk.A0C = list;
        MutableLiveData mutableLiveDataA0B = AbstractC22352AkD.A0B(0);
        c45168LUk.A07 = mutableLiveDataA0B;
        MutableLiveData mutableLiveDataA0B2 = AbstractC22352AkD.A0B("");
        c45168LUk.A01 = mutableLiveDataA0B2;
        MutableLiveData mutableLiveDataA0B3 = AbstractC22352AkD.A0B("");
        c45168LUk.A00 = mutableLiveDataA0B3;
        MutableLiveData mutableLiveDataA0B4 = AbstractC22352AkD.A0B("");
        c45168LUk.A06 = mutableLiveDataA0B4;
        MutableLiveData mutableLiveDataA0B5 = AbstractC22352AkD.A0B(false);
        c45168LUk.A02 = mutableLiveDataA0B5;
        MutableLiveData mutableLiveDataA0B6 = AbstractC22352AkD.A0B(false);
        c45168LUk.A04 = mutableLiveDataA0B6;
        MutableLiveData mutableLiveDataA0B7 = AbstractC22352AkD.A0B(false);
        c45168LUk.A03 = mutableLiveDataA0B7;
        c45168LUk.A0B = C17700kr.A00;
        MutableLiveData mutableLiveDataA0B8 = AbstractC22352AkD.A0B(false);
        c45168LUk.A05 = mutableLiveDataA0B8;
        c45168LUk.A0E = ONQ.A00;
        c45168LUk.A0D = ONP.A00;
        boolean z2 = ng9.A07.A05.A08;
        c45168LUk.A0F = z2;
        Integer num = C0RG.A00;
        EnumC99524kr enumC99524kr = EnumC99524kr.A06;
        c45168LUk.A09 = new BTK(enumC99524kr, num, num, c45168LUk.A04());
        C50367OOd c50367OOdA01 = C50367OOd.A01(c45168LUk, 16);
        C50367OOd c50367OOdA012 = C50367OOd.A01(c45168LUk, 17);
        C43985Koc c43985Koc = new C43985Koc(c45168LUk, 12);
        C43985Koc c43985Koc2 = new C43985Koc(c45168LUk, 13);
        C50367OOd c50367OOdA013 = C50367OOd.A01(c45168LUk, 18);
        C46143Lrx c46143Lrx = new C46143Lrx();
        c46143Lrx.A08 = ng9;
        c46143Lrx.A09 = list;
        c46143Lrx.A07 = mutableLiveDataA0B;
        c46143Lrx.A00 = mutableLiveDataA0B3;
        c46143Lrx.A06 = mutableLiveDataA0B4;
        c46143Lrx.A01 = mutableLiveDataA0B2;
        c46143Lrx.A02 = mutableLiveDataA0B5;
        c46143Lrx.A04 = mutableLiveDataA0B6;
        c46143Lrx.A03 = mutableLiveDataA0B7;
        c46143Lrx.A05 = mutableLiveDataA0B8;
        c46143Lrx.A0B = c50367OOdA01;
        c46143Lrx.A0C = c50367OOdA012;
        c46143Lrx.A0E = c43985Koc;
        c46143Lrx.A0D = c43985Koc2;
        c46143Lrx.A0F = z2;
        c46143Lrx.A0A = c50367OOdA013;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c45168LUk.A0A = c46143Lrx;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        MTP mtpA00 = AbstractC47066Mbk.A00(ng9, c45168LUk);
        if (mtpA00 == null) {
            AbstractC48723NNk.A03(ng9, btp, C0RG.A08, null);
            return;
        }
        if (z) {
            N4Y.A00(enumC99524kr, ng9, num);
        }
        C48213Mw2 c48213Mw2 = ng9.A07;
        c48213Mw2.A0A.A0A = zA1a;
        AbstractC48413N3w.A02(mtpA00);
        NMP.A01(enumC99524kr, ng9, mtpA00, null, btp, null);
        C99424kh c99424kh = ng9.A0D;
        NHE.A02(NNm.A00(c48213Mw2, num), NQJ.A00(c48213Mw2, c99424kh), ng9, "PROMPTED_VERIFICATION", AbstractC47055MbZ.A00(c48213Mw2, c99424kh));
    }
}
