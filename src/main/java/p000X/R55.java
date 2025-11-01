package p000X;

import android.net.Uri;
import dalvik.annotation.optimization.NeverInline;
import java.io.InputStream;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes10.dex */
public final class R55 implements InterfaceC55932Rsi {
    public String A00 = "";
    public final QPN A01;
    public final C53711QYs A02;
    public final /* synthetic */ C53711QYs A03;

    public R55(QPN qpn, C53711QYs c53711QYs, C53711QYs c53711QYs2) {
        this.A03 = c53711QYs;
        this.A02 = c53711QYs2;
        this.A01 = qpn;
    }

    @NeverInline
    public static final void A00(R55 r55) {
        C53711QYs c53711QYs = r55.A03;
        Map map = c53711QYs.A05;
        QPN qpn = r55.A01;
        Object obj = map.get(qpn);
        map.remove(qpn);
        if (obj != null) {
            c53711QYs.A06.remove(obj);
        }
    }

    @Override // p000X.InterfaceC55932Rsi
    public void C4p(BT8 bt8, Throwable th, int i) {
        th.getMessage();
        QPN qpn = this.A01;
        String message = th.getMessage();
        if (message == null) {
            message = "Unknown error";
        }
        Iterator<E> it = C66P.A00.iterator();
        while (it.hasNext() && ((C66P) it.next()).value != i) {
        }
        qpn.A00(message);
        A00(this);
    }

    @Override // p000X.InterfaceC55932Rsi
    public void CQ6(InputStream inputStream, int i, boolean z) {
        inputStream.hashCode();
        C53711QYs c53711QYs = this.A03;
        String strA0v = AbstractC44810L6p.A0v(AbstractC267816n.A01(inputStream));
        inputStream.hashCode();
        Map map = c53711QYs.A05;
        QPN qpn = this.A01;
        String strA0c = AnonymousClass001.A0c(qpn, map);
        if (strA0c == null) {
            strA0c = "";
        }
        Uri uri = Uri.parse(strA0v);
        C24750yX.A0C(uri);
        qpn.A01(strA0c, uri);
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x00b5 A[Catch: all -> 0x00ba, TRY_ENTER, TRY_LEAVE, TryCatch #0 {, blocks: (B:104:0x00b5, B:101:0x00b0, B:85:0x0079), top: B:110:0x0079 }] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x00ad  */
    @Override // p000X.InterfaceC55932Rsi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CXJ(String str, byte[] bArr, long j, long j2, long j3, boolean z) {
        int iA01;
        int i;
        int i2;
        Object obj;
        String strA12;
        C53711QYs c53711QYs = this.A02;
        QPN qpn = this.A01;
        if (C53711QYs.A01(qpn, c53711QYs)) {
            strA12 = "Download cancelled in onStreamDataAvailable()";
        } else {
            String str2 = this.A00;
            if (str.equals(str2)) {
                QLC qlc = qpn.A01;
                AtomicInteger atomicInteger = qlc.A0E;
                int length = bArr.length;
                atomicInteger.set(((int) j) + length);
                qpn.hashCode();
                if (j2 == 0) {
                    qlc.A0A.set(true);
                }
                if (z) {
                    qlc.A0B.set(false);
                }
                C53561QOc c53561QOc = qlc.A05;
                long j4 = qlc.A04;
                int i3 = length;
                boolean z2 = c53561QOc.A05;
                if (!z2) {
                    C53561QOc.A00(c53561QOc, length);
                    if ((c53561QOc.A07 - 1) - c53561QOc.A01() >= length) {
                        i = c53561QOc.A07 - c53561QOc.A08;
                        if (length > i) {
                            i3 = i;
                        }
                        System.arraycopy(bArr, 0, c53561QOc.A09, c53561QOc.A08, i3);
                        i2 = length - i3;
                        if (i2 > 0) {
                            System.arraycopy(bArr, i3, c53561QOc.A09, 0, i2);
                        }
                        c53561QOc.A08 = (c53561QOc.A08 + length) % c53561QOc.A07;
                        if (z2) {
                            Object obj2 = c53561QOc.A03;
                            synchronized (obj2) {
                                obj2.notifyAll();
                            }
                        }
                    }
                    qpn.hashCode();
                    qlc.A0C.set(false);
                    obj = qlc.A08;
                    synchronized (obj) {
                        obj.notifyAll();
                    }
                    return;
                }
                C53561QOc.A00(c53561QOc, length);
                while ((c53561QOc.A07 - 1) - c53561QOc.A01() < length) {
                    Object obj3 = c53561QOc.A04;
                    synchronized (obj3) {
                        try {
                            obj3.wait(j4);
                            iA01 = (c53561QOc.A07 - 1) - c53561QOc.A01();
                        } catch (InterruptedException unused) {
                        }
                    }
                    if (iA01 < length) {
                        break;
                    }
                }
                i = c53561QOc.A07 - c53561QOc.A08;
                if (length > i) {
                }
                System.arraycopy(bArr, 0, c53561QOc.A09, c53561QOc.A08, i3);
                i2 = length - i3;
                if (i2 > 0) {
                }
                c53561QOc.A08 = (c53561QOc.A08 + length) % c53561QOc.A07;
                if (z2) {
                }
                qpn.hashCode();
                qlc.A0C.set(false);
                obj = qlc.A08;
                synchronized (obj) {
                }
            }
            strA12 = AbstractC10760Rg.A12("Download identifier mismatch - ", str, " vs ", str2, " (this)");
        }
        qpn.A00(strA12);
    }

    @Override // p000X.InterfaceC55932Rsi
    public void CXK(String str, Uri uri) {
        A00(this);
    }

    @Override // p000X.InterfaceC55932Rsi
    public void CXL(String str, String str2) {
        BTL btl;
        if (str != null) {
            C53711QYs c53711QYs = this.A03;
            Object obj = c53711QYs.A05.get(this.A01);
            if (obj != null && (btl = (BTL) c53711QYs.A06.get(obj)) != null) {
                btl.A00 = str;
            }
        }
        this.A00 = str2;
        QPN qpn = this.A01;
        qpn.hashCode();
        qpn.A01.A0B.set(true);
        if (C53711QYs.A01(qpn, this.A02)) {
            qpn.A00("Download cancelled in onStreamDownloadToken()");
        }
    }
}
