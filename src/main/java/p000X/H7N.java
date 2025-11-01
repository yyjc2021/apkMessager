package p000X;

import com.facebook.contacts.server.FetchContactsResult;
import com.facebook.fbservice.service.OperationResult;
import com.google.common.base.Function;
import com.google.common.collect.ImmutableList;

/* loaded from: classes7.dex */
public final class H7N implements Function {
    public static final H7N A00 = new H7N();

    @Override // com.google.common.base.Function
    public /* bridge */ /* synthetic */ Object apply(Object obj) {
        OperationResult operationResult = (OperationResult) obj;
        C24750yX.A0F(operationResult);
        ImmutableList immutableList = ((FetchContactsResult) operationResult.A09()).A01;
        if (immutableList.isEmpty()) {
            return null;
        }
        return C18N.A0p(immutableList);
    }
}
