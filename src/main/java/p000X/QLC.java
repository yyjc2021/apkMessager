package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.quicklog.QuickPerformanceLogger;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class QLC {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public C53561QOc A05;
    public C53223Q7w A06;
    public C53711QYs A07;
    public Object A08;
    public AtomicBoolean A09;
    public AtomicBoolean A0A;
    public AtomicBoolean A0B;
    public AtomicBoolean A0C;
    public AtomicBoolean A0D;
    public AtomicInteger A0E;
    public AtomicLong A0F;
    public AtomicReference A0G;
    public AtomicReference A0H;
    public AtomicReference A0I;

    /* JADX WARN: Removed duplicated region for block: B:109:0x00c0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(C6OB c6ob, QLC qlc, int i) throws NumberFormatException {
        String strValueOf;
        String strA0Z;
        int length;
        int i2 = i;
        if (c6ob != null) {
            if (i <= 0) {
                i2 = (int) c6ob.A04;
            }
            long j = c6ob.A03;
            int i3 = j == -1 ? qlc.A00 : (int) j;
            qlc.hashCode();
            AtomicBoolean atomicBoolean = qlc.A0B;
            if (!atomicBoolean.get()) {
                atomicBoolean.set(true);
                AtomicReference atomicReference = qlc.A0H;
                C53711QYs c53711QYs = qlc.A07;
                Uri uri = c6ob.A06;
                C24750yX.A0B(uri);
                QPN qpn = new QPN(qlc, qlc);
                qpn.hashCode();
                List<String> pathSegments = uri.getPathSegments();
                long j2 = 0;
                if (!pathSegments.isEmpty()) {
                    try {
                        Object objA0U = AbstractC12100Xa.A0U(pathSegments);
                        C24750yX.A0C(objA0U);
                        j2 = Long.parseLong((String) objA0U);
                    } catch (NumberFormatException unused) {
                    }
                }
                List<String> pathSegments2 = uri.getPathSegments();
                if (pathSegments2.size() < 2 || (strValueOf = AbstractC44811L6q.A0i(pathSegments2, 1)) == null) {
                    strValueOf = "";
                }
                List<String> pathSegments3 = uri.getPathSegments();
                String strA0i = pathSegments3.size() >= 3 ? AbstractC44811L6q.A0i(pathSegments3, 2) : null;
                if (j2 == 0) {
                    String host = uri.getHost();
                    j2 = -1;
                    if (host != null && (length = host.length()) != 0) {
                        int i4 = 0;
                        while (true) {
                            if (i4 >= length) {
                                j2 = Long.parseLong(host);
                                break;
                            } else if (!Character.isDigit(host.charAt(i4))) {
                                break;
                            } else {
                                i4++;
                            }
                        }
                    }
                }
                if (strValueOf.length() == 0) {
                    strValueOf = String.valueOf(uri.getQueryParameter("content_token"));
                }
                C24750yX.A0G(strValueOf, 2);
                if (j2 != 0) {
                    boolean z = strValueOf.length() > 0;
                    String str = "";
                    if (z) {
                        Map map = c53711QYs.A05;
                        if (map.containsKey(qpn)) {
                            strA0Z = "Invalid streamingDownloadListener: new listener is required";
                        } else {
                            C22210sx c22210sx = new C22210sx('A', 'Z');
                            C22210sx c22210sx2 = new C22210sx('a', 'z');
                            ArrayList arrayListA0t = AnonymousClass001.A0t();
                            AbstractC11850Vz.A05(c22210sx, arrayListA0t);
                            AbstractC11850Vz.A05(c22210sx2, arrayListA0t);
                            ArrayList arrayListA0e = AbstractC12100Xa.A0e(new C22210sx('0', '9'), arrayListA0t);
                            C066307b c066307b = new C066307b(1, 16);
                            ArrayList arrayListA1R = AnonymousClass177.A1R(c066307b);
                            Iterator it = c066307b.iterator();
                            while (it.hasNext()) {
                                ((AbstractC09700Me) it).A00();
                                arrayListA1R.add(AbstractC12100Xa.A0S(arrayListA0e, AbstractC08010Dg.A00));
                            }
                            String strA0b = AbstractC12100Xa.A0b("", "", "", arrayListA1R, null, -1);
                            map.put(qpn, strA0b);
                            c53711QYs.A06.put(strA0b, new BTL((Object) qpn, "", 6, false));
                            R58 r58 = new R58(uri, new R55(qpn, c53711QYs, c53711QYs), c53711QYs, c53711QYs, i2, i3, j2);
                            Context context = c53711QYs.A00;
                            C4GJ c4gj = c53711QYs.A01;
                            String str2 = c53711QYs.A04;
                            File file = c53711QYs.A03;
                            C1290166a c1290166aA00 = C53711QYs.A00(c53711QYs);
                            QuickPerformanceLogger quickPerformanceLogger = c53711QYs.A02;
                            R5C r5c = new R5C();
                            r5c.A00 = quickPerformanceLogger;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            AbstractC99344kW.A04(context, uri, c1290166aA00, null, C66S.A05, r58, r5c, null, c4gj, file, str2, strValueOf, strA0i, j2);
                            str = strA0b;
                            atomicReference.set(str);
                        }
                    } else {
                        strA0Z = AnonymousClass001.A0Z(uri, AbstractC93724aA.A00(735), AnonymousClass001.A0k());
                    }
                    qpn.A00(strA0Z);
                    atomicReference.set(str);
                }
            }
            qlc.hashCode();
        }
    }
}
