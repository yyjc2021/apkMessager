package p000X;

import java.util.Set;

/* renamed from: X.6Cc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C130486Cc extends C0JW {
    public static final C130486Cc A01 = new C130486Cc(C18170lm.A00);
    public final Set A00;

    public C130486Cc(Set set) {
        this.A00 = set;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C130486Cc) && C24750yX.areEqual(this.A00, ((C130486Cc) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public C130486Cc() {
        this(C18170lm.A00);
    }
}
