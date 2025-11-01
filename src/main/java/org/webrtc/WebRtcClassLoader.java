package org.webrtc;

import p000X.AnonymousClass001;

/* loaded from: classes5.dex */
public class WebRtcClassLoader {
    public static Object getClassLoader() {
        ClassLoader classLoader = WebRtcClassLoader.class.getClassLoader();
        if (classLoader != null) {
            return classLoader;
        }
        throw AnonymousClass001.A0T("Failed to get WebRTC class loader.");
    }
}
