package p000X;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.SocketTimeoutException;
import java.security.cert.CertificateException;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocketFactory;
import redex.C$StoreFenceHelper;

/* renamed from: X.RaW, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55115RaW implements InterfaceC55776RpC {
    public RK7 A00;

    private boolean A00(IOException iOException, QSD qsd, boolean z) {
        boolean z2;
        if (this.A00.A0M && ((!z || !(iOException instanceof FileNotFoundException)) && !(iOException instanceof ProtocolException))) {
            if (iOException instanceof InterruptedIOException) {
                if ((iOException instanceof SocketTimeoutException) && !z) {
                }
            } else if (((iOException instanceof SSLHandshakeException) && (iOException.getCause() instanceof CertificateException)) || (iOException instanceof SSLPeerUnverifiedException)) {
                return false;
            }
            QQ9 qq9 = qsd.A06;
            synchronized (qq9.A05) {
                z2 = qq9.A09;
            }
            if (z2 && qsd.A06.A02()) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:122:0x01d4, code lost:
    
        throw p000X.C18O.A0S("method ", r11, " must have a request body.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:217:0x03a4, code lost:
    
        throw p000X.AbstractC10760Rg.A03("unexpected port: ", r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0021, code lost:
    
        if (r5.A06.A02() != false) goto L9;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x01de A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:259:0x03ad A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r17v1, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r8v1, types: [X.Pv5, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v12, types: [java.util.LinkedHashMap] */
    /* JADX WARN: Type inference failed for: r8v14, types: [java.util.Map] */
    @Override // p000X.InterfaceC55776RpC
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public RJO BUO(C52797PtX c52797PtX) throws IOException {
        C54056QnG c54056QnG;
        C53746QaC c53746QaC;
        SSLSocketFactory sSLSocketFactory;
        HostnameVerifier hostnameVerifier;
        String str;
        String str2;
        C55115RaW c55115RaW;
        C55115RaW c55115RaW2;
        RJO rjoA00;
        QOG qog;
        C52861Puh c52861Puh;
        int i;
        String str3;
        QW9 qw9;
        boolean zA1S;
        String strA04;
        String strA042;
        RJO rjo;
        QON qon = c52797PtX.A06;
        QSD qsd = c52797PtX.A08;
        RJO rjo2 = null;
        int i2 = 0;
        while (true) {
            QON qon2 = qsd.A04;
            if (qon2 == null) {
                qsd.A04 = qon;
                QOO qoo = qsd.A08;
                c54056QnG = qon.A03;
                if (c54056QnG.A04.equals("https")) {
                    c53746QaC = null;
                    sSLSocketFactory = null;
                    hostnameVerifier = null;
                } else {
                    RK7 rk7 = qsd.A02;
                    sSLSocketFactory = rk7.A0A;
                    hostnameVerifier = rk7.A09;
                    c53746QaC = rk7.A0D;
                }
                str = c54056QnG.A02;
                int i3 = c54056QnG.A00;
                RK7 rk72 = qsd.A02;
                InterfaceC56049Rux interfaceC56049Rux = rk72.A0H;
                SocketFactory socketFactory = rk72.A08;
                InterfaceC56047Ruv interfaceC56047Ruv = rk72.A0C;
                List list = rk72.A07;
                List list2 = rk72.A04;
                ProxySelector proxySelector = rk72.A03;
                ?? c52883Pv5 = new C52883Pv5();
                C53604QRe c53604QRe = new C53604QRe();
                str2 = sSLSocketFactory == null ? "https" : "http";
                String str4 = "http";
                if (!str2.equalsIgnoreCase("http")) {
                    str4 = "https";
                    if (!str2.equalsIgnoreCase(str4)) {
                        throw AbstractC10760Rg.A04("unexpected scheme: ", str2);
                    }
                }
                c53604QRe.A05 = str4;
                if (str != null) {
                    throw AnonymousClass001.A0R("host == null");
                }
                String strA03 = AbstractC54088QoN.A03(C54056QnG.A01(str, 0, str.length(), false));
                if (strA03 == null) {
                    throw AbstractC10760Rg.A04("unexpected host: ", str);
                }
                c53604QRe.A04 = strA03;
                if (i3 > 0 && i3 <= 65535) {
                    c53604QRe.A00 = i3;
                    c52883Pv5.A09 = c53604QRe.A00();
                    if (interfaceC56049Rux == null) {
                        throw AnonymousClass001.A0R("dns == null");
                    }
                    c52883Pv5.A08 = interfaceC56049Rux;
                    if (socketFactory == null) {
                        throw AnonymousClass001.A0R("socketFactory == null");
                    }
                    c52883Pv5.A03 = socketFactory;
                    if (interfaceC56047Ruv == null) {
                        throw AnonymousClass001.A0R("proxyAuthenticator == null");
                    }
                    c52883Pv5.A06 = interfaceC56047Ruv;
                    if (list == null) {
                        throw AnonymousClass001.A0R("protocols == null");
                    }
                    c52883Pv5.A02 = AbstractC50864Ofz.A1G(list);
                    if (list2 == null) {
                        throw AnonymousClass001.A0R("connectionSpecs == null");
                    }
                    c52883Pv5.A01 = AbstractC50864Ofz.A1G(list2);
                    if (proxySelector == null) {
                        throw AnonymousClass001.A0R("proxySelector == null");
                    }
                    c52883Pv5.A00 = proxySelector;
                    c52883Pv5.A05 = sSLSocketFactory;
                    c52883Pv5.A04 = hostnameVerifier;
                    c52883Pv5.A07 = c53746QaC;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    RK6 rk6 = qsd.A03;
                    C53830Qgu c53830Qgu = qsd.A01;
                    QQ9 qq9 = new QQ9();
                    qq9.A08 = qsd;
                    qq9.A05 = qoo;
                    qq9.A00 = c52883Pv5;
                    qq9.A02 = rk6;
                    qq9.A01 = c53830Qgu;
                    C53423QGq c53423QGq = qoo.A04;
                    C52692Prk c52692Prk = new C52692Prk();
                    c52692Prk.A03 = Collections.emptyList();
                    c52692Prk.A01 = Collections.emptyList();
                    c52692Prk.A02 = AnonymousClass001.A0t();
                    c52692Prk.A04 = c52883Pv5;
                    c52692Prk.A07 = c53423QGq;
                    c52692Prk.A06 = rk6;
                    c52692Prk.A05 = c53830Qgu;
                    List<Proxy> listSelect = c52883Pv5.A00.select(c52883Pv5.A09.A0B());
                    c52692Prk.A03 = (listSelect == null || listSelect.isEmpty()) ? AbstractC54088QoN.A06(Proxy.NO_PROXY) : AbstractC50864Ofz.A1G(listSelect);
                    c52692Prk.A00 = 0;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    qq9.A07 = c52692Prk;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    qsd.A06 = qq9;
                    c55115RaW = c52883Pv5;
                }
            } else {
                if (AbstractC54088QoN.A0C(qon2.A03, qon.A03)) {
                    c55115RaW = c55115RaW2;
                }
                if (qsd.A05 != null) {
                    throw AbstractC50863Ofy.A0g();
                }
                if (qsd.A06 != null) {
                    QSD.A00(null, qsd, true);
                    qsd.A06 = null;
                }
                qsd.A04 = qon;
                QOO qoo2 = qsd.A08;
                c54056QnG = qon.A03;
                if (c54056QnG.A04.equals("https")) {
                }
                str = c54056QnG.A02;
                int i32 = c54056QnG.A00;
                RK7 rk722 = qsd.A02;
                InterfaceC56049Rux interfaceC56049Rux2 = rk722.A0H;
                SocketFactory socketFactory2 = rk722.A08;
                InterfaceC56047Ruv interfaceC56047Ruv2 = rk722.A0C;
                List list3 = rk722.A07;
                List list22 = rk722.A04;
                ProxySelector proxySelector2 = rk722.A03;
                ?? c52883Pv52 = new C52883Pv5();
                C53604QRe c53604QRe2 = new C53604QRe();
                if (sSLSocketFactory == null) {
                }
                String str42 = "http";
                if (!str2.equalsIgnoreCase("http")) {
                }
                c53604QRe2.A05 = str42;
                if (str != null) {
                }
            }
            if (qsd.A07()) {
                throw AnonymousClass001.A0H("Canceled");
            }
            try {
                try {
                    c55115RaW = this;
                    rjoA00 = c52797PtX.A00(qon, null, qsd);
                    if (rjo2 != null) {
                        QZ0 qz0 = new QZ0(rjoA00);
                        QZ0 qz02 = new QZ0(rjo2);
                        qz02.A0B = null;
                        RJO rjoA002 = qz02.A00();
                        if (rjoA002.A0B != null) {
                            throw AnonymousClass001.A0L("priorResponse.body != null");
                        }
                        qz0.A0A = rjoA002;
                        rjoA00 = qz0.A00();
                    }
                    rjo2 = rjoA00;
                    qog = rjoA00.A0C;
                    c52861Puh = qog != null ? qog.A04.AHp().A0A : null;
                    i = rjoA00.A00;
                    qon = rjoA00.A07;
                    str3 = qon.A00;
                } catch (C55176Rbp e) {
                    boolean zA00 = c55115RaW.A00(e.lastException, qsd, false);
                    c55115RaW2 = c55115RaW;
                    if (!zA00) {
                        throw e.firstException;
                    }
                } catch (IOException e2) {
                    if (!c55115RaW.A00(e2, qsd, !(e2 instanceof Pcs))) {
                        throw e2;
                    }
                    c55115RaW2 = c55115RaW;
                }
                if (i == 307 || i == 308) {
                    if (!str3.equals("GET") && !str3.equals("HEAD")) {
                        return rjoA00;
                    }
                } else if (i != 401) {
                    if (i == 503) {
                        RJO rjo3 = rjoA00.A0A;
                        if ((rjo3 == null || rjo3.A00 != 503) && (strA042 = rjoA00.A05.A04("Retry-After")) != null && strA042.matches("\\d+")) {
                            c55115RaW2 = c55115RaW;
                            if (Integer.valueOf(strA042).intValue() != 0) {
                            }
                            AbstractC54088QoN.A08(rjoA00.A0B);
                            synchronized (qsd.A08) {
                            }
                        }
                    } else if (i == 407) {
                        if ((c52861Puh != null ? c52861Puh.A01 : null).type() != Proxy.Type.HTTP) {
                            throw new ProtocolException("Received HTTP_PROXY_AUTH (407) code while not using proxy");
                        }
                    } else if (i != 408) {
                        switch (i) {
                        }
                    } else {
                        if (!c55115RaW.A00.A0M || ((rjo = rjoA00.A0A) != null && rjo.A00 == 408)) {
                            return rjoA00;
                        }
                        String strA043 = rjoA00.A05.A04("Retry-After");
                        c55115RaW2 = c55115RaW;
                        if (strA043 != null) {
                            if (strA043.matches("\\d+")) {
                                c55115RaW2 = c55115RaW;
                                if (Integer.valueOf(strA043).intValue() > 0) {
                                    return rjoA00;
                                }
                            }
                        }
                        AbstractC54088QoN.A08(rjoA00.A0B);
                        synchronized (qsd.A08) {
                            zA1S = AnonymousClass001.A1S(qsd.A05);
                        }
                        if (zA1S) {
                            qog.A04.cancel();
                            qog.A03.A02(null, qog, true, true);
                        }
                        i2++;
                        if (i2 > 20) {
                            throw new ProtocolException(AbstractC10760Rg.A0V("Too many follow-up requests: ", i2));
                        }
                    }
                }
                RK7 rk73 = c55115RaW.A00;
                if (rk73.A0K && (strA04 = rjoA00.A05.A04("Location")) != null) {
                    C54056QnG c54056QnG2 = qon.A03;
                    try {
                        C53604QRe c53604QRe3 = new C53604QRe();
                        c53604QRe3.A02(strA04, c54056QnG2);
                        C54056QnG c54056QnGA00 = c53604QRe3.A00();
                        if (!c54056QnGA00.A04.equals(c54056QnG2.A04) && !rk73.A0L) {
                            return rjoA00;
                        }
                        String str5 = qon.A00;
                        QW9 qw92 = qon.A04;
                        Map map = qon.A01;
                        C55115RaW c55115RaWEmptyMap = map.isEmpty() ? Collections.emptyMap() : new LinkedHashMap(map);
                        QQW qqwA00 = Qm5.A00(qon.A02);
                        if (!str3.equals("GET") && !str3.equals("HEAD")) {
                            boolean zEquals = str3.equals("PROPFIND");
                            if (!(!zEquals)) {
                                qw9 = zEquals ? qw92 : null;
                                if (str3.length() == 0) {
                                    throw AnonymousClass001.A0L("method.length() == 0");
                                }
                                if (qw9 != null || (!str3.equals("POST") && !str3.equals("PUT") && !str3.equals("PATCH") && !str3.equals("PROPPATCH") && !str3.equals("REPORT"))) {
                                    str5 = str3;
                                }
                            } else {
                                if ("GET".length() == 0) {
                                    throw AnonymousClass001.A0L("method.length() == 0");
                                }
                                str5 = "GET";
                            }
                            qw92 = qw9;
                            if (!zEquals) {
                                qqwA00.A00("Transfer-Encoding");
                                qqwA00.A00("Content-Length");
                                qqwA00.A00("Content-Type");
                            }
                        }
                        if (!AbstractC54088QoN.A0C(c54056QnG2, c54056QnGA00)) {
                            qqwA00.A00("Authorization");
                        }
                        qon = new QON(str5, c55115RaWEmptyMap, qqwA00, c54056QnGA00, qw92);
                        c55115RaW2 = c55115RaWEmptyMap;
                        AbstractC54088QoN.A08(rjoA00.A0B);
                        synchronized (qsd.A08) {
                        }
                    } catch (IllegalArgumentException unused) {
                        return rjoA00;
                    }
                }
            } finally {
                qsd.A05();
            }
        }
    }
}
