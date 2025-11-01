package p000X;

import com.facebook.tigon.tigonhuc.HucClient;
import java.net.ProxySelector;
import java.security.GeneralSecurityException;
import java.security.KeyManagementException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class RK7 implements Cloneable {
    public final int A00;
    public final int A01;
    public final int A02;
    public final ProxySelector A03;
    public final List A04;
    public final List A05;
    public final List A06;
    public final List A07;
    public final SocketFactory A08;
    public final HostnameVerifier A09;
    public final SSLSocketFactory A0A;
    public final InterfaceC56047Ruv A0B;
    public final InterfaceC56047Ruv A0C;
    public final C53746QaC A0D;
    public final QGo A0E;
    public final InterfaceC56048Ruw A0F;
    public final C53703QYe A0G;
    public final InterfaceC56049Rux A0H;
    public final C53422QGp A0I;
    public final PlT A0J;
    public final boolean A0K;
    public final boolean A0L;
    public final boolean A0M;
    public static final List A0O = AbstractC54088QoN.A06(PhG.HTTP_2, PhG.HTTP_1_1);
    public static final List A0N = AbstractC54088QoN.A06(C53764Qab.A06, C53764Qab.A04);

    public RK7(ProxySelector proxySelector, List list, List list2, List list3, List list4, SocketFactory socketFactory, HostnameVerifier hostnameVerifier, InterfaceC56047Ruv interfaceC56047Ruv, InterfaceC56047Ruv interfaceC56047Ruv2, C53746QaC c53746QaC, QGo qGo, InterfaceC56048Ruw interfaceC56048Ruw, C53703QYe c53703QYe, InterfaceC56049Rux interfaceC56049Rux, C53422QGp c53422QGp, int i, int i2, int i3) throws NoSuchAlgorithmException, KeyStoreException, KeyManagementException {
        boolean z;
        C53746QaC c53746QaC2 = c53746QaC;
        PlT plTA09 = null;
        this.A0G = c53703QYe;
        this.A07 = list4;
        this.A04 = list;
        byte[] bArr = AbstractC54088QoN.A07;
        this.A05 = AbstractC50864Ofz.A1G(list2);
        this.A06 = AbstractC50864Ofz.A1G(list3);
        this.A0I = c53422QGp;
        this.A03 = proxySelector;
        this.A0F = interfaceC56048Ruw;
        this.A08 = socketFactory;
        Iterator it = list.iterator();
        loop0: while (true) {
            while (it.hasNext()) {
                z = z || ((C53764Qab) it.next()).A01;
            }
        }
        if (z) {
            try {
                TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
                trustManagerFactory.init((KeyStore) null);
                TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
                if (trustManagers.length == 1) {
                    TrustManager trustManager = trustManagers[0];
                    if (trustManager instanceof X509TrustManager) {
                        X509TrustManager x509TrustManager = (X509TrustManager) trustManager;
                        C53944QjW c53944QjW = C53944QjW.A01;
                        SSLContext sSLContextA06 = c53944QjW.A06();
                        sSLContextA06.init(null, new TrustManager[]{x509TrustManager}, null);
                        this.A0A = sSLContextA06.getSocketFactory();
                        plTA09 = c53944QjW.A09(x509TrustManager);
                    }
                }
                throw C18O.A0W("Unexpected default trust managers:", Arrays.toString(trustManagers));
            } catch (GeneralSecurityException e) {
                throw AbstractC53263Q9p.A00("No System TLS", e);
            }
        }
        this.A0A = null;
        this.A0J = plTA09;
        SSLSocketFactory sSLSocketFactory = this.A0A;
        if (sSLSocketFactory != null) {
            C53944QjW.A01.A08(sSLSocketFactory);
        }
        this.A09 = hostnameVerifier;
        PlT plT = this.A0J;
        if (!AbstractC57752iI.A00(c53746QaC2.A01, plT)) {
            Set set = c53746QaC2.A00;
            c53746QaC2 = new C53746QaC();
            c53746QaC2.A00 = set;
            c53746QaC2.A01 = plT;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
        this.A0D = c53746QaC2;
        this.A0C = interfaceC56047Ruv2;
        this.A0B = interfaceC56047Ruv;
        this.A0E = qGo;
        this.A0H = interfaceC56049Rux;
        this.A0L = true;
        this.A0K = true;
        this.A0M = true;
        this.A00 = i;
        this.A01 = i2;
        this.A02 = i3;
        if (this.A05.contains(null)) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Null interceptor: ");
            sbA0k.append(this.A05);
            throw AbstractC50864Ofz.A0q(sbA0k);
        }
        if (this.A06.contains(null)) {
            StringBuilder sbA0k2 = AnonymousClass001.A0k();
            sbA0k2.append("Null network interceptor: ");
            sbA0k2.append(this.A06);
            throw AbstractC50864Ofz.A0q(sbA0k2);
        }
    }

    public RK7() {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        C53703QYe c53703QYe = new C53703QYe();
        List list = A0O;
        List list2 = A0N;
        C53422QGp c53422QGp = new C53422QGp(C53830Qgu.A00);
        ProxySelector c55209RcZ = ProxySelector.getDefault();
        c55209RcZ = c55209RcZ == null ? new C55209RcZ() : c55209RcZ;
        InterfaceC56048Ruw interfaceC56048Ruw = InterfaceC56048Ruw.A00;
        SocketFactory socketFactory = SocketFactory.getDefault();
        C55040RYd c55040RYd = C55040RYd.A00;
        C53746QaC c53746QaC = C53746QaC.A02;
        InterfaceC56047Ruv interfaceC56047Ruv = InterfaceC56047Ruv.A00;
        this(c55209RcZ, list2, arrayListA0t, arrayListA0t2, list, socketFactory, c55040RYd, interfaceC56047Ruv, interfaceC56047Ruv, c53746QaC, new QGo(), interfaceC56048Ruw, c53703QYe, InterfaceC56049Rux.A00, c53422QGp, HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS, HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS, HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS);
    }
}
