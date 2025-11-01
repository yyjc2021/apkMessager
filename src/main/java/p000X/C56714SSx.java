package p000X;

import com.meta.foa.performancelogging.FOAMessagingPerformanceLoggerImplInterface;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.SSx, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C56714SSx extends AbstractC56275RzR implements InterfaceC60206UDl {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public OGO A05;
    public C41585Jk1 A06;
    public C57721Stw A07;
    public TBO A08;
    public AbstractC56274RzQ A09;
    public C142236l4 A0A;
    public List A0B;

    public static final void A00(C56714SSx c56714SSx, String str, long j) {
        Iterator it = c56714SSx.A0B.iterator();
        while (it.hasNext()) {
            c56714SSx.markerAnnotate((C142236l4) it.next(), str, j);
        }
    }

    public static final void A01(C56714SSx c56714SSx, String str, String str2) {
        Iterator it = c56714SSx.A0B.iterator();
        while (it.hasNext()) {
            c56714SSx.markerAnnotate((C142236l4) it.next(), str, str2);
        }
    }

    public static final void A06(C56714SSx c56714SSx, String str, boolean z) {
        Iterator it = c56714SSx.A0B.iterator();
        while (it.hasNext()) {
            c56714SSx.markerAnnotate((C142236l4) it.next(), str, z);
        }
    }

    private final void A07(String str, int i) {
        Iterator it = this.A0B.iterator();
        while (it.hasNext()) {
            markerAnnotate((C142236l4) it.next(), str, i);
        }
    }

    public final void A09(short s) {
        C142236l4 c142236l4 = this.A0A;
        C24750yX.A0G(c142236l4, 0);
        FOAMessagingPerformanceLoggerImplInterface fOAMessagingPerformanceLoggerImplInterface = super.A01;
        if (fOAMessagingPerformanceLoggerImplInterface.isMarkerOn(c142236l4)) {
            A07("total_delta_handled", this.A02);
            A07("total_delta_no_match", this.A03);
            A07("total_delta_dropped_failure", this.A00);
            A07("total_delta_dropped_ok", this.A01);
            A07("total_delta_unsupported", this.A04);
            if (this.A07 != null) {
                A06(this, "is_app_backgrounded_debugging_on_end", false);
            }
            A01(this, "end_reason", "no_sync");
            if (s == 3) {
                fOAMessagingPerformanceLoggerImplInterface.fail(c142236l4, "failure", this);
            } else if (s == 113) {
                fOAMessagingPerformanceLoggerImplInterface.timeout(c142236l4, "timeout", this);
            } else {
                fOAMessagingPerformanceLoggerImplInterface.succeed(c142236l4, null, null, this);
            }
            AbstractC56274RzQ abstractC56274RzQ = this.A09;
            if (abstractC56274RzQ != null) {
                abstractC56274RzQ.onLoggerEnded(this, null);
            }
            this.A09 = null;
        }
    }

    @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLogger
    public Integer getInstanceKey() {
        return Integer.valueOf(this.A0A.A06);
    }

    @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLogger
    public EnumC142226l3 getMarkerStatus() {
        C142236l4 c142236l4 = this.A0A;
        return AbstractC56275RzR.A02(this, c142236l4).getMarkerStatus(c142236l4);
    }

    @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLogger
    public Long getStartTimestamp() {
        return this.A0A.A02;
    }

    @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLogger
    public boolean isMarkerOn() {
        C142236l4 c142236l4 = this.A0A;
        return AbstractC56275RzR.A02(this, c142236l4).isMarkerOn(c142236l4);
    }

    @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLogger
    public void onAppBackgrounded(long j) {
    }

    @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLogger
    public void onEndFlowCancel(String str) {
    }

    @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLogger
    public void onEndFlowFail(String str) {
    }

    @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLogger
    public void onEndFlowTimeout(String str) {
    }

    @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLogger
    public void onLogClickEnd() {
    }
}
