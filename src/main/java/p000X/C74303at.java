package p000X;

/* renamed from: X.3at, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C74303at implements C0LO {
    public ThreadLocal A00;

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C74303at) && C24750yX.areEqual(this.A00, ((C74303at) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ThreadLocalKey(threadLocal=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
