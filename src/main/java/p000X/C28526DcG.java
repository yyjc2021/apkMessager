package p000X;

import com.facebook.graphql.executor.GraphQLResult;
import com.facebook.quicklog.QuickPerformanceLogger;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* renamed from: X.DcG, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28526DcG implements C4LW {

    /* renamed from: $t */
    public final int f1390$t;
    public final int A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final String A04;

    public C28526DcG(QuickPerformanceLogger quickPerformanceLogger, String str, Function0 function0, Function0 function02, int i, int i2) {
        this.f1390$t = i2;
        this.A03 = quickPerformanceLogger;
        this.A00 = i;
        this.A02 = function0;
        this.A04 = str;
        this.A01 = function02;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        String str;
        int i;
        if (this.f1390$t != 0) {
            ((QuickPerformanceLogger) this.A03).markerEnd(89336617, this.A00, (short) 3);
            AbstractC22356AkH.A1S(this.A01);
            str = this.A04;
            i = 589441590;
        } else {
            C24750yX.A0G(th, 0);
            ((QuickPerformanceLogger) this.A03).markerEnd(89340499, this.A00, (short) 3);
            AbstractC22356AkH.A1S(this.A01);
            str = this.A04;
            i = 589444797;
        }
        InterfaceC09250Jq interfaceC09250JqACl = C18P.A0X().ACl(C18M.A00(448), i);
        interfaceC09250JqACl.A8c("surface", str);
        interfaceC09250JqACl.CxF(th);
        interfaceC09250JqACl.report();
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0019  */
    @Override // p000X.C4LW
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        short s;
        int i;
        List list;
        short s2;
        List list2;
        int i2 = this.f1390$t;
        GraphQLResult graphQLResult = (GraphQLResult) obj;
        QuickPerformanceLogger quickPerformanceLogger = (QuickPerformanceLogger) this.A03;
        int i3 = this.A00;
        if (i2 != 0) {
            if (graphQLResult == null || (list2 = graphQLResult.A04) == null) {
                s2 = 2;
                quickPerformanceLogger.markerEnd(89336617, i3, s2);
                AbstractC22356AkH.A1S(this.A02);
                i = 589441590;
            } else {
                s2 = 3;
                if (!AbstractC165607oQ.A1b(list2)) {
                }
                quickPerformanceLogger.markerEnd(89336617, i3, s2);
                AbstractC22356AkH.A1S(this.A02);
                i = 589441590;
            }
        } else if (graphQLResult == null || (list = graphQLResult.A04) == null) {
            s = 2;
            quickPerformanceLogger.markerEnd(89340499, i3, s);
            AbstractC22356AkH.A1S(this.A02);
            i = 589444797;
        } else {
            s = 3;
            if (!AbstractC165607oQ.A1b(list)) {
            }
            quickPerformanceLogger.markerEnd(89340499, i3, s);
            AbstractC22356AkH.A1S(this.A02);
            i = 589444797;
        }
        AbstractC48457N5x.A01(graphQLResult, this.A04, i);
    }
}
