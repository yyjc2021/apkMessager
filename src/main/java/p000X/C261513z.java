package p000X;

import android.content.Context;
import android.net.NetworkInfo;
import android.os.SystemClock;
import android.text.TextUtils;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.rti.common.time.RealtimeSinceBootClock;
import com.facebook.rti.mqtt.protocol.messages.SubscribeTopic;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import java.io.BufferedOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.io.UnsupportedEncodingException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.SocketAddress;
import java.net.SocketTimeoutException;
import java.security.cert.Certificate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.zip.DataFormatException;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import org.json.JSONException;
import redex.C$StoreFenceHelper;

/* renamed from: X.13z */
/* loaded from: classes.dex */
public final class C261513z implements InterfaceC261413y {
    public Context A00;
    public InterfaceC12540aG A01;
    public RealtimeSinceBootClock A02;
    public C07900Ct A03;
    public C255211o A04;
    public C257612m A05;
    public AbstractC260313n A06;
    public C14L A07;
    public C15B A08;
    public C15D A09;
    public C15A A0A;
    public String A0B;
    public String A0C;
    public InetAddress A0D;
    public InetAddress A0E;
    public Socket A0F;
    public ScheduledExecutorService A0G;
    public boolean A0H;
    public volatile AnonymousClass145 A0I;
    public volatile AnonymousClass146 A0J;
    public volatile boolean A0K;

    /* JADX WARN: Code restructure failed: missing block: B:47:0x0016, code lost:
    
        r5 = r0.A00();
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0020, code lost:
    
        if (r5.A00.A02 != p000X.EnumC262814n.PUBLISH) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0022, code lost:
    
        r0 = r7.A01;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0024, code lost:
    
        if (r0 == null) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0026, code lost:
    
        r6 = p000X.AbstractC47005MaS.A00(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x002e, code lost:
    
        if (p000X.C0JZ.A00(r6) == false) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0030, code lost:
    
        r1 = (p000X.C263614v) r5;
        r3 = r1.A00.A00;
        A02(r6, r7, "incoming_publish");
        p000X.C0Ma.A00(r6, r7, r7.A0J.A00.A0d);
        r6.A0C("topic", r7.ANE(r1));
        r6.A0B(com.facebook.proxygen.TraceFieldType.QoS, java.lang.Long.valueOf(r3));
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x005c, code lost:
    
        if (r3 != 1) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x005e, code lost:
    
        r1 = p000X.AnonymousClass001.A0K();
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0062, code lost:
    
        r6.A0A("acked", r1);
        r6.Beo();
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0070, code lost:
    
        r1 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0072, code lost:
    
        r3 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0073, code lost:
    
        r7.A0J.A03(p000X.C14P.NETWORK_THREAD_LOOP, p000X.C14T.A00(r3), r3);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A03(C261513z c261513z) {
        C261814c c261814cA00;
        while (true) {
            synchronized (c261513z) {
                AnonymousClass146 anonymousClass146 = c261513z.A0J;
                C0C8 c0c8 = C0C8.CONNECTED;
                C14F c14f = anonymousClass146.A00;
                EnumSet enumSet = C14F.A0h;
                if (!c14f.A0d.equals(c0c8)) {
                    break;
                } else {
                    C15B c15b = c261513z.A08;
                }
                c261513z.A0J.A02(C0C8.DISCONNECTED);
                c261513z.A0J.A00();
            }
            c261513z.A0J.A04(c261814cA00);
        }
        c261513z.A0J.A02(C0C8.DISCONNECTED);
        c261513z.A0J.A00();
    }

    @Override // p000X.InterfaceC261413y
    public synchronized void AHk(final C262314h c262314h, final String str, final int i, final int i2, final boolean z, final boolean z2) {
        Thread thread = new Thread(new Runnable() { // from class: X.13w
            public static final String __redex_internal_original_name = "DefaultMqttClientCore$1";

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:150:0x0431 A[Catch: all -> 0x04b4, TRY_LEAVE, TryCatch #10 {all -> 0x04b4, blocks: (B:89:0x0290, B:91:0x02a9, B:93:0x02ba, B:95:0x02e4, B:97:0x02e8, B:98:0x02ee, B:99:0x031b, B:110:0x0338, B:112:0x0340, B:113:0x0350, B:148:0x042d, B:150:0x0431, B:159:0x0469, B:170:0x0494, B:114:0x0355, B:116:0x03af, B:118:0x03c0, B:133:0x03e1, B:132:0x03df, B:124:0x03cb, B:127:0x03d2, B:130:0x03d9, B:131:0x03dc, B:134:0x03e8, B:136:0x03f4, B:138:0x03fc, B:139:0x040b, B:144:0x041c, B:147:0x0422, B:142:0x0417, B:108:0x0330, B:109:0x0332, B:103:0x0323, B:107:0x032b, B:105:0x0327, B:171:0x0495, B:172:0x049a, B:175:0x049e, B:176:0x04a1, B:151:0x0432, B:153:0x0440, B:154:0x044c, B:157:0x0457, B:158:0x0468), top: B:281:0x0290, outer: #8, inners: #24, #32 }] */
            /* JADX WARN: Removed duplicated region for block: B:201:0x050c A[Catch: IOException -> 0x0519, all -> 0x0562, TryCatch #15 {IOException -> 0x0519, blocks: (B:6:0x0084, B:68:0x021d, B:70:0x024c, B:199:0x04d9, B:201:0x050c, B:202:0x0518), top: B:275:0x0084, outer: #2 }] */
            /* JADX WARN: Removed duplicated region for block: B:238:0x05b3 A[Catch: all -> 0x0631, TryCatch #8 {all -> 0x0631, blocks: (B:2:0x0000, B:3:0x0020, B:4:0x002e, B:5:0x003e, B:72:0x025e, B:75:0x0264, B:76:0x026e, B:236:0x05af, B:238:0x05b3, B:240:0x05bd, B:242:0x05c5, B:243:0x05cf, B:245:0x05f4, B:250:0x0601, B:251:0x0621, B:253:0x0625, B:254:0x0628, B:90:0x02a7, B:92:0x02b8, B:155:0x044d, B:156:0x0450, B:160:0x046e, B:161:0x0470, B:235:0x05ae, B:220:0x0571, B:178:0x04aa, B:179:0x04ad, B:182:0x04b7, B:183:0x04ba, B:71:0x0259, B:217:0x0553, B:219:0x0563, B:222:0x0573, B:224:0x057b, B:228:0x0597, B:225:0x0580, B:226:0x0588, B:227:0x0590, B:230:0x0599, B:232:0x05a3, B:233:0x05a5, B:234:0x05ab, B:6:0x0084, B:68:0x021d, B:70:0x024c, B:199:0x04d9, B:201:0x050c, B:202:0x0518, B:204:0x051a, B:206:0x051e, B:207:0x0526, B:209:0x052c, B:211:0x0534, B:213:0x053c, B:215:0x0544, B:216:0x054c, B:89:0x0290, B:91:0x02a9, B:93:0x02ba, B:95:0x02e4, B:97:0x02e8, B:98:0x02ee, B:99:0x031b, B:110:0x0338, B:112:0x0340, B:113:0x0350, B:148:0x042d, B:150:0x0431, B:159:0x0469, B:170:0x0494, B:114:0x0355, B:116:0x03af, B:118:0x03c0, B:133:0x03e1, B:132:0x03df, B:124:0x03cb, B:127:0x03d2, B:130:0x03d9, B:131:0x03dc, B:134:0x03e8, B:136:0x03f4, B:138:0x03fc, B:139:0x040b, B:144:0x041c, B:147:0x0422, B:142:0x0417, B:108:0x0330, B:109:0x0332, B:103:0x0323, B:107:0x032b, B:105:0x0327, B:171:0x0495, B:172:0x049a, B:175:0x049e, B:176:0x04a1), top: B:280:0x0000, inners: #1, #2, #10 }] */
            /* JADX WARN: Removed duplicated region for block: B:253:0x0625 A[Catch: all -> 0x0631, TryCatch #8 {all -> 0x0631, blocks: (B:2:0x0000, B:3:0x0020, B:4:0x002e, B:5:0x003e, B:72:0x025e, B:75:0x0264, B:76:0x026e, B:236:0x05af, B:238:0x05b3, B:240:0x05bd, B:242:0x05c5, B:243:0x05cf, B:245:0x05f4, B:250:0x0601, B:251:0x0621, B:253:0x0625, B:254:0x0628, B:90:0x02a7, B:92:0x02b8, B:155:0x044d, B:156:0x0450, B:160:0x046e, B:161:0x0470, B:235:0x05ae, B:220:0x0571, B:178:0x04aa, B:179:0x04ad, B:182:0x04b7, B:183:0x04ba, B:71:0x0259, B:217:0x0553, B:219:0x0563, B:222:0x0573, B:224:0x057b, B:228:0x0597, B:225:0x0580, B:226:0x0588, B:227:0x0590, B:230:0x0599, B:232:0x05a3, B:233:0x05a5, B:234:0x05ab, B:6:0x0084, B:68:0x021d, B:70:0x024c, B:199:0x04d9, B:201:0x050c, B:202:0x0518, B:204:0x051a, B:206:0x051e, B:207:0x0526, B:209:0x052c, B:211:0x0534, B:213:0x053c, B:215:0x0544, B:216:0x054c, B:89:0x0290, B:91:0x02a9, B:93:0x02ba, B:95:0x02e4, B:97:0x02e8, B:98:0x02ee, B:99:0x031b, B:110:0x0338, B:112:0x0340, B:113:0x0350, B:148:0x042d, B:150:0x0431, B:159:0x0469, B:170:0x0494, B:114:0x0355, B:116:0x03af, B:118:0x03c0, B:133:0x03e1, B:132:0x03df, B:124:0x03cb, B:127:0x03d2, B:130:0x03d9, B:131:0x03dc, B:134:0x03e8, B:136:0x03f4, B:138:0x03fc, B:139:0x040b, B:144:0x041c, B:147:0x0422, B:142:0x0417, B:108:0x0330, B:109:0x0332, B:103:0x0323, B:107:0x032b, B:105:0x0327, B:171:0x0495, B:172:0x049a, B:175:0x049e, B:176:0x04a1), top: B:280:0x0000, inners: #1, #2, #10 }] */
            /* JADX WARN: Type inference failed for: r2v19, types: [int] */
            /* JADX WARN: Type inference failed for: r7v16, types: [java.lang.String] */
            /* JADX WARN: Type inference failed for: r8v1, types: [java.lang.Object, java.lang.String, java.net.Socket] */
            /* JADX WARN: Type inference failed for: r8v2 */
            /* JADX WARN: Type inference failed for: r8v3 */
            /* JADX WARN: Type inference failed for: r8v4, types: [java.net.Socket] */
            /* JADX WARN: Type inference failed for: r8v5 */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void run() throws Throwable {
                C260913t c260913t;
                InterfaceC12540aG interfaceC12540aG;
                InetAddress inetAddress;
                InetAddress inetAddress2;
                Socket socket;
                C14S c14s;
                C258212s c258212s;
                int i3;
                final C257612m c257612m;
                final Socket socket2;
                try {
                    C261513z c261513z = this.A02;
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    final String str2 = str;
                    final int i4 = i;
                    boolean z3 = z;
                    C262314h c262314h2 = c262314h;
                    int i5 = i2;
                    boolean z4 = z2;
                    try {
                        long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                        long j = c261513z.A07.A03 * 1000;
                        try {
                            Future futureA00 = c261513z.A06.A00(str2);
                            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                            C14R c14r = (C14R) futureA00.get(j, timeUnit);
                            C255211o c255211o = c261513z.A04;
                            long jElapsedRealtime3 = SystemClock.elapsedRealtime() - jElapsedRealtime2;
                            C14F c14f = c261513z.A0J.A00;
                            EnumSet enumSet = C14F.A0h;
                            long j2 = c14f.A0a;
                            long jA00 = C256712d.A00(c261513z.A0J.A00.A0C);
                            NetworkInfo networkInfo = c261513z.A0J.A00.A0b;
                            HashMap mapA01 = C10W.A01("timespan_ms", String.valueOf(jElapsedRealtime3));
                            ?? string = Long.toString(j2);
                            mapA01.put("mqtt_session_id", string);
                            C255211o.A05(mapA01, jA00);
                            C255211o.A02(networkInfo, c255211o, mapA01);
                            c255211o.A0H("mqtt_dns_lookup_duration", mapA01);
                            try {
                                try {
                                    long jElapsedRealtime4 = SystemClock.elapsedRealtime();
                                    Integer num = C0RG.A00;
                                    IOException iOException = null;
                                    try {
                                        inetAddress = (InetAddress) c14r.A00().get(0);
                                        Class<?> cls = c14r.A00().get(0).getClass();
                                        int i6 = 1;
                                        while (true) {
                                            if (i6 >= c14r.A00().size()) {
                                                inetAddress2 = null;
                                                break;
                                            } else {
                                                if (!c14r.A00().get(i6).getClass().equals(cls)) {
                                                    inetAddress2 = (InetAddress) c14r.A00().get(i6);
                                                    break;
                                                }
                                                i6++;
                                            }
                                        }
                                    } catch (IOException e) {
                                        e = e;
                                        string = 0;
                                    } catch (Throwable th) {
                                        th = th;
                                        string = 0;
                                    }
                                    try {
                                        try {
                                            if (z4) {
                                                long jElapsedRealtime5 = SystemClock.elapsedRealtime();
                                                if (inetAddress2 != null) {
                                                    C14L c14l = c261513z.A07;
                                                    i3 = c14l.A07 * SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
                                                    c257612m = c261513z.A05;
                                                    ScheduledExecutorService scheduledExecutorService = c261513z.A0G;
                                                    int i7 = c14l.A04;
                                                    final AnonymousClass141 anonymousClass141 = new AnonymousClass141();
                                                    anonymousClass141.A03 = c257612m;
                                                    anonymousClass141.A05 = inetAddress;
                                                    anonymousClass141.A04 = inetAddress2;
                                                    anonymousClass141.A01 = i4;
                                                    anonymousClass141.A02 = i3;
                                                    anonymousClass141.A07 = scheduledExecutorService;
                                                    anonymousClass141.A00 = i7;
                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                    final Socket socket3 = new Socket();
                                                    final Socket socket4 = new Socket();
                                                    ScheduledFuture scheduledFutureSchedule = anonymousClass141.A07.schedule(new Callable() { // from class: X.140
                                                        @Override // java.util.concurrent.Callable
                                                        public /* bridge */ /* synthetic */ Object call() throws IOException {
                                                            AnonymousClass141 anonymousClass1412 = anonymousClass141;
                                                            AnonymousClass141.A00(anonymousClass1412, anonymousClass1412.A04, socket4, socket3);
                                                            return null;
                                                        }
                                                    }, anonymousClass141.A00, timeUnit);
                                                    try {
                                                        AnonymousClass141.A00(anonymousClass141, inetAddress, socket3, socket4);
                                                        scheduledFutureSchedule.cancel(false);
                                                    } catch (IOException e2) {
                                                        try {
                                                            socket3.close();
                                                        } catch (IOException unused) {
                                                        }
                                                        try {
                                                            scheduledFutureSchedule.get();
                                                        } catch (Exception e3) {
                                                            try {
                                                                socket4.close();
                                                            } catch (IOException unused2) {
                                                            }
                                                            throw new IOException(AbstractC10760Rg.A1C("Failed to connect to both sockets: ", e2), e3);
                                                        }
                                                    }
                                                    synchronized (anonymousClass141) {
                                                        try {
                                                            Socket socket5 = anonymousClass141.A06;
                                                            if (socket5 == null || !socket5.isConnected()) {
                                                                throw AnonymousClass001.A0H("socket connect call succeeded but socket is not connected.");
                                                            }
                                                            anonymousClass141.A06.getInetAddress();
                                                            socket2 = anonymousClass141.A06;
                                                        } catch (Throwable th2) {
                                                            throw th2;
                                                        }
                                                    }
                                                    if (socket2.isConnected()) {
                                                        if (inetAddress.equals(socket2.getInetAddress())) {
                                                            num = C0RG.A0Y;
                                                        } else if (inetAddress2.equals(socket2.getInetAddress())) {
                                                            num = C0RG.A0j;
                                                        }
                                                    }
                                                } else {
                                                    i3 = c261513z.A07.A07 * SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
                                                    c257612m = c261513z.A05;
                                                    socket2 = new Socket();
                                                    socket2.setTcpNoDelay(true);
                                                    socket2.setSoTimeout(0);
                                                    socket2.setKeepAlive(false);
                                                    socket2.connect(new InetSocketAddress(inetAddress, i4), i3);
                                                    if (socket2.isConnected()) {
                                                        num = C0RG.A01;
                                                    }
                                                }
                                                long jElapsedRealtime6 = i3 - (SystemClock.elapsedRealtime() - jElapsedRealtime5);
                                                if (jElapsedRealtime6 <= 0) {
                                                    throw new SocketTimeoutException("connectSocket already timeout");
                                                }
                                                if (!socket2.isConnected()) {
                                                    throw new IllegalArgumentException();
                                                }
                                                try {
                                                    socket = (Socket) c257612m.A01.submit(new Callable() { // from class: X.12l
                                                        @Override // java.util.concurrent.Callable
                                                        public /* bridge */ /* synthetic */ Object call() throws IOException {
                                                            String strA0Z;
                                                            int length;
                                                            Socket socket6 = socket2;
                                                            if (!socket6.isConnected()) {
                                                                throw new IllegalArgumentException();
                                                            }
                                                            C257612m c257612m2 = c257612m;
                                                            SSLSocketFactory sSLSocketFactory = c257612m2.A02;
                                                            String str3 = str2;
                                                            SSLSocket sSLSocket = (SSLSocket) sSLSocketFactory.createSocket(socket6, str3, i4, true);
                                                            C257412k c257412k = c257612m2.A00;
                                                            sSLSocket.getInputStream();
                                                            SSLSession session = sSLSocket.getSession();
                                                            if (session == null) {
                                                                throw new SSLException("SSL Session is null");
                                                            }
                                                            if ("SSL_NULL_WITH_NULL_NULL".equals(session.getCipherSuite())) {
                                                                throw new SSLException(AnonymousClass002.A08("SSL handshake returned an invalid session. Socket state (%s, %s, %s, %s, %s, %s, %s)", new Object[]{sSLSocket.isClosed() ? "closed" : "open", sSLSocket.isConnected() ? "connected" : "disconnected", sSLSocket.isBound() ? "bound" : "unbound", sSLSocket.isInputShutdown() ? "input_shutdown" : "input_open", sSLSocket.isOutputShutdown() ? "output_shutdown" : "output_open", str3, String.valueOf(sSLSocket.getInetAddress())}));
                                                            }
                                                            if (c257412k.A00.verify(str3, session)) {
                                                                return sSLSocket;
                                                            }
                                                            String string2 = sSLSocket.getInetAddress().toString();
                                                            try {
                                                                Certificate[] peerCertificates = session.getPeerCertificates();
                                                                strA0Z = (peerCertificates == null || (length = peerCertificates.length) <= 0) ? "No certificates" : AnonymousClass002.A08("num: %d, %s", new Object[]{Integer.valueOf(length), peerCertificates[0].toString()});
                                                            } catch (SSLException e4) {
                                                                strA0Z = AbstractC10760Rg.A0Z("Exception getting certificates ", e4.toString());
                                                            }
                                                            throw new SSLException(AnonymousClass002.A08("could not verify hostname for (%s, %s). (%s)", new Object[]{str3, string2, strA0Z}));
                                                        }
                                                    }).get(jElapsedRealtime6, timeUnit);
                                                } catch (InterruptedException e4) {
                                                    throw AnonymousClass001.A0H(AnonymousClass001.A0Z(e4, "handshakeAndVerifySocket failed because of ", AnonymousClass001.A0k()));
                                                } catch (ExecutionException e5) {
                                                    throw AnonymousClass001.A0H(AnonymousClass001.A0Z(e5, "handshakeAndVerifySocket failed because of ", AnonymousClass001.A0k()));
                                                } catch (TimeoutException unused3) {
                                                    throw new SocketTimeoutException("handshakeAndVerifySocket timeout");
                                                }
                                            } else {
                                                Socket socket6 = new Socket();
                                                socket6.setTcpNoDelay(true);
                                                socket6.setSoTimeout(0);
                                                socket6.setKeepAlive(false);
                                                socket6.connect(new InetSocketAddress(inetAddress, i4), c261513z.A07.A07 * SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE);
                                                socket = socket6;
                                            }
                                            c261513z.A04.A07(c261513z.A0J.A00.A0b, C072009u.A00, A00(num), i4, SystemClock.elapsedRealtime() - jElapsedRealtime4, c261513z.A0J.A00.A0a, C256712d.A00(c261513z.A0J.A00.A0C));
                                            if (socket != null) {
                                                c261513z.A0D = socket.getLocalAddress();
                                                c261513z.A0E = socket.getInetAddress();
                                            } else {
                                                c261513z.A06.A01(c14r);
                                            }
                                            c261513z.A0J.A06(socket != null ? "SSL" : "SSL-failed", "");
                                            C11M.A01(socket);
                                            synchronized (c261513z) {
                                                try {
                                                    if (c261513z.A0K) {
                                                        C18960nH.A0F("DefaultMqttClientCore", "connection/connecting/aborted before sending connect");
                                                        if (socket != null) {
                                                            try {
                                                                socket.close();
                                                            } catch (IOException unused4) {
                                                            }
                                                        }
                                                        c260913t = new C260913t(C14S.FAILED_STOPPED_BEFORE_SSL);
                                                    } else {
                                                        c261513z.A0K = true;
                                                        try {
                                                            C255211o c255211o2 = c261513z.A04;
                                                            C14L c14l2 = c261513z.A07;
                                                            int i8 = c14l2.A06;
                                                            AnonymousClass145 anonymousClass145 = c261513z.A0I;
                                                            boolean z5 = c14l2.A0T;
                                                            C15B c15b = new C15B();
                                                            c15b.A01 = c255211o2;
                                                            c15b.A00 = i8;
                                                            c15b.A02 = anonymousClass145;
                                                            c15b.A04 = z5;
                                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                            C15A c15a = c261513z.A0A;
                                                            AnonymousClass145 anonymousClass1452 = c261513z.A0I;
                                                            C15D c15d = new C15D();
                                                            c15d.A00 = i8;
                                                            c15d.A02 = c15a;
                                                            c15d.A01 = anonymousClass1452;
                                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                            try {
                                                                c15b.A03 = new DataInputStream(socket.getInputStream());
                                                                c15d.A03 = new DataOutputStream(new BufferedOutputStream(socket.getOutputStream()));
                                                                socket.setSoTimeout(c14l2.A01 * SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE);
                                                            } catch (IOException e6) {
                                                                if (socket != null) {
                                                                    try {
                                                                        socket.close();
                                                                    } catch (IOException unused5) {
                                                                    }
                                                                }
                                                                c260913t = new C260913t(C14S.FAILED_CREATE_IOSTREAM, e6);
                                                                if (socket != null) {
                                                                }
                                                            }
                                                            if (C11I.A00(c261513z.A00) || c261513z.A0H) {
                                                                c14l2.A0D.ChB();
                                                                throw null;
                                                            }
                                                            long jElapsedRealtime7 = SystemClock.elapsedRealtime();
                                                            try {
                                                                EnumC262814n enumC262814n = EnumC262814n.CONNECT;
                                                                C262614k c262614k = new C262614k(enumC262814n);
                                                                C262514j c262514j = new C262514j();
                                                                c262514j.A01 = 3;
                                                                c262514j.A05 = true;
                                                                c262514j.A04 = !z3;
                                                                c262514j.A06 = false;
                                                                c262514j.A07 = false;
                                                                c262514j.A02 = 0;
                                                                c262514j.A03 = true;
                                                                c262514j.A00 = i5;
                                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                C261513z.A04(c261513z, new C262214g(c262614k, c262514j, c262314h2), c15d);
                                                                try {
                                                                    C261814c c261814cA00 = c15b.A00();
                                                                    EnumC262814n enumC262814n2 = c261814cA00.A00.A02;
                                                                    if (enumC262814n2 != EnumC262814n.CONNACK) {
                                                                        C18960nH.A0O("DefaultMqttClientCore", "receive/unexpected; type=%s", enumC262814n2);
                                                                        c260913t = new C260913t(C14S.FAILED_INVALID_CONACK);
                                                                    } else {
                                                                        C255211o c255211o3 = c261513z.A04;
                                                                        String string2 = enumC262814n.toString();
                                                                        long jElapsedRealtime8 = SystemClock.elapsedRealtime() - jElapsedRealtime7;
                                                                        long j3 = c261513z.A0J.A00.A0a;
                                                                        long jA002 = C256712d.A00(c261513z.A0J.A00.A0C);
                                                                        NetworkInfo networkInfo2 = c261513z.A0J.A00.A0b;
                                                                        HashMap mapA012 = C10W.A01("operation", string2, "timespan_ms", String.valueOf(jElapsedRealtime8));
                                                                        mapA012.put("mqtt_session_id", Long.toString(j3));
                                                                        C255211o.A05(mapA012, jA002);
                                                                        C255211o.A02(networkInfo2, c255211o3, mapA012);
                                                                        c255211o3.A0H("mqtt_response_time", mapA012);
                                                                        C261914d c261914d = (C261914d) c261814cA00;
                                                                        byte b = ((C262114f) c261914d.A02).A00;
                                                                        if (b != 0) {
                                                                            C18960nH.A0O("DefaultMqttClientCore", "connection/refused; rc=%s", Byte.valueOf(b));
                                                                            c260913t = new C260913t(b == 17 ? C14S.FAILED_CONNECTION_REFUSED_SERVER_SHEDDING_LOAD : b == 5 ? C14S.FAILED_CONNECTION_REFUSED_NOT_AUTHORIZED : b == 4 ? C14S.FAILED_CONNECTION_REFUSED_BAD_USER_NAME_OR_PASSWORD : b == 19 ? C14S.FAILED_CONNECTION_UNKNOWN_CONNECT_HASH : b == 25 ? C14S.FAILED_CONNECTION_REFUSED_REVOKED_PUBLIC_KEY : C14S.FAILED_CONNECTION_REFUSED, b);
                                                                        } else {
                                                                            C262014e c262014e = (C262014e) c261914d.A01;
                                                                            if (TextUtils.isEmpty(c262014e.A03) || TextUtils.isEmpty(c262014e.A04)) {
                                                                                c258212s = C258212s.A01;
                                                                            } else {
                                                                                C258212s c258212s2 = C258212s.A01;
                                                                                c258212s = new C258212s(c262014e.A03, c262014e.A04, System.currentTimeMillis());
                                                                            }
                                                                            c261513z.A0J.A05(c262014e.A05);
                                                                            String str3 = c262014e.A01;
                                                                            if (str3 == null) {
                                                                                str3 = "";
                                                                            }
                                                                            String str4 = c262014e.A02;
                                                                            if (str4 == null) {
                                                                                str4 = "";
                                                                            }
                                                                            c260913t = new C260913t(C0DL.A00(str3, str4), c258212s);
                                                                        }
                                                                    }
                                                                } catch (InterruptedIOException e7) {
                                                                    e = e7;
                                                                    c14s = C14S.FAILED_MQTT_CONACK_TIMEOUT;
                                                                    c260913t = new C260913t(c14s, e);
                                                                    socket.setSoTimeout(0);
                                                                    if (c260913t.A05) {
                                                                    }
                                                                    socket.close();
                                                                    c261513z.A06.A01(c14r);
                                                                    interfaceC12540aG = c261513z.A01;
                                                                    if (interfaceC12540aG != null) {
                                                                    }
                                                                    if (!c260913t.A05) {
                                                                    }
                                                                    c261513z.A0J.A01(c260913t);
                                                                    C261513z.A03(c261513z);
                                                                } catch (IOException | JSONException e8) {
                                                                    e = e8;
                                                                    c14s = C14S.FAILED_CONNACK_READ;
                                                                    c260913t = new C260913t(c14s, e);
                                                                    socket.setSoTimeout(0);
                                                                    if (c260913t.A05) {
                                                                    }
                                                                    socket.close();
                                                                    c261513z.A06.A01(c14r);
                                                                    interfaceC12540aG = c261513z.A01;
                                                                    if (interfaceC12540aG != null) {
                                                                    }
                                                                    if (!c260913t.A05) {
                                                                    }
                                                                    c261513z.A0J.A01(c260913t);
                                                                    C261513z.A03(c261513z);
                                                                } catch (DataFormatException e9) {
                                                                    e = e9;
                                                                    C18960nH.A0S("DefaultMqttClientCore", e, "exception/compression_error");
                                                                    c14s = C14S.FAILED_CONNACK_READ;
                                                                    c260913t = new C260913t(c14s, e);
                                                                    socket.setSoTimeout(0);
                                                                    if (c260913t.A05) {
                                                                    }
                                                                    socket.close();
                                                                    c261513z.A06.A01(c14r);
                                                                    interfaceC12540aG = c261513z.A01;
                                                                    if (interfaceC12540aG != null) {
                                                                    }
                                                                    if (!c260913t.A05) {
                                                                    }
                                                                    c261513z.A0J.A01(c260913t);
                                                                    C261513z.A03(c261513z);
                                                                }
                                                            } catch (IOException e10) {
                                                                e = e10;
                                                                c14s = C14S.FAILED_CONNECT_MESSAGE;
                                                            }
                                                            socket.setSoTimeout(0);
                                                            if (c260913t.A05) {
                                                                synchronized (c261513z) {
                                                                    if (c261513z.A0J.A00.A0d.equals(C0C8.DISCONNECTED)) {
                                                                        C18960nH.A0F("DefaultMqttClientCore", "connection/connecting/unexpected_disconnect");
                                                                        c260913t = new C260913t(C14S.FAILED_UNEXPECTED_DISCONNECT);
                                                                        try {
                                                                            socket.close();
                                                                        } catch (IOException unused6) {
                                                                        }
                                                                        c261513z.A06.A01(c14r);
                                                                    } else {
                                                                        c261513z.A0C = str2;
                                                                        c261513z.A0F = socket;
                                                                        c261513z.A09 = c15d;
                                                                        c261513z.A08 = c15b;
                                                                        c261513z.A0J.A02(C0C8.CONNECTED);
                                                                        c261513z.A0J.A00();
                                                                        AbstractC260313n abstractC260313n = c261513z.A06;
                                                                        synchronized (abstractC260313n) {
                                                                            try {
                                                                                C14Q c14q = abstractC260313n.A01;
                                                                                C14R c14rA00 = c14q.A00(c14r);
                                                                                c14r = c14r;
                                                                                socket = socket;
                                                                                if (c14rA00 != null) {
                                                                                    ?? r7 = c14rA00.A02;
                                                                                    List listA00 = c14rA00.A00();
                                                                                    ?? r2 = c14rA00.A01;
                                                                                    c14q.A04(c14rA00, new C14R(r7, listA00, r2, 0));
                                                                                    c14q.A02();
                                                                                    c14r = r2;
                                                                                    socket = r7;
                                                                                }
                                                                            } finally {
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                            try {
                                                                socket.close();
                                                            } catch (IOException unused7) {
                                                            }
                                                            c261513z.A06.A01(c14r);
                                                        } catch (Throwable th3) {
                                                            if (socket != null) {
                                                                try {
                                                                    socket.close();
                                                                } catch (IOException unused8) {
                                                                }
                                                            }
                                                            c261513z.A06.A01(c14r);
                                                            throw th3;
                                                        }
                                                    }
                                                } finally {
                                                }
                                            }
                                        } catch (Throwable th4) {
                                            th = th4;
                                            c261513z.A04.A07(c261513z.A0J.A00.A0b, C11L.A00(iOException), A00(num), i4, SystemClock.elapsedRealtime() - jElapsedRealtime4, c261513z.A0J.A00.A0a, C256712d.A00(c261513z.A0J.A00.A0C));
                                            if (string != 0) {
                                                c261513z.A0D = string.getLocalAddress();
                                                c261513z.A0E = string.getInetAddress();
                                            }
                                            throw th;
                                        }
                                    } catch (IOException e11) {
                                        e = e11;
                                        if (string != 0) {
                                            try {
                                                string.close();
                                            } catch (IOException unused9) {
                                            }
                                        }
                                        try {
                                            throw e;
                                        } catch (Throwable th5) {
                                            th = th5;
                                            iOException = e;
                                            c261513z.A04.A07(c261513z.A0J.A00.A0b, C11L.A00(iOException), A00(num), i4, SystemClock.elapsedRealtime() - jElapsedRealtime4, c261513z.A0J.A00.A0a, C256712d.A00(c261513z.A0J.A00.A0C));
                                            if (string != 0) {
                                            }
                                            throw th;
                                        }
                                    }
                                } catch (IOException e12) {
                                    if (e12 instanceof SocketTimeoutException) {
                                        c260913t = new C260913t(C14S.FAILED_SOCKET_CONNECT_TIMEOUT, e12);
                                    } else {
                                        String message = e12.getMessage();
                                        c260913t = (message != null && message.contains("Could not validate certificate: current time") && (message.contains("validation time: Thu Aug 28") || message.contains("validation time: Wed Aug 27"))) ? new C260913t(C14S.FAILED_SOCKET_CONNECT_ERROR_SSL_CLOCK_SKEW, e12) : new C260913t(C14S.FAILED_SOCKET_CONNECT_ERROR, e12);
                                    }
                                    c261513z.A06.A01(c14r);
                                    c261513z.A0J.A06("SSL-failed", "");
                                }
                            } catch (Throwable th6) {
                                c261513z.A06.A01(c14r);
                                c261513z.A0J.A06("SSL-failed", "");
                                throw th6;
                            }
                        } catch (InterruptedException unused10) {
                            throw new C257212i(EnumC257112h.ExecutionException);
                        } catch (ExecutionException e13) {
                            if (!(e13.getCause() instanceof C257212i)) {
                                throw new C257212i(EnumC257112h.ExecutionException);
                            }
                            throw e13.getCause();
                        } catch (TimeoutException unused11) {
                            throw new C257212i(EnumC257112h.TimedOut);
                        }
                    } catch (C257212i e14) {
                        c260913t = new C260913t(EnumC257112h.TimedOut.equals(e14.mDNSResolveStatus) ? C14S.FAILED_DNS_RESOLVE_TIMEOUT : C14S.FAILED_DNS_UNRESOLVED, e14);
                    }
                    interfaceC12540aG = c261513z.A01;
                    if (interfaceC12540aG != null) {
                        C56332fO c56332fOA00 = MaR.A00(interfaceC12540aG);
                        if (C0JZ.A00(c56332fOA00)) {
                            C11L c11l = c260913t.A04;
                            String string3 = c11l.A04() ? ((C14S) c11l.A03()).toString() : null;
                            c56332fOA00.A0C("event_type", "connect");
                            C14F c14f2 = c261513z.A0J.A00;
                            EnumSet enumSet2 = C14F.A0h;
                            c56332fOA00.A0B("session_id", Long.valueOf(c14f2.A0a));
                            C0Ma.A00(c56332fOA00, c261513z, c261513z.A0J.A00.A0d);
                            if (c260913t.A05) {
                                c56332fOA00.A0A("acked", Boolean.valueOf(z));
                                c56332fOA00.A0B(TraceFieldType.Duration, Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
                                c56332fOA00.A0C("error", string3);
                                c56332fOA00.Beo();
                            } else {
                                boolean z6 = c260913t.A00.A04();
                                c56332fOA00.A0A("acked", Boolean.valueOf(z6));
                                c56332fOA00.A0B(TraceFieldType.Duration, Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
                                c56332fOA00.A0C("error", string3);
                                c56332fOA00.Beo();
                            }
                        }
                    }
                    if (!c260913t.A05) {
                        c261513z.AFC();
                    }
                    c261513z.A0J.A01(c260913t);
                    C261513z.A03(c261513z);
                } catch (Throwable th7) {
                    C18960nH.A0Q("DefaultMqttClientCore", th7, "exception/networkThreadLoop");
                    C261513z c261513z2 = this.A02;
                    C14F c14f3 = c261513z2.A0J.A00;
                    EnumSet enumSet3 = C14F.A0h;
                    C13H c13h = c14f3.A0c;
                    if (c13h != null) {
                        C13J c13j = c13h.A02;
                        if (c13j.A12 == c13h.A00) {
                            c13j.A0N.Bvj(th7);
                        }
                    }
                    c261513z2.A0J.A03(C14P.NETWORK_THREAD_LOOP, C14T.A0N, th7);
                    c261513z2.A0J.A07("Mqtt Unhandled Exception", "Unhandled exception in Mqtt networkThreadLoop", th7);
                }
            }

            public static String A00(Integer num) {
                switch (num.intValue()) {
                    case 0:
                        return OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
                    case 1:
                        return "DEFAULT";
                    case 2:
                    case 3:
                    default:
                        return "HE_NONPREFERRED";
                    case 4:
                        return "HE_PREFERRED";
                }
            }
        }, "MqttClient-Network-Thread");
        thread.setPriority(this.A07.A08);
        thread.start();
    }

    @Override // p000X.InterfaceC261413y
    public synchronized String B9W() {
        String strA0k;
        SocketAddress remoteSocketAddress;
        Socket socket = this.A0F;
        if (socket == null || (remoteSocketAddress = socket.getRemoteSocketAddress()) == null) {
            strA0k = "N/A";
        } else {
            String str = this.A0C;
            strA0k = str != null ? AbstractC10760Rg.A0k(str, "|", remoteSocketAddress.toString()) : remoteSocketAddress.toString();
        }
        return strA0k;
    }

    @Override // p000X.InterfaceC261413y
    public synchronized void CvO() {
        A04(this, new C261814c(new C262614k(EnumC262814n.PINGREQ), null, null), this.A09);
    }

    @Override // p000X.InterfaceC261413y
    public synchronized void CvP() {
        A04(this, new C261814c(new C262614k(EnumC262814n.PINGRESP), null, null), this.A09);
    }

    @Override // p000X.InterfaceC261413y
    public void CvR(int i, Object obj) {
        try {
            synchronized (this) {
                AnonymousClass146 anonymousClass146 = this.A0J;
                C0C8 c0c8 = C0C8.CONNECTED;
                C14F c14f = anonymousClass146.A00;
                EnumSet enumSet = C14F.A0h;
                if (!c14f.A0d.equals(c0c8)) {
                    this.A0J.A00.A01.Bf2(false, "not_connected", obj);
                    return;
                }
                C262614k c262614k = new C262614k(EnumC262814n.PUBACK);
                C262714m c262714m = new C262714m();
                c262714m.A00 = i;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                A04(this, new C263514u(c262614k, c262714m, null), this.A09);
                this.A0J.A00.A01.Bf2(true, "", obj);
            }
        } catch (Throwable th) {
            this.A0J.A03(C14P.PUBACK, C14T.A01(th), th);
            AnonymousClass146 anonymousClass1462 = this.A0J;
            String strA1C = AbstractC10760Rg.A1C("puback_exception:", th);
            C14F c14f2 = anonymousClass1462.A00;
            EnumSet enumSet2 = C14F.A0h;
            c14f2.A01.Bf2(false, strA1C, obj);
        }
    }

    @Override // p000X.InterfaceC261413y
    public synchronized void CvS(String str, byte[] bArr, int i, int i2) {
        String string;
        Integer num = (Integer) C0C5.A01.get(str);
        if (num != null) {
            string = num.toString();
        } else {
            this.A0J.A07("mqtt_enum_topic", String.format(null, "Failed to encode topic %s", str), null);
            string = str;
        }
        EnumC262814n enumC262814n = EnumC262814n.PUBLISH;
        C262614k c262614k = new C262614k();
        c262614k.A02 = enumC262814n;
        c262614k.A03 = false;
        c262614k.A00 = i;
        c262614k.A04 = false;
        c262614k.A01 = 0;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C263714w c263714w = new C263714w();
        c263714w.A01 = string;
        c263714w.A00 = i2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C263614v c263614v = new C263614v(c262614k, c263714w, bArr);
        C14F c14f = this.A0J.A00;
        EnumSet enumSet = C14F.A0h;
        C0C8 c0c8 = c14f.A0d;
        try {
            A04(this, c263614v, this.A09);
            InterfaceC12540aG interfaceC12540aG = this.A01;
            if (interfaceC12540aG != null) {
                C56332fO c56332fOA00 = AbstractC47006MaT.A00(interfaceC12540aG);
                if (C0JZ.A00(c56332fOA00)) {
                    A02(c56332fOA00, this, "outgoing_publish");
                    C0Ma.A00(c56332fOA00, this, c0c8);
                    c56332fOA00.A0C("topic", str);
                    c56332fOA00.A0B(TraceFieldType.QoS, Long.valueOf(i));
                    c56332fOA00.Beo();
                }
            }
        } catch (IOException e) {
            InterfaceC12540aG interfaceC12540aG2 = this.A01;
            if (interfaceC12540aG2 != null) {
                C56332fO c56332fOA002 = AbstractC47006MaT.A00(interfaceC12540aG2);
                if (C0JZ.A00(c56332fOA002)) {
                    A02(c56332fOA002, this, "outgoing_publish");
                    C0Ma.A00(c56332fOA002, this, c0c8);
                    c56332fOA002.A0C("topic", str);
                    c56332fOA002.A0B(TraceFieldType.QoS, Long.valueOf(i));
                    c56332fOA002.A0C("error", e.toString());
                    c56332fOA002.Beo();
                }
            }
            throw e;
        }
    }

    @Override // p000X.InterfaceC261413y
    public synchronized void Cva(List list, int i) {
        C262614k c262614k = new C262614k(EnumC262814n.SUBSCRIBE);
        C262714m c262714m = new C262714m();
        c262714m.A00 = i;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        ArrayList arrayListA0v = AnonymousClass001.A0v(list);
        AnonymousClass150 anonymousClass150 = new AnonymousClass150();
        anonymousClass150.A00 = Collections.unmodifiableList(AnonymousClass001.A0v(arrayListA0v));
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A04(this, new C264014z(c262614k, c262714m, anonymousClass150), this.A09);
    }

    @Override // p000X.InterfaceC261413y
    public synchronized void Cvd(List list, int i) {
        C262614k c262614k = new C262614k(EnumC262814n.UNSUBSCRIBE);
        C262714m c262714m = new C262714m();
        c262714m.A00 = i;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AnonymousClass153 anonymousClass153 = new AnonymousClass153();
        anonymousClass153.A00 = Collections.unmodifiableList(AnonymousClass001.A0v(list));
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A04(this, new AnonymousClass152(c262614k, c262714m, anonymousClass153), this.A09);
    }

    @Override // p000X.InterfaceC261413y
    public void DDE() {
        boolean z;
        synchronized (this) {
            z = false;
            if (!this.A0K) {
                z = true;
                this.A0K = true;
            }
        }
        if (z) {
            this.A0J.A03(C14P.NETWORK_THREAD_LOOP, C14T.A01, null);
        }
    }

    public static AssertionError A01(Object obj) {
        StringBuilder sb = new StringBuilder();
        sb.append("Unexpected type: ");
        sb.append(obj);
        return new AssertionError(sb.toString());
    }

    public static void A02(C0Ma c0Ma, C261513z c261513z, String str) {
        c0Ma.A0C("event_type", str);
        c0Ma.A0B("session_id", Long.valueOf(c261513z.A0J.A00.A0a));
    }

    /* JADX WARN: Removed duplicated region for block: B:223:0x02fb A[Catch: all -> 0x0326, TryCatch #1 {, blocks: (B:142:0x0034, B:143:0x003c, B:144:0x003f, B:221:0x02f5, B:223:0x02fb, B:224:0x030a, B:145:0x0056, B:147:0x005a, B:149:0x006b, B:153:0x00c0, B:152:0x00a4, B:154:0x00c7, B:229:0x0325, B:155:0x00cd, B:157:0x00d1, B:158:0x00e6, B:160:0x00ec, B:161:0x00ff, B:162:0x0118, B:164:0x011e, B:165:0x013d, B:216:0x02df, B:166:0x0144, B:167:0x014a, B:169:0x014e, B:170:0x017c, B:172:0x0182, B:173:0x0190, B:174:0x0197, B:175:0x019d, B:177:0x01a1, B:178:0x01b6, B:180:0x01bc, B:181:0x01c9, B:182:0x01e2, B:184:0x01e8, B:185:0x01fc, B:186:0x0203, B:187:0x0209, B:189:0x020d, B:190:0x022d, B:191:0x0233, B:193:0x0237, B:195:0x0259, B:196:0x025f, B:197:0x026f, B:200:0x0282, B:202:0x0295, B:204:0x029b, B:206:0x029f, B:207:0x02a1, B:212:0x02b3, B:214:0x02ce, B:215:0x02d5, B:217:0x02e1, B:218:0x02e6, B:220:0x02ea, B:228:0x0321), top: B:239:0x0034, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A04(C261513z c261513z, C261814c c261814c, C15D c15d) throws IOException {
        String strA01;
        C262614k c262614k;
        int iBQ7;
        int size;
        int iA02;
        if (c15d == null) {
            throw AnonymousClass001.A0H("No message encoder");
        }
        boolean z = c261814c instanceof C263614v;
        C11L c11lA01 = z ? C11L.A01(((C263714w) c261814c.A02).A01) : C072009u.A00;
        if (c11lA01.A04()) {
            strA01 = C0C5.A01((String) c11lA01.A03());
            if (strA01 == null) {
                strA01 = (String) c11lA01.A03();
            }
        } else {
            strA01 = "";
        }
        try {
            synchronized (c15d) {
                c262614k = c261814c.A00;
                EnumC262814n enumC262814n = c262614k.A02;
                switch (enumC262814n) {
                    case CONNECT:
                        if (!(c261814c instanceof C262214g)) {
                            throw A01(c261814c);
                        }
                        iBQ7 = c15d.A02.BQ7((C262214g) c261814c, c15d.A03);
                        String strName = enumC262814n.name();
                        if (z) {
                            strName = "PUBLISH_".concat(((C263714w) ((C263614v) c261814c).A02).A01);
                        }
                        AnonymousClass145 anonymousClass145 = c15d.A01;
                        anonymousClass145.A01(iBQ7);
                        anonymousClass145.A02(strName, iBQ7);
                        break;
                    case CONNACK:
                        if (!(c261814c instanceof C261914d)) {
                            throw A01(c261814c);
                        }
                        C261914d c261914d = (C261914d) c261814c;
                        C262114f c262114f = (C262114f) c261914d.A02;
                        byte b = c262114f.A00;
                        C262014e c262014e = (C262014e) c261914d.A01;
                        if (b == 0) {
                            C11M.A01(c262014e);
                            byte[] bArrA05 = A05(c262014e.toString());
                            DataOutputStream dataOutputStreamA00 = A00(c261914d.A00, c15d, c15d.A03);
                            int length = bArrA05.length;
                            int iA022 = AnonymousClass159.A02(dataOutputStreamA00, length + 4) + 1;
                            c15d.A03.writeByte(0);
                            c15d.A03.writeByte(c262114f.A00);
                            c15d.A03.writeShort(length);
                            c15d.A03.write(bArrA05);
                            iBQ7 = iA022 + 4 + length;
                        } else {
                            C11M.A02(c262014e == null);
                            A00(c261914d.A00, c15d, c15d.A03).writeByte(2);
                            c15d.A03.writeByte(0);
                            c15d.A03.writeByte(c262114f.A00);
                            iBQ7 = 4;
                        }
                        c15d.A03.flush();
                        String strName2 = enumC262814n.name();
                        if (z) {
                        }
                        AnonymousClass145 anonymousClass1452 = c15d.A01;
                        anonymousClass1452.A01(iBQ7);
                        anonymousClass1452.A02(strName2, iBQ7);
                        break;
                    case PUBLISH:
                        if (!z) {
                            throw A01(c261814c);
                        }
                        C263614v c263614v = (C263614v) c261814c;
                        C262614k c262614k2 = c263614v.A00;
                        C263714w c263714w = (C263714w) c263614v.A02;
                        byte[] bArr = (byte[]) c263614v.A01;
                        int i = c15d.A00;
                        if (i != 0) {
                            byte[] bArrA00 = AbstractC12580aL.A00(bArr);
                            if (2 != i || bArrA00.length <= bArr.length) {
                                bArr = bArrA00;
                            } else {
                                c262614k2.A04 = true;
                            }
                        }
                        byte[] bArrA052 = A05(c263714w.A01);
                        int length2 = bArrA052.length;
                        int i2 = length2 + 2;
                        int i3 = c262614k2.A00;
                        int i4 = i2 + (i3 <= 0 ? 0 : 2);
                        int length3 = bArr.length;
                        size = i4 + length3;
                        iA02 = AnonymousClass159.A02(A00(c262614k2, c15d, c15d.A03), size) + 1;
                        c15d.A03.writeShort(length2);
                        c15d.A03.write(bArrA052, 0, length2);
                        if (i3 > 0) {
                            c15d.A03.writeShort(c263714w.A00);
                        }
                        c15d.A03.write(bArr, 0, length3);
                        c15d.A03.flush();
                        iBQ7 = iA02 + size;
                        String strName22 = enumC262814n.name();
                        if (z) {
                        }
                        AnonymousClass145 anonymousClass14522 = c15d.A01;
                        anonymousClass14522.A01(iBQ7);
                        anonymousClass14522.A02(strName22, iBQ7);
                        break;
                    case PUBACK:
                        if (!(c261814c instanceof C263514u)) {
                            throw A01(c261814c);
                        }
                        C263514u c263514u = (C263514u) c261814c;
                        C262614k c262614k3 = c263514u.A00;
                        C262714m c262714m = (C262714m) c263514u.A02;
                        A00(c262614k3, c15d, c15d.A03).writeByte(2);
                        c15d.A03.writeShort(c262714m.A00);
                        c15d.A03.flush();
                        iBQ7 = 4;
                        String strName222 = enumC262814n.name();
                        if (z) {
                        }
                        AnonymousClass145 anonymousClass145222 = c15d.A01;
                        anonymousClass145222.A01(iBQ7);
                        anonymousClass145222.A02(strName222, iBQ7);
                        break;
                    case PUBREC:
                    case PUBREL:
                    case PUBCOMP:
                    default:
                        C18960nH.A0L("MessageEncoder", "send/unexpected; type=%s", AnonymousClass002.A05(enumC262814n, "Unknown message type: ", AnonymousClass001.A0k()), enumC262814n);
                        iBQ7 = 0;
                        String strName2222 = enumC262814n.name();
                        if (z) {
                        }
                        AnonymousClass145 anonymousClass1452222 = c15d.A01;
                        anonymousClass1452222.A01(iBQ7);
                        anonymousClass1452222.A02(strName2222, iBQ7);
                        break;
                    case SUBSCRIBE:
                        if (!(c261814c instanceof C264014z)) {
                            throw A01(c261814c);
                        }
                        C264014z c264014z = (C264014z) c261814c;
                        C262614k c262614k4 = c264014z.A00;
                        C262714m c262714m2 = (C262714m) c264014z.A02;
                        List<SubscribeTopic> list = ((AnonymousClass150) c264014z.A01).A00;
                        Iterator it = list.iterator();
                        int length4 = 0;
                        while (it.hasNext()) {
                            length4 = length4 + A05(((SubscribeTopic) it.next()).A01).length + 2 + 1;
                        }
                        size = length4 + 2;
                        iA02 = AnonymousClass159.A02(A00(c262614k4, c15d, c15d.A03), size) + 1;
                        c15d.A03.writeShort(c262714m2.A00);
                        for (SubscribeTopic subscribeTopic : list) {
                            byte[] bArrA053 = A05(subscribeTopic.A01);
                            DataOutputStream dataOutputStream = c15d.A03;
                            int length5 = bArrA053.length;
                            dataOutputStream.writeShort(length5);
                            c15d.A03.write(bArrA053, 0, length5);
                            c15d.A03.write(subscribeTopic.A00);
                        }
                        c15d.A03.flush();
                        iBQ7 = iA02 + size;
                        String strName22222 = enumC262814n.name();
                        if (z) {
                        }
                        AnonymousClass145 anonymousClass14522222 = c15d.A01;
                        anonymousClass14522222.A01(iBQ7);
                        anonymousClass14522222.A02(strName22222, iBQ7);
                        break;
                    case SUBACK:
                        if (!(c261814c instanceof C263814x)) {
                            throw A01(c261814c);
                        }
                        C263814x c263814x = (C263814x) c261814c;
                        C263914y c263914y = (C263914y) c263814x.A01;
                        size = c263914y.A00.size() + 2;
                        iA02 = AnonymousClass159.A02(A00(c263814x.A00, c15d, c15d.A03), size) + 1;
                        c15d.A03.writeShort(((C262714m) c263814x.A02).A00);
                        Iterator it2 = c263914y.A00.iterator();
                        while (it2.hasNext()) {
                            c15d.A03.writeByte(AnonymousClass001.A02(it2.next()));
                        }
                        c15d.A03.flush();
                        iBQ7 = iA02 + size;
                        String strName222222 = enumC262814n.name();
                        if (z) {
                        }
                        AnonymousClass145 anonymousClass145222222 = c15d.A01;
                        anonymousClass145222222.A01(iBQ7);
                        anonymousClass145222222.A02(strName222222, iBQ7);
                        break;
                    case UNSUBSCRIBE:
                        if (!(c261814c instanceof AnonymousClass152)) {
                            throw A01(c261814c);
                        }
                        AnonymousClass152 anonymousClass152 = (AnonymousClass152) c261814c;
                        C262614k c262614k5 = anonymousClass152.A00;
                        C262714m c262714m3 = (C262714m) anonymousClass152.A02;
                        List list2 = ((AnonymousClass153) anonymousClass152.A01).A00;
                        Iterator it3 = list2.iterator();
                        int length6 = 0;
                        while (it3.hasNext()) {
                            length6 += A05(AnonymousClass001.A0h(it3)).length + 2;
                        }
                        size = length6 + 2;
                        iA02 = AnonymousClass159.A02(A00(c262614k5, c15d, c15d.A03), size) + 1;
                        c15d.A03.writeShort(c262714m3.A00);
                        Iterator it4 = list2.iterator();
                        while (it4.hasNext()) {
                            byte[] bArrA054 = A05(AnonymousClass001.A0h(it4));
                            DataOutputStream dataOutputStream2 = c15d.A03;
                            int length7 = bArrA054.length;
                            dataOutputStream2.writeShort(length7);
                            c15d.A03.write(bArrA054, 0, length7);
                        }
                        c15d.A03.flush();
                        iBQ7 = iA02 + size;
                        String strName2222222 = enumC262814n.name();
                        if (z) {
                        }
                        AnonymousClass145 anonymousClass1452222222 = c15d.A01;
                        anonymousClass1452222222.A01(iBQ7);
                        anonymousClass1452222222.A02(strName2222222, iBQ7);
                        break;
                    case UNSUBACK:
                        if (!(c261814c instanceof AnonymousClass151)) {
                            throw A01(c261814c);
                        }
                        AnonymousClass151 anonymousClass151 = (AnonymousClass151) c261814c;
                        A00(anonymousClass151.A00, c15d, c15d.A03).writeByte(2);
                        c15d.A03.writeShort(((C262714m) anonymousClass151.A02).A00);
                        c15d.A03.flush();
                        iBQ7 = 4;
                        String strName22222222 = enumC262814n.name();
                        if (z) {
                        }
                        AnonymousClass145 anonymousClass14522222222 = c15d.A01;
                        anonymousClass14522222222.A01(iBQ7);
                        anonymousClass14522222222.A02(strName22222222, iBQ7);
                        break;
                    case PINGREQ:
                        A00(c262614k, c15d, c15d.A03).writeByte(0);
                        c15d.A03.flush();
                        iBQ7 = 0;
                        String strName222222222 = enumC262814n.name();
                        if (z) {
                        }
                        AnonymousClass145 anonymousClass145222222222 = c15d.A01;
                        anonymousClass145222222222.A01(iBQ7);
                        anonymousClass145222222222.A02(strName222222222, iBQ7);
                        break;
                    case PINGRESP:
                        A00(c262614k, c15d, c15d.A03).writeByte(0);
                        c15d.A03.flush();
                        iBQ7 = 0;
                        String strName2222222222 = enumC262814n.name();
                        if (z) {
                        }
                        AnonymousClass145 anonymousClass1452222222222 = c15d.A01;
                        anonymousClass1452222222222.A01(iBQ7);
                        anonymousClass1452222222222.A02(strName2222222222, iBQ7);
                        break;
                }
            }
            c261513z.A0J.A06(c262614k.A02.name(), strA01);
        } catch (IOException e) {
            c261513z.A0J.A06(AbstractC10760Rg.A0Z(c261814c.A00.A02.name(), "-failed"), strA01);
            throw e;
        }
    }

    public static byte[] A05(String str) {
        try {
            return str.getBytes("utf-8");
        } catch (UnsupportedEncodingException e) {
            throw AnonymousClass001.A0U(e);
        }
    }

    @Override // p000X.InterfaceC261413y
    public void AFC() throws IOException {
        Socket socket = this.A0F;
        if (socket != null) {
            try {
                socket.close();
            } catch (IOException unused) {
            }
        }
        synchronized (this) {
            this.A0F = null;
            this.A0C = null;
            this.A08 = null;
            this.A09 = null;
            this.A0J.A02(C0C8.DISCONNECTED);
        }
        this.A0J.A00();
    }

    @Override // p000X.InterfaceC261413y
    public String ANE(C263614v c263614v) {
        String str = ((C263714w) c263614v.A02).A01;
        String strA01 = C0C5.A01(str);
        if (strA01 != null) {
            return strA01;
        }
        this.A0J.A07("mqtt_enum_topic", String.format(null, "Failed to decode topic %s", str), null);
        return str;
    }

    @Override // p000X.InterfaceC261413y
    public byte Aet() {
        return (byte) 3;
    }

    @Override // p000X.InterfaceC261413y
    public String Agh() {
        return "DefaultMqttClientCore";
    }

    @Override // p000X.InterfaceC261413y
    public void Cww(AnonymousClass145 anonymousClass145, AnonymousClass146 anonymousClass146) {
        this.A0J = anonymousClass146;
        this.A0I = anonymousClass145;
    }

    public static DataOutputStream A00(C262614k c262614k, C15D c15d, DataOutputStream dataOutputStream) throws IOException {
        dataOutputStream.writeByte(AnonymousClass159.A01(c262614k));
        return c15d.A03;
    }

    @Override // p000X.InterfaceC261413y
    public void CzF(boolean z) {
    }
}
