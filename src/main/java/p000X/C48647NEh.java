package p000X;

import android.util.Log;
import com.facebook.privacy.e2ee.genericimpl.store.DevicePkeKeypairStoreImplKt;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;
import java.util.concurrent.ConcurrentHashMap;

@Deprecated
/* renamed from: X.NEh, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48647NEh {
    public final ConcurrentHashMap A00 = new ConcurrentHashMap();
    public static final C47865Mpa A02 = new C47865Mpa("LibraryVersion", "");
    public static final C48647NEh A01 = new C48647NEh();

    /* JADX WARN: Removed duplicated region for block: B:32:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0077 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Deprecated
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String A00(String str) throws Throwable {
        String str2;
        InputStream resourceAsStream;
        C1ZW.A06(str, "Please provide a valid libraryName");
        ConcurrentHashMap concurrentHashMap = this.A00;
        if (concurrentHashMap.containsKey(str)) {
            return AbstractC93734aB.A17(str, concurrentHashMap);
        }
        Properties properties = new Properties();
        InputStream inputStream = null;
        property = null;
        String property = null;
        inputStream = null;
        try {
            try {
                resourceAsStream = C48647NEh.class.getResourceAsStream(String.format("/%s.properties", str));
                try {
                    if (resourceAsStream != null) {
                        properties.load(resourceAsStream);
                        property = properties.getProperty(DevicePkeKeypairStoreImplKt.VERSION_JSON_KEY, null);
                    } else {
                        C47865Mpa c47865Mpa = A02;
                        String strA0Z = AbstractC10760Rg.A0Z("Failed to get app version for libraryName: ", str);
                        if (Log.isLoggable("LibraryVersion", 5)) {
                            String str3 = c47865Mpa.A00;
                            if (str3 != null) {
                                strA0Z = str3.concat(strA0Z);
                            }
                            Log.w("LibraryVersion", strA0Z);
                        }
                    }
                } catch (IOException e) {
                    e = e;
                    str2 = null;
                    inputStream = resourceAsStream;
                    C47865Mpa c47865Mpa2 = A02;
                    String strA0Z2 = AbstractC10760Rg.A0Z("Failed to get app version for libraryName: ", str);
                    if (Log.isLoggable("LibraryVersion", 6)) {
                        String str4 = c47865Mpa2.A00;
                        if (str4 != null) {
                            strA0Z2 = str4.concat(strA0Z2);
                        }
                        Log.e("LibraryVersion", strA0Z2, e);
                    }
                    resourceAsStream = inputStream;
                    property = str2;
                    if (resourceAsStream != null) {
                    }
                    if (property == null) {
                    }
                    concurrentHashMap.put(str, property);
                    return property;
                } catch (Throwable th) {
                    th = th;
                    inputStream = resourceAsStream;
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (IOException unused) {
                        }
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e2) {
            e = e2;
            str2 = null;
        }
        if (resourceAsStream != null) {
            try {
                resourceAsStream.close();
            } catch (IOException unused2) {
            }
        }
        if (property == null) {
            property = OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
        }
        concurrentHashMap.put(str, property);
        return property;
    }
}
