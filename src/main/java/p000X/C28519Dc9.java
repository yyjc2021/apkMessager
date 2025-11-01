package p000X;

import com.facebook.graphql.executor.GraphQLResult;
import com.facebook.quicklog.QuickPerformanceLogger;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Dc9, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28519Dc9 implements C4LW {
    public final /* synthetic */ int A00;
    public final /* synthetic */ QuickPerformanceLogger A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ Function0 A03;

    public C28519Dc9(QuickPerformanceLogger quickPerformanceLogger, String str, Function0 function0, int i) {
        this.A01 = quickPerformanceLogger;
        this.A00 = i;
        this.A02 = str;
        this.A03 = function0;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        this.A01.markerEnd(89336187, this.A00, (short) 3);
        Function0 function0 = this.A03;
        if (function0 != null) {
            function0.invoke();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0013  */
    @Override // p000X.C4LW
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        short s;
        List list;
        GraphQLResult graphQLResult = (GraphQLResult) obj;
        QuickPerformanceLogger quickPerformanceLogger = this.A01;
        int i = this.A00;
        if (graphQLResult == null || (list = graphQLResult.A04) == null) {
            s = 2;
        } else {
            s = 3;
            if (!AbstractC165607oQ.A1b(list)) {
            }
        }
        quickPerformanceLogger.markerEnd(89336187, i, s);
        AbstractC48457N5x.A01(graphQLResult, this.A02, 589437641);
    }
}
