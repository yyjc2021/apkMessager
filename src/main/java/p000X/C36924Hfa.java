package p000X;

import java.util.Map;

/* renamed from: X.Hfa, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36924Hfa {
    public final Map A00;

    public C36924Hfa(Map map) {
        this.A00 = map;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C36924Hfa) && C24750yX.areEqual(this.A00, ((C36924Hfa) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("BloksComponentQueryParseResult(components=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
