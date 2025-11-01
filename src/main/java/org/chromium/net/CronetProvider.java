package org.chromium.net;

import android.content.Context;
import android.util.Log;
import com.facebook.resources.compat.RedexResourcesCompat;
import java.lang.reflect.InvocationTargetException;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import org.chromium.net.CronetEngine;
import p000X.AbstractC10760Rg;
import p000X.AbstractC165607oQ;
import p000X.AnonymousClass001;
import p000X.ECG;

/* loaded from: classes9.dex */
public abstract class CronetProvider {
    public static final String GMS_CORE_CRONET_PROVIDER_CLASS = "com.google.android.gms.net.GmsCoreCronetProvider";
    public static final String JAVA_CRONET_PROVIDER_CLASS = "org.chromium.net.impl.JavaCronetProvider";
    public static final String NATIVE_CRONET_PROVIDER_CLASS = "org.chromium.net.impl.NativeCronetProvider";
    public static final String PLAY_SERVICES_CRONET_PROVIDER_CLASS = "com.google.android.gms.net.PlayServicesCronetProvider";
    public static final String PROVIDER_NAME_APP_PACKAGED = "App-Packaged-Cronet-Provider";
    public static final String PROVIDER_NAME_FALLBACK = "Fallback-Cronet-Provider";
    public static final String RES_KEY_CRONET_IMPL_CLASS = "CronetProviderClassName";
    public static final String TAG = "CronetProvider";
    public final Context mContext;

    public CronetProvider(Context context) {
        if (context == null) {
            throw AnonymousClass001.A0L("Context must not be null");
        }
        this.mContext = context;
    }

    public static boolean addCronetProviderFromResourceFile(Context context, Set set) {
        String strA0v;
        int identifier = RedexResourcesCompat.getIdentifier(context.getResources(), RES_KEY_CRONET_IMPL_CLASS, "string", context.getPackageName());
        boolean z = false;
        if (identifier != 0 && (strA0v = ECG.A0v(context, identifier)) != null && !strA0v.equals(PLAY_SERVICES_CRONET_PROVIDER_CLASS) && !strA0v.equals(GMS_CORE_CRONET_PROVIDER_CLASS) && !strA0v.equals(JAVA_CRONET_PROVIDER_CLASS) && !strA0v.equals(NATIVE_CRONET_PROVIDER_CLASS)) {
            z = true;
            if (!addCronetProviderImplByClassName(context, strA0v, set, true)) {
                Log.e(TAG, AbstractC10760Rg.A12("Unable to instantiate Cronet implementation class ", strA0v, " that is listed as in the app string resource file under ", RES_KEY_CRONET_IMPL_CLASS, " key"));
            }
        }
        return z;
    }

    public static boolean addCronetProviderImplByClassName(Context context, String str, Set set, boolean z) {
        try {
            set.add(context.getClassLoader().loadClass(str).asSubclass(CronetProvider.class).getConstructor(Context.class).newInstance(context));
            return true;
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e) {
            logReflectiveOperationException(str, z, e);
            return false;
        }
    }

    public static List getAllProviders(Context context) {
        LinkedHashSet linkedHashSetA1B = AbstractC165607oQ.A1B();
        addCronetProviderFromResourceFile(context, linkedHashSetA1B);
        addCronetProviderImplByClassName(context, PLAY_SERVICES_CRONET_PROVIDER_CLASS, linkedHashSetA1B, false);
        addCronetProviderImplByClassName(context, GMS_CORE_CRONET_PROVIDER_CLASS, linkedHashSetA1B, false);
        addCronetProviderImplByClassName(context, NATIVE_CRONET_PROVIDER_CLASS, linkedHashSetA1B, false);
        addCronetProviderImplByClassName(context, JAVA_CRONET_PROVIDER_CLASS, linkedHashSetA1B, false);
        return Collections.unmodifiableList(AnonymousClass001.A0v(linkedHashSetA1B));
    }

    public static void logReflectiveOperationException(String str, boolean z, Exception exc) {
        String str2 = TAG;
        if (z) {
            Log.e(str2, AbstractC10760Rg.A0Z("Unable to load provider class: ", str), exc);
        }
    }

    public abstract CronetEngine.Builder createBuilder();

    public abstract String getName();

    public abstract String getVersion();

    public abstract boolean isEnabled();

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("[class=");
        sbA0k.append(AnonymousClass001.A0Y(this));
        sbA0k.append(", name=");
        sbA0k.append("Google-Play-Services-Cronet-Provider");
        sbA0k.append(", version=");
        sbA0k.append(getVersion());
        sbA0k.append(", enabled=");
        sbA0k.append(isEnabled());
        return AnonymousClass001.A0e("]", sbA0k);
    }
}
