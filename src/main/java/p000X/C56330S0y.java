package p000X;

import com.facebook.quicklog.QuickEventImpl;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.S0y, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C56330S0y implements C4J1 {
    public long A00;
    public C56326S0u A01;
    public S1I A02;
    public AtomicInteger A03;

    public S1H A00() {
        int andIncrement = this.A03.getAndIncrement();
        C56326S0u c56326S0u = this.A01;
        if (!c56326S0u.A04) {
            throw AnonymousClass001.A0T("accessing before initialized");
        }
        if (C56326S0u.A0I != Thread.currentThread()) {
            S1I s1i = c56326S0u.A01;
            if (s1i == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            s1i.sendMessage(s1i.obtainMessage(0, andIncrement, 0));
        } else {
            c56326S0u.A03(andIncrement);
        }
        S1H s1h = new S1H(c56326S0u.A02(), andIncrement);
        S1I s1i2 = this.A02;
        s1i2.sendMessageDelayed(s1i2.obtainMessage(2, s1h), this.A00);
        return s1h;
    }

    @Override // p000X.C4J1
    /* renamed from: A01, reason: merged with bridge method [inline-methods] */
    public void DDB(S1H s1h) {
        if (s1h != null) {
            int i = s1h.A00;
            this.A02.removeMessages(2, s1h);
            C56326S0u c56326S0u = this.A01;
            if (!c56326S0u.A04) {
                throw AnonymousClass001.A0T("accessing before initialized");
            }
            S1I s1i = c56326S0u.A01;
            if (s1i == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            s1i.sendMessage(s1i.obtainMessage(1, i, 0));
        }
    }

    @Override // p000X.C4J1
    public /* bridge */ /* synthetic */ ListenableFuture ANI(QuickEventImpl quickEventImpl, Object obj, Object obj2) {
        S1H s1h = (S1H) obj;
        C56329S0x c56329S0x = (C56329S0x) obj2;
        C24750yX.A0G(quickEventImpl, 0);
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
                E e = immutableList2.get(size2);
                C24750yX.A0C(e);
                sbA0k2.append(AnonymousClass001.A01(e));
            }
            quickEventImpl.B04().A07("responsiveness.stall.end_times", sbA0k.toString());
            quickEventImpl.B04().A07("responsiveness.stall.durations", sbA0k2.toString());
            TML tml = c56329S0x2.A00;
            TML tml2 = c56329S0x.A00;
            if (tml != null && tml2 != null) {
                tml2.A00(quickEventImpl, tml);
            }
        }
        ListenableFuture listenableFuture = C1FJ.A01;
        C24750yX.A0C(listenableFuture);
        return listenableFuture;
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
        return this.A01.A02();
    }

    @Override // p000X.C4J1
    public /* bridge */ /* synthetic */ Object DBb(int i, int i2) {
        return A00();
    }
}
