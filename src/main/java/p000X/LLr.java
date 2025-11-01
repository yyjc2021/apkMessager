package p000X;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.fbpay.auth.models.PttPayload;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.security.InvalidAlgorithmParameterException;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.cert.CertificateException;
import java.util.Collections;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class LLr extends ViewModel {
    public Context A00;
    public Bundle A01;
    public MediatorLiveData A02;
    public MediatorLiveData A03;
    public MediatorLiveData A04;
    public MutableLiveData A05;
    public MutableLiveData A06;
    public N2K A07;
    public C48643NDz A08;
    public String A09;

    public static void A00(LLr lLr) {
        PttPayload pttPayloadByCsc;
        try {
            C48643NDz c48643NDzA05 = C95914eP.A0A().A01.A05(lLr.A03() ? "PAYPAL_ACCESS_TOKEN" : "CSC", N6X.A01(lLr.A01));
            MutableLiveData mutableLiveData = lLr.A06;
            NM4 nm4 = C95914eP.A0A().A01;
            String strA00 = N6X.A00(lLr.A01);
            boolean zA03 = lLr.A03();
            String strA002 = C95914eP.A02().A00();
            String packageName = lLr.A00.getPackageName();
            String str = lLr.A09;
            C06D.A02(str);
            Bundle bundle = lLr.A01;
            if (zA03) {
                pttPayloadByCsc = PttPayload.byPayPal(strA002, packageName, str, bundle != null ? bundle.getString("CREDENTIAL_ID") : null, c48643NDzA05.A08, N6X.A01(lLr.A01));
            } else {
                String string = bundle != null ? bundle.getString("CREDENTIAL_ID") : null;
                C06D.A02(string);
                pttPayloadByCsc = PttPayload.byCsc(strA002, packageName, str, string, c48643NDzA05.A08, N6X.A01(lLr.A01));
            }
            HashSet hashSetA0x = AnonymousClass001.A0x();
            Collections.addAll(hashSetA0x, c48643NDzA05);
            Bundle bundle2 = lLr.A01;
            String string2 = bundle2 != null ? bundle2.getString("PAYMENT_ACCOUNT_ID") : null;
            Map mapA02 = NHS.A02(lLr.A01);
            AbstractC93754aD.A1K(nm4, pttPayloadByCsc);
            C24750yX.A0G(mapA02, 5);
            mutableLiveData.setValue(AbstractC47415Mhk.A00(NHT.A00(new C49866O1s(nm4), hashSetA0x), pttPayloadByCsc, strA00, string2, null, null, null, mapA02, hashSetA0x));
            lLr.A08 = c48643NDzA05;
        } catch (IOException | IllegalAccessException | InstantiationException | NoSuchMethodException | NullPointerException | InvocationTargetException | InvalidAlgorithmParameterException | KeyStoreException | NoSuchAlgorithmException | NoSuchProviderException | CertificateException e) {
            lLr.A04.setValue(e);
        }
    }

    public int A01() {
        String string = this.A01.getString("CARD_INFO", "");
        Locale locale = Locale.US;
        return (string.toLowerCase(locale).contains("american express") || this.A01.getString("CARD_INFO", "").toLowerCase(locale).contains("amex")) ? 4 : 3;
    }

    public void A02(Bundle bundle) {
        this.A01 = bundle;
        Bundle bundleA0G = C18N.A0G();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        bundleA0G.putString("BUNDLE_KEY_PAYMENT_TYPE", AbstractC44810L6p.A0h(this.A01, "PAYMENT_TYPE"));
        String strA01 = AbstractC48731NOc.A01(this.A01, 1);
        C06D.A02(strA01);
        bundleA0G.putString("BUNDLE_KEY_PRIMARY_FLOW_TYPE", strA01);
        String strA02 = AbstractC48731NOc.A02(this.A01, 1);
        C06D.A02(strA02);
        bundleA0G.putString("BUNDLE_KEY_PRIMARY_FLOW_STEP_TYPE", strA02);
        if (!TextUtils.isEmpty(AbstractC48731NOc.A01(this.A01, 2)) && !TextUtils.isEmpty(AbstractC48731NOc.A02(this.A01, 2))) {
            bundleA0G.putString("BUNDLE_KEY_SECONDARY_FLOW_TYPE", AbstractC48731NOc.A01(this.A01, 2));
            bundleA0G.putString("BUNDLE_KEY_SECONDARY_FLOW_STEP_TYPE", AbstractC48731NOc.A02(this.A01, 2));
        }
        this.A05.setValue(AbstractC47144Md4.A00(bundleA0G));
    }

    public boolean A03() {
        return "PAYPAL_ACCESS_TOKEN".equalsIgnoreCase(AbstractC48731NOc.A00(this.A01));
    }
}
