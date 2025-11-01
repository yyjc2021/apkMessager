package com.facebook.tigon;

import com.facebook.jni.HybridData;
import com.facebook.tigon.iface.TigonRequest;
import com.facebook.tigon.iface.TigonServiceHolder;
import java.nio.ByteBuffer;
import java.util.concurrent.Executor;
import p000X.AbstractC85553yf;
import p000X.C194979Hm;
import p000X.C1HN;
import p000X.C20050pB;
import p000X.C24750yX;
import p000X.C4Db;
import p000X.C5RN;
import p000X.C5RO;
import p000X.C5RP;
import p000X.C85543ye;

/* loaded from: classes2.dex */
public class TigonXplatService extends TigonServiceHolder {
    public static final int DEFAULT_BUFFER_SIZE = 1024;
    public final C4Db mTigonRequestCounter;

    public TigonXplatService(HybridData hybridData, TigonErrorReporter tigonErrorReporter, C4Db c4Db) {
        super(hybridData);
        this.mTigonRequestCounter = c4Db;
        try {
            C20050pB.loadLibrary("tigonjni");
        } catch (Throwable th) {
            if (tigonErrorReporter != null) {
                tigonErrorReporter.softReport("Tigon: TigonXplatService", th);
            }
            throw th;
        }
    }

    private native TigonXplatRequestToken sendRequestBodyBufferIntegerBuffer(TigonRequest tigonRequest, byte[] bArr, int i, TigonBodyProvider tigonBodyProvider, byte[] bArr2, int i2, TigonCallbacks tigonCallbacks, Executor executor);

    private native TigonXplatRequestToken sendRequestIntegerBuffer(TigonRequest tigonRequest, byte[] bArr, int i, ByteBuffer[] byteBufferArr, int i2, TigonCallbacks tigonCallbacks, Executor executor);

    public void cancelAllRequests() {
    }

    @Override // com.facebook.tigon.iface.TigonServiceHolder
    public String generateBugReport() {
        return "Unsupported.";
    }

    public boolean isAvailable() {
        HybridData hybridData = this.mHybridData;
        if (hybridData == null) {
            return false;
        }
        return hybridData.isValid();
    }

    public native boolean isObservable();

    public void onPreRequest(TigonRequest tigonRequest) {
    }

    public native void releaseBodyBuffer(ByteBuffer byteBuffer);

    public TigonRequestToken sendRequest(TigonRequest tigonRequest, TigonBodyProvider tigonBodyProvider, TigonCallbacks tigonCallbacks, Executor executor) {
        onPreRequest(tigonRequest);
        C85543ye c85543ye = new C85543ye();
        c85543ye.A01 = new byte[1024];
        AbstractC85553yf.A00.A01(c85543ye, tigonRequest);
        C4Db c4Db = this.mTigonRequestCounter;
        if (c4Db != null) {
            ((C1HN) c4Db).A08.getAndIncrement();
        }
        C85543ye c85543ye2 = new C85543ye();
        c85543ye2.A01 = new byte[1024];
        if (tigonBodyProvider != null) {
            C5RN c5rn = tigonBodyProvider.mInfo;
            if (c5rn == null) {
                c5rn = new C5RN();
                tigonBodyProvider.mInfo = c5rn;
            }
            C5RP c5rp = C5RO.A00;
            C24750yX.A0G(c5rp, 0);
            C194979Hm c194979Hm = (C194979Hm) c5rn.A00.get(c5rp);
            if (c194979Hm != null) {
                c85543ye2.A00((byte) 1);
                c85543ye2.A00(c194979Hm.A00 ? (byte) 1 : (byte) 0);
                c85543ye2.A00(c194979Hm.A01 ? (byte) 1 : (byte) 0);
            } else {
                c85543ye2.A00((byte) 0);
            }
        }
        return sendRequestBodyBufferIntegerBuffer(tigonRequest, c85543ye.A01, c85543ye.A00, tigonBodyProvider, c85543ye2.A01, c85543ye2.A00, tigonCallbacks, executor);
    }

    @Override // com.facebook.tigon.iface.TigonServiceHolder
    public boolean setInAppProxyHostAndPort(String str, int i, String str2) {
        return false;
    }

    @Override // com.facebook.tigon.iface.TigonServiceHolder
    public void setSystemProxyHostAndPort(String str, int i) {
    }

    public TigonRequestToken sendRequest(TigonRequest tigonRequest, ByteBuffer[] byteBufferArr, int i, TigonCallbacks tigonCallbacks, Executor executor) {
        onPreRequest(tigonRequest);
        C85543ye c85543ye = new C85543ye();
        c85543ye.A01 = new byte[1024];
        AbstractC85553yf.A00.A01(c85543ye, tigonRequest);
        C4Db c4Db = this.mTigonRequestCounter;
        if (c4Db != null) {
            ((C1HN) c4Db).A08.getAndIncrement();
        }
        return sendRequestIntegerBuffer(tigonRequest, c85543ye.A01, c85543ye.A00, byteBufferArr, i, tigonCallbacks, executor);
    }
}
