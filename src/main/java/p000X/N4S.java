package p000X;

import com.facebook.browser.lite.extensions.autofill.base.model.data.contact.ContactEntryModel;
import com.facebook.orca.R;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public abstract class N4S {
    public static final void A00(OW0 ow0, ContactEntryModel contactEntryModel, EnumC46598MHg enumC46598MHg, NG9 ng9) {
        new LWU(1, ow0, enumC46598MHg, ng9.A0C, contactEntryModel).A01(new Void[0]);
        if (ng9.A07.A07.A02) {
            ng9.A0H.A02(ng9);
        }
    }

    public static final void A01(ContactEntryModel contactEntryModel, NG9 ng9, BTP btp) {
        C24750yX.A0G(ng9, 0);
        C18P.A1I(contactEntryModel, btp);
        Integer num = (Integer) btp.A00;
        C24750yX.A0G(num, 3);
        C45161LUd c45161LUd = new C45161LUd();
        c45161LUd.A01 = ng9;
        c45161LUd.A00 = contactEntryModel;
        c45161LUd.A03 = num;
        boolean z = ng9.A07.A05.A07;
        c45161LUd.A04 = z;
        Integer numValueOf = Integer.valueOf(R.string._name_removed__res_0x7f140087);
        int i = R.string._name_removed__res_0x7f140050;
        if (!z) {
            numValueOf = null;
            i = R.string._name_removed__res_0x7f14004e;
        }
        C50367OOd c50367OOdA01 = C50367OOd.A01(c45161LUd, 7);
        c45161LUd.A02 = new C38559IQa(ng9, null, null, null, C29W.A05, numValueOf, Integer.valueOf(R.string._name_removed__res_0x7f14004c), null, c50367OOdA01, C50367OOd.A01(c45161LUd, 8), new C43985Koc(c45161LUd, 9), R.string._name_removed__res_0x7f140088, i, false, true);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        MTP mtpA00 = AbstractC47066Mbk.A00(ng9, c45161LUd);
        if (mtpA00 == null) {
            NNj.A04(ng9, btp, C0RG.A0j);
            return;
        }
        AbstractC48413N3w.A02(mtpA00);
        NMP.A01(EnumC99524kr.A03, ng9, mtpA00, null, btp, null);
        C48243Mxl c48243Mxl = ng9.A06;
        C48389N2c c48389N2cA00 = C48243Mxl.A00(c48243Mxl, "PROMPTED_SAVE");
        c48389N2cA00.A06 = ng9.A07.A02.A07;
        c48389N2cA00.A0K = NMV.A01(ng9);
        c48243Mxl.A01(c48389N2cA00);
        AbstractC48422N4k.A00(ng9, c48389N2cA00);
    }
}
