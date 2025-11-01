package p000X;

import android.app.Application;
import android.content.Context;
import android.content.res.Resources;
import android.os.DeadObjectException;
import com.facebook.resources.compat.RedexResourcesCompat;
import com.google.android.gms.common.api.internal.BackgroundDetector;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.1Yu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC32261Yu {
    public static final C32291Zb A00(Context context) {
        String strA01 = A01(context, "google_app_id");
        String strA012 = A01(context, "google_api_key");
        if (strA01 == null || strA012 == null) {
            return null;
        }
        String strA013 = A01(context, "firebase_database_url");
        String strA014 = A01(context, "gcm_defaultSenderId");
        String strA015 = A01(context, "project_id");
        C1ZW.A06(strA01, "ApplicationId must be set.");
        C1ZW.A06(strA012, "ApiKey must be set.");
        return new C32291Zb(strA01, strA012, strA013, strA014, strA015);
    }

    public static final String A01(Context context, String str) {
        String packageName = context.getPackageName();
        Resources resources = context.getResources();
        int identifier = RedexResourcesCompat.getIdentifier(resources, str, "string", packageName);
        if (identifier == 0) {
            return null;
        }
        return resources.getString(identifier);
    }

    public static final boolean A02(Context context) {
        C32301Zf c32301Zf;
        C32291Zb c32291ZbA00 = A00(context);
        if (c32291ZbA00 == null) {
            C18960nH.A0E("FirebaseInitHelper", "FirebaseApp custom init failure: options is null.");
            return false;
        }
        try {
            if (context.getApplicationContext() instanceof Application) {
                Application application = (Application) context.getApplicationContext();
                AtomicReference atomicReference = C1Zd.A00;
                if (atomicReference.get() == null) {
                    C1Zd c1Zd = new C1Zd();
                    if (C1GT.A00(atomicReference, null, c1Zd)) {
                        BackgroundDetector.A00(application);
                        BackgroundDetector backgroundDetector = BackgroundDetector.A04;
                        synchronized (backgroundDetector) {
                            try {
                                backgroundDetector.A01.add(c1Zd);
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                }
            }
            String strTrim = "[DEFAULT]".trim();
            if (context.getApplicationContext() != null) {
                context = context.getApplicationContext();
            }
            synchronized (C32301Zf.A09) {
                try {
                    Map map = C32301Zf.A0A;
                    boolean z = !map.containsKey(strTrim);
                    String strA0k = AbstractC10760Rg.A0k("FirebaseApp name ", strTrim, " already exists!");
                    if (!z) {
                        C1ZW.A09(z, strA0k);
                    } else if (context != null) {
                        c32301Zf = new C32301Zf(context, c32291ZbA00, strTrim);
                        map.put(strTrim, c32301Zf);
                    } else {
                        C1ZW.A03(context, "Application context cannot be null.");
                    }
                    throw C0RU.createAndThrow();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            C32301Zf.A02(c32301Zf);
            return true;
        } catch (RuntimeException e) {
            if (!(e.getCause() instanceof DeadObjectException)) {
                throw e;
            }
            C18960nH.A0H("FirebaseInitHelper", "DeadObjectException thrown during Firebase initialization.", e);
            return false;
        }
    }
}
