package p000X;

import java.io.Serializable;

/* renamed from: X.0DF, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0DF implements C0K4, Serializable {
    public final Object value;

    @Override // p000X.C0K4
    public Object getValue() {
        return this.value;
    }

    @Override // p000X.C0K4
    public boolean isInitialized() {
        return true;
    }

    public String toString() {
        return String.valueOf(this.value);
    }

    public C0DF(Object obj) {
        this.value = obj;
    }
}
