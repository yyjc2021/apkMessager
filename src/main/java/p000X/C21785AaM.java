package p000X;

import com.facebook.fbservice.service.OperationResult;
import kotlin.jvm.functions.Function1;

/* renamed from: X.AaM, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21785AaM extends C0RQ implements Function1 {
    public static final C21785AaM A00 = new C21785AaM();

    public C21785AaM() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        OperationResult operationResult = (OperationResult) obj;
        if (operationResult != null) {
            return operationResult.A0D();
        }
        throw AnonymousClass001.A0O();
    }
}
