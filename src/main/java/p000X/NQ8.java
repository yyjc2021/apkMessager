package p000X;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import com.android.billingclient.api.Purchase;
import com.facebook.acra.anr.processmonitor.detector.ProcessErrorMonitorANRDetector;
import java.util.ArrayList;
import org.json.JSONException;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public abstract class NQ8 {
    public static final int A00 = Runtime.getRuntime().availableProcessors();

    public static int A00(Intent intent) {
        if (intent != null) {
            return A01(intent.getExtras());
        }
        A0A("ProxyBillingActivity", "Got null intent!");
        return 0;
    }

    public static int A01(Bundle bundle) {
        if (bundle != null) {
            return bundle.getInt("IN_APP_MESSAGE_RESPONSE_CODE", 0);
        }
        A0A("ProxyBillingActivity", "Unexpected null bundle received!");
        return 0;
    }

    public static int A02(Bundle bundle, String str) {
        String strConcat;
        if (bundle == null) {
            strConcat = "Unexpected null bundle received!";
        } else {
            Object obj = bundle.get("RESPONSE_CODE");
            if (obj == null) {
                A09(str, "getResponseCodeFromBundle() got null response code, assuming OK");
                return 0;
            }
            if (obj instanceof Integer) {
                return AnonymousClass001.A01(obj);
            }
            strConcat = "Unexpected type for bundle response code: ".concat(String.valueOf(AnonymousClass001.A0Y(obj)));
        }
        A0A(str, strConcat);
        return 6;
    }

    public static Bundle A03(String str, boolean z, boolean z2) {
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putString("playBillingLibraryVersion", str);
        if (z && z2) {
            bundleA0G.putBoolean("enablePendingPurchases", true);
        }
        return bundleA0G;
    }

    public static NEj A04(Intent intent, String str) {
        int iA02;
        String strA07;
        NEj nEj;
        if (intent == null) {
            A0A("BillingHelper", "Got null intent!");
            strA07 = "An internal error occurred.";
            nEj = new NEj();
            iA02 = 6;
        } else {
            iA02 = A02(intent.getExtras(), str);
            strA07 = A07(intent.getExtras(), str);
            nEj = new NEj();
        }
        nEj.A00 = iA02;
        nEj.A01 = strA07;
        return nEj;
    }

    public static Purchase A05(String str, String str2) {
        if (str == null || str2 == null) {
            A09("BillingHelper", "Received a null purchase data.");
            return null;
        }
        try {
            Purchase purchase = new Purchase();
            purchase.A00 = str;
            purchase.A01 = str2;
            purchase.A02 = C18N.A18(str);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return purchase;
        } catch (JSONException e) {
            A0A("BillingHelper", "Got JSONException while parsing purchase data: ".concat(e.toString()));
            return null;
        }
    }

    public static String A06(int i) {
        return MH4.A00(i).toString();
    }

    public static String A07(Bundle bundle, String str) {
        String strConcat;
        if (bundle == null) {
            strConcat = "Unexpected null bundle received!";
        } else {
            Object obj = bundle.get("DEBUG_MESSAGE");
            if (obj == null) {
                A09(str, "getDebugMessageFromBundle() got null response code, assuming OK");
                return "";
            }
            if (obj instanceof String) {
                return (String) obj;
            }
            strConcat = "Unexpected type for debug message: ".concat(String.valueOf(AnonymousClass001.A0Y(obj)));
        }
        A0A(str, strConcat);
        return "";
    }

    public static ArrayList A08(Bundle bundle) {
        ArrayList<String> stringArrayList = bundle.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
        ArrayList<String> stringArrayList2 = bundle.getStringArrayList("INAPP_DATA_SIGNATURE_LIST");
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        if (stringArrayList == null || stringArrayList2 == null) {
            Purchase purchaseA05 = A05(bundle.getString("INAPP_PURCHASE_DATA"), bundle.getString("INAPP_DATA_SIGNATURE"));
            if (purchaseA05 == null) {
                A09("BillingHelper", "Couldn't find single purchase data as well.");
                return null;
            }
            arrayListA0t.add(purchaseA05);
        } else {
            A09("BillingHelper", AbstractC10760Rg.A0i("Found purchase list of ", " items", stringArrayList.size()));
            for (int i = 0; i < stringArrayList.size() && i < stringArrayList2.size(); i++) {
                Purchase purchaseA052 = A05(AbstractC44810L6p.A0t(stringArrayList, i), AbstractC44810L6p.A0t(stringArrayList2, i));
                if (purchaseA052 != null) {
                    arrayListA0t.add(purchaseA052);
                }
            }
        }
        return arrayListA0t;
    }

    public static void A09(String str, String str2) {
        if (!Log.isLoggable(str, 2) || str2.isEmpty()) {
            return;
        }
        int i = 40000;
        while (!str2.isEmpty() && i > 0) {
            int iMin = Math.min(str2.length(), Math.min(ProcessErrorMonitorANRDetector.START_DELAY_MS, i));
            str2.substring(0, iMin);
            str2 = str2.substring(iMin);
            i -= iMin;
        }
    }

    public static void A0A(String str, String str2) {
        if (Log.isLoggable(str, 5)) {
            Log.w(str, str2);
        }
    }

    public static void A0B(String str, String str2, Throwable th) {
        if (Log.isLoggable(str, 5)) {
            Log.w(str, str2, th);
        }
    }
}
