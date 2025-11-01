package p000X;

import android.net.Uri;
import com.meta.wearable.warp.core.utils.proto.snappmanager.SnAppManagerProtos;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.MulticastSocket;
import java.net.SocketTimeoutException;

/* loaded from: classes10.dex */
public final class Pbl extends RH9 {
    public int A00;
    public Uri A01;
    public DatagramSocket A02;
    public InetAddress A03;
    public MulticastSocket A04;
    public boolean A05;
    public final DatagramPacket A06;
    public final byte[] A07;

    public Pbl() {
        byte[] bArr = new byte[2000];
        this.A07 = bArr;
        this.A06 = new DatagramPacket(bArr, 0, 2000);
    }

    @Override // p000X.InterfaceC56105Rw5
    public Uri BME() {
        return this.A01;
    }

    @Override // p000X.InterfaceC56105Rw5
    public long CfB(C53717QYy c53717QYy) throws IOException {
        DatagramSocket datagramSocket;
        Uri uri = c53717QYy.A05;
        this.A01 = uri;
        String host = uri.getHost();
        AbstractC116205dI.A01(host);
        int port = this.A01.getPort();
        try {
            InetAddress byName = InetAddress.getByName(host);
            this.A03 = byName;
            InetSocketAddress inetSocketAddress = new InetSocketAddress(byName, port);
            if (this.A03.isMulticastAddress()) {
                MulticastSocket multicastSocket = new MulticastSocket(inetSocketAddress);
                this.A04 = multicastSocket;
                multicastSocket.joinGroup(this.A03);
                datagramSocket = this.A04;
            } else {
                datagramSocket = new DatagramSocket(inetSocketAddress);
            }
            this.A02 = datagramSocket;
            datagramSocket.setSoTimeout(8000);
            this.A05 = true;
            super.A00 = c53717QYy;
            return -1L;
        } catch (IOException e) {
            throw new Pbq(e, SnAppManagerProtos.SNAPP_START_RESPONSE_MSGTYPE);
        } catch (SecurityException e2) {
            throw new Pbq(e2, 2006);
        }
    }

    @Override // p000X.InterfaceC56105Rw5
    public void close() throws IOException {
        this.A01 = null;
        MulticastSocket multicastSocket = this.A04;
        if (multicastSocket != null) {
            try {
                InetAddress inetAddress = this.A03;
                AbstractC116205dI.A01(inetAddress);
                multicastSocket.leaveGroup(inetAddress);
            } catch (IOException unused) {
            }
            this.A04 = null;
        }
        DatagramSocket datagramSocket = this.A02;
        if (datagramSocket != null) {
            datagramSocket.close();
            this.A02 = null;
        }
        this.A03 = null;
        this.A00 = 0;
        if (this.A05) {
            this.A05 = false;
            super.A00 = null;
        }
    }

    @Override // p000X.InterfaceC55595RlI, p000X.InterfaceC165177nU
    public int read(byte[] bArr, int i, int i2) throws IOException {
        if (i2 == 0) {
            return 0;
        }
        if (this.A00 == 0) {
            try {
                DatagramSocket datagramSocket = this.A02;
                AbstractC116205dI.A01(datagramSocket);
                DatagramPacket datagramPacket = this.A06;
                datagramSocket.receive(datagramPacket);
                this.A00 = datagramPacket.getLength();
            } catch (SocketTimeoutException e) {
                throw new Pbq(e, 2002);
            } catch (IOException e2) {
                throw new Pbq(e2, SnAppManagerProtos.SNAPP_START_RESPONSE_MSGTYPE);
            }
        }
        int length = this.A06.getLength();
        int i3 = this.A00;
        int iMin = Math.min(i3, i2);
        System.arraycopy(this.A07, length - i3, bArr, i, iMin);
        this.A00 -= iMin;
        return iMin;
    }
}
