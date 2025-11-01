package org.chromium.net;

import android.content.Context;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLStreamHandlerFactory;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import org.chromium.net.UrlRequest;
import p000X.AbstractC10760Rg;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C50194OGc;

/* loaded from: classes10.dex */
public abstract class CronetEngine {
    public static final String TAG = "CronetEngine";

    public CronetEngine() {
        throw C0RU.createAndThrow();
    }

    public abstract URLStreamHandlerFactory createURLStreamHandlerFactory();

    public abstract byte[] getGlobalMetricsDeltas();

    public abstract String getVersionString();

    public abstract UrlRequest.Builder newUrlRequestBuilder(String str, UrlRequest.Callback callback, Executor executor);

    public abstract URLConnection openConnection(URL url);

    public abstract void shutdown();

    public abstract void startNetLogToFile(String str, boolean z);

    public abstract void stopNetLog();

    /* loaded from: classes9.dex */
    public class Builder {
        public static final int HTTP_CACHE_DISABLED = 0;
        public static final int HTTP_CACHE_DISK = 3;
        public static final int HTTP_CACHE_DISK_NO_HTTP = 2;
        public static final int HTTP_CACHE_IN_MEMORY = 1;
        public final ICronetEngineBuilder mBuilderDelegate;

        public abstract class LibraryLoader {
            public LibraryLoader() {
                throw C0RU.createAndThrow();
            }

            public abstract void loadLibrary(String str);
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Builder(Context context) {
            this((ICronetEngineBuilder) null);
            createBuilderDelegate(context);
        }

        /* JADX WARN: Code restructure failed: missing block: B:44:0x0041, code lost:
        
            return java.lang.Integer.signum(r1 - r6.length);
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public static int compareVersions(String str, String str2) {
            if (str == null || str2 == null) {
                throw AnonymousClass001.A0L("The input values cannot be null");
            }
            String[] strArrSplit = str.split("\\.");
            String[] strArrSplit2 = str2.split("\\.");
            int i = 0;
            while (true) {
                int length = strArrSplit.length;
                if (i >= length || i >= strArrSplit2.length) {
                    break;
                }
                try {
                    int iA01 = AbstractC93734aB.A01(i, strArrSplit);
                    int iA012 = AbstractC93734aB.A01(i, strArrSplit2);
                    if (iA01 != iA012) {
                        return Integer.signum(iA01 - iA012);
                    }
                    i++;
                } catch (NumberFormatException e) {
                    throw new IllegalArgumentException(AbstractC10760Rg.A0x("Unable to convert version segments into integers: ", strArrSplit[i], " & ", strArrSplit2[i]), e);
                }
            }
        }

        public static ICronetEngineBuilder createBuilderDelegate(Context context) {
            ArrayList arrayListA0v = AnonymousClass001.A0v(CronetProvider.getAllProviders(context));
            getEnabledCronetProviders(context, arrayListA0v);
            ((CronetProvider) arrayListA0v.get(0)).createBuilder();
            return null;
        }

        public static List getEnabledCronetProviders(Context context, List list) {
            if (list.size() == 0) {
                throw AnonymousClass001.A0T("Unable to find any Cronet provider. Have you included all necessary jars?");
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (!((CronetProvider) it.next()).isEnabled()) {
                    it.remove();
                }
            }
            if (list.size() == 0) {
                throw AnonymousClass001.A0T("All available Cronet providers are disabled. A provider should be enabled before it can be used.");
            }
            Collections.sort(list, new C50194OGc(18));
            return list;
        }

        public Builder addPublicKeyPins(String str, Set set, boolean z, Date date) {
            throw AnonymousClass001.A0R("addPublicKeyPins");
        }

        public Builder addQuicHint(String str, int i, int i2) {
            throw AnonymousClass001.A0R("addQuicHint");
        }

        public CronetEngine build() {
            throw AnonymousClass001.A0R("build");
        }

        public Builder enableBrotli(boolean z) {
            throw AnonymousClass001.A0R("enableBrotli");
        }

        public Builder enableHttp2(boolean z) {
            throw AnonymousClass001.A0R("enableHttp2");
        }

        public Builder enableHttpCache(int i, long j) {
            throw AnonymousClass001.A0R("enableHttpCache");
        }

        public Builder enablePublicKeyPinningBypassForLocalTrustAnchors(boolean z) {
            throw AnonymousClass001.A0R("enablePublicKeyPinningBypassForLocalTrustAnchors");
        }

        public Builder enableQuic(boolean z) {
            throw AnonymousClass001.A0R("enableQuic");
        }

        @Deprecated
        public Builder enableSdch(boolean z) {
            return this;
        }

        public String getDefaultUserAgent() {
            throw AnonymousClass001.A0R("getDefaultUserAgent");
        }

        public Builder setLibraryLoader(LibraryLoader libraryLoader) {
            throw AnonymousClass001.A0R("setLibraryLoader");
        }

        public Builder setStoragePath(String str) {
            throw AnonymousClass001.A0R("setStoragePath");
        }

        public Builder setUserAgent(String str) {
            throw AnonymousClass001.A0R("setUserAgent");
        }

        public Builder(ICronetEngineBuilder iCronetEngineBuilder) {
            this.mBuilderDelegate = iCronetEngineBuilder;
        }
    }
}
