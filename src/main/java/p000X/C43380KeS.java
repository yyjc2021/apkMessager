package p000X;

import android.os.Handler;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.KeS */
/* loaded from: classes8.dex */
public final class C43380KeS extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f2548$t;
    public final long A00;
    public final long A01;
    public final Object A02;
    public final Object A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43380KeS(int i, long j, long j2, Object obj, Object obj2) {
        super(0);
        this.f2548$t = i;
        this.A03 = obj;
        this.A00 = j;
        this.A01 = j2;
        this.A02 = obj2;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        Handler handler;
        Runnable runnableC42950KSc;
        long j;
        switch (this.f2548$t) {
            case 0:
                AbstractC56446S6v abstractC56446S6v = (AbstractC56446S6v) this.A03;
                AbstractC56446S6v.A00(abstractC56446S6v).A02 = false;
                AbstractC56446S6v.A00(abstractC56446S6v).A00 = this.A00;
                AbstractC56446S6v.A00(abstractC56446S6v).A01 = this.A01;
                Function1 function1BBU = ((C58726Tbd) this.A02).A00.BBU();
                if (function1BBU != null) {
                    function1BBU.invoke(AbstractC56446S6v.A00(abstractC56446S6v));
                    break;
                }
                break;
            case 1:
                C2JG c2jg = (C2JG) this.A02;
                int iOrdinal = ((EnumC39742IuB) c2jg.A00()).ordinal();
                if (iOrdinal == 0) {
                    C38512IOf c38512IOf = (C38512IOf) this.A03;
                    InterfaceC89594Fw interfaceC89594Fw = C38512IOf.A02;
                    handler = c38512IOf.A00;
                    runnableC42950KSc = new RunnableC42950KSc(c2jg);
                    j = this.A01;
                } else {
                    if (iOrdinal != 1) {
                        throw C18N.A16();
                    }
                    C38512IOf c38512IOf2 = (C38512IOf) this.A03;
                    InterfaceC89594Fw interfaceC89594Fw2 = C38512IOf.A02;
                    handler = c38512IOf2.A00;
                    runnableC42950KSc = new RunnableC42951KSd(c2jg);
                    j = this.A00;
                }
                handler.postDelayed(runnableC42950KSc, j);
                return null;
            default:
                RGt rGt = (RGt) this.A03;
                C142236l4 c142236l4 = (C142236l4) this.A02;
                if (rGt.A06(EnumC142226l3.A06, c142236l4)) {
                    LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = rGt.A00;
                    int i = c142236l4.A08.A00;
                    int i2 = c142236l4.A06;
                    Long l = c142236l4.A02;
                    lightweightQuickPerformanceLogger.markerStartWithCancelPolicy(i, false, i2, l != null ? l.longValue() : this.A00, TimeUnit.MILLISECONDS);
                    rGt.A00.withMarker(i, i2).setSurviveUserSwitch(false);
                    rGt.A03.add(Integer.valueOf(i));
                    rGt.addMarkerPointsForStart(c142236l4, this.A01, this.A00);
                    break;
                }
                break;
        }
        return C0Es.A00;
    }
}
