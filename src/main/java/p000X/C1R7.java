package p000X;

import android.content.Context;
import com.facebook.inject.FbInjector;

/* renamed from: X.1R7 */
/* loaded from: classes2.dex */
public final class C1R7 {
    public static final C4DX A00(C1R8 c1r8) {
        int i;
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        if (contextA00 == null) {
            C24750yX.A08();
            throw C0RU.createAndThrow();
        }
        C28231Dh.A01(contextA00, 16606);
        Object objA01 = (C1EX) C28231Dh.A01(contextA00, 16476);
        int iOrdinal = c1r8.ordinal();
        if (iOrdinal == 2) {
            i = 16473;
        } else {
            if (iOrdinal != 3) {
                if (iOrdinal != 1) {
                    throw AnonymousClass001.A0L("Unknown broadcast manager type!");
                }
                return (C4DX) objA01;
            }
            i = 16607;
        }
        objA01 = C28231Dh.A01(contextA00, i);
        return (C4DX) objA01;
    }
}
