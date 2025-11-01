package p000X;

import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.1J1, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1J1 {
    public static final AtomicReference A01 = new AtomicReference(new C1J1(null));
    public final C1J5 A00;

    public C1J1(C1J5 c1j5) {
        this.A00 = c1j5;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C1J1) && C24750yX.areEqual(this.A00, ((C1J1) obj).A00));
    }

    public int hashCode() {
        C1J5 c1j5 = this.A00;
        if (c1j5 == null) {
            return 0;
        }
        return c1j5.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("AppState(firstRunInfo=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }

    public C1J1() {
        this(null);
    }
}
