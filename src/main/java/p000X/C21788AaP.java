package p000X;

import com.facebook.fbservice.service.OperationResult;
import kotlin.jvm.functions.Function1;

/* renamed from: X.AaP, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21788AaP extends C0RQ implements Function1 {
    public static final C21788AaP A00 = new C21788AaP();

    public C21788AaP() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        OperationResult operationResult = (OperationResult) obj;
        if (operationResult != null) {
            return operationResult.A09();
        }
        throw AnonymousClass001.A0P("Required value was null.");
    }
}
