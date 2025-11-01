package p000X;

import com.facebook.fbservice.service.OperationResult;
import kotlin.jvm.functions.Function1;

/* renamed from: X.AaN, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21786AaN extends C0RQ implements Function1 {
    public static final C21786AaN A00 = new C21786AaN();

    public C21786AaN() {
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
