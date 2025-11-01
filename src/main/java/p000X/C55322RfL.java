package p000X;

import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import com.facebook.quicklog.QuickPerformanceLogger;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function0;

/* renamed from: X.RfL */
/* loaded from: classes10.dex */
public final class C55322RfL extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f3249$t;
    public final long A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final String A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C55322RfL(AbstractC56275RzR abstractC56275RzR, RGt rGt, C142236l4 c142236l4, String str, int i, long j) {
        super(0);
        this.f3249$t = i;
        this.A03 = rGt;
        this.A02 = c142236l4;
        this.A00 = j;
        this.A04 = str;
        this.A01 = abstractC56275RzR;
    }

    public static void A00(RGt rGt, C142236l4 c142236l4, C55322RfL c55322RfL, long j) {
        rGt.onFinishLogging(c142236l4, j, c55322RfL.A04, false, null, (AbstractC56275RzR) c55322RfL.A01);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        long j;
        LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger;
        int i;
        int i2;
        TimeUnit timeUnit;
        short s;
        LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger2;
        int i3;
        int i4;
        short s2;
        QuickPerformanceLogger quickPerformanceLogger;
        QuickPerformanceLogger quickPerformanceLogger2;
        int i5 = this.f3249$t;
        RGt rGt = (RGt) this.A03;
        C142236l4 c142236l4 = (C142236l4) this.A02;
        switch (i5) {
            case 0:
                long j2 = this.A00;
                rGt.onFinishLogging(c142236l4, j2, this.A04, false, null, (AbstractC56275RzR) this.A01);
                LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger3 = rGt.A00;
                if ((lightweightQuickPerformanceLogger3 instanceof QuickPerformanceLogger) && (quickPerformanceLogger2 = (QuickPerformanceLogger) lightweightQuickPerformanceLogger3) != null) {
                    quickPerformanceLogger2.markerEndForUserFlow(c142236l4.A08.A00, null, c142236l4.A06, (short) 630, j2, TimeUnit.MILLISECONDS);
                    rGt.A06(EnumC142226l3.A04, c142236l4);
                    break;
                }
                break;
            case 1:
                long j3 = this.A00;
                rGt.onFinishLogging(c142236l4, j3, this.A04, false, null, (AbstractC56275RzR) this.A01);
                LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger4 = rGt.A00;
                if ((lightweightQuickPerformanceLogger4 instanceof QuickPerformanceLogger) && (quickPerformanceLogger = (QuickPerformanceLogger) lightweightQuickPerformanceLogger4) != null) {
                    quickPerformanceLogger.markerEndForUserFlow(c142236l4.A08.A00, null, c142236l4.A06, (short) 4, j3, TimeUnit.MILLISECONDS);
                    rGt.A06(EnumC142226l3.A04, c142236l4);
                    break;
                }
                break;
            case 2:
                j = this.A00;
                A00(rGt, c142236l4, this, j);
                lightweightQuickPerformanceLogger = rGt.A00;
                i = c142236l4.A08.A00;
                i2 = c142236l4.A06;
                timeUnit = TimeUnit.MILLISECONDS;
                s = 3;
                lightweightQuickPerformanceLogger.markerEnd(i, i2, s, j, timeUnit);
                rGt.A06(EnumC142226l3.A04, c142236l4);
                break;
            case 3:
                A00(rGt, c142236l4, this, this.A00);
                lightweightQuickPerformanceLogger2 = rGt.A00;
                i3 = c142236l4.A08.A00;
                i4 = c142236l4.A06;
                s2 = 3;
                lightweightQuickPerformanceLogger2.markerEndForUserFlow(i3, i4, s2);
                rGt.A06(EnumC142226l3.A04, c142236l4);
                break;
            case 4:
                A00(rGt, c142236l4, this, this.A00);
                rGt.A00.markerEnd(c142236l4.A08.A00, c142236l4.A06, (short) 12);
                rGt.A06(EnumC142226l3.A04, c142236l4);
                break;
            case 5:
                j = this.A00;
                rGt.onFinishLogging(c142236l4, j, null, false, this.A04, (AbstractC56275RzR) this.A01);
                lightweightQuickPerformanceLogger = rGt.A00;
                i = c142236l4.A08.A00;
                i2 = c142236l4.A06;
                timeUnit = TimeUnit.MILLISECONDS;
                s = 2;
                lightweightQuickPerformanceLogger.markerEnd(i, i2, s, j, timeUnit);
                rGt.A06(EnumC142226l3.A04, c142236l4);
                break;
            case 6:
                j = this.A00;
                A00(rGt, c142236l4, this, j);
                lightweightQuickPerformanceLogger = rGt.A00;
                i = c142236l4.A08.A00;
                i2 = c142236l4.A06;
                timeUnit = TimeUnit.MILLISECONDS;
                s = 113;
                lightweightQuickPerformanceLogger.markerEnd(i, i2, s, j, timeUnit);
                rGt.A06(EnumC142226l3.A04, c142236l4);
                break;
            default:
                A00(rGt, c142236l4, this, this.A00);
                lightweightQuickPerformanceLogger2 = rGt.A00;
                i3 = c142236l4.A08.A00;
                i4 = c142236l4.A06;
                s2 = 113;
                lightweightQuickPerformanceLogger2.markerEndForUserFlow(i3, i4, s2);
                rGt.A06(EnumC142226l3.A04, c142236l4);
                break;
        }
        return C0Es.A00;
    }
}
