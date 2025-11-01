package p000X;

import java.util.Map;

/* renamed from: X.4b7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C94274b7 {
    public final Map A00;

    public C94274b7(Map map) {
        this.A00 = map;
    }

    public boolean equals(Object obj) {
        Map map;
        Map map2;
        return this == obj || (obj != null && getClass() == obj.getClass() && ((map = this.A00) == (map2 = ((C94274b7) obj).A00) || (map != null && map.equals(map2))));
    }

    public int hashCode() {
        Map map = this.A00;
        if (map == null) {
            return 0;
        }
        return map.hashCode();
    }
}
