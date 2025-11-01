package p000X;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.telephony.TelephonyManager;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import java.net.URL;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Locale;
import java.util.TimeZone;

/* loaded from: classes11.dex */
public final class Tn8 implements InterfaceC60111U8m {
    public int A00;
    public Context A01;
    public ConnectivityManager A02;
    public InterfaceC60115U8q A03;
    public InterfaceC60115U8q A04;
    public C48298Myq A05;
    public URL A06;

    /* JADX WARN: Can't wrap try/catch for region: R(10:38|(1:40)(1:52)|41|(1:43)(2:46|(1:48)(7:49|(1:51)|45|62|53|56|57))|44|45|62|53|56|57) */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00f4, code lost:
    
        r3 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00f5, code lost:
    
        android.util.Log.e(p000X.AbstractC10760Rg.A0Z("TransportRuntime.", "CctTransportBackend"), "Unable to find version code for package", r3);
        r0 = -1;
     */
    @Override // p000X.InterfaceC60111U8m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public SRB ANF(AbstractC57227SjE abstractC57227SjE) {
        int subtype;
        SUY suy;
        NetworkInfo activeNetworkInfo = this.A02.getActiveNetworkInfo();
        SRB srb = (SRB) abstractC57227SjE;
        String str = srb.A04;
        if (str == null) {
            throw AnonymousClass001.A0R("Null transportName");
        }
        Integer num = srb.A03;
        TGZ tgz = srb.A02;
        if (tgz == null) {
            throw AnonymousClass001.A0R("Null encodedPayload");
        }
        Long lValueOf = Long.valueOf(srb.A00);
        Long lValueOf2 = Long.valueOf(srb.A01);
        HashMap mapA12 = AbstractC50863Ofy.A12(srb.A05);
        mapA12.put("sdk-version", String.valueOf(Build.VERSION.SDK_INT));
        mapA12.put("model", Build.MODEL);
        mapA12.put("hardware", Build.HARDWARE);
        mapA12.put("device", Build.DEVICE);
        mapA12.put("product", Build.PRODUCT);
        mapA12.put("os-uild", Build.ID);
        mapA12.put("manufacturer", Build.MANUFACTURER);
        mapA12.put("fingerprint", Build.FINGERPRINT);
        Calendar.getInstance();
        mapA12.put("tz-offset", String.valueOf(TimeZone.getDefault().getOffset(Calendar.getInstance().getTimeInMillis()) / SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE));
        mapA12.put("net-type", String.valueOf(activeNetworkInfo == null ? SUW.NONE.value : activeNetworkInfo.getType()));
        if (activeNetworkInfo == null) {
            suy = SUY.UNKNOWN_MOBILE_SUBTYPE;
        } else {
            subtype = activeNetworkInfo.getSubtype();
            if (subtype != -1) {
                if (SUY.A00.get(subtype) == null) {
                    subtype = 0;
                }
                mapA12.put("mobile-subtype", String.valueOf(subtype));
                mapA12.put("country", Locale.getDefault().getCountry());
                mapA12.put("locale", Locale.getDefault().getLanguage());
                Context context = this.A01;
                mapA12.put("mcc_mnc", ((TelephonyManager) context.getSystemService("phone")).getSimOperator());
                int i = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
                mapA12.put("application_build", Integer.toString(i));
                return AbstractC57717Str.A00(tgz, num, lValueOf, lValueOf2, str, mapA12);
            }
            suy = SUY.COMBINED;
        }
        subtype = suy.value;
        mapA12.put("mobile-subtype", String.valueOf(subtype));
        mapA12.put("country", Locale.getDefault().getCountry());
        mapA12.put("locale", Locale.getDefault().getLanguage());
        Context context2 = this.A01;
        mapA12.put("mcc_mnc", ((TelephonyManager) context2.getSystemService("phone")).getSimOperator());
        int i2 = context2.getPackageManager().getPackageInfo(context2.getPackageName(), 0).versionCode;
        mapA12.put("application_build", Integer.toString(i2));
        return AbstractC57717Str.A00(tgz, num, lValueOf, lValueOf2, str, mapA12);
    }
}
