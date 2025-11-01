package p000X;

import java.util.Map;

/* renamed from: X.6CX, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6CX extends C0JW {
    public static final C6CX A01 = new C6CX(C05A.A0E());
    public final Map A00;

    public C6CX(Map map) {
        this.A00 = map;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C6CX) && C24750yX.areEqual(this.A00, ((C6CX) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("TranslatedMessageStatuses(statuses=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }

    public C6CX() {
        this(C05A.A0E());
    }
}
