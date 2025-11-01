package p000X;

import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.1WY, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1WY {
    public static final String A02 = "secondary_dns";
    public static final InetSocketAddress A03;
    public static final InetSocketAddress A04;
    public static final InetSocketAddress[] A05;
    public static final InetSocketAddress A06;
    public static final InetSocketAddress A07;
    public final int A00;
    public final List A01;

    static {
        InetSocketAddress inetSocketAddressA00 = A00(new byte[]{8, 8, 8, 8});
        A03 = inetSocketAddressA00;
        InetSocketAddress inetSocketAddressA002 = A00(new byte[]{8, 8, 4, 4});
        A04 = inetSocketAddressA002;
        InetSocketAddress inetSocketAddressA003 = A00(new byte[]{32, 1, 72, 96, 72, 96, 0, 0, 0, 0, 0, 0, 0, 0, -120, -120});
        A06 = inetSocketAddressA003;
        InetSocketAddress inetSocketAddressA004 = A00(new byte[]{32, 1, 72, 96, 72, 96, 0, 0, 0, 0, 0, 0, 0, 0, -120, 68});
        A07 = inetSocketAddressA004;
        A05 = new InetSocketAddress[]{inetSocketAddressA00, inetSocketAddressA002, inetSocketAddressA003, inetSocketAddressA004};
    }

    public C1WY(int i) {
        ArrayList arrayList = new ArrayList();
        this.A01 = arrayList;
        synchronized (arrayList) {
            arrayList.clear();
            arrayList.add(A03);
            arrayList.add(A04);
        }
        this.A00 = i;
    }

    public static InetSocketAddress A00(byte[] bArr) {
        try {
            return new InetSocketAddress(InetAddress.getByAddress(bArr), 53);
        } catch (UnknownHostException e) {
            throw AnonymousClass001.A0U(e);
        }
    }
}
