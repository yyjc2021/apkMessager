package p000X;

import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.URI;
import java.util.HashSet;

/* renamed from: X.4tt */
/* loaded from: classes4.dex */
public final class C104104tt implements InterfaceC56075RvP {
    public static C111425Kk A00(URI uri) {
        try {
            Proxy proxy = null;
            for (Proxy proxy2 : ProxySelector.getDefault().select(uri)) {
                if (proxy == null || (proxy2.type() != Proxy.Type.SOCKS && (proxy2.address() instanceof InetSocketAddress))) {
                    proxy = proxy2;
                }
            }
            if (proxy == null || proxy.type() == Proxy.Type.DIRECT) {
                return null;
            }
            InetSocketAddress inetSocketAddress = (InetSocketAddress) proxy.address();
            HashSet hashSetA0x = AnonymousClass001.A0x();
            Proxy.Type type = proxy.type();
            C2N6.A07(type, "type");
            return new C111425Kk(inetSocketAddress.getHostName(), type, AbstractC93764aE.A0e("type", hashSetA0x, hashSetA0x), inetSocketAddress.getPort());
        } catch (IllegalArgumentException e) {
            AbstractC93754aD.A1H((C0NX) AbstractC272018e.A05(66216), "IllegalArgumentException", e, 817902509);
            return null;
        }
    }

    @Override // p000X.InterfaceC56075RvP
    public C4u5 Ckr() {
        C111425Kk c111425KkA00 = A00(URI.create("http://facebook.com"));
        C111425Kk c111425KkA002 = A00(URI.create("http://facebook.com".replace("http://", "https://")));
        C4u4 c4u4 = new C4u4();
        c4u4.A01(C0RG.A00);
        c4u4.A00(C0RG.A0C);
        c4u4.A01 = c111425KkA002;
        c4u4.A00 = c111425KkA00;
        return new C4u5(c4u4);
    }
}
