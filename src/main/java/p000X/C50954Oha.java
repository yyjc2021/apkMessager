package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.proxygen.LigerSamplePolicy;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import java.io.File;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import redex.C$StoreFenceHelper;

/* renamed from: X.Oha, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C50954Oha implements InterfaceC56106Rw6, InterfaceC163887lD {
    public Boolean A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final int A04;
    public final int A05;
    public final C53223Q7w A06;
    public final C53711QYs A07;
    public final AtomicReference A08;

    public C50954Oha(C53223Q7w c53223Q7w, C53711QYs c53711QYs, int i, int i2, int i3, int i4, int i5) {
        C24750yX.A0G(c53711QYs, 1);
        this.A07 = c53711QYs;
        this.A06 = c53223Q7w;
        this.A03 = i;
        this.A02 = i2;
        this.A04 = i3;
        this.A05 = i4;
        this.A01 = i5;
        this.A08 = AbstractC50863Ofy.A19(null);
    }

    @Override // p000X.InterfaceC56106Rw6
    public void A7p(InterfaceC55897Rrz interfaceC55897Rrz) {
    }

    @Override // p000X.InterfaceC56106Rw6, p000X.InterfaceC165177nU
    public /* synthetic */ Map BAo() {
        return Collections.emptyMap();
    }

    @Override // p000X.InterfaceC56106Rw6
    public Uri BME() {
        C6OB c6ob;
        QLC qlc = (QLC) this.A08.get();
        if (qlc == null || (c6ob = (C6OB) qlc.A0G.get()) == null) {
            return null;
        }
        return c6ob.A06;
    }

    @Override // p000X.InterfaceC56106Rw6, p000X.InterfaceC165177nU
    public long Cf9(C6OB c6ob) throws NumberFormatException {
        C24750yX.A0G(c6ob, 0);
        hashCode();
        AtomicReference atomicReference = this.A08;
        C53711QYs c53711QYs = this.A07;
        C53223Q7w c53223Q7w = this.A06;
        int i = this.A03;
        int i2 = this.A02;
        int i3 = this.A04;
        int i4 = this.A05;
        int i5 = this.A01;
        QLC qlc = new QLC();
        qlc.A07 = c53711QYs;
        qlc.A06 = c53223Q7w;
        qlc.A02 = i;
        qlc.A01 = i2;
        qlc.A03 = i3;
        qlc.A04 = i4;
        qlc.A00 = i5;
        qlc.A09 = AbstractC36435HSq.A1K(false);
        qlc.A0C = AbstractC36435HSq.A1K(true);
        qlc.A0B = AbstractC36435HSq.A1K(false);
        qlc.A0H = AbstractC50863Ofy.A19("");
        qlc.A0G = AbstractC50863Ofy.A19(null);
        qlc.A0I = AbstractC50863Ofy.A19(null);
        qlc.A0F = new AtomicLong(0L);
        qlc.A08 = AnonymousClass001.A0S();
        qlc.A0D = AbstractC36435HSq.A1K(false);
        qlc.A0E = AbstractC50863Ofy.A18(0);
        qlc.A0A = AbstractC36435HSq.A1K(false);
        int i6 = qlc.A02;
        if (i6 <= 0) {
            qlc.A02 = 655360;
            i6 = 655360;
        }
        int i7 = qlc.A01;
        if (i7 <= 0) {
            qlc.A01 = 65536;
            i7 = 65536;
        }
        int i8 = qlc.A03;
        if (i8 <= 0) {
            qlc.A03 = 655360;
            i8 = 655360;
        }
        if (qlc.A04 <= 0) {
            qlc.A04 = SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
        }
        if (qlc.A00 <= 0) {
            qlc.A00 = 327680;
        }
        if (i8 < i6) {
            qlc.A03 = i6;
            i8 = i6;
        }
        C53561QOc c53561QOc = new C53561QOc();
        c53561QOc.A05 = true;
        c53561QOc.A01 = i8;
        c53561QOc.A00 = i7;
        c53561QOc.A03 = AnonymousClass001.A0S();
        c53561QOc.A04 = AnonymousClass001.A0S();
        c53561QOc.A02 = AnonymousClass001.A0S();
        c53561QOc.A07 = i6 + 1;
        c53561QOc.A09 = new byte[c53561QOc.A07];
        c53561QOc.hashCode();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        qlc.A05 = c53561QOc;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        atomicReference.set(qlc);
        QLC qlc2 = (QLC) atomicReference.get();
        if (qlc2 == null) {
            return 0L;
        }
        qlc2.hashCode();
        long j = c6ob.A03;
        qlc2.A09.set(true);
        qlc2.A0G.set(c6ob);
        QLC.A00(c6ob, qlc2, -1);
        if (qlc2.A0C.get()) {
            Object obj = qlc2.A08;
            synchronized (obj) {
                try {
                    obj.wait(LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT);
                } catch (InterruptedException unused) {
                }
            }
        }
        AtomicLong atomicLong = qlc2.A0F;
        return atomicLong.get() > 0 ? atomicLong.get() : j;
    }

    @Override // p000X.InterfaceC163887lD
    public boolean DB3(C6OB c6ob) throws InterruptedException, NumberFormatException {
        boolean z;
        String strValueOf;
        int length;
        if (this.A00 != null || c6ob == null) {
            QLC qlc = (QLC) this.A08.get();
            if (qlc != null) {
                z = qlc.A0D.get();
            }
            return AbstractC22359AkK.A1Y(this.A00);
        }
        C53711QYs c53711QYs = this.A07;
        Uri uri = c6ob.A06;
        C24750yX.A0B(uri);
        List<String> pathSegments = uri.getPathSegments();
        long j = 0;
        if (!pathSegments.isEmpty()) {
            try {
                Object objA0U = AbstractC12100Xa.A0U(pathSegments);
                C24750yX.A0C(objA0U);
                j = Long.parseLong((String) objA0U);
            } catch (NumberFormatException unused) {
            }
        }
        List<String> pathSegments2 = uri.getPathSegments();
        if (pathSegments2.size() < 2 || (strValueOf = AbstractC44811L6q.A0i(pathSegments2, 1)) == null) {
            strValueOf = "";
        }
        List<String> pathSegments3 = uri.getPathSegments();
        String strA0i = pathSegments3.size() >= 3 ? AbstractC44811L6q.A0i(pathSegments3, 2) : null;
        if (j == 0) {
            String host = uri.getHost();
            j = -1;
            if (host != null && (length = host.length()) != 0) {
                int i = 0;
                while (true) {
                    if (i >= length) {
                        j = Long.parseLong(host);
                        break;
                    }
                    if (!Character.isDigit(host.charAt(i))) {
                        break;
                    }
                    i++;
                }
            }
        }
        if (strValueOf.length() == 0) {
            strValueOf = String.valueOf(uri.getQueryParameter("content_token"));
        }
        C24750yX.A0G(strValueOf, 2);
        if (j == 0 || strValueOf.length() <= 0) {
            z = false;
        } else {
            C0BN c0bn = new C0BN();
            CountDownLatch countDownLatchA17 = AbstractC50863Ofy.A17();
            Context context = c53711QYs.A00;
            C4GJ c4gj = c53711QYs.A01;
            String str = c53711QYs.A04;
            File file = c53711QYs.A03;
            R56 r56 = new R56(c53711QYs, countDownLatchA17, c0bn);
            C1290166a c1290166aA00 = C53711QYs.A00(c53711QYs);
            QuickPerformanceLogger quickPerformanceLogger = c53711QYs.A02;
            R5C r5c = new R5C();
            r5c.A00 = quickPerformanceLogger;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC99344kW.A04(context, uri, c1290166aA00, null, C66S.A05, r56, r5c, null, c4gj, file, str, strValueOf, strA0i, j);
            try {
                countDownLatchA17.await(LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT, TimeUnit.MILLISECONDS);
            } catch (InterruptedException unused2) {
            }
            z = c0bn.element;
        }
        this.A00 = Boolean.valueOf(z);
        return AbstractC22359AkK.A1Y(this.A00);
    }

    @Override // p000X.InterfaceC163887lD
    public void DFJ() {
        throw AnonymousClass001.A0q("toggleIsCacheOnly is not supported for E2EEStreamingDataSource");
    }

    @Override // p000X.InterfaceC56106Rw6, p000X.InterfaceC165177nU
    public void close() {
        hashCode();
        QLC qlc = (QLC) this.A08.get();
        if (qlc != null) {
            qlc.hashCode();
            AtomicBoolean atomicBoolean = qlc.A09;
            if (!atomicBoolean.get()) {
                qlc.hashCode();
                return;
            }
            C53711QYs c53711QYs = qlc.A07;
            Object obj = qlc.A0H.get();
            C24750yX.A0C(obj);
            c53711QYs.A02((String) obj);
            qlc.A0C.set(false);
            Object obj2 = qlc.A08;
            synchronized (obj2) {
                obj2.notifyAll();
            }
            atomicBoolean.set(false);
            InterfaceC56106Rw6 interfaceC56106Rw6 = (InterfaceC56106Rw6) qlc.A0I.get();
            if (interfaceC56106Rw6 != null) {
                interfaceC56106Rw6.close();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x00ab  */
    @Override // p000X.InterfaceC55595RlI, p000X.InterfaceC165177nU
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int read(byte[] bArr, int i, int i2) throws NumberFormatException {
        int i3;
        int iA01;
        C24750yX.A0G(bArr, 0);
        QLC qlc = (QLC) this.A08.get();
        if (qlc != null) {
            AtomicBoolean atomicBoolean = qlc.A09;
            if (atomicBoolean.get()) {
                InterfaceC55595RlI interfaceC55595RlI = (InterfaceC55595RlI) qlc.A0I.get();
                if (interfaceC55595RlI != null) {
                    return interfaceC55595RlI.read(bArr, i, i2);
                }
                int length = bArr.length - i;
                if (i2 > length) {
                    i2 = length;
                }
                if (i2 > 0) {
                    while (atomicBoolean.get()) {
                        C53561QOc c53561QOc = qlc.A05;
                        if (c53561QOc.A01() == 0 && !qlc.A0B.get() && qlc.A0A.get()) {
                            qlc.hashCode();
                            return 0;
                        }
                        if ((c53561QOc.A07 - 1) - c53561QOc.A01() >= qlc.A00 && !qlc.A0A.get() && !qlc.A0B.get()) {
                            QLC.A00((C6OB) qlc.A0G.get(), qlc, qlc.A0E.get());
                        }
                        long j = qlc.A04;
                        boolean z = c53561QOc.A05;
                        if (z) {
                            while (c53561QOc.A01() <= 0) {
                                Object obj = c53561QOc.A03;
                                synchronized (obj) {
                                    try {
                                        obj.wait(j);
                                        iA01 = c53561QOc.A01();
                                    } catch (InterruptedException unused) {
                                        i3 = 0;
                                    }
                                }
                                if (iA01 <= 0) {
                                    i3 = 0;
                                    break;
                                }
                            }
                            synchronized (c53561QOc.A02) {
                            }
                        } else {
                            if (c53561QOc.A01() <= 0) {
                                i3 = 0;
                                break;
                            }
                            synchronized (c53561QOc.A02) {
                                int i4 = i2;
                                if (i2 > length) {
                                    i4 = length;
                                }
                                if (i4 > i2) {
                                    i4 = i2;
                                }
                                int iA012 = c53561QOc.A01();
                                if (i4 > iA012) {
                                    i4 = iA012;
                                }
                                i3 = i4;
                                int i5 = c53561QOc.A07 - c53561QOc.A06;
                                if (i4 > i5) {
                                    i4 = i5;
                                }
                                System.arraycopy(c53561QOc.A09, c53561QOc.A06, bArr, i, i4);
                                int i6 = i3 - i4;
                                if (i6 > 0) {
                                    System.arraycopy(c53561QOc.A09, 0, bArr, i + i4, i6);
                                }
                                c53561QOc.A06 = (c53561QOc.A06 + i3) % c53561QOc.A07;
                            }
                            if (z) {
                                Object obj2 = c53561QOc.A04;
                                synchronized (obj2) {
                                    obj2.notifyAll();
                                }
                            }
                        }
                        qlc.hashCode();
                        if (i3 > 0) {
                            return i3;
                        }
                    }
                }
            }
        }
        return 0;
    }
}
