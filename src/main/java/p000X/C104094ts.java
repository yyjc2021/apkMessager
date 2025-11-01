package p000X;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.ProxyInfo;
import android.net.Uri;
import com.facebook.inject.FbInjector;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.net.Proxy;
import java.util.HashSet;

/* renamed from: X.4ts */
/* loaded from: classes4.dex */
public final class C104094ts implements InterfaceC56075RvP {
    public final C0M4 A00;
    public final Context A01;

    @NeverInline
    public C104094ts() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        this.A01 = contextA00;
        this.A00 = new C27801Bb(contextA00, 131195);
    }

    public static C4u5 A00(ConnectivityManager connectivityManager) {
        C4u4 c4u4;
        ProxyInfo defaultProxy = connectivityManager.getDefaultProxy();
        if (defaultProxy == null) {
            return null;
        }
        Uri pacFileUrl = defaultProxy.getPacFileUrl();
        String host = defaultProxy.getHost();
        if (A01(pacFileUrl)) {
            c4u4 = new C4u4();
            c4u4.A01(C0RG.A0C);
            c4u4.A00(C0RG.A01);
            Preconditions.checkNotNull(pacFileUrl);
            c4u4.A05 = pacFileUrl.toString();
        } else {
            if (host == null) {
                return InterfaceC56075RvP.A00;
            }
            ImmutableList immutableListCopyOf = ImmutableList.copyOf(defaultProxy.getExclusionList());
            HashSet hashSetA0x = AnonymousClass001.A0x();
            C111425Kk c111425Kk = new C111425Kk(host, Proxy.Type.HTTP, AbstractC93764aE.A0e("type", hashSetA0x, hashSetA0x), defaultProxy.getPort());
            c4u4 = new C4u4();
            c4u4.A01(C0RG.A0C);
            c4u4.A00(C0RG.A01);
            c4u4.A01 = c111425Kk;
            c4u4.A00 = c111425Kk;
            c4u4.A02 = immutableListCopyOf;
            C2N6.A07(immutableListCopyOf, "nonProxyHosts");
        }
        return new C4u5(c4u4);
    }

    public static boolean A01(Uri uri) {
        return (uri == null || AbstractC29281Ij.A0A(uri.toString())) ? false : true;
    }

    @Override // p000X.InterfaceC56075RvP
    public C4u5 Ckr() {
        return A00((ConnectivityManager) this.A00.get());
    }
}
