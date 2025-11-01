package p000X;

import android.os.RemoteException;
import androidx.lifecycle.MutableLiveData;
import com.facebook.browser.lite.ipc.BrowserLiteCallback;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.OFf */
/* loaded from: classes9.dex */
public final class RunnableC50171OFf implements Runnable {
    public static final String __redex_internal_original_name = "ContactUsageActionHandler$showContactUsageBottomsheet$1";
    public final /* synthetic */ NG9 A00;
    public final /* synthetic */ C48389N2c A01;
    public final /* synthetic */ BTP A02;
    public final /* synthetic */ Integer A03;
    public final /* synthetic */ Integer A04;
    public final /* synthetic */ List A05;

    public RunnableC50171OFf(NG9 ng9, C48389N2c c48389N2c, BTP btp, Integer num, Integer num2, List list) {
        this.A00 = ng9;
        this.A05 = list;
        this.A03 = num;
        this.A04 = num2;
        this.A01 = c48389N2c;
        this.A02 = btp;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NG9 ng9 = this.A00;
        List list = this.A05;
        Integer num = this.A03;
        C45162LUe c45162LUe = new C45162LUe();
        c45162LUe.A01 = ng9;
        c45162LUe.A03 = list;
        MutableLiveData mutableLiveDataA0B = AbstractC22352AkD.A0B(0);
        c45162LUe.A00 = mutableLiveDataA0B;
        boolean z = ng9.A07.A05.A07;
        c45162LUe.A04 = z;
        C50367OOd c50367OOdA01 = C50367OOd.A01(c45162LUe, 12);
        C50367OOd c50367OOdA012 = C50367OOd.A01(c45162LUe, 13);
        C50367OOd c50367OOdA013 = C50367OOd.A01(c45162LUe, 14);
        C50367OOd c50367OOdA014 = C50367OOd.A01(c45162LUe, 15);
        C46141Lrv c46141Lrv = new C46141Lrv();
        c46141Lrv.A01 = ng9;
        c46141Lrv.A03 = list;
        c46141Lrv.A00 = mutableLiveDataA0B;
        c46141Lrv.A04 = c50367OOdA01;
        c46141Lrv.A06 = c50367OOdA012;
        c46141Lrv.A08 = z;
        c46141Lrv.A02 = num;
        c46141Lrv.A07 = c50367OOdA013;
        c46141Lrv.A05 = c50367OOdA014;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c45162LUe.A02 = c46141Lrv;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        MTP mtpA00 = AbstractC47066Mbk.A00(ng9, c45162LUe);
        if (mtpA00 == null) {
            AbstractC48723NNk.A03(ng9, this.A02, C0RG.A08, null);
            return;
        }
        C48400N2s c48400N2s = ng9.A09;
        Integer num2 = this.A04;
        c48400N2s.A02(num2, "prompt_name", AbstractC48413N3w.A02(mtpA00), 772805755);
        C48213Mw2 c48213Mw2 = ng9.A07;
        C46082Lpj c46082Lpj = c48213Mw2.A05;
        if (c46082Lpj.A09) {
            c46082Lpj.A09 = false;
            BrowserLiteCallback browserLiteCallback = NOT.A00().A04;
            if (browserLiteCallback != null) {
                try {
                    browserLiteCallback.Cz0();
                } catch (RemoteException e) {
                    C18960nH.A0J("BrowserLiteCallbacker", "Error in setHasShownFbPayDisclosure", e);
                }
            }
            EnumC99524kr enumC99524krA01 = NNm.A01(c48213Mw2, C0RG.A00);
            C48389N2c c48389N2cA00 = C48389N2c.A00(c48213Mw2.A03.A03, AbstractC93724aA.A00(678));
            c48389N2cA00.A0A = enumC99524krA01 != null ? enumC99524krA01.value : null;
            AbstractC48422N4k.A00(ng9, c48389N2cA00);
        }
        AbstractC48413N3w.A02(mtpA00);
        NMP.A01(EnumC99524kr.A03, ng9, mtpA00, this.A01, this.A02, num2);
    }
}
