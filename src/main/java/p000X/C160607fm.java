package p000X;

import com.facebook.fbservice.service.OperationResult;
import kotlin.jvm.functions.Function1;

/* renamed from: X.7fm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C160607fm extends C0RQ implements Function1 {
    public static final C160607fm A00 = new C160607fm();

    public C160607fm() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        OperationResult operationResult = (OperationResult) obj;
        if (operationResult != null) {
            return operationResult.A09();
        }
        throw AnonymousClass001.A0O();
    }
}
