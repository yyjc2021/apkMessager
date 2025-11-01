package p000X;

import java.io.IOException;
import java.net.ConnectException;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.Socket;
import java.security.cert.X509Certificate;
import java.util.List;

/* renamed from: X.Rie */
/* loaded from: classes10.dex */
public final class C55484Rie extends PlS {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public long A04;
    public Socket A05;
    public Socket A06;
    public List A07;
    public C53597QQu A08;
    public PhG A09;
    public C52861Puh A0A;
    public QOO A0B;
    public RJX A0C;
    public InterfaceC56220RyO A0D;
    public InterfaceC56221RyP A0E;
    public boolean A0F;

    public static void A00(C55484Rie c55484Rie, int i, int i2) {
        C52861Puh c52861Puh = c55484Rie.A0A;
        Proxy proxy = c52861Puh.A01;
        Socket socketCreateSocket = (proxy.type() == Proxy.Type.DIRECT || proxy.type() == Proxy.Type.HTTP) ? c52861Puh.A02.A03.createSocket() : new Socket(proxy);
        c55484Rie.A05 = socketCreateSocket;
        socketCreateSocket.setSoTimeout(i2);
        try {
            C53944QjW c53944QjW = C53944QjW.A01;
            Socket socket = c55484Rie.A05;
            InetSocketAddress inetSocketAddress = c52861Puh.A00;
            if (c53944QjW instanceof C55489Rij) {
                try {
                    socket.connect(inetSocketAddress, i);
                } catch (AssertionError e) {
                    if (!AbstractC54088QoN.A0A(e)) {
                        throw e;
                    }
                    throw new IOException(e);
                } catch (ClassCastException e2) {
                    throw e2;
                }
            } else {
                socket.connect(inetSocketAddress, i);
            }
            try {
                c55484Rie.A0E = new C5MW(C5MS.A01(c55484Rie.A05));
                c55484Rie.A0D = new C55121Rac(C5MS.A00(c55484Rie.A05));
            } catch (NullPointerException e3) {
                if ("throw with null exception".equals(e3.getMessage())) {
                    throw new IOException(e3);
                }
            }
        } catch (ConnectException e4) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Failed to connect to ");
            ConnectException connectException = new ConnectException(AnonymousClass001.A0b(c52861Puh.A00, sbA0k));
            connectException.initCause(e4);
            throw connectException;
        }
    }

    public void A01() {
        synchronized (this.A0B) {
            this.A0F = true;
        }
    }

    public boolean A02(C54056QnG c54056QnG) {
        C53597QQu c53597QQu;
        int i = c54056QnG.A00;
        C54056QnG c54056QnG2 = this.A0A.A02.A09;
        if (i == c54056QnG2.A00) {
            String str = c54056QnG.A02;
            if (str.equals(c54056QnG2.A02) || ((c53597QQu = this.A08) != null && C55040RYd.A00.A01(str, (X509Certificate) c53597QQu.A01.get(0)))) {
                return true;
            }
        }
        return false;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Connection{");
        C52861Puh c52861Puh = this.A0A;
        C54056QnG c54056QnG = c52861Puh.A02.A09;
        sbA0k.append(c54056QnG.A02);
        sbA0k.append(":");
        sbA0k.append(c54056QnG.A00);
        sbA0k.append(", proxy=");
        sbA0k.append(c52861Puh.A01);
        sbA0k.append(" hostAddress=");
        sbA0k.append(c52861Puh.A00);
        sbA0k.append(" cipherSuite=");
        C53597QQu c53597QQu = this.A08;
        sbA0k.append(c53597QQu != null ? c53597QQu.A02 : "none");
        sbA0k.append(" protocol=");
        sbA0k.append(this.A09);
        return AnonymousClass001.A0f(sbA0k);
    }
}
