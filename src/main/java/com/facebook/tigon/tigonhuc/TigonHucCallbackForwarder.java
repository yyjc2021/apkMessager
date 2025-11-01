package com.facebook.tigon.tigonhuc;

import com.facebook.jni.HybridData;
import com.facebook.tigon.TigonError;
import com.facebook.tigon.iface.TigonErrorCode;
import com.facebook.tigon.iface.TigonRequest;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p000X.AbstractC85553yf;
import p000X.AbstractC90904Mc;
import p000X.AnonymousClass001;
import p000X.C18P;
import p000X.C20050pB;
import p000X.C24750yX;
import p000X.C4TX;
import p000X.C85543ye;
import p000X.C85563yg;
import p000X.C85573yh;

/* loaded from: classes3.dex */
public final class TigonHucCallbackForwarder {
    public static final C4TX Companion = new C4TX();
    public final HybridData mHybridData;

    static {
        C20050pB.loadLibrary("tigonhuc");
    }

    public TigonHucCallbackForwarder(HybridData hybridData) {
        this.mHybridData = hybridData;
    }

    public static /* synthetic */ void getMHybridData$annotations() {
    }

    private final native void onBodyNative(byte[] bArr, int i);

    private final native void onEOMNative();

    private final native void onErrorNative(byte[] bArr, int i);

    private final native void onResponseNative(int i, byte[] bArr, int i2);

    private final native void onStartedNative(byte[] bArr, int i);

    private final native void onUploadProgressNative(long j, long j2);

    public final synchronized void onBody(byte[] bArr, int i) {
        C24750yX.A0G(bArr, 0);
        onBodyNative(bArr, i);
    }

    public final synchronized void onEOM() {
        onEOMNative();
    }

    public final synchronized void onError(int i, String str, int i2, String str2) {
        C18P.A1J(str, str2);
        TigonError tigonError = new TigonError(TigonErrorCode.Companion.fromValue(i), str, i2, str2);
        C85543ye c85543ye = new C85543ye();
        c85543ye.A01 = new byte[1024];
        C85573yh.A00(c85543ye, tigonError);
        onErrorNative(c85543ye.A01, c85543ye.A00);
    }

    public final synchronized void onResponse(int i, Map map) {
        C24750yX.A0G(map, 1);
        C85543ye c85543ye = new C85543ye();
        c85543ye.A01 = new byte[1024];
        C85563yg c85563yg = AbstractC90904Mc.A00;
        C85563yg.A00(c85543ye, map.size());
        Iterator itA12 = AnonymousClass001.A12(map);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            String strA0j = AnonymousClass001.A0j(entryA13);
            List list = (List) entryA13.getValue();
            c85563yg.A02(c85543ye, strA0j);
            C24750yX.A0G(list, 1);
            C85563yg.A00(c85543ye, list.size());
            Iterator it = list.iterator();
            while (it.hasNext()) {
                c85563yg.A02(c85543ye, AnonymousClass001.A0h(it));
            }
        }
        onResponseNative(i, c85543ye.A01, c85543ye.A00);
    }

    public final synchronized void onStarted(TigonRequest tigonRequest) {
        C24750yX.A0G(tigonRequest, 0);
        C85543ye c85543ye = new C85543ye();
        c85543ye.A01 = new byte[1024];
        AbstractC85553yf.A00.A01(c85543ye, tigonRequest);
        onStartedNative(c85543ye.A01, c85543ye.A00);
    }

    public final synchronized void onUploadProgress(long j, long j2) {
        onUploadProgressNative(j, j2);
    }
}
