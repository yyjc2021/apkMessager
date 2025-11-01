package p000X;

import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function0;

/* renamed from: X.ReJ */
/* loaded from: classes10.dex */
public final class C55267ReJ extends C0RQ implements Function0 {
    public final /* synthetic */ String $data;
    public final /* synthetic */ Boolean $isStart;
    public final /* synthetic */ C142236l4 $marker;
    public final /* synthetic */ String $name;
    public final /* synthetic */ long $timestamp;
    public final /* synthetic */ RGt this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C55267ReJ(RGt rGt, C142236l4 c142236l4, Boolean bool, String str, String str2, long j) {
        super(0);
        this.this$0 = rGt;
        this.$name = str;
        this.$isStart = bool;
        this.$timestamp = j;
        this.$marker = c142236l4;
        this.$data = str2;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0055  */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke() {
        String strA00;
        Integer num;
        Long l;
        RGt rGt;
        int i;
        String indexPostfix = this.this$0.getIndexPostfix(this.$name, this.$isStart, this.$timestamp);
        if (indexPostfix != null) {
            if (C18O.A1Y(this.$isStart, true)) {
                num = C0RG.A00;
            } else if (C18O.A1Y(this.$isStart, false)) {
                num = C0RG.A01;
            } else {
                strA00 = "";
                String strA0k = AbstractC10760Rg.A0k(this.$name, indexPostfix, strA00);
                LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = this.this$0.A00;
                C142236l4 c142236l4 = this.$marker;
                lightweightQuickPerformanceLogger.markerPoint(c142236l4.A08.A00, c142236l4.A06, strA0k, this.$data, this.$timestamp, TimeUnit.MILLISECONDS);
                this.this$0.annotateRepeatablePoints(this.$marker, this.$name);
                C142236l4 c142236l42 = this.$marker;
                l = c142236l42.A02;
                if (l != null) {
                    rGt = this.this$0;
                } else {
                    long j = this.$timestamp;
                    rGt = this.this$0;
                    i = j < l.longValue() ? 1413 : 1392;
                }
                rGt.markerAnnotate(c142236l42, AbstractC93724aA.A00(i), true);
            }
            strA00 = AbstractC142296lA.A00(num);
            String strA0k2 = AbstractC10760Rg.A0k(this.$name, indexPostfix, strA00);
            LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger2 = this.this$0.A00;
            C142236l4 c142236l43 = this.$marker;
            lightweightQuickPerformanceLogger2.markerPoint(c142236l43.A08.A00, c142236l43.A06, strA0k2, this.$data, this.$timestamp, TimeUnit.MILLISECONDS);
            this.this$0.annotateRepeatablePoints(this.$marker, this.$name);
            C142236l4 c142236l422 = this.$marker;
            l = c142236l422.A02;
            if (l != null) {
            }
            rGt.markerAnnotate(c142236l422, AbstractC93724aA.A00(i), true);
        }
        return C0Es.A00;
    }
}
