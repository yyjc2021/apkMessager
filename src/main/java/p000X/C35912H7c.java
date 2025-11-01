package p000X;

import com.facebook.fbservice.service.OperationResult;
import com.facebook.messaging.service.model.FetchMessagesContextResult;
import com.facebook.messaging.service.model.FetchMoreMessagesResult;
import com.google.common.base.Function;

/* renamed from: X.H7c, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35912H7c implements Function {
    public static final C35912H7c A00 = new C35912H7c();

    @Override // com.google.common.base.Function
    public /* bridge */ /* synthetic */ Object apply(Object obj) {
        FetchMessagesContextResult fetchMessagesContextResult = (FetchMessagesContextResult) obj;
        if (fetchMessagesContextResult != null) {
            return OperationResult.A01(new FetchMoreMessagesResult(fetchMessagesContextResult.A01, fetchMessagesContextResult.A02, fetchMessagesContextResult.A00));
        }
        throw AnonymousClass001.A0O();
    }
}
