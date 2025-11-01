package p000X;

import com.facebook.fbservice.service.OperationResult;
import com.facebook.messaging.media.folder.LocalMediaFolderResult;
import com.google.common.base.Function;
import com.google.common.collect.ImmutableList;
import java.util.Collection;

/* loaded from: classes7.dex */
public final class H74 implements Function {
    @Override // com.google.common.base.Function
    public /* bridge */ /* synthetic */ Object apply(Object obj) {
        OperationResult operationResult = (OperationResult) obj;
        ImmutableList.Builder builder = ImmutableList.builder();
        if (operationResult != null) {
            C4GG it = ((LocalMediaFolderResult) operationResult.A09()).A00.iterator();
            while (it.hasNext()) {
                builder.add(it.next());
            }
        }
        return ImmutableList.copyOf((Collection) builder.build());
    }
}
