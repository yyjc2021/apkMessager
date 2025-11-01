package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.3GK, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C3GK {
    public final Map A00;

    @NeverInline
    public C3GK(C45H c45h) {
        ArrayList arrayListAq7 = c45h.Aq7();
        int size = arrayListAq7.size();
        HashMap map = new HashMap(size);
        for (int i = 0; i < size; i++) {
            AnonymousClass001.A1E(arrayListAq7.get(i), map, i);
        }
        this.A00 = map;
    }
}
