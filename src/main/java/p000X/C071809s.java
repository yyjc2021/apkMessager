package p000X;

import java.util.NoSuchElementException;

/* renamed from: X.09s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C071809s {
    public static final C071809s A01 = new C071809s();
    public final Object A00;

    public Object A00() {
        Object obj = this.A00;
        if (obj != null) {
            return obj;
        }
        throw new NoSuchElementException("No value present");
    }

    public String toString() {
        Object obj = this.A00;
        return obj != null ? String.format("Optional[%s]", obj) : "Optional.empty";
    }

    public C071809s(Object obj) {
        obj.getClass();
        this.A00 = obj;
    }

    public C071809s() {
        this.A00 = null;
    }
}
