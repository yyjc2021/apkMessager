package p000X;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageItemInfo;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.net.ConnectivityManager;
import android.os.Bundle;
import android.util.Log;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.google.android.datatransport.runtime.backends.TransportBackendDiscovery;
import java.lang.reflect.InvocationTargetException;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class Tn7 implements InterfaceC60110U8l {
    public C57150Sh3 A00;
    public C57131Sfl A01;
    public Map A02;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ab  */
    /* JADX WARN: Type inference failed for: r11v2, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r11v4, types: [java.util.AbstractMap, java.util.HashMap] */
    @Override // p000X.InterfaceC60110U8l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized InterfaceC60111U8m AWB(String str) {
        String strA0c;
        ?? EmptyMap;
        PackageManager packageManager;
        String strA00;
        Map map = this.A02;
        if (map.containsKey(str)) {
            return (InterfaceC60111U8m) map.get(str);
        }
        C57131Sfl c57131Sfl = this.A01;
        Map map2 = c57131Sfl.A01;
        Map map3 = map2;
        if (map2 != null) {
            strA0c = AnonymousClass001.A0c(str, map3);
            Tn8 tn8 = null;
            if (strA0c != null) {
            }
            return tn8;
        }
        Context context = c57131Sfl.A00;
        try {
            packageManager = context.getPackageManager();
        } catch (PackageManager.NameNotFoundException unused) {
            Log.w("BackendRegistry", C18M.A00(676));
        }
        if (packageManager == null) {
            strA00 = C18M.A00(694);
        } else {
            ServiceInfo serviceInfo = packageManager.getServiceInfo(new ComponentName(context, (Class<?>) TransportBackendDiscovery.class), 128);
            if (serviceInfo != null) {
                Bundle bundle = ((PackageItemInfo) serviceInfo).metaData;
                if (bundle != null) {
                    EmptyMap = AnonymousClass001.A0w();
                    Iterator<String> it = bundle.keySet().iterator();
                    while (it.hasNext()) {
                        String strA0h = AnonymousClass001.A0h(it);
                        Object obj = bundle.get(strA0h);
                        if ((obj instanceof String) && strA0h.startsWith("backend:")) {
                            String[] strArrSplit = ((String) obj).split(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, -1);
                            for (String str2 : strArrSplit) {
                                String strTrim = str2.trim();
                                if (!strTrim.isEmpty()) {
                                    EmptyMap.put(strTrim, strA0h.substring(8));
                                }
                            }
                        }
                    }
                } else {
                    Log.w("BackendRegistry", "Could not retrieve metadata, returning empty list of transport backends.");
                    EmptyMap = Collections.emptyMap();
                }
                c57131Sfl.A01 = EmptyMap;
                map3 = EmptyMap;
                strA0c = AnonymousClass001.A0c(str, map3);
                Tn8 tn82 = null;
                if (strA0c != null) {
                    try {
                        try {
                            try {
                                if (((U71) Class.forName(strA0c).asSubclass(U71.class).getDeclaredConstructor(null).newInstance(null)) != null) {
                                    C57150Sh3 c57150Sh3 = this.A00;
                                    Context context2 = c57150Sh3.A00;
                                    InterfaceC60115U8q interfaceC60115U8q = c57150Sh3.A02;
                                    InterfaceC60115U8q interfaceC60115U8q2 = c57150Sh3.A01;
                                    if (context2 == null) {
                                        throw AnonymousClass001.A0R("Null applicationContext");
                                    }
                                    if (interfaceC60115U8q == null) {
                                        throw AnonymousClass001.A0R("Null wallClock");
                                    }
                                    if (interfaceC60115U8q2 == null) {
                                        throw AnonymousClass001.A0R("Null monotonicClock");
                                    }
                                    if (str == null) {
                                        throw AnonymousClass001.A0R("Null backendName");
                                    }
                                    tn82 = new Tn8();
                                    O5Z o5z = new O5Z();
                                    C59528Trk.A00.AHV(o5z);
                                    o5z.A01 = true;
                                    tn82.A05 = new C48298Myq(o5z);
                                    tn82.A01 = context2;
                                    tn82.A02 = (ConnectivityManager) context2.getSystemService("connectivity");
                                    String str3 = C59368Tn4.A02;
                                    try {
                                        tn82.A06 = new URL(str3);
                                        tn82.A03 = interfaceC60115U8q2;
                                        tn82.A04 = interfaceC60115U8q;
                                        tn82.A00 = 40000;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        map.put(str, tn82);
                                    } catch (MalformedURLException e) {
                                        throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Invalid url: ", str3), e);
                                    }
                                }
                            } catch (NoSuchMethodException e2) {
                                Log.w("BackendRegistry", String.format("Could not instantiate %s", strA0c), e2);
                            } catch (InvocationTargetException e3) {
                                Log.w("BackendRegistry", String.format("Could not instantiate %s", strA0c), e3);
                            }
                        } catch (IllegalAccessException e4) {
                            Log.w("BackendRegistry", String.format("Could not instantiate %s.", strA0c), e4);
                        } catch (InstantiationException e5) {
                            Log.w("BackendRegistry", String.format("Could not instantiate %s.", strA0c), e5);
                        }
                    } catch (ClassNotFoundException e6) {
                        Log.w("BackendRegistry", String.format("Class %s is not found.", strA0c), e6);
                    }
                }
                return tn82;
            }
            strA00 = "TransportBackendDiscovery has no service info.";
        }
        Log.w("BackendRegistry", strA00);
        Log.w("BackendRegistry", "Could not retrieve metadata, returning empty list of transport backends.");
        EmptyMap = Collections.emptyMap();
        c57131Sfl.A01 = EmptyMap;
        map3 = EmptyMap;
        strA0c = AnonymousClass001.A0c(str, map3);
        Tn8 tn822 = null;
        if (strA0c != null) {
        }
        return tn822;
    }
}
