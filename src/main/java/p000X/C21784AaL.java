package p000X;

import com.facebook.fbservice.service.OperationResult;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;

/* renamed from: X.AaL, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21784AaL extends C0RQ implements Function1 {
    public static final C21784AaL A00 = new C21784AaL();

    public C21784AaL() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        OperationResult operationResult = (OperationResult) obj;
        if (operationResult == null) {
            throw AnonymousClass001.A0O();
        }
        ArrayList arrayListA0D = operationResult.A0D();
        if (arrayListA0D.size() == 1) {
            return arrayListA0D.get(0);
        }
        throw C18N.A0k();
    }
}
