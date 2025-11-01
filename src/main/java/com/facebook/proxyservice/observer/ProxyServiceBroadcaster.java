package com.facebook.proxyservice.observer;

import java.util.List;
import p000X.AnonymousClass001;
import p000X.TEB;

/* loaded from: classes11.dex */
public class ProxyServiceBroadcaster {
    public static final TEB Companion = new TEB();
    public static final ProxyServiceBroadcaster instance = new ProxyServiceBroadcaster();
    public String clientAddress = "";
    public String clientRegion = "";
    public String proxyAddress = "";
    public final List observers = AnonymousClass001.A0t();

    public static final ProxyServiceBroadcaster getInstance() {
        return instance;
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public final synchronized String getProxyAddress() {
        return "";
    }

    public final synchronized int getSocksProxyPort() {
        return 0;
    }
}
