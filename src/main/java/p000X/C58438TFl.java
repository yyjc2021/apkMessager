package p000X;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.TFl */
/* loaded from: classes11.dex */
public final class C58438TFl {
    public final AbstractC57226SjD A00;
    public final Map A01;
    public final boolean A02;

    public C58438TFl(AbstractC57226SjD abstractC57226SjD, Map map, boolean z) {
        Map mapUnmodifiableMap;
        this.A02 = z;
        this.A00 = abstractC57226SjD;
        if (map == null) {
            mapUnmodifiableMap = Collections.emptyMap();
        } else {
            HashMap mapA0w = AnonymousClass001.A0w();
            mapA0w.putAll(map);
            mapUnmodifiableMap = Collections.unmodifiableMap(mapA0w);
        }
        this.A01 = mapUnmodifiableMap;
    }

    public boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof C58438TFl) {
                C58438TFl c58438TFl = (C58438TFl) obj;
                if (this.A02 != c58438TFl.A02 || !this.A00.equals(c58438TFl.A00) || !this.A01.equals(c58438TFl.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass002.A03(this.A00, (527 + (this.A02 ? 1231 : 1237)) * 31) + this.A01.hashCode();
    }
}
