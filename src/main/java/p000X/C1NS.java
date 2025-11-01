package p000X;

import com.facebook.fbservice.service.OperationResult;
import com.google.common.collect.ImmutableSet;
import java.util.Map;

/* renamed from: X.1NS, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1NS implements C45P {
    @Override // p000X.C45P
    public OperationResult Bk6(ImmutableSet immutableSet, Map map) throws C682939k {
        if (map.isEmpty()) {
            throw new C682939k(immutableSet);
        }
        return OperationResult.A00;
    }
}
