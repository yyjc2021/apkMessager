package p000X;

import java.util.Map;

/* renamed from: X.6CY, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6CY extends C0JW {
    public static final C6CY A01 = new C6CY(C05A.A0E());
    public final Map A00;

    public C6CY(Map map) {
        C24750yX.A0G(map, 1);
        this.A00 = map;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C6CY) && C24750yX.areEqual(this.A00, ((C6CY) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MediaDownloadControlStatuses(statuses=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }

    public C6CY() {
        this(C05A.A0E());
    }
}
