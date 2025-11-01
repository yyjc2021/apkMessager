package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.quicklog.QuickPerformanceLoggerProvider;
import java.io.File;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import redex.C$StoreFenceHelper;

/* renamed from: X.2F5 */
/* loaded from: classes2.dex */
public final class C2F5 {
    public InterfaceC164947n1 A00;
    public final Context A01;
    public final C273418w A02 = C273518x.A00(68031);
    public final C273418w A03;
    public final C273418w A04;
    public final InterfaceC12750aj A05;

    public C2F5() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A01 = contextA00;
        this.A03 = C273518x.A00(131140);
        this.A05 = C2F6.A00;
        this.A04 = C273518x.A00(147591);
    }

    public static C1290166a A00(String str, int i, long j, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11) {
        C1290166a c1290166a = new C1290166a();
        c1290166a.A06 = z;
        c1290166a.A07 = z2;
        c1290166a.A0F = z8;
        c1290166a.A0E = true;
        c1290166a.A04 = 65L;
        c1290166a.A01 = 15;
        c1290166a.A02 = 3;
        c1290166a.A0H = z10;
        c1290166a.A0C = z6;
        c1290166a.A05 = str;
        c1290166a.A00 = i;
        c1290166a.A08 = true;
        c1290166a.A03 = j;
        c1290166a.A0A = z4;
        c1290166a.A0B = z5;
        c1290166a.A0I = z11;
        c1290166a.A09 = z3;
        c1290166a.A0G = z9;
        c1290166a.A0D = z7;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c1290166a;
    }

    public static final InterfaceC164947n1 A01(C2F5 c2f5) {
        if (c2f5.A05.get() == null) {
            C24750yX.A08();
            throw C0RU.createAndThrow();
        }
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
        if ((mobileConfigUnsafeContext.Ac4(36322495475895213L) || mobileConfigUnsafeContext.Ac4(36322495479368651L)) && c2f5.A00 == null) {
            final QuickPerformanceLogger qPLInstance = QuickPerformanceLoggerProvider.getQPLInstance();
            c2f5.A00 = new InterfaceC164947n1(qPLInstance) { // from class: X.66b
                public final QuickPerformanceLogger A00;

                {
                    this.A00 = qPLInstance;
                }

                @Override // p000X.InterfaceC164947n1
                public long currentMonotonicTimestampNanos() {
                    QuickPerformanceLogger quickPerformanceLogger = this.A00;
                    if (quickPerformanceLogger != null) {
                        return quickPerformanceLogger.currentMonotonicTimestampNanos();
                    }
                    return 0L;
                }

                @Override // p000X.InterfaceC164947n1
                public boolean isMarkerOn(int i) {
                    QuickPerformanceLogger quickPerformanceLogger = this.A00;
                    return quickPerformanceLogger != null && quickPerformanceLogger.isMarkerOn(1042231970, i);
                }

                @Override // p000X.InterfaceC164947n1
                public void markerAnnotate(int i, String str, long j) {
                    QuickPerformanceLogger quickPerformanceLogger = this.A00;
                    if (quickPerformanceLogger != null) {
                        quickPerformanceLogger.markerAnnotate(1042231970, i, str, j);
                    }
                }

                @Override // p000X.InterfaceC164947n1
                public void markerEnd(int i, short s, long j, TimeUnit timeUnit) {
                    C24750yX.A0G(timeUnit, 3);
                    QuickPerformanceLogger quickPerformanceLogger = this.A00;
                    if (quickPerformanceLogger != null) {
                        quickPerformanceLogger.markerEnd(1042231970, i, s, j, timeUnit);
                    }
                }

                @Override // p000X.InterfaceC164947n1
                public void markerPoint(int i, String str) {
                    QuickPerformanceLogger quickPerformanceLogger = this.A00;
                    if (quickPerformanceLogger != null) {
                        quickPerformanceLogger.markerPoint(1042231970, i, str);
                    }
                }

                @Override // p000X.InterfaceC164947n1
                public void markerStart(int i) {
                    QuickPerformanceLogger quickPerformanceLogger = this.A00;
                    if (quickPerformanceLogger != null) {
                        quickPerformanceLogger.markerStart(1042231970, i);
                    }
                }

                @Override // p000X.InterfaceC164947n1
                public void markerAnnotate(int i, String str, int i2) {
                    QuickPerformanceLogger quickPerformanceLogger = this.A00;
                    if (quickPerformanceLogger != null) {
                        quickPerformanceLogger.markerAnnotate(1042231970, i, str, i2);
                    }
                }

                @Override // p000X.InterfaceC164947n1
                public void markerEnd(int i, short s) {
                    QuickPerformanceLogger quickPerformanceLogger = this.A00;
                    if (quickPerformanceLogger != null) {
                        quickPerformanceLogger.markerEnd(1042231970, i, s);
                    }
                }

                @Override // p000X.InterfaceC164947n1
                public void markerAnnotate(int i, String str, boolean z) {
                    QuickPerformanceLogger quickPerformanceLogger = this.A00;
                    if (quickPerformanceLogger != null) {
                        quickPerformanceLogger.markerAnnotate(1042231970, i, str, z);
                    }
                }

                @Override // p000X.InterfaceC164947n1
                public void markerAnnotate(int i, String str, String str2) {
                    QuickPerformanceLogger quickPerformanceLogger = this.A00;
                    if (quickPerformanceLogger != null) {
                        quickPerformanceLogger.markerAnnotate(1042231970, i, str, str2);
                    }
                }
            };
        }
        return c2f5.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0077  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1290166a A02() {
        boolean z;
        if (this.A05.get() == null) {
            C24750yX.A08();
            throw C0RU.createAndThrow();
        }
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A03();
        String strBGD = mobileConfigUnsafeContext.BGD(72906361180062232L);
        C24750yX.A0C(strBGD);
        String strBGD2 = mobileConfigUnsafeContext.BGD(72906361180193305L);
        C24750yX.A0C(strBGD2);
        MobileConfigUnsafeContext mobileConfigUnsafeContext2 = (MobileConfigUnsafeContext) interfaceC90164IoA08;
        boolean zAc4 = mobileConfigUnsafeContext2.Ac4(36322495475436459L);
        boolean zAc42 = mobileConfigUnsafeContext2.Ac4(36322495486774287L);
        boolean zAc43 = mobileConfigUnsafeContext2.Ac4(36313789594803941L);
        boolean zAc44 = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36322997983858351L);
        if (!mobileConfigUnsafeContext2.Ac4(36322495476550580L)) {
            z = mobileConfigUnsafeContext2.Ac4(36322495486970898L);
        }
        if (strBGD.length() <= 0) {
            strBGD = strBGD2;
        }
        int iAxI = (int) mobileConfigUnsafeContext2.AxI(36603970454232080L);
        mobileConfigUnsafeContext2.AxI(36603970458360854L);
        return A00(strBGD, iAxI, mobileConfigUnsafeContext2.AxI(36603970458688535L), zAc4, zAc42, mobileConfigUnsafeContext2.Ac4(36316727347981797L), mobileConfigUnsafeContext2.Ac4(36322495482055652L), mobileConfigUnsafeContext2.Ac4(36322495483235310L), z, mobileConfigUnsafeContext.Ac4(72343209363580633L), zAc43, mobileConfigUnsafeContext.Ac4(72343557255669783L), zAc44, mobileConfigUnsafeContext2.Ac4(36322495485529094L));
    }

    public File A03() {
        File fileA0G;
        FbUserSession fbUserSession = (FbUserSession) this.A05.get();
        if (((C02S) this.A03.A00.get()).A02 == C02P.A0Q) {
            fileA0G = ((C1S1) this.A02.A00.get()).A00();
        } else {
            C24750yX.A0F(fbUserSession);
            fileA0G = AnonymousClass001.A0G(((C3JQ) AbstractC29061Hl.A06(fbUserSession, 131783)).A00());
        }
        Context context = this.A01;
        String str = ((FbUserSessionImpl) fbUserSession).A02;
        ScheduledExecutorService scheduledExecutorService = AbstractC99344kW.A01;
        C24750yX.A0G(fileA0G, 1);
        C0MD c0md = new C0MD();
        C0MD.A07(C0P9.A03.A00(context), c0md, fileA0G, "");
        return C5KD.A00(context, c0md.A0A(), str);
    }

    public String A04(Uri uri) {
        Context context = this.A01;
        String str = ((FbUserSessionImpl) ((FbUserSession) this.A05.get())).A02;
        ScheduledExecutorService scheduledExecutorService = AbstractC99344kW.A01;
        return C143006mP.A00(context, uri, str);
    }

    public void A05(Uri uri, C66R c66r, C66S c66s, InterfaceC164187lj interfaceC164187lj) throws NumberFormatException {
        FbUserSession fbUserSession = (FbUserSession) this.A05.get();
        C24750yX.A0F(fbUserSession);
        C4GJ c4gj = (C4GJ) AbstractC29061Hl.A06(fbUserSession, 16585);
        C66T c66t = (C66T) AbstractC29061Hl.A06(fbUserSession, 99496);
        File fileA00 = ((C02S) this.A03.A00.get()).A02 == C02P.A0Q ? ((C1S1) this.A02.A00.get()).A00() : AnonymousClass001.A0G(((C3JQ) AbstractC29061Hl.A06(fbUserSession, 131783)).A00());
        List<String> pathSegments = uri.getPathSegments();
        long j = -1;
        if (!pathSegments.isEmpty()) {
            try {
                Object objA0U = AbstractC12100Xa.A0U(pathSegments);
                C24750yX.A0C(objA0U);
                j = Long.parseLong((String) objA0U);
            } catch (NumberFormatException unused) {
            }
        }
        List<String> pathSegments2 = uri.getPathSegments();
        String str = pathSegments2.size() >= 2 ? pathSegments2.get(1) : null;
        List<String> pathSegments3 = uri.getPathSegments();
        AbstractC99344kW.A04(this.A01, uri, A02(), c66r, c66s, interfaceC164187lj, A01(this), c66t, c4gj, fileA00, ((FbUserSessionImpl) fbUserSession).A02, str, pathSegments3.size() >= 3 ? pathSegments3.get(2) : null, j);
    }
}
