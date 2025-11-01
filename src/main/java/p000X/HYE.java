package p000X;

import java.util.Map;

/* loaded from: classes8.dex */
public final class HYE {
    public final Map A00;

    public HYE(Map map) {
        this.A00 = map;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof HYE) && C24750yX.areEqual(this.A00, ((HYE) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("BloksFunctionTable(entries=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
