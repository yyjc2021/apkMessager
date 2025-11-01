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
import java.util.Map;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class LLt extends ViewModel {
    public static final Set A0B;
    public Context A00;
    public Bundle A01;
    public MediatorLiveData A02;
    public MediatorLiveData A03;
    public MediatorLiveData A04;
    public MutableLiveData A05;
    public MutableLiveData A06;
    public N2K A07;
    public C48643NDz A08;
    public C48643NDz A09;
    public String A0A;

    static {
        HashSet hashSetA0x = AnonymousClass001.A0x();
        hashSetA0x.add("CREATE_PIN");
        hashSetA0x.add("CONFIRM_PIN");
        hashSetA0x.add("VERIFY_PIN");
        A0B = hashSetA0x;
    }

    public static boolean A00(LLt lLt) {
        return "CONFIRM_PIN".equalsIgnoreCase(AbstractC48731NOc.A02(lLt.A01, 1)) || "CONFIRM_PIN".equalsIgnoreCase(AbstractC48731NOc.A02(lLt.A01, 2));
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00f5 A[Catch: IOException | IllegalAccessException | InstantiationException | NoSuchMethodException | NullPointerException | InvocationTargetException | InvalidAlgorithmParameterException | KeyStoreException | NoSuchAlgorithmException | NoSuchProviderException | CertificateException -> 0x013a, TryCatch #0 {IOException | IllegalAccessException | InstantiationException | NoSuchMethodException | NullPointerException | InvocationTargetException | InvalidAlgorithmParameterException | KeyStoreException | NoSuchAlgorithmException | NoSuchProviderException | CertificateException -> 0x013a, blocks: (B:24:0x00b2, B:26:0x00f5, B:27:0x00fd, B:32:0x0111, B:33:0x0117, B:28:0x0103), top: B:38:0x00b2 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0103 A[Catch: IOException | IllegalAccessException | InstantiationException | NoSuchMethodException | NullPointerException | InvocationTargetException | InvalidAlgorithmParameterException | KeyStoreException | NoSuchAlgorithmException | NoSuchProviderException | CertificateException -> 0x013a, TryCatch #0 {IOException | IllegalAccessException | InstantiationException | NoSuchMethodException | NullPointerException | InvocationTargetException | InvalidAlgorithmParameterException | KeyStoreException | NoSuchAlgorithmException | NoSuchProviderException | CertificateException -> 0x013a, blocks: (B:24:0x00b2, B:26:0x00f5, B:27:0x00fd, B:32:0x0111, B:33:0x0117, B:28:0x0103), top: B:38:0x00b2 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x010f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A01() {
        MediatorLiveData mediatorLiveData;
        Object nd8;
        C48643NDz c48643NDz;
        C48643NDz[] c48643NDzArr;
        HashSet hashSetA0x;
        if (A04()) {
            if (!TextUtils.isEmpty(this.A0A)) {
                N2K n2k = this.A07;
                M7I m7i = new M7I(n2k, n2k.A03, this.A0A, AbstractC44810L6p.A0h(this.A01, "PAYMENT_TYPE"), NHS.A02(this.A01));
                NKp.A03(m7i);
                C45036LLe c45036LLe = ((NKp) m7i).A03;
                this.A03.addSource(c45036LLe, new C48897Nct(c45036LLe, this, 9));
                return;
            }
            mediatorLiveData = this.A04;
            nd8 = AnonymousClass001.A0L("Field can not be empty");
        } else {
            if (A00(this)) {
                String str = this.A0A;
                C06D.A02(str);
                if (!str.equals(AbstractC44810L6p.A0h(this.A01, "AUTH_FLOW_UTIL_PIN_ENTERED"))) {
                    mediatorLiveData = this.A04;
                    nd8 = AnonymousClass001.A0L("Pin did not match");
                }
                try {
                    C48643NDz c48643NDzA05 = C95914eP.A0A().A01.A05("PIN", N6X.A01(this.A01));
                    String strA00 = C95914eP.A02().A00();
                    String packageName = this.A00.getPackageName();
                    String str2 = this.A0A;
                    C06D.A02(str2);
                    PttPayload pttPayloadByPin = PttPayload.byPin(strA00, packageName, str2, c48643NDzA05.A08, N6X.A01(this.A01));
                    MutableLiveData mutableLiveData = this.A06;
                    NM4 nm4 = C95914eP.A0A().A01;
                    String strA002 = N6X.A00(this.A01);
                    c48643NDz = this.A09;
                    if (c48643NDz == null) {
                        c48643NDzArr = new C48643NDz[]{c48643NDzA05, c48643NDz};
                        hashSetA0x = AnonymousClass001.A0x();
                    } else {
                        c48643NDzArr = new C48643NDz[]{c48643NDzA05};
                        hashSetA0x = AnonymousClass001.A0x();
                    }
                    Collections.addAll(hashSetA0x, c48643NDzArr);
                    Bundle bundle = this.A01;
                    String string = bundle == null ? bundle.getString("PAYMENT_ACCOUNT_ID") : null;
                    Map mapA02 = NHS.A02(this.A01);
                    AbstractC93754aD.A1K(nm4, pttPayloadByPin);
                    C24750yX.A0G(mapA02, 5);
                    mutableLiveData.postValue(AbstractC47415Mhk.A00(NHT.A00(new C49866O1s(nm4), hashSetA0x), pttPayloadByPin, strA002, string, null, null, null, mapA02, hashSetA0x));
                    this.A08 = c48643NDzA05;
                    return;
                } catch (IOException | IllegalAccessException | InstantiationException | NoSuchMethodException | NullPointerException | InvocationTargetException | InvalidAlgorithmParameterException | KeyStoreException | NoSuchAlgorithmException | NoSuchProviderException | CertificateException e) {
                    this.A04.postValue(e);
                    return;
                }
            }
            if (!"CREATE_PIN".equalsIgnoreCase(AbstractC48731NOc.A02(this.A01, 2)) && !"CREATE_PIN".equalsIgnoreCase(AbstractC48731NOc.A02(this.A01, 1))) {
                if (!"VERIFY_PIN".equalsIgnoreCase(AbstractC48731NOc.A02(this.A01, 1))) {
                    return;
                }
                C48643NDz c48643NDzA052 = C95914eP.A0A().A01.A05("PIN", N6X.A01(this.A01));
                String strA003 = C95914eP.A02().A00();
                String packageName2 = this.A00.getPackageName();
                String str22 = this.A0A;
                C06D.A02(str22);
                PttPayload pttPayloadByPin2 = PttPayload.byPin(strA003, packageName2, str22, c48643NDzA052.A08, N6X.A01(this.A01));
                MutableLiveData mutableLiveData2 = this.A06;
                NM4 nm42 = C95914eP.A0A().A01;
                String strA0022 = N6X.A00(this.A01);
                c48643NDz = this.A09;
                if (c48643NDz == null) {
                }
                Collections.addAll(hashSetA0x, c48643NDzArr);
                Bundle bundle2 = this.A01;
                if (bundle2 == null) {
                }
                Map mapA022 = NHS.A02(this.A01);
                AbstractC93754aD.A1K(nm42, pttPayloadByPin2);
                C24750yX.A0G(mapA022, 5);
                mutableLiveData2.postValue(AbstractC47415Mhk.A00(NHT.A00(new C49866O1s(nm42), hashSetA0x), pttPayloadByPin2, strA0022, string, null, null, null, mapA022, hashSetA0x));
                this.A08 = c48643NDzA052;
                return;
            }
            Bundle bundleA0G = C18N.A0G();
            String str3 = this.A0A;
            C06D.A02(str3);
            bundleA0G.putString("AUTH_FLOW_UTIL_PIN_ENTERED", str3);
            mediatorLiveData = this.A03;
            nd8 = new ND8(NPO.A02(new C82663sU(null, bundleA0G)));
        }
        mediatorLiveData.postValue(nd8);
    }

    public void A02(Bundle bundle, C48643NDz c48643NDz) {
        this.A01 = bundle;
        this.A09 = c48643NDz;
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

    public final void A03(String str) {
        this.A0A = str;
        this.A04.postValue(null);
        if (A04() || TextUtils.isEmpty(str) || str.length() != 4) {
            return;
        }
        A01();
    }

    public boolean A04() {
        return "RECOVER_PIN".equalsIgnoreCase(AbstractC48731NOc.A02(this.A01, 2)) || "RECOVER_PIN".equalsIgnoreCase(AbstractC48731NOc.A02(this.A01, 1));
    }

    public boolean A05() {
        if (!TextUtils.isEmpty(AbstractC48731NOc.A02(this.A01, 2))) {
            return false;
        }
        String strA02 = AbstractC48731NOc.A02(this.A01, 1);
        C06D.A02(strA02);
        return "VERIFY_PIN".equalsIgnoreCase(strA02);
    }
}
