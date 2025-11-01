package com.facebook.msys.mci;

import com.facebook.simplejni.NativeHolder;
import java.util.HashMap;
import java.util.Map;
import p000X.C30861Py;

/* loaded from: classes2.dex */
public class UrlRequest {
    public final NativeHolder mNativeHolder;

    static {
        C30861Py.A00();
    }

    public UrlRequest(NativeHolder nativeHolder) {
        this.mNativeHolder = nativeHolder;
    }

    private native String[] getHeaderKeys();

    private native String[] getHeaderValues();

    public native byte[] getHttpBody();

    public Map getHttpHeaders() {
        HashMap map = new HashMap();
        String[] headerKeys = getHeaderKeys();
        String[] headerValues = getHeaderValues();
        if (headerKeys != null && headerValues != null) {
            for (int i = 0; i < headerKeys.length; i++) {
                map.put(headerKeys[i], headerValues[i]);
            }
        }
        return map;
    }

    public native String getHttpMethod();

    public native String getUrl();
}
