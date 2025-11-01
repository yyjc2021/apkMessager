package p000X;

import java.security.GeneralSecurityException;
import java.util.Map;

/* renamed from: X.Psv, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C52760Psv {
    public Map A00;
    public Map A01;

    public Object A00(Enum protoEnum) throws GeneralSecurityException {
        Object obj = this.A00.get(protoEnum);
        if (obj != null) {
            return obj;
        }
        throw AbstractC50865Og0.A14(protoEnum, "Unable to convert proto enum: ", AnonymousClass001.A0k());
    }
}
