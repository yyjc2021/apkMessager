package p000X;

import androidx.core.view.inputmethod.EditorInfoCompat;
import com.facebook.common.dextricks.Constants;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketAddress;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.net.UnknownServiceException;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class QQ9 {
    public C52883Pv5 A00;
    public C53830Qgu A01;
    public RK6 A02;
    public C52861Puh A03;
    public C55484Rie A04;
    public QOO A05;
    public C52509Pob A06;
    public C52692Prk A07;
    public QSD A08;
    public boolean A09;

    /* JADX WARN: Code restructure failed: missing block: B:1002:0x08bb, code lost:
    
        throw p000X.AnonymousClass001.A0H("closed");
     */
    /* JADX WARN: Code restructure failed: missing block: B:1145:0x0a94, code lost:
    
        throw p000X.AnonymousClass001.A14();
     */
    /* JADX WARN: Code restructure failed: missing block: B:1164:0x0ae0, code lost:
    
        throw new java.net.SocketException(p000X.AbstractC10760Rg.A0J(r10, "No route to ", r1, ":", "; port is out of range"));
     */
    /* JADX WARN: Code restructure failed: missing block: B:1171:0x0b14, code lost:
    
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1181:0x0b23, code lost:
    
        throw p000X.AnonymousClass001.A0H("Canceled");
     */
    /* JADX WARN: Code restructure failed: missing block: B:827:0x03f7, code lost:
    
        throw p000X.AnonymousClass001.A0H("TLS tunnel buffered too many bytes!");
     */
    /* JADX WARN: Code restructure failed: missing block: B:997:0x08b1, code lost:
    
        throw p000X.AnonymousClass001.A0H("closed");
     */
    /* JADX WARN: Removed duplicated region for block: B:1038:0x094b  */
    /* JADX WARN: Removed duplicated region for block: B:1040:0x0956  */
    /* JADX WARN: Removed duplicated region for block: B:1056:0x0979  */
    /* JADX WARN: Removed duplicated region for block: B:1062:0x098d  */
    /* JADX WARN: Removed duplicated region for block: B:1210:0x0791 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:1212:0x09ac A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:1234:0x096e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:678:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:984:0x0825  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C55484Rie A00(QQ9 qq9, int i, int i2, int i3, boolean z, boolean z2) throws Throwable {
        QSD qsd;
        Socket socket;
        Socket socketA03;
        C55484Rie c55484Rie;
        C52861Puh c52861Puh;
        boolean z3;
        boolean z4;
        ArrayList arrayListA0v;
        C53423QGq c53423QGq;
        int i4;
        String[] enabledCipherSuites;
        String[] enabledProtocols;
        PhG phG;
        Certificate[] peerCertificates;
        RJU rju;
        int i5;
        boolean zA1U;
        C52509Pob c52509Pob;
        String hostName;
        int port;
        boolean zContains;
        loop0: while (true) {
            QOO qoo = qq9.A05;
            synchronized (qoo) {
                qsd = qq9.A08;
                if (qsd.A07()) {
                    break;
                }
                qq9.A09 = false;
                C55484Rie c55484Rie2 = qsd.A07;
                socket = null;
                socketA03 = (c55484Rie2 == null || !c55484Rie2.A0F) ? null : qsd.A03();
                C55484Rie c55484Rie3 = qsd.A07;
                c55484Rie = c55484Rie3 != null ? c55484Rie3 : null;
                if (c55484Rie != null) {
                    c52861Puh = null;
                    z3 = false;
                } else if (qoo.A00(null, qq9.A00, qsd, false)) {
                    c55484Rie = qsd.A07;
                    c52861Puh = null;
                    z3 = true;
                } else {
                    C52861Puh c52861Puh2 = qq9.A03;
                    c52861Puh = c52861Puh2;
                    if (c52861Puh2 != null) {
                        qq9.A03 = null;
                    } else {
                        C55484Rie c55484Rie4 = qq9.A08.A07;
                        if (c55484Rie4 != null && c55484Rie4.A02 == 0 && AbstractC54088QoN.A0C(c55484Rie4.A0A.A02.A09, qq9.A00.A09)) {
                            c52861Puh = qsd.A07.A0A;
                        }
                    }
                    z3 = false;
                }
            }
            AbstractC54088QoN.A09(socketA03);
            if (c55484Rie == null) {
                if (c52861Puh != null || ((c52509Pob = qq9.A06) != null && c52509Pob.A00 < c52509Pob.A01.size())) {
                    z4 = false;
                } else {
                    C52692Prk c52692Prk = qq9.A07;
                    if (c52692Prk.A00 >= c52692Prk.A03.size() && c52692Prk.A02.isEmpty()) {
                        throw AnonymousClass001.A14();
                    }
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    while (c52692Prk.A00 < c52692Prk.A03.size()) {
                        if (c52692Prk.A00 >= c52692Prk.A03.size()) {
                            StringBuilder sbA0k = AnonymousClass001.A0k();
                            sbA0k.append("No route to ");
                            sbA0k.append(c52692Prk.A04.A09.A02);
                            sbA0k.append("; exhausted proxy configurations: ");
                            throw new SocketException(AnonymousClass001.A0b(c52692Prk.A03, sbA0k));
                        }
                        List list = c52692Prk.A03;
                        int i6 = c52692Prk.A00;
                        c52692Prk.A00 = i6 + 1;
                        Proxy proxy = (Proxy) list.get(i6);
                        c52692Prk.A01 = AnonymousClass001.A0t();
                        if (proxy.type() == Proxy.Type.DIRECT || proxy.type() == Proxy.Type.SOCKS) {
                            C54056QnG c54056QnG = c52692Prk.A04.A09;
                            hostName = c54056QnG.A02;
                            port = c54056QnG.A00;
                        } else {
                            SocketAddress socketAddressAddress = proxy.address();
                            if (!(socketAddressAddress instanceof InetSocketAddress)) {
                                StringBuilder sbA0k2 = AnonymousClass001.A0k();
                                AnonymousClass001.A1D(socketAddressAddress, "Proxy.address() is not an InetSocketAddress: ", sbA0k2);
                                throw C18O.A0R(sbA0k2);
                            }
                            InetSocketAddress inetSocketAddress = (InetSocketAddress) socketAddressAddress;
                            InetAddress address = inetSocketAddress.getAddress();
                            hostName = address == null ? inetSocketAddress.getHostName() : address.getHostAddress();
                            port = inetSocketAddress.getPort();
                        }
                        if (port < 1 || port > 65535) {
                            break loop0;
                        }
                        if (proxy.type() == Proxy.Type.SOCKS) {
                            c52692Prk.A01.add(InetSocketAddress.createUnresolved(hostName, port));
                        } else {
                            InterfaceC56049Rux interfaceC56049Rux = c52692Prk.A04.A08;
                            if (hostName == null) {
                                throw new UnknownHostException("hostname == null");
                            }
                            try {
                                List listAsList = Arrays.asList(InetAddress.getAllByName(hostName));
                                if (listAsList.isEmpty()) {
                                    throw new UnknownHostException(C18P.A0n(" returned no addresses for ", hostName, AbstractC44811L6q.A0o(interfaceC56049Rux)));
                                }
                                int size = listAsList.size();
                                for (int i7 = 0; i7 < size; i7++) {
                                    c52692Prk.A01.add(new InetSocketAddress((InetAddress) listAsList.get(i7), port));
                                }
                            } catch (NullPointerException e) {
                                UnknownHostException unknownHostException = new UnknownHostException(AbstractC10760Rg.A0Z("Broken system behaviour for dns lookup of ", hostName));
                                unknownHostException.initCause(e);
                                throw unknownHostException;
                            }
                        }
                        int size2 = c52692Prk.A01.size();
                        for (int i8 = 0; i8 < size2; i8++) {
                            C52883Pv5 c52883Pv5 = c52692Prk.A04;
                            InetSocketAddress inetSocketAddress2 = (InetSocketAddress) c52692Prk.A01.get(i8);
                            C52861Puh c52861Puh3 = new C52861Puh();
                            if (c52883Pv5 == null) {
                                throw AnonymousClass001.A0R("address == null");
                            }
                            if (inetSocketAddress2 == null) {
                                throw AnonymousClass001.A0R("inetSocketAddress == null");
                            }
                            c52861Puh3.A02 = c52883Pv5;
                            c52861Puh3.A01 = proxy;
                            c52861Puh3.A00 = inetSocketAddress2;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            C53423QGq c53423QGq2 = c52692Prk.A07;
                            synchronized (c53423QGq2) {
                                zContains = c53423QGq2.A00.contains(c52861Puh3);
                            }
                            if (zContains) {
                                c52692Prk.A02.add(c52861Puh3);
                            } else {
                                arrayListA0t.add(c52861Puh3);
                            }
                        }
                        if (!arrayListA0t.isEmpty()) {
                            break;
                        }
                    }
                    if (arrayListA0t.isEmpty()) {
                        List list2 = c52692Prk.A02;
                        arrayListA0t.addAll(list2);
                        list2.clear();
                    }
                    C52509Pob c52509Pob2 = new C52509Pob();
                    c52509Pob2.A00 = 0;
                    c52509Pob2.A01 = arrayListA0t;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    qq9.A06 = c52509Pob2;
                    z4 = true;
                }
                synchronized (qoo) {
                    if (qsd.A07()) {
                        throw AnonymousClass001.A0H("Canceled");
                    }
                    if (z4) {
                        arrayListA0v = AnonymousClass001.A0v(qq9.A06.A01);
                        if (qoo.A00(arrayListA0v, qq9.A00, qsd, false)) {
                            c55484Rie = qsd.A07;
                            z3 = true;
                        }
                    } else {
                        arrayListA0v = null;
                    }
                    if (!z3) {
                        if (c52861Puh == null) {
                            C52509Pob c52509Pob3 = qq9.A06;
                            if (c52509Pob3.A00 >= c52509Pob3.A01.size()) {
                                break;
                            }
                            List list3 = c52509Pob3.A01;
                            int i9 = c52509Pob3.A00;
                            c52509Pob3.A00 = i9 + 1;
                            c52861Puh = (C52861Puh) list3.get(i9);
                        }
                        c55484Rie = new C55484Rie();
                        c55484Rie.A00 = 1;
                        c55484Rie.A07 = AnonymousClass001.A0t();
                        c55484Rie.A04 = Long.MAX_VALUE;
                        c55484Rie.A0B = qoo;
                        c55484Rie.A0A = c52861Puh;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        qq9.A04 = c55484Rie;
                    }
                }
                if (!z3) {
                    if (c55484Rie.A09 != null) {
                        throw AnonymousClass001.A0P("already connected");
                    }
                    C52861Puh c52861Puh4 = c55484Rie.A0A;
                    C52883Pv5 c52883Pv52 = c52861Puh4.A02;
                    List list4 = c52883Pv52.A01;
                    boolean z5 = false;
                    SSLSocketFactory sSLSocketFactory = c52883Pv52.A05;
                    if (sSLSocketFactory == null) {
                        if (!list4.contains(C53764Qab.A04)) {
                            UnknownServiceException unknownServiceException = new UnknownServiceException("CLEARTEXT communication not enabled for client");
                            C55176Rbp c55176Rbp = new C55176Rbp(unknownServiceException);
                            c55176Rbp.firstException = unknownServiceException;
                            c55176Rbp.lastException = unknownServiceException;
                            throw c55176Rbp;
                        }
                        String str = c52883Pv52.A09.A02;
                        if (C53944QjW.A01 instanceof C55489Rij) {
                            try {
                                try {
                                    Class<?> cls = Class.forName("android.security.NetworkSecurityPolicy");
                                    Object objInvoke = cls.getMethod("getInstance", null).invoke(null, null);
                                    try {
                                        zA1U = AnonymousClass001.A1U(cls.getMethod("isCleartextTrafficPermitted", String.class).invoke(objInvoke, str));
                                    } catch (NoSuchMethodException unused) {
                                        zA1U = AnonymousClass001.A1U(cls.getMethod("isCleartextTrafficPermitted", null).invoke(objInvoke, null));
                                    }
                                    if (!zA1U) {
                                        UnknownServiceException unknownServiceException2 = new UnknownServiceException(AbstractC10760Rg.A0k("CLEARTEXT communication to ", str, " not permitted by network security policy"));
                                        C55176Rbp c55176Rbp2 = new C55176Rbp(unknownServiceException2);
                                        c55176Rbp2.firstException = unknownServiceException2;
                                        c55176Rbp2.lastException = unknownServiceException2;
                                        throw c55176Rbp2;
                                    }
                                } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException e2) {
                                    throw AbstractC53263Q9p.A00("unable to determine cleartext support", e2);
                                }
                            } catch (ClassNotFoundException | NoSuchMethodException unused2) {
                            }
                        }
                    } else if (c52883Pv52.A02.contains(PhG.H2_PRIOR_KNOWLEDGE)) {
                        UnknownServiceException unknownServiceException3 = new UnknownServiceException("H2_PRIOR_KNOWLEDGE cannot be used with HTTPS");
                        C55176Rbp c55176Rbp3 = new C55176Rbp(unknownServiceException3);
                        c55176Rbp3.firstException = unknownServiceException3;
                        c55176Rbp3.lastException = unknownServiceException3;
                        throw c55176Rbp3;
                    }
                    C55176Rbp c55176Rbp4 = null;
                    do {
                        try {
                            if (c52861Puh4.A02.A05 == null || c52861Puh4.A01.type() != Proxy.Type.HTTP) {
                                try {
                                    C55484Rie.A00(c55484Rie, i, i2);
                                } catch (IOException e3) {
                                    e = e3;
                                    AbstractC54088QoN.A09(c55484Rie.A06);
                                    AbstractC54088QoN.A09(c55484Rie.A05);
                                    c55484Rie.A06 = null;
                                    c55484Rie.A05 = null;
                                    c55484Rie.A0E = null;
                                    c55484Rie.A0D = null;
                                    c55484Rie.A08 = null;
                                    c55484Rie.A09 = null;
                                    c55484Rie.A0C = null;
                                    if (c55176Rbp4 != null) {
                                        c55176Rbp4 = new C55176Rbp(e);
                                        c55176Rbp4.firstException = e;
                                        c55176Rbp4.lastException = e;
                                    } else {
                                        IOException iOException = c55176Rbp4.firstException;
                                        Method method = AbstractC54088QoN.A00;
                                        if (method != null) {
                                            try {
                                                method.invoke(iOException, e);
                                            } catch (IllegalAccessException | InvocationTargetException unused3) {
                                            }
                                        }
                                        c55176Rbp4.lastException = e;
                                    }
                                    if (z) {
                                        throw c55176Rbp4;
                                    }
                                    z5 = true;
                                    if (0 == 0) {
                                        throw c55176Rbp4;
                                    }
                                    if (e instanceof ProtocolException) {
                                        throw c55176Rbp4;
                                    }
                                    if (e instanceof InterruptedIOException) {
                                        throw c55176Rbp4;
                                    }
                                    if ((e instanceof SSLHandshakeException) && (e.getCause() instanceof CertificateException)) {
                                        throw c55176Rbp4;
                                    }
                                    if (e instanceof SSLPeerUnverifiedException) {
                                        throw c55176Rbp4;
                                    }
                                }
                            } else {
                                Map mapEmptyMap = Collections.emptyMap();
                                QQW qqw = new QQW();
                                C54056QnG c54056QnG2 = c55484Rie.A0A.A02.A09;
                                if (c54056QnG2 == null) {
                                    throw AnonymousClass001.A0R("url == null");
                                }
                                if ("CONNECT".length() == 0) {
                                    throw AnonymousClass001.A0L("method.length() == 0");
                                }
                                qqw.A02("Host", AbstractC54088QoN.A05(c54056QnG2, true));
                                qqw.A02("Proxy-Connection", "Keep-Alive");
                                qqw.A02("User-Agent", "okhttp/3.14.9");
                                QON qon = new QON("CONNECT", mapEmptyMap, qqw, c54056QnG2, null);
                                QZ0 qz0 = new QZ0();
                                qz0.A07 = qon;
                                qz0.A06 = PhG.HTTP_1_1;
                                qz0.A00 = 407;
                                qz0.A03 = "Preemptive Authenticate";
                                qz0.A0B = AbstractC54088QoN.A06;
                                qz0.A02 = -1L;
                                qz0.A01 = -1L;
                                qz0.A05.A02("Proxy-Authenticate", "OkHttp-Preemptive");
                                qz0.A00();
                                C54056QnG c54056QnG3 = qon.A03;
                                C55484Rie.A00(c55484Rie, i, i2);
                                String strA0k = AbstractC10760Rg.A0k("CONNECT ", AbstractC54088QoN.A05(c54056QnG3, true), " HTTP/1.1");
                                InterfaceC56221RyP interfaceC56221RyP = c55484Rie.A0E;
                                InterfaceC56220RyO interfaceC56220RyO = c55484Rie.A0D;
                                C55117RaY c55117RaY = new C55117RaY();
                                c55117RaY.A00 = 0;
                                c55117RaY.A01 = 262144L;
                                c55117RaY.A03 = null;
                                c55117RaY.A04 = null;
                                c55117RaY.A06 = interfaceC56221RyP;
                                c55117RaY.A05 = interfaceC56220RyO;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                                interfaceC56221RyP.DEx().A04(timeUnit, i2);
                                c55484Rie.A0D.DEx().A04(timeUnit, i3);
                                c55117RaY.A01(strA0k, qon.A02);
                                c55117RaY.AUl();
                                QZ0 qz0Cl1 = c55117RaY.Cl1(false);
                                qz0Cl1.A07 = qon;
                                RJO rjoA00 = qz0Cl1.A00();
                                C111865Md c111865Md = AbstractC53965Qk1.A00;
                                String strA04 = rjoA00.A05.A04("Content-Length");
                                if (strA04 != null) {
                                    try {
                                        long j = Long.parseLong(strA04);
                                        if (j != -1) {
                                            int i10 = c55117RaY.A00;
                                            if (i10 != 4) {
                                                throw C18O.A0V("state: ", i10);
                                            }
                                            c55117RaY.A00 = 5;
                                            C55480Ria c55480Ria = new C55480Ria(c55117RaY, j);
                                            AbstractC54088QoN.A0B(timeUnit, c55480Ria, Integer.MAX_VALUE);
                                            c55480Ria.close();
                                        }
                                    } catch (NumberFormatException unused4) {
                                    }
                                }
                                int i11 = rjoA00.A00;
                                if (i11 != 200) {
                                    if (i11 == 407) {
                                        throw AnonymousClass001.A0H("Failed to authenticate with proxy");
                                    }
                                    throw AbstractC50864Ofz.A0m("Unexpected response code for CONNECT: ", i11);
                                }
                                if (!c55484Rie.A0E.AcY().ASh() || !c55484Rie.A0D.ACN().ASh()) {
                                    break loop0;
                                }
                                if (c55484Rie.A05 == null) {
                                }
                                if (c52861Puh4.A02.A05 == null && c52861Puh4.A01.type() == Proxy.Type.HTTP && c55484Rie.A05 == null) {
                                    ProtocolException protocolException = new ProtocolException("Too many tunnel connections attempted: 21");
                                    C55176Rbp c55176Rbp5 = new C55176Rbp(protocolException);
                                    c55176Rbp5.firstException = protocolException;
                                    c55176Rbp5.lastException = protocolException;
                                    throw c55176Rbp5;
                                }
                                if (c55484Rie.A0C != null) {
                                    synchronized (c55484Rie.A0B) {
                                        RJX rjx = c55484Rie.A0C;
                                        synchronized (rjx) {
                                            QPO qpo = rjx.A0K;
                                            i4 = (qpo.A00 & 16) != 0 ? qpo.A01[4] : Integer.MAX_VALUE;
                                        }
                                        c55484Rie.A00 = i4;
                                    }
                                }
                                c53423QGq = qoo.A04;
                                C52861Puh c52861Puh5 = c55484Rie.A0A;
                                synchronized (c53423QGq) {
                                    c53423QGq.A00.remove(c52861Puh5);
                                }
                                synchronized (qoo) {
                                    qq9.A04 = null;
                                    if (qoo.A00(arrayListA0v, qq9.A00, qsd, true)) {
                                        c55484Rie.A0F = true;
                                        socket = c55484Rie.A06;
                                        c55484Rie = qsd.A07;
                                        qq9.A03 = c52861Puh;
                                    } else {
                                        if (!qoo.A05) {
                                            qoo.A05 = true;
                                            QOO.A06.execute(qoo.A02);
                                        }
                                        qoo.A03.add(c55484Rie);
                                        qsd.A06(c55484Rie);
                                    }
                                }
                                AbstractC54088QoN.A09(socket);
                            }
                            if (sSLSocketFactory == null) {
                                try {
                                    List list5 = c52883Pv52.A02;
                                    PhG phG2 = PhG.H2_PRIOR_KNOWLEDGE;
                                    boolean zContains2 = list5.contains(phG2);
                                    c55484Rie.A06 = c55484Rie.A05;
                                    if (zContains2) {
                                        c55484Rie.A09 = phG2;
                                        c55484Rie.A06.setSoTimeout(0);
                                        InterfaceC56050Ruy interfaceC56050Ruy = InterfaceC56050Ruy.A00;
                                        Socket socket2 = c55484Rie.A06;
                                        String str2 = c55484Rie.A0A.A02.A09.A02;
                                        InterfaceC56221RyP interfaceC56221RyP2 = c55484Rie.A0E;
                                        InterfaceC56220RyO interfaceC56220RyO2 = c55484Rie.A0D;
                                        RJX rjx2 = new RJX();
                                        rjx2.A0B = C18N.A10();
                                        rjx2.A07 = 0L;
                                        rjx2.A04 = 0L;
                                        rjx2.A06 = 0L;
                                        rjx2.A02 = 0L;
                                        rjx2.A05 = 0L;
                                        rjx2.A08 = 0L;
                                        rjx2.A0J = new QPO();
                                        QPO qpo2 = new QPO();
                                        rjx2.A0K = qpo2;
                                        rjx2.A0C = AbstractC165607oQ.A1B();
                                        rjx2.A0I = interfaceC56050Ruy;
                                        rjx2.A0L = true;
                                        rjx2.A0F = c55484Rie;
                                        rjx2.A01 = 1;
                                        rjx2.A01 = 3;
                                        rjx2.A0J.A01(7, EditorInfoCompat.IME_FLAG_NO_PERSONALIZED_LEARNING);
                                        rjx2.A09 = str2;
                                        Locale locale = Locale.US;
                                        rjx2.A0E = new ScheduledThreadPoolExecutor(1, new RYM(String.format(locale, "OkHttp %s Writer", str2), false));
                                        rjx2.A0D = new ThreadPoolExecutor(0, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new RYM(String.format(locale, "OkHttp %s Push Observer", str2), true));
                                        qpo2.A01(7, 65535);
                                        qpo2.A01(5, Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET);
                                        rjx2.A03 = qpo2.A00();
                                        rjx2.A0A = socket2;
                                        rju = new RJU();
                                        rju.A03 = interfaceC56220RyO2;
                                        rju.A04 = true;
                                        C5MX c5mx = new C5MX();
                                        rju.A02 = c5mx;
                                        C53872Qhj c53872Qhj = new C53872Qhj();
                                        c53872Qhj.A04 = Integer.MAX_VALUE;
                                        c53872Qhj.A08 = new C53918Qir[8];
                                        c53872Qhj.A03 = 7;
                                        c53872Qhj.A01 = 0;
                                        c53872Qhj.A00 = 0;
                                        c53872Qhj.A02 = 4096;
                                        c53872Qhj.A07 = true;
                                        c53872Qhj.A05 = c5mx;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        rju.A01 = c53872Qhj;
                                        rju.A00 = Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        rjx2.A0H = rju;
                                        RJW rjw = new RJW();
                                        rjw.A02 = interfaceC56221RyP2;
                                        rjw.A03 = true;
                                        C55129Rak c55129Rak = new C55129Rak();
                                        c55129Rak.A04 = interfaceC56221RyP2;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        rjw.A01 = c55129Rak;
                                        C53973QkA c53973QkA = new C53973QkA();
                                        c53973QkA.A05 = AnonymousClass001.A0t();
                                        c53973QkA.A07 = new C53918Qir[8];
                                        c53973QkA.A04 = 7;
                                        c53973QkA.A01 = 0;
                                        c53973QkA.A00 = 0;
                                        c53973QkA.A02 = 4096;
                                        c53973QkA.A03 = 4096;
                                        c53973QkA.A06 = new C5MW(c55129Rak);
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        rjw.A00 = c53973QkA;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        rjx2.A0G = new C55472RiS(rjx2, rjw);
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        c55484Rie.A0C = rjx2;
                                        synchronized (rju) {
                                            try {
                                                if (rju.A05) {
                                                    break;
                                                }
                                                if (rju.A04) {
                                                    Logger logger = RJU.A06;
                                                    if (logger.isLoggable(Level.FINE)) {
                                                        logger.fine(String.format(Locale.US, ">> CONNECTION %s", C53966Qk2.A00.A08()));
                                                    }
                                                    InterfaceC56220RyO interfaceC56220RyO3 = rju.A03;
                                                    interfaceC56220RyO3.DM9(C53966Qk2.A00.A0F());
                                                    interfaceC56220RyO3.flush();
                                                }
                                            } catch (Throwable th) {
                                                throw th;
                                            }
                                        }
                                        QPO qpo3 = rjx2.A0J;
                                        synchronized (rju) {
                                            try {
                                                if (rju.A05) {
                                                    break;
                                                }
                                                int i12 = 0;
                                                RJU.A00(rju, (byte) 4, (byte) 0, 0, Integer.bitCount(qpo3.A00) * 6);
                                                do {
                                                    if (((1 << i12) & qpo3.A00) != 0) {
                                                        if (i12 == 4) {
                                                            i5 = 3;
                                                        } else {
                                                            i5 = i12;
                                                            if (i12 == 7) {
                                                                i5 = 4;
                                                            }
                                                        }
                                                        InterfaceC56220RyO interfaceC56220RyO4 = rju.A03;
                                                        interfaceC56220RyO4.DMY(i5);
                                                        interfaceC56220RyO4.DMP(qpo3.A01[i12]);
                                                    }
                                                    i12++;
                                                } while (i12 < 10);
                                                rju.A03.flush();
                                            } finally {
                                            }
                                        }
                                        if (qpo3.A00() != 65535) {
                                            rju.A02(0, r8 - 65535);
                                        }
                                        new Thread(rjx2.A0G).start();
                                        if (c52861Puh4.A02.A05 == null) {
                                        }
                                        if (c55484Rie.A0C != null) {
                                        }
                                        c53423QGq = qoo.A04;
                                        C52861Puh c52861Puh52 = c55484Rie.A0A;
                                        synchronized (c53423QGq) {
                                        }
                                    } else {
                                        c55484Rie.A09 = PhG.HTTP_1_1;
                                        if (c52861Puh4.A02.A05 == null) {
                                        }
                                        if (c55484Rie.A0C != null) {
                                        }
                                        c53423QGq = qoo.A04;
                                        C52861Puh c52861Puh522 = c55484Rie.A0A;
                                        synchronized (c53423QGq) {
                                        }
                                    }
                                } catch (IOException e4) {
                                    e = e4;
                                    AbstractC54088QoN.A09(c55484Rie.A06);
                                    AbstractC54088QoN.A09(c55484Rie.A05);
                                    c55484Rie.A06 = null;
                                    c55484Rie.A05 = null;
                                    c55484Rie.A0E = null;
                                    c55484Rie.A0D = null;
                                    c55484Rie.A08 = null;
                                    c55484Rie.A09 = null;
                                    c55484Rie.A0C = null;
                                    if (c55176Rbp4 != null) {
                                    }
                                    if (z) {
                                    }
                                }
                            } else {
                                SSLSocket sSLSocket = null;
                                try {
                                    try {
                                        Socket socket3 = c55484Rie.A05;
                                        C54056QnG c54056QnG4 = c52883Pv52.A09;
                                        String str3 = c54056QnG4.A02;
                                        SSLSocket sSLSocket2 = (SSLSocket) sSLSocketFactory.createSocket(socket3, str3, c54056QnG4.A00, true);
                                        int i13 = 0;
                                        try {
                                            int size3 = list4.size();
                                            while (i13 < size3) {
                                                C53764Qab c53764Qab = (C53764Qab) list4.get(i13);
                                                i13++;
                                                if (c53764Qab.A00(sSLSocket2)) {
                                                    while (i13 < list4.size() && !((C53764Qab) list4.get(i13)).A00(sSLSocket2)) {
                                                        i13++;
                                                    }
                                                    String[] strArr = c53764Qab.A02;
                                                    if (strArr != null) {
                                                        Comparator comparator = C53887Qi2.A01;
                                                        String[] enabledCipherSuites2 = sSLSocket2.getEnabledCipherSuites();
                                                        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                                                        for (String str4 : enabledCipherSuites2) {
                                                            int length = strArr.length;
                                                            int i14 = 0;
                                                            while (true) {
                                                                if (i14 >= length) {
                                                                    break;
                                                                }
                                                                if (comparator.compare(str4, strArr[i14]) == 0) {
                                                                    arrayListA0t2.add(str4);
                                                                    break;
                                                                }
                                                                i14++;
                                                            }
                                                        }
                                                        enabledCipherSuites = AnonymousClass001.A1b(arrayListA0t2);
                                                    } else {
                                                        enabledCipherSuites = sSLSocket2.getEnabledCipherSuites();
                                                    }
                                                    String[] strArr2 = c53764Qab.A03;
                                                    if (strArr2 != null) {
                                                        Comparator comparator2 = AbstractC54088QoN.A01;
                                                        String[] enabledProtocols2 = sSLSocket2.getEnabledProtocols();
                                                        ArrayList arrayListA0t3 = AnonymousClass001.A0t();
                                                        for (String str5 : enabledProtocols2) {
                                                            int length2 = strArr2.length;
                                                            int i15 = 0;
                                                            while (true) {
                                                                if (i15 >= length2) {
                                                                    break;
                                                                }
                                                                if (comparator2.compare(str5, strArr2[i15]) == 0) {
                                                                    arrayListA0t3.add(str5);
                                                                    break;
                                                                }
                                                                i15++;
                                                            }
                                                        }
                                                        enabledProtocols = AnonymousClass001.A1b(arrayListA0t3);
                                                    } else {
                                                        enabledProtocols = sSLSocket2.getEnabledProtocols();
                                                    }
                                                    String[] supportedCipherSuites = sSLSocket2.getSupportedCipherSuites();
                                                    Comparator comparator3 = C53887Qi2.A01;
                                                    int length3 = supportedCipherSuites.length;
                                                    int i16 = 0;
                                                    while (true) {
                                                        if (i16 >= length3) {
                                                            i16 = -1;
                                                            break;
                                                        }
                                                        if (comparator3.compare(supportedCipherSuites[i16], "TLS_FALLBACK_SCSV") == 0) {
                                                            break;
                                                        }
                                                        i16++;
                                                    }
                                                    if (z5 && i16 != -1) {
                                                        String str6 = supportedCipherSuites[i16];
                                                        String[] strArr3 = enabledCipherSuites;
                                                        int length4 = strArr3.length;
                                                        int i17 = length4 + 1;
                                                        String[] strArr4 = new String[i17];
                                                        System.arraycopy(strArr3, 0, strArr4, 0, length4);
                                                        strArr4[i17 - 1] = str6;
                                                        enabledCipherSuites = strArr4;
                                                    }
                                                    C52880Pv1 c52880Pv1 = new C52880Pv1();
                                                    c52880Pv1.A01 = c53764Qab.A01;
                                                    c52880Pv1.A02 = strArr;
                                                    c52880Pv1.A03 = strArr2;
                                                    boolean z6 = c53764Qab.A00;
                                                    c52880Pv1.A00 = z6;
                                                    c52880Pv1.A00(enabledCipherSuites);
                                                    c52880Pv1.A01(enabledProtocols);
                                                    C53764Qab c53764Qab2 = new C53764Qab(c52880Pv1);
                                                    String[] strArr5 = c53764Qab2.A03;
                                                    if (strArr5 != null) {
                                                        sSLSocket2.setEnabledProtocols(strArr5);
                                                    }
                                                    String[] strArr6 = c53764Qab2.A02;
                                                    if (strArr6 != null) {
                                                        sSLSocket2.setEnabledCipherSuites(strArr6);
                                                    }
                                                    if (z6) {
                                                        C53944QjW.A01.A07(str3, c52883Pv52.A02, sSLSocket2);
                                                    }
                                                    sSLSocket2.startHandshake();
                                                    SSLSession session = sSLSocket2.getSession();
                                                    String cipherSuite = session.getCipherSuite();
                                                    if (cipherSuite == null) {
                                                        throw AnonymousClass001.A0P("cipherSuite == null");
                                                    }
                                                    if ("SSL_NULL_WITH_NULL_NULL".equals(cipherSuite)) {
                                                        throw AnonymousClass001.A0H("cipherSuite == SSL_NULL_WITH_NULL_NULL");
                                                    }
                                                    C53887Qi2 c53887Qi2A01 = C53887Qi2.A01(cipherSuite);
                                                    String protocol = session.getProtocol();
                                                    if (protocol == null) {
                                                        throw AnonymousClass001.A0P("tlsVersion == null");
                                                    }
                                                    if ("NONE".equals(protocol)) {
                                                        throw AnonymousClass001.A0H("tlsVersion == NONE");
                                                    }
                                                    EnumC52237Phh enumC52237PhhA00 = EnumC52237Phh.A00(protocol);
                                                    try {
                                                        peerCertificates = session.getPeerCertificates();
                                                    } catch (SSLPeerUnverifiedException unused5) {
                                                    }
                                                    List listA06 = peerCertificates != null ? AbstractC54088QoN.A06(peerCertificates) : Collections.emptyList();
                                                    Certificate[] localCertificates = session.getLocalCertificates();
                                                    List listA062 = localCertificates != null ? AbstractC54088QoN.A06(localCertificates) : Collections.emptyList();
                                                    C53597QQu c53597QQu = new C53597QQu();
                                                    c53597QQu.A03 = enumC52237PhhA00;
                                                    c53597QQu.A02 = c53887Qi2A01;
                                                    c53597QQu.A01 = listA06;
                                                    c53597QQu.A00 = listA062;
                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                    if (!c52883Pv52.A04.verify(str3, session)) {
                                                        List list6 = c53597QQu.A01;
                                                        if (list6.isEmpty()) {
                                                            throw new SSLPeerUnverifiedException(AbstractC10760Rg.A0k("Hostname ", str3, " not verified (no certificates)"));
                                                        }
                                                        X509Certificate x509Certificate = (X509Certificate) list6.get(0);
                                                        StringBuilder sbA0n = AnonymousClass001.A0n("Hostname ");
                                                        sbA0n.append(str3);
                                                        sbA0n.append(" not verified:\n    certificate: ");
                                                        sbA0n.append(C53746QaC.A00(x509Certificate));
                                                        sbA0n.append("\n    DN: ");
                                                        sbA0n.append(x509Certificate.getSubjectDN().getName());
                                                        sbA0n.append("\n    subjectAltNames: ");
                                                        List listA00 = C55040RYd.A00(x509Certificate, 7);
                                                        List listA002 = C55040RYd.A00(x509Certificate, 2);
                                                        ArrayList arrayListA0u = AnonymousClass001.A0u(listA00.size() + listA002.size());
                                                        arrayListA0u.addAll(listA00);
                                                        arrayListA0u.addAll(listA002);
                                                        throw new SSLPeerUnverifiedException(AnonymousClass001.A0b(arrayListA0u, sbA0n));
                                                    }
                                                    c52883Pv52.A07.A01(str3, c53597QQu.A01);
                                                    String strA05 = z6 ? C53944QjW.A01.A05(sSLSocket2) : null;
                                                    c55484Rie.A06 = sSLSocket2;
                                                    c55484Rie.A0E = new C5MW(C5MS.A01(sSLSocket2));
                                                    c55484Rie.A0D = new C55121Rac(C5MS.A00(c55484Rie.A06));
                                                    c55484Rie.A08 = c53597QQu;
                                                    if (strA05 != null) {
                                                        phG = PhG.HTTP_1_0;
                                                        if (!strA05.equals(phG.protocol)) {
                                                            phG = PhG.HTTP_1_1;
                                                            if (!strA05.equals(phG.protocol)) {
                                                                phG = PhG.H2_PRIOR_KNOWLEDGE;
                                                                if (!strA05.equals(phG.protocol)) {
                                                                    phG = PhG.HTTP_2;
                                                                    if (!strA05.equals(phG.protocol)) {
                                                                        phG = PhG.SPDY_3;
                                                                        if (!strA05.equals(phG.protocol)) {
                                                                            phG = PhG.QUIC;
                                                                            if (!strA05.equals(phG.protocol)) {
                                                                                throw C18O.A0P("Unexpected protocol: ", strA05);
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    } else {
                                                        phG = PhG.HTTP_1_1;
                                                    }
                                                    c55484Rie.A09 = phG;
                                                    C53944QjW.A01.A04(sSLSocket2);
                                                    if (c55484Rie.A09 == PhG.HTTP_2) {
                                                        c55484Rie.A06.setSoTimeout(0);
                                                        InterfaceC56050Ruy interfaceC56050Ruy2 = InterfaceC56050Ruy.A00;
                                                        Socket socket22 = c55484Rie.A06;
                                                        String str22 = c55484Rie.A0A.A02.A09.A02;
                                                        InterfaceC56221RyP interfaceC56221RyP22 = c55484Rie.A0E;
                                                        InterfaceC56220RyO interfaceC56220RyO22 = c55484Rie.A0D;
                                                        RJX rjx22 = new RJX();
                                                        rjx22.A0B = C18N.A10();
                                                        rjx22.A07 = 0L;
                                                        rjx22.A04 = 0L;
                                                        rjx22.A06 = 0L;
                                                        rjx22.A02 = 0L;
                                                        rjx22.A05 = 0L;
                                                        rjx22.A08 = 0L;
                                                        rjx22.A0J = new QPO();
                                                        QPO qpo22 = new QPO();
                                                        rjx22.A0K = qpo22;
                                                        rjx22.A0C = AbstractC165607oQ.A1B();
                                                        rjx22.A0I = interfaceC56050Ruy2;
                                                        rjx22.A0L = true;
                                                        rjx22.A0F = c55484Rie;
                                                        rjx22.A01 = 1;
                                                        rjx22.A01 = 3;
                                                        rjx22.A0J.A01(7, EditorInfoCompat.IME_FLAG_NO_PERSONALIZED_LEARNING);
                                                        rjx22.A09 = str22;
                                                        Locale locale2 = Locale.US;
                                                        rjx22.A0E = new ScheduledThreadPoolExecutor(1, new RYM(String.format(locale2, "OkHttp %s Writer", str22), false));
                                                        rjx22.A0D = new ThreadPoolExecutor(0, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new RYM(String.format(locale2, "OkHttp %s Push Observer", str22), true));
                                                        qpo22.A01(7, 65535);
                                                        qpo22.A01(5, Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET);
                                                        rjx22.A03 = qpo22.A00();
                                                        rjx22.A0A = socket22;
                                                        rju = new RJU();
                                                        rju.A03 = interfaceC56220RyO22;
                                                        rju.A04 = true;
                                                        C5MX c5mx2 = new C5MX();
                                                        rju.A02 = c5mx2;
                                                        C53872Qhj c53872Qhj2 = new C53872Qhj();
                                                        c53872Qhj2.A04 = Integer.MAX_VALUE;
                                                        c53872Qhj2.A08 = new C53918Qir[8];
                                                        c53872Qhj2.A03 = 7;
                                                        c53872Qhj2.A01 = 0;
                                                        c53872Qhj2.A00 = 0;
                                                        c53872Qhj2.A02 = 4096;
                                                        c53872Qhj2.A07 = true;
                                                        c53872Qhj2.A05 = c5mx2;
                                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                        rju.A01 = c53872Qhj2;
                                                        rju.A00 = Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET;
                                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                        rjx22.A0H = rju;
                                                        RJW rjw2 = new RJW();
                                                        rjw2.A02 = interfaceC56221RyP22;
                                                        rjw2.A03 = true;
                                                        C55129Rak c55129Rak2 = new C55129Rak();
                                                        c55129Rak2.A04 = interfaceC56221RyP22;
                                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                        rjw2.A01 = c55129Rak2;
                                                        C53973QkA c53973QkA2 = new C53973QkA();
                                                        c53973QkA2.A05 = AnonymousClass001.A0t();
                                                        c53973QkA2.A07 = new C53918Qir[8];
                                                        c53973QkA2.A04 = 7;
                                                        c53973QkA2.A01 = 0;
                                                        c53973QkA2.A00 = 0;
                                                        c53973QkA2.A02 = 4096;
                                                        c53973QkA2.A03 = 4096;
                                                        c53973QkA2.A06 = new C5MW(c55129Rak2);
                                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                        rjw2.A00 = c53973QkA2;
                                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                        rjx22.A0G = new C55472RiS(rjx22, rjw2);
                                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                        c55484Rie.A0C = rjx22;
                                                        synchronized (rju) {
                                                        }
                                                    }
                                                    if (c52861Puh4.A02.A05 == null) {
                                                    }
                                                    if (c55484Rie.A0C != null) {
                                                    }
                                                    c53423QGq = qoo.A04;
                                                    C52861Puh c52861Puh5222 = c55484Rie.A0A;
                                                    synchronized (c53423QGq) {
                                                    }
                                                }
                                            }
                                            StringBuilder sbA0k3 = AnonymousClass001.A0k();
                                            sbA0k3.append("Unable to find acceptable protocols. isFallback=");
                                            sbA0k3.append(z5);
                                            sbA0k3.append(", modes=");
                                            sbA0k3.append(list4);
                                            sbA0k3.append(", supported protocols=");
                                            throw new UnknownServiceException(AnonymousClass001.A0e(Arrays.toString(sSLSocket2.getEnabledProtocols()), sbA0k3));
                                        } catch (AssertionError e5) {
                                            e = e5;
                                            if (AbstractC54088QoN.A0A(e)) {
                                                throw new IOException(e);
                                            }
                                            throw e;
                                        } catch (Throwable th2) {
                                            th = th2;
                                            sSLSocket = sSLSocket2;
                                            if (sSLSocket != null) {
                                                C53944QjW.A01.A04(sSLSocket);
                                            }
                                            AbstractC54088QoN.A09(sSLSocket);
                                            throw th;
                                        }
                                    } catch (AssertionError e6) {
                                        e = e6;
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                }
                            }
                        } catch (IOException e7) {
                            e = e7;
                        }
                    } while (e instanceof SSLException);
                    throw c55176Rbp4;
                }
            }
            synchronized (qq9.A05) {
                if (c55484Rie.A03 == 0 && c55484Rie.A0C == null) {
                    return c55484Rie;
                }
                if (!c55484Rie.A06.isClosed() && !c55484Rie.A06.isInputShutdown() && !c55484Rie.A06.isOutputShutdown()) {
                    RJX rjx3 = c55484Rie.A0C;
                    if (rjx3 != null) {
                        long jNanoTime = System.nanoTime();
                        synchronized (rjx3) {
                            if (!rjx3.A0M && (rjx3.A06 >= rjx3.A04 || jNanoTime < rjx3.A05)) {
                                break;
                            }
                        }
                    } else {
                        if (!z2) {
                            break;
                        }
                        try {
                            int soTimeout = c55484Rie.A06.getSoTimeout();
                            try {
                                c55484Rie.A06.setSoTimeout(1);
                                if (!c55484Rie.A0E.ASh()) {
                                    c55484Rie.A06.setSoTimeout(soTimeout);
                                    return c55484Rie;
                                }
                                c55484Rie.A06.setSoTimeout(soTimeout);
                            } catch (Throwable th4) {
                                c55484Rie.A06.setSoTimeout(soTimeout);
                                throw th4;
                            }
                        } catch (SocketTimeoutException unused6) {
                            return c55484Rie;
                        } catch (IOException unused7) {
                            continue;
                        }
                    }
                }
                c55484Rie.A01();
            }
        }
    }

    public void A01() {
        synchronized (this.A05) {
            this.A09 = true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0026 A[Catch: all -> 0x004c, TryCatch #0 {, blocks: (B:35:0x0003, B:37:0x0008, B:39:0x000e, B:41:0x0012, B:43:0x0022, B:46:0x0026, B:48:0x002a, B:51:0x0035, B:53:0x0041, B:44:0x0024), top: B:60:0x0003 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A02() {
        boolean z;
        synchronized (this.A05) {
            z = true;
            if (this.A03 == null) {
                C55484Rie c55484Rie = this.A08.A07;
                if (c55484Rie == null || c55484Rie.A02 != 0) {
                    C52509Pob c52509Pob = this.A06;
                    if (c52509Pob == null || c52509Pob.A00 >= c52509Pob.A01.size()) {
                        C52692Prk c52692Prk = this.A07;
                        if (c52692Prk.A00 >= c52692Prk.A03.size() && c52692Prk.A02.isEmpty()) {
                            z = false;
                        }
                    }
                } else {
                    C52861Puh c52861Puh = c55484Rie.A0A;
                    if (AbstractC54088QoN.A0C(c52861Puh.A02.A09, this.A00.A09)) {
                        this.A03 = c52861Puh;
                    }
                }
            }
        }
        return z;
    }
}
