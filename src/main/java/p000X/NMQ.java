package p000X;

import android.os.RemoteException;
import com.facebook.browser.lite.ipc.BrowserLiteCallback;
import java.util.List;

/* loaded from: classes9.dex */
public abstract class NMQ {
    public static final void A00(NG9 ng9) {
        boolean zA01 = NMV.A01(ng9);
        C99414kg c99414kg = ng9.A0C;
        c99414kg.A01.A04(new LUZ(c99414kg, Boolean.valueOf(zA01)), zA01 ? AbstractC93724aA.A00(270) : "RESET", "CONTACT_AUTOFILL", false);
        C46082Lpj c46082Lpj = ng9.A07.A05;
        c46082Lpj.A02 = MHL.A03;
        if (c46082Lpj.A07) {
            c46082Lpj.A07 = false;
        }
        if (zA01) {
            c46082Lpj.A06 = true;
        }
    }

    public static final void A01(NG9 ng9) {
        boolean zA01 = NMV.A01(ng9);
        C99414kg c99414kg = ng9.A0C;
        c99414kg.A01.A04(new C45159LUb(c99414kg, Boolean.valueOf(zA01), true), zA01 ? AbstractC93724aA.A00(270) : "RESET", "PAYMENT_AUTOFILL", false);
        C46082Lpj c46082Lpj = ng9.A07.A05;
        c46082Lpj.A04 = MHL.A03;
        c46082Lpj.A08 = false;
        if (zA01) {
            c46082Lpj.A06 = true;
        }
    }

    public static final void A02(NG9 ng9, Integer num) {
        boolean zA1W = AbstractC93744aC.A1W(num);
        if (num == C0RG.A01) {
            BTK btk = ng9.A07.A0K;
            if (((List) btk.A01).isEmpty() && (!AbstractC44810L6p.A1T(ng9.A0D, AbstractC99644l3.A0A) || ((List) btk.A02).isEmpty())) {
                C99414kg c99414kg = ng9.A0C;
                c99414kg.A01.A04(new LUZ(c99414kg, null), "INCREASE", "CONTACT_AUTOFILL", zA1W);
            }
        }
        C46082Lpj c46082Lpj = ng9.A07.A05;
        if (c46082Lpj.A07) {
            BrowserLiteCallback browserLiteCallback = NOT.A00().A04;
            if (browserLiteCallback != null) {
                try {
                    browserLiteCallback.BSz();
                } catch (RemoteException e) {
                    C18960nH.A0J("BrowserLiteCallbacker", "Error in incrementContactReOptInDeclineCount", e);
                }
            }
            c46082Lpj.A07 = zA1W;
        }
    }

    public static final void A03(NG9 ng9, Integer num) {
        boolean zA1W = AbstractC93744aC.A1W(num);
        C48213Mw2 c48213Mw2 = ng9.A07;
        boolean zIsEmpty = C48213Mw2.A00(c48213Mw2).isEmpty();
        if (num == C0RG.A01 && zIsEmpty) {
            C99414kg c99414kg = ng9.A0C;
            c99414kg.A01.A04(new C45159LUb(c99414kg, null, null), "INCREASE", "PAYMENT_AUTOFILL", zA1W);
            c48213Mw2.A05.A01++;
        }
        C46082Lpj c46082Lpj = c48213Mw2.A05;
        if (c46082Lpj.A08) {
            BrowserLiteCallback browserLiteCallback = NOT.A00().A04;
            if (browserLiteCallback != null) {
                try {
                    browserLiteCallback.BT3();
                } catch (RemoteException e) {
                    C18960nH.A0J("BrowserLiteCallbacker", "Error in incrementPaymentReOptInDeclineCount", e);
                }
            }
            c46082Lpj.A08 = zA1W;
        }
    }
}
