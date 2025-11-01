package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.rsys.transport.gen.MetricIdentifiers;
import com.facebook.webrtc.lite.SignalingHandler;

/* renamed from: X.LCl */
/* loaded from: classes9.dex */
public final class C44919LCl {
    public static final C44919LCl $redex_init_class = null;
    public FbUserSession A00;
    public C1Ae A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public C273418w A08;
    public C273418w A09;
    public C8RC A0A;
    public C4A5 A0B;
    public SignalingHandler A0C;

    static {
        C20050pB.loadLibrary("rtcsignalinglitejni");
    }

    public static final MetricIdentifiers A00(C44919LCl c44919LCl, Long l) {
        if (l != null) {
            C125785w0 c125785w0 = (C125785w0) C273418w.A0D(c44919LCl.A07);
            long jLongValue = l.longValue();
            C125795w1 c125795w1 = c125785w0.A01;
            MetricIdentifiers metricIdentifiers = (MetricIdentifiers) c125795w1.A01.get(Long.valueOf(jLongValue));
            if (metricIdentifiers != null) {
                return new MetricIdentifiers(l, metricIdentifiers.transactionId, metricIdentifiers.sharedCallId, metricIdentifiers.localCallId, metricIdentifiers.messageType);
            }
        }
        return new MetricIdentifiers(l, null, null, null, null);
    }
}
