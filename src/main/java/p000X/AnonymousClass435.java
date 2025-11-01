package p000X;

import com.facebook.http.interfaces.RequestPriority;

/* renamed from: X.435, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class AnonymousClass435 {
    public static final RequestPriority A00(EnumC49262Fc enumC49262Fc) {
        int iOrdinal = enumC49262Fc.ordinal();
        if (iOrdinal == 2) {
            return RequestPriority.INTERACTIVE;
        }
        if (iOrdinal == 1) {
            return RequestPriority.NON_INTERACTIVE;
        }
        if (iOrdinal == 0) {
            return RequestPriority.CAN_WAIT;
        }
        throw AnonymousClass001.A0q(AnonymousClass001.A0Z(enumC49262Fc, "Unrecognized priority: ", AnonymousClass001.A0k()));
    }
}
