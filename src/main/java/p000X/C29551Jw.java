package p000X;

import com.facebook.quicklog.QuickPerformanceLogger;
import java.util.Arrays;
import java.util.HashMap;
import redex.C$StoreFenceHelper;

/* renamed from: X.1Jw */
/* loaded from: classes2.dex */
public final class C29551Jw extends C4I6 implements C4H3 {
    public C120175lW A00;
    public int[] A02;
    public volatile QuickPerformanceLogger A05;
    public final C273418w A04 = C273518x.A00(65750);
    public final C273418w A03 = C273518x.A00(65725);
    public HashMap A01 = new HashMap();

    public C29551Jw() {
        ((C29561Jx) C272118f.A01(67657)).A01.add(this);
    }

    public static final C120165lV A00(C29551Jw c29551Jw, AbstractC152327Ap abstractC152327Ap) {
        C120165lV c120165lV;
        int i = abstractC152327Ap instanceof C120125lQ ? 5510864 : 0;
        synchronized (c29551Jw) {
            if (i == 0) {
                c120165lV = null;
            } else {
                HashMap map = c29551Jw.A01;
                if (map == null) {
                    C24750yX.A08();
                    throw C0RU.createAndThrow();
                }
                c120165lV = (C120165lV) map.get(Integer.valueOf(i));
            }
        }
        return c120165lV;
    }

    public final void A01(AbstractC152327Ap abstractC152327Ap) {
        synchronized (this) {
            HashMap map = this.A01;
            if (map != null) {
                C120165lV c120165lV = new C120165lV();
                c120165lV.A06 = abstractC152327Ap;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                map.put(5510864, c120165lV);
            }
        }
    }

    @Override // p000X.C4H3
    public void AG0() {
        synchronized (this) {
            this.A01 = AnonymousClass001.A0w();
        }
        QuickPerformanceLogger quickPerformanceLogger = this.A05;
        if (quickPerformanceLogger != null) {
            quickPerformanceLogger.updateListenerMarkers();
        }
    }

    @Override // p000X.InterfaceC09520Lc
    public synchronized AnonymousClass055 getListenerMarkers() {
        int[] iArr;
        iArr = this.A02;
        return iArr != null ? new AnonymousClass055(Arrays.copyOf(iArr, iArr.length), null) : null;
    }

    @Override // p000X.InterfaceC09520Lc
    public String getName() {
        return "preload_manager";
    }

    @Override // p000X.C4I6, p000X.InterfaceC09520Lc
    public void onMarkerStart(InterfaceC09780Mr interfaceC09780Mr) {
        Object obj;
        C120175lW c120175lW;
        C24750yX.A0G(interfaceC09780Mr, 0);
        synchronized (this) {
            HashMap map = this.A01;
            if (map == null) {
                C24750yX.A08();
                throw C0RU.createAndThrow();
            }
            obj = map.get(Integer.valueOf(interfaceC09780Mr.getMarkerId()));
            c120175lW = this.A00;
        }
        if (obj != null) {
            if (c120175lW != null) {
                AbstractC152327Ap abstractC152327Ap = ((C120165lV) obj).A06;
                C24750yX.A0G(abstractC152327Ap, 0);
                C5s1 c5s1A00 = C95934eS.A00(c120175lW.A00);
                C62112rg c62112rgA00 = C1NF.A00((C1NF) ((InterfaceC12540aG) c5s1A00.A00.A00.get()), C1OD.A02, "preload_manager_surface_visit");
                if (c62112rgA00.isSampled()) {
                    c62112rgA00.A7f("preload_manager_id", c5s1A00.A02);
                    c62112rgA00.A7f("surface_id", ((C120125lQ) abstractC152327Ap).A01);
                    c62112rgA00.Beo();
                }
            }
            C120165lV c120165lV = (C120165lV) obj;
            interfaceC09780Mr.A8V("prefetch_start_time_since_user_entered_app", c120165lV.A02);
            interfaceC09780Mr.A8V("prefetch_end_time_since_user_entered_app", c120165lV.A00);
            interfaceC09780Mr.A8V("prerender_start_time_since_user_entered_app", c120165lV.A05);
            interfaceC09780Mr.A8V("prerender_end_time_since_user_entered_app", c120165lV.A03);
            if (c120165lV.A01 > 0) {
                interfaceC09780Mr.A8V("annotation_time_since_last_prefetch_in_session_secs", ((C0Js) this.A04.A00.get()).now() - c120165lV.A01);
            }
            if (c120165lV.A04 > 0) {
                interfaceC09780Mr.A8V("annotation_time_since_last_prerender_in_session", C273418w.A01(this.A04) - c120165lV.A04);
            }
        }
    }

    @Override // p000X.InterfaceC09520Lc
    public void onMarkerStop(InterfaceC09780Mr interfaceC09780Mr) {
        C24750yX.A0G(interfaceC09780Mr, 0);
        synchronized (this) {
            HashMap map = this.A01;
            if (map == null) {
                C24750yX.A08();
                throw C0RU.createAndThrow();
            }
            C120165lV c120165lV = (C120165lV) map.get(Integer.valueOf(interfaceC09780Mr.getMarkerId()));
            if (c120165lV != null) {
                c120165lV.A02 = 0L;
                c120165lV.A00 = 0L;
                c120165lV.A05 = 0L;
                c120165lV.A03 = 0L;
                c120165lV.A01 = 0L;
                c120165lV.A04 = 0L;
            }
        }
    }

    @Override // p000X.C4I6, p000X.InterfaceC09520Lc
    public void setQuickPerformanceLogger(QuickPerformanceLogger quickPerformanceLogger) {
        C24750yX.A0G(quickPerformanceLogger, 0);
        this.A05 = quickPerformanceLogger;
    }
}
