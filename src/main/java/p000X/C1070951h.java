package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.search.constants.DataSourceIdentifier;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* renamed from: X.51h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1070951h implements InterfaceC36371HPw, InterfaceC36274HMa {
    public static final long A06 = TimeUnit.MINUTES.toMillis(2);
    public Long A00;
    public final FbUserSession A01;
    public final C273418w A02;
    public final C1071151j A03;
    public final C2B8 A04;
    public final Map A05;

    public C1070951h(FbUserSession fbUserSession, C2B8 c2b8) {
        C24750yX.A0G(fbUserSession, 2);
        this.A04 = c2b8;
        this.A01 = fbUserSession;
        this.A02 = C273518x.A00(131160);
        this.A05 = new C06A(0);
        AbstractC272018e.A05(67324);
        this.A03 = new C1071151j(fbUserSession, FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02);
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r6v0 X.51h) */
    public static final synchronized void A00(C1070951h c1070951h) {
        synchronized (c1070951h) {
            long jA00 = C273418w.A00(c1070951h.A02) - A06;
            Iterator itA12 = AnonymousClass001.A12(c1070951h.A05);
            while (itA12.hasNext()) {
                if (AnonymousClass001.A07(C18P.A0g(itA12)) <= jA00) {
                    itA12.remove();
                }
            }
        }
    }

    @Override // p000X.InterfaceC36371HPw
    public void CSM(G65 g65, String str) {
    }

    @Override // p000X.InterfaceC36274HMa
    public synchronized void CzR(Long l) {
        this.A00 = l;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x005c A[Catch: all -> 0x0072, TRY_LEAVE, TryCatch #0 {, blocks: (B:4:0x0003, B:7:0x0012, B:9:0x0034, B:11:0x003c, B:13:0x0044, B:14:0x005c), top: B:20:0x0003 }] */
    @Override // p000X.InterfaceC36371HPw
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized void DBU(EnumC32530FOg enumC32530FOg, DataSourceIdentifier dataSourceIdentifier, G65 g65, String str, String str2, int i, boolean z) {
        C24750yX.A0G(enumC32530FOg, 2);
        Map map = this.A05;
        String str3 = str;
        if (str == null) {
            str3 = "";
        }
        Long l = (Long) map.remove(AbstractC10760Rg.A0b(str3, dataSourceIdentifier.AxF(), ':'));
        long jNow = ((InterfaceC17960lN) this.A02.A00.get()).now();
        if (l != null) {
            long jLongValue = l.longValue();
            if (jNow <= jLongValue || jNow - jLongValue >= A06) {
                C18960nH.A0N("StartEndDataSourceLoadedLogger", "dataSource: %s ended for surface: %s without a start!", dataSourceIdentifier.AxF(), this.A04._loggingName);
            } else {
                dataSourceIdentifier.AxF();
                this.A03.A00(this.A01, enumC32530FOg, dataSourceIdentifier, this.A04, this.A00, str, str2, i, jLongValue, jNow, z);
                A00(this);
            }
        }
    }

    @Override // p000X.InterfaceC36371HPw
    public synchronized void DBV(DataSourceIdentifier dataSourceIdentifier, G65 g65, String str) {
        Map map = this.A05;
        if (str == null) {
            str = "";
        }
        AnonymousClass001.A1B(AbstractC10760Rg.A0b(str, dataSourceIdentifier.AxF(), ':'), C273418w.A00(this.A02), map);
        dataSourceIdentifier.AxF();
        A00(this);
    }
}
