package p000X;

import java.util.Map;

/* loaded from: classes8.dex */
public final class HYS {
    public final Map A00;

    public HYS(Map map) {
        C24750yX.A0G(map, 1);
        this.A00 = map;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof HYS) && C24750yX.areEqual(this.A00, ((HYS) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Snapshot(memorySnapshot=");
        Map map = this.A00;
        StringBuilder sbA0k2 = AnonymousClass001.A0k();
        sbA0k2.append("Snapshot(snapshot=");
        sbA0k2.append(map);
        sbA0k.append((Object) AnonymousClass001.A0g(sbA0k2, ')'));
        return AnonymousClass001.A0g(sbA0k, ')');
    }
}
