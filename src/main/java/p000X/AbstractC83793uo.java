package p000X;

import com.google.common.collect.ImmutableSet;

/* renamed from: X.3uo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC83793uo {
    public abstract ImmutableSet A00();

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC83793uo) {
            return A00().equals(((AbstractC83793uo) obj).A00());
        }
        return false;
    }

    public final int hashCode() {
        return A00().hashCode();
    }

    public final String toString() {
        return A00().toString();
    }
}
