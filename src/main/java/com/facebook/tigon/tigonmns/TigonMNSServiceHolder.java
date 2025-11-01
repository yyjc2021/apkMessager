package com.facebook.tigon.tigonmns;

import com.facebook.jni.HybridData;
import com.facebook.tigon.iface.TigonServiceHolder;
import com.facebook.tigon.iface.TigonServiceHolderProvider;
import com.facebook.tigon.tigonhuc.HucClient;
import java.util.Iterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.C18M;
import p000X.C18Q;
import p000X.C19q;
import p000X.C20050pB;
import p000X.C24750yX;
import p000X.C82023rH;

/* loaded from: classes3.dex */
public final class TigonMNSServiceHolder extends TigonServiceHolder {
    public static final C82023rH Companion = new C82023rH();
    public final Thread evThread;
    public final String evThreadName;
    public String proxyHost;
    public int proxyPort;

    public interface TigonMNSUnexpectedErrorReporter {
        void report(String str, String str2);
    }

    static {
        C20050pB.loadLibrary("tigonmns-jni");
        C20050pB.loadLibrary("mnscertificateverifier");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TigonMNSServiceHolder(TigonMNSConfig tigonMNSConfig, String str, HucClient hucClient, boolean z, TigonServiceHolderProvider tigonServiceHolderProvider, String str2, String str3) {
        super(initHybrid(tigonMNSConfig, str, hucClient, z, tigonServiceHolderProvider, str2));
        C24750yX.A0G(tigonMNSConfig, 1);
        C24750yX.A0G(str, 2);
        C24750yX.A0G(str2, 6);
        C24750yX.A0G(str3, 7);
        this.evThreadName = str3;
        setJavaHolderNative(this);
        Thread threadNewThread = new C19q(str3, tigonMNSConfig.eventLoopThreadPriority).newThread(new Runnable() { // from class: X.3rL
            public static final String __redex_internal_original_name = "TigonMNSServiceHolder$1";

            @Override // java.lang.Runnable
            public void run() {
                this.A00.runEVLoop();
            }
        });
        this.evThread = threadNewThread;
        threadNewThread.setPriority(tigonMNSConfig.eventLoopThreadStartPriority);
        threadNewThread.start();
        this.proxyHost = "";
        this.proxyPort = 0;
        Iterator it = tigonMNSConfig.preconnectHosts.iterator();
        while (it.hasNext()) {
            preconnect((String) it.next());
        }
    }

    public static final native HybridData initHybrid(TigonMNSConfig tigonMNSConfig, String str, HucClient hucClient, boolean z, TigonServiceHolderProvider tigonServiceHolderProvider, String str2);

    private final native void preconnect(String str);

    public static final void registerUnexpectedErrorHandler(TigonMNSUnexpectedErrorReporter tigonMNSUnexpectedErrorReporter) {
        C24750yX.A0G(tigonMNSUnexpectedErrorReporter, 0);
        registerUnexpectedErrorHandlerNative(tigonMNSUnexpectedErrorReporter);
    }

    public static final native void registerUnexpectedErrorHandlerNative(TigonMNSUnexpectedErrorReporter tigonMNSUnexpectedErrorReporter);

    /* JADX INFO: Access modifiers changed from: private */
    public final native void runEVLoop();

    private final void setJavaHolder() {
        setJavaHolderNative(this);
    }

    private final native void setJavaHolderNative(TigonMNSServiceHolder tigonMNSServiceHolder);

    private final native void setProxyHostAndPortNative(String str, int i, String str2);

    @Override // com.facebook.tigon.iface.TigonServiceHolder
    public native String generateBugReport();

    public final String getEvThreadName() {
        return this.evThreadName;
    }

    @Override // com.facebook.tigon.iface.TigonServiceHolder
    public boolean setInAppProxyHostAndPort(String str, int i, String str2) {
        C24750yX.A0H(str, 0, str2);
        String property = System.getProperty(C18M.A00(199));
        Integer integer = Integer.getInteger(C18M.A00(200));
        if (property != null && property.length() != 0 && integer != null) {
            return false;
        }
        String property2 = System.getProperty(C18M.A00(197));
        Integer integer2 = Integer.getInteger(C18M.A00(198));
        if (property2 != null && property2.length() != 0 && integer2 != null) {
            return false;
        }
        setProxyHostAndPortNative(str, i, str2);
        return true;
    }

    @Override // com.facebook.tigon.iface.TigonServiceHolder
    public void setSystemProxyHostAndPort(String str, int i) {
        C24750yX.A0G(str, 0);
        if (str.equals(this.proxyHost) && i == this.proxyPort) {
            return;
        }
        this.proxyHost = str;
        this.proxyPort = i;
        setProxyHostAndPortNative(str, i, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TigonMNSServiceHolder(TigonMNSConfig tigonMNSConfig, String str, String str2, boolean z) {
        this(tigonMNSConfig, str, null, z, null, "", str2);
        C18Q.A0W(tigonMNSConfig, str, str2);
    }

    public /* synthetic */ TigonMNSServiceHolder(TigonMNSConfig tigonMNSConfig, String str, HucClient hucClient, boolean z, TigonServiceHolderProvider tigonServiceHolderProvider, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(tigonMNSConfig, str, hucClient, z, (i & 16) != 0 ? null : tigonServiceHolderProvider, (i & 32) != 0 ? "" : str2, (i & 64) != 0 ? C18M.A00(788) : str3);
    }
}
