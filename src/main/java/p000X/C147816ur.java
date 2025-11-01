package p000X;

import com.facebook.fbservice.service.OperationResult;
import com.facebook.xapp.messaging.emoji.service.FetchRecentEmojiResult;
import com.google.common.base.Function;

/* renamed from: X.6ur, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C147816ur implements Function {
    public static final C147816ur A00 = new C147816ur();

    @Override // com.google.common.base.Function
    public /* bridge */ /* synthetic */ Object apply(Object obj) {
        OperationResult operationResult = (OperationResult) obj;
        if (operationResult != null) {
            return ((FetchRecentEmojiResult) operationResult.A09()).A00;
        }
        throw C18N.A0j();
    }
}
