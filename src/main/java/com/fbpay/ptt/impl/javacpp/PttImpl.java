package com.fbpay.ptt.impl.javacpp;

import com.facebook.jni.HybridData;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import p000X.AnonymousClass001;
import p000X.C20050pB;

/* loaded from: classes9.dex */
public class PttImpl {
    public Set mAtFingerprints;
    public HybridData mHybridData;

    static {
        C20050pB.loadLibrary("fbpayptt-android");
    }

    private native String decodeResponsePtt(String str);

    private native String generatePtt(String str);

    private native String getE2eeError();

    private native byte[] getSigningPayload(String str);

    public static native HybridData initHybrid(byte[] bArr, byte[] bArr2, byte[] bArr3, String[] strArr, String str);

    public String createPtt(String str) {
        return generatePtt(str);
    }

    public String decodeResponse(String str) {
        return decodeResponsePtt(str);
    }

    public String getEncryptionError() {
        return getE2eeError();
    }

    public Map getSigningPayloads() {
        HashMap mapA0w = AnonymousClass001.A0w();
        Iterator it = this.mAtFingerprints.iterator();
        while (it.hasNext()) {
            String strA0h = AnonymousClass001.A0h(it);
            mapA0w.put(strA0h, getSigningPayload(strA0h));
        }
        return Collections.unmodifiableMap(mapA0w);
    }
}
