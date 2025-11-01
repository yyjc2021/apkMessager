package p000X;

import com.facebook.fbservice.service.OperationResult;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.service.model.FetchThreadResult;
import kotlin.jvm.functions.Function1;

/* loaded from: classes7.dex */
public final class HKT extends C0RQ implements Function1 {
    public static final HKT A00 = new HKT();

    public HKT() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        OperationResult operationResult = (OperationResult) obj;
        if (operationResult == null) {
            throw AnonymousClass001.A0T("!");
        }
        FetchThreadResult fetchThreadResult = (FetchThreadResult) operationResult.A0A();
        if (fetchThreadResult == null) {
            throw AnonymousClass001.A0T("!");
        }
        ThreadSummary threadSummary = fetchThreadResult.A05;
        if (threadSummary != null) {
            return threadSummary;
        }
        throw AnonymousClass001.A0T("!");
    }
}
