package com.facebook.messaging.rtc.rsys.pytorchloader;

import p000X.C02M;
import p000X.C072509z;
import p000X.C0K8;
import p000X.C0NH;
import p000X.C20050pB;
import p000X.C273418w;
import p000X.C273518x;

/* loaded from: classes5.dex */
public final class PyTorchLoader {
    public static final String TAG = "RsysPyTorchLoader";
    public static boolean isLoaded;
    public static final /* synthetic */ C0K8[] $$delegatedProperties = {new C072509z(PyTorchLoader.class, "errorReporter", "getErrorReporter()Lcom/facebook/common/errorreporting/FbErrorReporter;")};
    public static final PyTorchLoader INSTANCE = new PyTorchLoader();
    public static final C273418w errorReporter$delegate = C273518x.A00(65727);

    static {
        try {
            C02M.A05("PyTorchLoader.SoLoader.pytorch", -1785105840);
            boolean zLoadLibrary = C20050pB.loadLibrary("dynamic_pytorch_impl", 16);
            isLoaded = zLoadLibrary;
            isLoaded = zLoadLibrary && C20050pB.loadLibrary("torch-code-gen", 16);
            C02M.A00(-206258874);
        } catch (UnsatisfiedLinkError e) {
            isLoaded = false;
            C273418w.A06(errorReporter$delegate).softReport(TAG, "SoLoader pytorch library exception:", e);
        }
    }

    public static final boolean ensureInitialized() {
        return isLoaded;
    }

    public final C0NH getErrorReporter() {
        return C273418w.A06(errorReporter$delegate);
    }

    public final boolean isLoaded() {
        return isLoaded;
    }

    public final void setLoaded(boolean z) {
        isLoaded = z;
    }
}
