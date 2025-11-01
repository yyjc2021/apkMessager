package p000X;

import android.os.SystemClock;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketTimeoutException;
import java.util.Arrays;

/* loaded from: classes10.dex */
public final class R0E implements InterfaceC163397kO {
    @Override // p000X.InterfaceC163397kO
    public void AEA() {
    }

    @Override // p000X.InterfaceC163397kO
    public void Bds() throws IOException {
        synchronized (AbstractC53844QhB.A02) {
            Object obj = AbstractC53844QhB.A03;
            synchronized (obj) {
                try {
                    if (!AbstractC53844QhB.A01) {
                        DatagramSocket datagramSocket = new DatagramSocket();
                        try {
                            synchronized (obj) {
                                try {
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                            datagramSocket.setSoTimeout(SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE);
                            synchronized (obj) {
                                try {
                                } catch (Throwable th2) {
                                    throw th2;
                                }
                            }
                            InetAddress[] allByName = InetAddress.getAllByName("time.android.com");
                            int length = allByName.length;
                            SocketTimeoutException socketTimeoutException = null;
                            int i = 0;
                            int i2 = 0;
                            while (i < length) {
                                byte[] bArr = new byte[48];
                                DatagramPacket datagramPacket = new DatagramPacket(bArr, 48, allByName[i], 123);
                                bArr[0] = 27;
                                long jCurrentTimeMillis = System.currentTimeMillis();
                                long jElapsedRealtime = SystemClock.elapsedRealtime();
                                if (jCurrentTimeMillis == 0) {
                                    Arrays.fill(bArr, 40, 48, (byte) 0);
                                } else {
                                    long j = jCurrentTimeMillis / 1000;
                                    long j2 = jCurrentTimeMillis - (j * 1000);
                                    long j3 = j + 2208988800L;
                                    bArr[40] = (byte) (j3 >> 24);
                                    bArr[41] = (byte) (j3 >> 16);
                                    bArr[42] = (byte) (j3 >> 8);
                                    bArr[43] = (byte) (j3 >> 0);
                                    long j4 = (j2 * 4294967296L) / 1000;
                                    bArr[44] = (byte) (j4 >> 24);
                                    bArr[45] = (byte) (j4 >> 16);
                                    bArr[46] = (byte) (j4 >> 8);
                                    bArr[47] = (byte) (Math.random() * 255.0d);
                                }
                                datagramSocket.send(datagramPacket);
                                try {
                                    datagramSocket.receive(new DatagramPacket(bArr, 48));
                                    long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                                    long j5 = jCurrentTimeMillis + (jElapsedRealtime2 - jElapsedRealtime);
                                    byte b = bArr[0];
                                    byte b2 = (byte) ((b >> 6) & 3);
                                    byte b3 = (byte) (b & 7);
                                    int i3 = bArr[1] & 255;
                                    long jA00 = AbstractC53844QhB.A00(bArr, 24);
                                    long jA002 = AbstractC53844QhB.A00(bArr, 32);
                                    long jA003 = AbstractC53844QhB.A00(bArr, 40);
                                    if (b2 == 3) {
                                        throw AnonymousClass001.A0H("SNTP: Unsynchronized server");
                                    }
                                    if (b3 != 4 && b3 != 5) {
                                        throw AbstractC50864Ofz.A0m("SNTP: Untrusted mode: ", b3);
                                    }
                                    if (i3 == 0 || i3 > 15) {
                                        throw AbstractC50864Ofz.A0m("SNTP: Untrusted stratum: ", i3);
                                    }
                                    if (jA003 == 0) {
                                        throw AnonymousClass001.A0H("SNTP: Zero transmitTime");
                                    }
                                    long j6 = (j5 + (((jA002 - jA00) + (jA003 - j5)) / 2)) - jElapsedRealtime2;
                                    datagramSocket.close();
                                    synchronized (obj) {
                                        try {
                                            SystemClock.elapsedRealtime();
                                            AbstractC53844QhB.A00 = j6;
                                            AbstractC53844QhB.A01 = true;
                                        } finally {
                                        }
                                    }
                                } catch (SocketTimeoutException e) {
                                    if (socketTimeoutException == null) {
                                        socketTimeoutException = e;
                                    } else {
                                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(socketTimeoutException, e);
                                    }
                                    int i4 = i2 + 1;
                                    if (i2 >= 10) {
                                        break;
                                    }
                                    i++;
                                    i2 = i4;
                                }
                            }
                            AbstractC116205dI.A01(socketTimeoutException);
                        } catch (Throwable th3) {
                            try {
                                datagramSocket.close();
                                throw th3;
                            } catch (Throwable th4) {
                                Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th3, th4);
                                throw th3;
                            }
                        }
                    }
                } finally {
                }
            }
        }
    }
}
