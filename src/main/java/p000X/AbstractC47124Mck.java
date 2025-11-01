package p000X;

import com.google.common.base.Objects;

/* renamed from: X.Mck, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47124Mck {
    public static InterfaceC50449OTe A00(Object obj, InterfaceC50449OTe[] interfaceC50449OTeArr) {
        for (InterfaceC50449OTe interfaceC50449OTe : interfaceC50449OTeArr) {
            if (Objects.equal(interfaceC50449OTe.getValue(), obj)) {
                return interfaceC50449OTe;
            }
        }
        return null;
    }
}
