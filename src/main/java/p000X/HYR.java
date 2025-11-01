package p000X;

import java.util.Map;

/* loaded from: classes8.dex */
public final class HYR implements InterfaceC44377Kvf {
    public final Map A00;

    public /* synthetic */ HYR(Map map) {
        this.A00 = map;
    }

    @Override // p000X.InterfaceC44377Kvf
    public AbstractC36927Hfd DEX(LEE lee) {
        return (AbstractC36927Hfd) this.A00.get(lee.A01());
    }

    public boolean equals(Object obj) {
        return (obj instanceof HYR) && C24750yX.areEqual(this.A00, ((HYR) obj).A00);
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        Map map = this.A00;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Snapshot(snapshot=");
        return AnonymousClass001.A0a(map, sbA0k);
    }
}
