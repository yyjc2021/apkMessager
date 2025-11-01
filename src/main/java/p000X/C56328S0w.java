package p000X;

import android.os.Looper;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.quicklog.QuickEventImpl;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.S0w, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C56328S0w implements C4J1 {
    public final C0M4 A00;
    public final C56330S0y A01;
    public final boolean A02;

    public C56328S0w() {
        C273418w c273418wA00 = C273518x.A00(131091);
        this.A00 = new C056602h(new L70(22));
        C56326S0u c56326S0u = (C56326S0u) C272118f.A01(163999);
        C0M4 c0m4 = c273418wA00.A00;
        long jAxI = ((MobileConfigUnsafeContext) ((InterfaceC88924Cq) c0m4.get())).AxI(36592322498790149L);
        C24750yX.A0G(c56326S0u, 1);
        C56330S0y c56330S0y = new C56330S0y();
        c56330S0y.A01 = c56326S0u;
        c56330S0y.A00 = jAxI;
        c56330S0y.A03 = new AtomicInteger(1);
        S1I s1i = new S1I(Looper.getMainLooper());
        s1i.A00 = AbstractC93734aB.A1C(c56326S0u);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c56330S0y.A02 = s1i;
        synchronized (c56330S0y) {
            C56326S0u c56326S0u2 = c56330S0y.A01;
            if (!c56326S0u2.A04) {
                c56326S0u2.A04(c56330S0y.A00);
            }
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A01 = c56330S0y;
        this.A02 = C18N.A1X((InterfaceC88924Cq) c0m4.get(), 36310847523325518L);
    }

    @Override // p000X.C4J1
    public /* bridge */ /* synthetic */ ListenableFuture ANI(QuickEventImpl quickEventImpl, Object obj, Object obj2) {
        S1H s1h = (S1H) obj;
        C56329S0x c56329S0x = (C56329S0x) obj2;
        if (s1h != null && c56329S0x != null) {
            C56329S0x c56329S0x2 = s1h.A01;
            C56327S0v.A00(quickEventImpl, c56329S0x.A04, c56329S0x2.A04, "responsiveness.stall.66");
            C56327S0v.A00(quickEventImpl, c56329S0x.A03, c56329S0x2.A03, "responsiveness.stall.200");
            C56327S0v.A00(quickEventImpl, c56329S0x.A02, c56329S0x2.A02, "responsiveness.stall.1");
            ImmutableList immutableList = c56329S0x.A06;
            ImmutableList immutableList2 = c56329S0x.A05;
            long j = c56329S0x2.A01;
            int size = immutableList.size();
            if (size > immutableList2.size()) {
                size = immutableList2.size();
            }
            StringBuilder sbA0k = AnonymousClass001.A0k();
            StringBuilder sbA0k2 = AnonymousClass001.A0k();
            boolean z = true;
            for (int size2 = c56329S0x2.A06.size(); size2 < size; size2++) {
                if (z) {
                    z = false;
                } else {
                    sbA0k.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
                    sbA0k2.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
                }
                sbA0k.append(ECI.A08(immutableList, size2) - j);
                sbA0k2.append(immutableList2.get(size2));
            }
            quickEventImpl.B04().A07("responsiveness.stall.end_times", sbA0k.toString());
            quickEventImpl.B04().A07("responsiveness.stall.durations", sbA0k2.toString());
            if (quickEventImpl.getMarkerId() == 3997722 || !this.A02) {
                TML tml = c56329S0x2.A00;
                TML tml2 = c56329S0x.A00;
                if (tml != null && tml2 != null) {
                    tml2.A00(quickEventImpl, tml);
                }
            }
        }
        return C1FJ.A01;
    }

    @Override // p000X.C4J1
    public String B84() {
        return "responsiveness";
    }

    @Override // p000X.C4J1
    public int B85() {
        return 7;
    }

    @Override // p000X.C4J1
    public Class BEY() {
        return C56329S0x.class;
    }

    @Override // p000X.C4J1
    public Class BFH() {
        return S1H.class;
    }

    @Override // p000X.C4J1
    public boolean BWv(C31081Rc c31081Rc) {
        C24750yX.A0G(c31081Rc, 0);
        return true;
    }

    @Override // p000X.C4J1
    public /* bridge */ /* synthetic */ Object DBD(int i, int i2) {
        if (AnonymousClass001.A1U(this.A00.get())) {
            return null;
        }
        return this.A01.A01.A02();
    }

    @Override // p000X.C4J1
    public /* bridge */ /* synthetic */ Object DBb(int i, int i2) {
        if (AnonymousClass001.A1U(this.A00.get())) {
            return null;
        }
        return this.A01.A00();
    }

    @Override // p000X.C4J1
    public /* bridge */ /* synthetic */ void DDB(Object obj) {
        S1H s1h = (S1H) obj;
        if (AnonymousClass001.A1U(this.A00.get())) {
            return;
        }
        this.A01.DDB(s1h);
    }
}
