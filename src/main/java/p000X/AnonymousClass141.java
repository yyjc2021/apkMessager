package p000X;

import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.concurrent.ScheduledExecutorService;

/* renamed from: X.141, reason: invalid class name */
/* loaded from: classes.dex */
public final class AnonymousClass141 {
    public int A00;
    public int A01;
    public int A02;
    public C257612m A03;
    public InetAddress A04;
    public InetAddress A05;
    public Socket A06;
    public ScheduledExecutorService A07;

    public static void A00(AnonymousClass141 anonymousClass141, InetAddress inetAddress, Socket socket, Socket socket2) throws IOException {
        socket.setTcpNoDelay(true);
        socket.setSoTimeout(0);
        socket.setKeepAlive(false);
        socket.connect(new InetSocketAddress(inetAddress, anonymousClass141.A01), anonymousClass141.A02);
        synchronized (anonymousClass141) {
            if (anonymousClass141.A06 == null) {
                anonymousClass141.A06 = socket;
                try {
                    socket2.close();
                } catch (IOException unused) {
                }
            }
        }
    }
}
