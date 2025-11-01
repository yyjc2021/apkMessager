package p000X;

import com.facebook.fbservice.service.OperationResult;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.service.model.FetchThreadResult;
import kotlin.jvm.functions.Function1;

/* renamed from: X.5S2, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5S2 extends C0RQ implements Function1 {
    public static final C5S2 A00 = new C5S2();

    public C5S2() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        ThreadSummary threadSummary;
        OperationResult operationResult = (OperationResult) obj;
        if (operationResult == null) {
            throw AnonymousClass001.A0T("!");
        }
        FetchThreadResult fetchThreadResult = (FetchThreadResult) operationResult.A0A();
        if (fetchThreadResult == null || (threadSummary = fetchThreadResult.A05) == null) {
            throw AnonymousClass001.A0T("!");
        }
        return threadSummary;
    }
}
