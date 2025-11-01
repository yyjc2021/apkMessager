package p000X;

import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import com.facebook.quicklog.QuickPerformanceLoggerProvider;
import com.meta.foa.performancelogging.s2s.FOAMessagingSendToSentLogger;
import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ScheduledFuture;

/* renamed from: X.RzS */
/* loaded from: classes11.dex */
public abstract class AbstractC56276RzS extends AbstractC56275RzR implements FOAMessagingSendToSentLogger {
    public AbstractC56274RzQ A00;
    public final C142236l4 A01;
    public final Object A02;
    public final Map A03;
    public volatile ScheduledFuture A04;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AbstractC56276RzS(AbstractC56274RzQ abstractC56274RzQ, C142236l4 c142236l4, Object obj, Map map) {
        LightweightQuickPerformanceLogger qPLInstance = QuickPerformanceLoggerProvider.getQPLInstance();
        super(qPLInstance == null ? new AnonymousClass053() : qPLInstance, abstractC56274RzQ, obj, map, 88, false);
        this.A01 = c142236l4;
        this.A00 = abstractC56274RzQ;
        this.A02 = obj;
        this.A03 = C03S.A01(C18N.A17(EnumC142216l2.A02, c142236l4));
    }

    @NeverInline
    public static C142236l4 A01(Iterator it) {
        Map.Entry entry = (Map.Entry) it.next();
        entry.getKey();
        return (C142236l4) entry.getValue();
    }

    public static void A06(AbstractC56276RzS abstractC56276RzS) {
        AbstractC56274RzQ abstractC56274RzQ = abstractC56276RzS.A00;
        if (abstractC56274RzQ != null) {
            abstractC56274RzQ.onLoggerEnded(abstractC56276RzS, abstractC56276RzS.A02);
        }
    }

    @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLogger
    public Integer getInstanceKey() {
        Iterator itA12 = AnonymousClass001.A12(this.A03);
        if (itA12.hasNext()) {
            return Integer.valueOf(A01(itA12).A06);
        }
        return null;
    }

    @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLogger
    public EnumC142226l3 getMarkerStatus() {
        Iterator itA12 = AnonymousClass001.A12(this.A03);
        if (!itA12.hasNext()) {
            return EnumC142226l3.A05;
        }
        C142236l4 c142236l4A01 = A01(itA12);
        return AbstractC56275RzR.A02(this, c142236l4A01).getMarkerStatus(c142236l4A01);
    }

    @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLogger
    public Long getStartTimestamp() {
        Iterator itA12 = AnonymousClass001.A12(this.A03);
        if (itA12.hasNext()) {
            return A01(itA12).A02;
        }
        return null;
    }

    @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLogger
    public boolean isMarkerOn() {
        Iterator itA12 = AnonymousClass001.A12(this.A03);
        if (!itA12.hasNext()) {
            return false;
        }
        C142236l4 c142236l4A01 = A01(itA12);
        return AbstractC56275RzR.A02(this, c142236l4A01).isMarkerOn(c142236l4A01);
    }

    @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLogger
    public void onAppBackgrounded(long j) {
        Iterator itA12 = AnonymousClass001.A12(this.A03);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            entryA13.getKey();
            C142236l4 c142236l4 = (C142236l4) entryA13.getValue();
            if (c142236l4.A0A == C0RG.A01) {
                super.A01.cancelBackground(c142236l4, j, null, this);
                A06(this);
                this.A00 = null;
            } else {
                AbstractC56275RzR.A03(c142236l4, AbstractC142276l8.A00(C0RG.A0Y), this);
            }
        }
    }

    @Override // com.meta.foa.performancelogging.s2s.FOAMessagingSendToSentLogger
    public void onDropFlow() {
        C0CT.A01(32L, "US2S.drop", 1446521257);
        Iterator itA12 = AnonymousClass001.A12(this.A03);
        while (itA12.hasNext()) {
            C142236l4 c142236l4A01 = A01(itA12);
            AbstractC56275RzR.A02(this, c142236l4A01).drop(c142236l4A01, this);
        }
        A06(this);
        this.A00 = null;
        C0CT.A00(32L, -831201554);
    }

    @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLogger
    public void onEndFlowCancel(String str) {
        C0CT.A01(32L, "US2S.cancel", 1369686487);
        Iterator itA12 = AnonymousClass001.A12(this.A03);
        while (itA12.hasNext()) {
            C142236l4 c142236l4A01 = A01(itA12);
            AbstractC56275RzR.A02(this, c142236l4A01).cancel(c142236l4A01, str, this);
        }
        A06(this);
        this.A00 = null;
        ScheduledFuture scheduledFuture = this.A04;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
            this.A04 = null;
        }
        C0CT.A00(32L, -2109838796);
    }

    @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLogger
    public void onEndFlowFail(String str) {
        C24750yX.A0G(str, 0);
        C0CT.A01(32L, "US2S.fail", -48007237);
        Iterator itA12 = AnonymousClass001.A12(this.A03);
        while (itA12.hasNext()) {
            C142236l4 c142236l4A01 = A01(itA12);
            C24750yX.A0G(c142236l4A01, 0);
            super.A01.fail(c142236l4A01, str, this);
        }
        A06(this);
        this.A00 = null;
        ScheduledFuture scheduledFuture = this.A04;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
            this.A04 = null;
        }
        C0CT.A00(32L, -1355425563);
    }

    @Override // com.meta.foa.performancelogging.s2s.FOAMessagingSendToSentLogger
    public void onEndFlowSucceed(String str) {
        C0CT.A01(32L, "US2S.succeed", 835051161);
        Iterator itA12 = AnonymousClass001.A12(this.A03);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            entryA13.getKey();
            C142236l4 c142236l4 = (C142236l4) entryA13.getValue();
            AbstractC56275RzR.A02(this, c142236l4).succeed(c142236l4, str, null, this);
        }
        A06(this);
        this.A00 = null;
        ScheduledFuture scheduledFuture = this.A04;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
            this.A04 = null;
        }
        C0CT.A00(32L, -992364286);
    }

    @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLogger
    public void onEndFlowTimeout(String str) {
        C24750yX.A0G(str, 0);
        C0CT.A01(32L, "US2S.timeout", 850953216);
        Iterator itA12 = AnonymousClass001.A12(this.A03);
        while (itA12.hasNext()) {
            C142236l4 c142236l4A01 = A01(itA12);
            C24750yX.A0G(c142236l4A01, 0);
            super.A01.timeout(c142236l4A01, str, this);
        }
        A06(this);
        this.A00 = null;
        ScheduledFuture scheduledFuture = this.A04;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
            this.A04 = null;
        }
        C0CT.A00(32L, -1587716585);
    }

    @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLogger
    public void onLogClickEnd() {
        Iterator itA12 = AnonymousClass001.A12(this.A03);
        while (itA12.hasNext()) {
            C142236l4 c142236l4A01 = A01(itA12);
            AbstractC56275RzR.A02(this, c142236l4A01).logClickEnd(c142236l4A01);
        }
    }

    public void onStartFlow() {
        AbstractC56274RzQ abstractC56274RzQ = this.A00;
        if (abstractC56274RzQ == null || !abstractC56274RzQ.onLoggerStarted(this, this.A02)) {
            return;
        }
        C0CT.A01(32L, "US2S.start", 2121874726);
        Iterator itA12 = AnonymousClass001.A12(this.A03);
        while (itA12.hasNext()) {
            C142236l4 c142236l4A01 = A01(itA12);
            AbstractC56275RzR.A02(this, c142236l4A01).start(c142236l4A01, this);
        }
        C0CT.A00(32L, 819484173);
    }

    @Override // com.meta.foa.performancelogging.s2s.FOAMessagingSendToSentLogger
    public void onStartFlowWithQPLJoin(C85633yo c85633yo) {
        C24750yX.A0G(c85633yo, 0);
        AbstractC56274RzQ abstractC56274RzQ = this.A00;
        if (abstractC56274RzQ == null || !abstractC56274RzQ.onLoggerStarted(this, this.A02)) {
            return;
        }
        C0CT.A01(32L, "US2S.startWithQPLJoin", -1057987158);
        Iterator itA12 = AnonymousClass001.A12(this.A03);
        while (itA12.hasNext()) {
            C142236l4 c142236l4A01 = A01(itA12);
            C24750yX.A0G(c142236l4A01, 0);
            super.A01.startWithQPLJoin(c142236l4A01, c85633yo, this);
        }
        C0CT.A00(32L, 1702652284);
    }

    @Override // com.meta.foa.performancelogging.s2s.FOAMessagingSendToSentLogger
    public void restartComponentAttribution() {
        Iterator itA12 = AnonymousClass001.A12(this.A03);
        while (itA12.hasNext()) {
            C142236l4 c142236l4 = (C142236l4) ((Map.Entry) itA12.next()).getValue();
            C24750yX.A0G(c142236l4, 0);
            super.A01.restartComponentAttribution(c142236l4);
        }
    }

    @Override // com.meta.foa.performancelogging.s2s.FOAMessagingSendToSentLogger
    public void stopComponentAttribution() {
        Iterator itA12 = AnonymousClass001.A12(this.A03);
        while (itA12.hasNext()) {
            C142236l4 c142236l4 = (C142236l4) ((Map.Entry) itA12.next()).getValue();
            C24750yX.A0G(c142236l4, 0);
            super.A01.stopComponentAttribution(c142236l4);
        }
    }

    @Override // com.meta.foa.performancelogging.s2s.FOAMessagingSendToSentLogger
    public void timeOutS2SAtAppLayer() {
        Iterator itA12 = AnonymousClass001.A12(this.A03);
        while (itA12.hasNext()) {
            markerAnnotate(A01(itA12), "is_time_out_at_app_layer", true);
        }
        onEndFlowTimeout("time_out_at_app_layer");
    }
}
