package p000X;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.io.UnsupportedEncodingException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketAddress;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.1WX, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1WX {
    public Integer A00 = C0RG.A00;
    public final long A01;
    public final boolean A02;
    public final long A03;
    public final C1WY A04;
    public final boolean A05;

    public C1WX(long j, long j2, long j3, boolean z, boolean z2) {
        this.A02 = z;
        this.A05 = z2;
        this.A04 = new C1WY((int) j);
        this.A01 = j2;
        this.A03 = j3;
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x02de  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x030e  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0311 A[Catch: UnknownHostException -> 0x042e, TryCatch #4 {UnknownHostException -> 0x042e, blocks: (B:4:0x0010, B:5:0x0016, B:10:0x0037, B:11:0x0038, B:13:0x0050, B:14:0x0052, B:15:0x0058, B:17:0x005d, B:18:0x0063, B:158:0x040d, B:157:0x0408, B:19:0x006b, B:20:0x0090, B:22:0x00d8, B:25:0x00e4, B:27:0x00ef, B:34:0x0127, B:35:0x012d, B:28:0x00f8, B:30:0x00fc, B:31:0x010a, B:32:0x0121, B:37:0x0130, B:38:0x0134, B:39:0x013d, B:40:0x013f, B:43:0x0145, B:44:0x014a, B:46:0x0150, B:51:0x0172, B:163:0x0414, B:162:0x0411, B:55:0x0185, B:63:0x0193, B:65:0x01a0, B:67:0x01bb, B:69:0x01c7, B:70:0x01cf, B:71:0x01d7, B:73:0x01dd, B:75:0x01eb, B:77:0x0229, B:78:0x024e, B:79:0x0254, B:85:0x0264, B:87:0x0273, B:90:0x0288, B:91:0x0293, B:93:0x0297, B:95:0x02a0, B:96:0x02ab, B:98:0x02b1, B:99:0x02ba, B:101:0x02c4, B:104:0x02cb, B:112:0x02e1, B:130:0x0341, B:114:0x0302, B:122:0x0311, B:123:0x0320, B:126:0x0325, B:127:0x0328, B:128:0x0330, B:129:0x0338, B:107:0x02d5, B:131:0x0345, B:132:0x034d, B:134:0x0353, B:136:0x0365, B:138:0x036b, B:140:0x0371, B:141:0x0378, B:142:0x038e, B:143:0x039d, B:145:0x03a3, B:146:0x03af, B:148:0x03b7, B:149:0x03bb, B:150:0x03c4, B:151:0x03cb, B:152:0x03d7, B:153:0x03e3, B:154:0x03ef, B:155:0x03fb, B:165:0x0416, B:167:0x0420, B:168:0x0425, B:171:0x042d, B:170:0x042c, B:6:0x0017, B:7:0x001b, B:9:0x0023), top: B:191:0x0010, inners: #2, #3, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0338 A[Catch: UnknownHostException -> 0x042e, TryCatch #4 {UnknownHostException -> 0x042e, blocks: (B:4:0x0010, B:5:0x0016, B:10:0x0037, B:11:0x0038, B:13:0x0050, B:14:0x0052, B:15:0x0058, B:17:0x005d, B:18:0x0063, B:158:0x040d, B:157:0x0408, B:19:0x006b, B:20:0x0090, B:22:0x00d8, B:25:0x00e4, B:27:0x00ef, B:34:0x0127, B:35:0x012d, B:28:0x00f8, B:30:0x00fc, B:31:0x010a, B:32:0x0121, B:37:0x0130, B:38:0x0134, B:39:0x013d, B:40:0x013f, B:43:0x0145, B:44:0x014a, B:46:0x0150, B:51:0x0172, B:163:0x0414, B:162:0x0411, B:55:0x0185, B:63:0x0193, B:65:0x01a0, B:67:0x01bb, B:69:0x01c7, B:70:0x01cf, B:71:0x01d7, B:73:0x01dd, B:75:0x01eb, B:77:0x0229, B:78:0x024e, B:79:0x0254, B:85:0x0264, B:87:0x0273, B:90:0x0288, B:91:0x0293, B:93:0x0297, B:95:0x02a0, B:96:0x02ab, B:98:0x02b1, B:99:0x02ba, B:101:0x02c4, B:104:0x02cb, B:112:0x02e1, B:130:0x0341, B:114:0x0302, B:122:0x0311, B:123:0x0320, B:126:0x0325, B:127:0x0328, B:128:0x0330, B:129:0x0338, B:107:0x02d5, B:131:0x0345, B:132:0x034d, B:134:0x0353, B:136:0x0365, B:138:0x036b, B:140:0x0371, B:141:0x0378, B:142:0x038e, B:143:0x039d, B:145:0x03a3, B:146:0x03af, B:148:0x03b7, B:149:0x03bb, B:150:0x03c4, B:151:0x03cb, B:152:0x03d7, B:153:0x03e3, B:154:0x03ef, B:155:0x03fb, B:165:0x0416, B:167:0x0420, B:168:0x0425, B:171:0x042d, B:170:0x042c, B:6:0x0017, B:7:0x001b, B:9:0x0023), top: B:191:0x0010, inners: #2, #3, #7 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final ArrayList A00(String str, String str2) throws Throwable {
        byte[] byteArray;
        ArrayList arrayListA0v;
        boolean z;
        boolean z2;
        short s;
        short s2;
        short length;
        short s3;
        Integer num = C0RG.A0N;
        this.A00 = num;
        long j = 0;
        while (true) {
            try {
                List list = AbstractC54442bk.A00().A03;
                synchronized (list) {
                    try {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            AbstractC63262tc abstractC63262tc = ((C1W7) it.next()).A00;
                            AbstractC63262tc.A02(abstractC63262tc, new C22939AuB(abstractC63262tc, str2, str, 3));
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                C1WY c1wy = this.A04;
                String[] strArrSplit = str.split("\\.");
                short andIncrement = (short) C3FO.A00.getAndIncrement();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                int i = 0;
                for (String str3 : strArrSplit) {
                    try {
                        int length2 = str3.getBytes("UTF-8").length;
                        if (length2 > 63) {
                            throw AnonymousClass001.A0P("token may not be longer than 63 bytes");
                        }
                        i += length2 + 1;
                    } catch (UnsupportedEncodingException e) {
                        throw new Error(e);
                    }
                }
                C3JR c3jr = new C3JR();
                c3jr.A02 = strArrSplit;
                c3jr.A01 = (short) 0;
                c3jr.A00 = i + 1;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C3BP c3bp = new C3BP();
                c3bp.A00 = c3jr;
                c3bp.A02 = (short) 1;
                c3bp.A01 = (short) 1;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C3BP[] c3bpArr = {c3bp};
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    byte[] bArr = new byte[12];
                    bArr[0] = (byte) ((65280 & andIncrement) >>> 8);
                    bArr[1] = (byte) (andIncrement & 255);
                    bArr[2] = 0;
                    bArr[2] = 0;
                    bArr[2] = 0;
                    bArr[2] = 0;
                    bArr[2] = 0;
                    bArr[2] = 1;
                    bArr[3] = 0;
                    bArr[3] = 0;
                    bArr[3] = 0;
                    bArr[4] = 0;
                    bArr[5] = 1;
                    bArr[6] = 0;
                    bArr[7] = 0;
                    bArr[8] = 0;
                    bArr[9] = 0;
                    bArr[10] = 0;
                    bArr[11] = 0;
                    byteArrayOutputStream.write(bArr);
                    for (char c = 0; c < 1; c = 1) {
                        C3BP c3bp2 = c3bpArr[c];
                        C3JR c3jr2 = c3bp2.A00;
                        for (String str4 : c3jr2.A02) {
                            byte[] bytes = str4.getBytes("UTF-8");
                            int length3 = bytes.length;
                            if (length3 > 63) {
                                throw AnonymousClass001.A0P("token may not be longer than 63 bytes");
                            }
                            byteArrayOutputStream.write(length3);
                            byteArrayOutputStream.write(bytes);
                        }
                        short s4 = c3jr2.A01;
                        if (s4 != 0) {
                            byteArrayOutputStream.write(((s4 >>> 8) & 63) | 192);
                            byteArrayOutputStream.write(s4 & 255);
                        } else {
                            byteArrayOutputStream.write(0);
                        }
                        short s5 = c3bp2.A02;
                        byteArrayOutputStream.write(0);
                        byteArrayOutputStream.write((byte) (s5 & 255));
                        short s6 = c3bp2.A01;
                        byteArrayOutputStream.write(0);
                        byteArrayOutputStream.write((byte) (s6 & 255));
                    }
                    byteArray = byteArrayOutputStream.toByteArray();
                } catch (IOException unused) {
                    byteArray = null;
                }
                byte[] bArr2 = new byte[512];
                DatagramPacket datagramPacket = new DatagramPacket(bArr2, 512);
                try {
                    List list2 = c1wy.A01;
                    synchronized (list2) {
                        try {
                            arrayListA0v = AnonymousClass001.A0v(list2);
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    Iterator it2 = arrayListA0v.iterator();
                    boolean z3 = false;
                    while (it2.hasNext()) {
                        SocketAddress socketAddress = (SocketAddress) it2.next();
                        if (z3) {
                            break;
                        }
                        DatagramSocket datagramSocket = null;
                        try {
                            int i2 = c1wy.A00;
                            DatagramSocket datagramSocket2 = new DatagramSocket();
                            try {
                                datagramSocket2.connect(socketAddress);
                                datagramSocket2.setSoTimeout(i2);
                                datagramSocket2.send(new DatagramPacket(byteArray, byteArray.length));
                                datagramSocket2.receive(datagramPacket);
                                datagramSocket2.close();
                                z3 = true;
                            } catch (InterruptedIOException unused2) {
                                datagramSocket = datagramSocket2;
                                C18960nH.A0O(C1WY.A02, "Timeout while querying %s for %s", socketAddress, str);
                                if (datagramSocket != null) {
                                    datagramSocket.close();
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                datagramSocket = datagramSocket2;
                                if (datagramSocket != null) {
                                    datagramSocket.close();
                                    throw th;
                                }
                            }
                        } catch (InterruptedIOException unused3) {
                        }
                    }
                    if (!z3) {
                        throw new UnknownHostException(AbstractC10760Rg.A0Z("Failed to resolve ", str));
                    }
                    short sA01 = A01(bArr2, 0);
                    boolean zA1N = AnonymousClass001.A1N(bArr2[2] & 2);
                    byte b = (byte) (bArr2[3] & 15);
                    short sA012 = A01(bArr2, 4);
                    int iA01 = A01(bArr2, 6);
                    short s7 = b;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    int i3 = 12;
                    for (int i4 = 0; i4 < sA012; i4++) {
                        int i5 = C3JR.A00(bArr2, i3).A00;
                        if (512 < i3 + i5 + 4) {
                            throw AnonymousClass001.A0L("insufficient data");
                        }
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        i3 += i5 + 4;
                    }
                    C3Ci[] c3CiArr = new C3Ci[iA01];
                    for (int i6 = 0; i6 < iA01; i6++) {
                        C3JR c3jrA00 = C3JR.A00(bArr2, i3);
                        int i7 = c3jrA00.A00;
                        int i8 = i3 + i7;
                        int i9 = i8 + 10;
                        if (512 < i9) {
                            throw AnonymousClass001.A0L("Insufficient data");
                        }
                        short sA013 = A01(bArr2, i8);
                        short sA014 = A01(bArr2, i8 + 2);
                        int i10 = i8 + 4;
                        int i11 = ((bArr2[i10] << 24) & (-16777216)) | ((bArr2[i10 + 1] << 16) & 16711680) | ((bArr2[i10 + 2] << 8) & 65280) | (bArr2[i10 + 3] & 255);
                        int iA012 = A01(bArr2, i8 + 8);
                        if (512 < i9 + iA012) {
                            throw AnonymousClass001.A0L("Insufficient data");
                        }
                        byte[] bArr3 = new byte[iA012];
                        System.arraycopy(bArr2, i9, bArr3, 0, iA012);
                        int i12 = i7 + 10 + iA012;
                        C3Ci c3Ci = new C3Ci();
                        c3Ci.A02 = c3jrA00;
                        c3Ci.A04 = sA013;
                        c3Ci.A03 = sA014;
                        c3Ci.A01 = i11;
                        c3Ci.A05 = bArr3;
                        c3Ci.A00 = i12;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c3CiArr[i6] = c3Ci;
                        i3 += i12;
                    }
                    if (sA01 != andIncrement) {
                        throw new UnknownHostException(AbstractC10760Rg.A0Z("Received DNS response with unexpected id while trying to resolve ", str));
                    }
                    if (zA1N) {
                        throw new UnknownHostException(AbstractC10760Rg.A0Z("Received truncated DNS response while trying to resolve ", str));
                    }
                    if (s7 != 0) {
                        throw new UnknownHostException(AbstractC10760Rg.A0Z("Error code was set in response while trying to resolve ", str));
                    }
                    if (iA01 == 0) {
                        throw new UnknownHostException(AbstractC10760Rg.A0Z("No answers received in response while trying to resolve ", str));
                    }
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    HashMap mapA0w = AnonymousClass001.A0w();
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    for (int i13 = 0; i13 < iA01; i13++) {
                        C3Ci c3Ci2 = c3CiArr[i13];
                        C3JR c3jr3 = c3Ci2.A02;
                        StringBuilder sbA0k = AnonymousClass001.A0k();
                        for (String str5 : c3jr3.A02) {
                            sbA0k.append(str5);
                            sbA0k.append('.');
                        }
                        short s8 = c3jr3.A01;
                        if (s8 != 0) {
                            for (String str6 : C3JR.A00(bArr2, s8).A02) {
                                sbA0k.append(str6);
                                sbA0k.append('.');
                            }
                        }
                        if (sbA0k.length() > 0) {
                            sbA0k.setLength(sbA0k.length() - 1);
                        }
                        String string = sbA0k.toString();
                        String str7 = C1WY.A02;
                        short s9 = c3Ci2.A03;
                        if (s9 != 1 || (s2 = c3Ci2.A04) == 5) {
                            z = false;
                        } else {
                            if (s2 == 1) {
                                length = (short) c3Ci2.A05.length;
                                s3 = 4;
                            } else {
                                if (s2 == 28) {
                                    length = (short) c3Ci2.A05.length;
                                    s3 = 16;
                                }
                                z = false;
                            }
                            z = true;
                            if (length != s3) {
                            }
                        }
                        if (z) {
                            InetAddress byAddress = InetAddress.getByAddress(string, c3Ci2.A05);
                            long j2 = (c3Ci2.A01 * 1000) + jCurrentTimeMillis;
                            C3Ca c3Ca = new C3Ca();
                            c3Ca.A01 = byAddress;
                            c3Ca.A00 = j2;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0t.add(c3Ca);
                        } else if (s9 != 1 || (s = c3Ci2.A04) == 1 || s == 28) {
                            z2 = false;
                            if (z2) {
                                C18960nH.A0O(str7, "Unexpected DNS record skipped: %s", c3Ci2);
                            } else {
                                String[] strArr = C3JR.A00(c3Ci2.A05, 0).A02;
                                StringBuilder sbA0k2 = AnonymousClass001.A0k();
                                for (int i14 = 0; i14 < strArr.length; i14++) {
                                    if (i14 > 0) {
                                        sbA0k2.append(".");
                                    }
                                    sbA0k2.append(strArr[i14]);
                                }
                                mapA0w.put(sbA0k2.toString(), string);
                            }
                        } else {
                            z2 = true;
                            if (s != 5) {
                            }
                            if (z2) {
                            }
                        }
                    }
                    ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                    Iterator it3 = arrayListA0t.iterator();
                    while (it3.hasNext()) {
                        C3Ca c3Ca2 = (C3Ca) it3.next();
                        InetAddress inetAddress = c3Ca2.A01;
                        String hostName = inetAddress.getHostName();
                        if (!str.equals(hostName)) {
                            while (hostName != null) {
                                if (str.equals(hostName)) {
                                    InetAddress byAddress2 = InetAddress.getByAddress(hostName, inetAddress.getAddress());
                                    long j3 = c3Ca2.A00;
                                    c3Ca2 = new C3Ca();
                                    c3Ca2.A01 = byAddress2;
                                    c3Ca2.A00 = j3;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                } else {
                                    hostName = (String) mapA0w.get(hostName);
                                }
                            }
                        }
                        arrayListA0t2.add(c3Ca2);
                    }
                    arrayListA0t2.size();
                    ArrayList arrayListA0u = AnonymousClass001.A0u(arrayListA0t2.size());
                    Iterator it4 = arrayListA0t2.iterator();
                    while (it4.hasNext()) {
                        arrayListA0u.add(((C3Ca) it4.next()).A01);
                    }
                    AbstractC54442bk.A00().A01(j == 0 ? AbstractC54822cP.A00(num) : AbstractC54822cP.A00(C0RG.A0Y), null, arrayListA0u, this.A02);
                    return arrayListA0u;
                } catch (IOException e2) {
                    String strA0Z = AbstractC10760Rg.A0Z("I/O Exception while trying to resolve ", str);
                    if (!(e2 instanceof SocketException)) {
                        C18960nH.A0R(C1WY.A02, e2, strA0Z);
                    }
                    throw new UnknownHostException(strA0Z);
                }
            } catch (UnknownHostException e3) {
                AbstractC54442bk.A00().A01(j == 0 ? AbstractC54822cP.A00(num) : AbstractC54822cP.A00(C0RG.A0Y), e3.toString(), null, this.A02);
                if (j >= this.A03) {
                    throw e3;
                }
                this.A00 = C0RG.A0Y;
                if (j == 5) {
                    throw new UnknownHostException();
                }
                j++;
            }
        }
    }

    public static short A01(byte[] bArr, int i) {
        return (short) (((bArr[i] << 8) & 65280) | (bArr[i + 1] & 255));
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x00a5, code lost:
    
        if (r13.A05 != false) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00a7, code lost:
    
        return r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00a8, code lost:
    
        r1 = new java.util.ArrayList(r4);
        p000X.C0VB.A02(r1, new p000X.C55962ej());
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00b5, code lost:
    
        return r1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public List A02(String str, String str2) throws Throwable {
        ArrayList arrayListA00;
        try {
            Integer num = C0RG.A01;
            this.A00 = num;
            long j = 0;
            while (true) {
                try {
                    List list = AbstractC54442bk.A00().A03;
                    synchronized (list) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            AbstractC63262tc abstractC63262tc = ((C1W7) it.next()).A00;
                            AbstractC63262tc.A02(abstractC63262tc, new C63832ur(abstractC63262tc, str, str2));
                        }
                    }
                    InetAddress[] allByName = InetAddress.getAllByName(str);
                    arrayListA00 = new ArrayList();
                    if (allByName != null) {
                        for (InetAddress inetAddress : allByName) {
                            if (inetAddress != null) {
                                arrayListA00.add(inetAddress);
                            }
                        }
                    }
                    AbstractC54442bk.A00().A00(j == 0 ? AbstractC54822cP.A00(num) : AbstractC54822cP.A00(C0RG.A0C), null, arrayListA00, this.A02);
                } catch (UnknownHostException e) {
                    AbstractC54442bk.A00().A00(j == 0 ? AbstractC54822cP.A00(num) : AbstractC54822cP.A00(C0RG.A0C), e.toString(), null, this.A02);
                    if (j >= this.A01) {
                        throw e;
                    }
                    this.A00 = C0RG.A0C;
                    if (j == 5) {
                        throw new UnknownHostException();
                    }
                    j++;
                }
            }
        } catch (UnknownHostException e2) {
            if (!this.A02) {
                this.A00 = C0RG.A00;
                throw e2;
            }
            arrayListA00 = A00(str, str2);
        }
    }
}
