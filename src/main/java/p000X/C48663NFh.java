package p000X;

import com.facebook.acra.util.minidump.MinidumpReader;
import com.facebook.payments.currency.CurrencyAmount;
import com.facebook.payments.p2p.datamodel.P2pPaymentConfig;
import com.facebook.payments.p2p.datamodel.P2pPaymentData;

/* renamed from: X.NFh */
/* loaded from: classes9.dex */
public final class C48663NFh {
    public final C35291fi A00 = AbstractC44814L6t.A0C();

    public static void A00(CurrencyAmount currencyAmount, MFC mfc, C48663NFh c48663NFh, String str, String str2, String str3) {
        String str4 = mfc.mNoActionEvent;
        if (str4 == null) {
            if ("SEND".equals(null)) {
                str4 = mfc.mSendEvent;
            } else if (!"REQUEST".equals(null)) {
                return;
            } else {
                str4 = mfc.mRequestEvent;
            }
            if (str4 == null) {
                return;
            }
        }
        C45075LNs c45075LNsA05 = C45075LNs.A05(str4, str);
        c45075LNsA05.A0G("from_payment_trigger", false);
        if (str3 != null) {
            c45075LNsA05.A0E(C18M.A00(MinidumpReader.MODULE_FULL_SIZE), str3);
        }
        if (currencyAmount != null) {
            c45075LNsA05.A0E("payment_value", currencyAmount.A01.toString());
            c45075LNsA05.A0E("currency", currencyAmount.A00);
        }
        if (str2 != null) {
            c45075LNsA05.A0E("entry_point", str2);
        }
        C35291fi c35291fi = c48663NFh.A00;
        if (LNV.A00 == null) {
            synchronized (LNV.class) {
                if (LNV.A00 == null) {
                    LNV.A00 = new LNV(c35291fi);
                }
            }
        }
        LNV.A00.A03(c45075LNsA05);
    }

    public void A01(CurrencyAmount currencyAmount, MFC mfc, String str, String str2) {
        A00(currencyAmount, mfc, this, str, str, str2);
    }

    public void A02(MFC mfc, P2pPaymentConfig p2pPaymentConfig, P2pPaymentData p2pPaymentData) {
        A00(p2pPaymentData.A00(), mfc, this, p2pPaymentConfig.A07.analyticsModule, p2pPaymentConfig.A0H, p2pPaymentConfig.A0I);
    }
}
