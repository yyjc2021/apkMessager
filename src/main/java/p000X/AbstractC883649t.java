package p000X;

import java.util.Map;

/* renamed from: X.49t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC883649t extends C4IG implements Map.Entry {
    public abstract Map.Entry A02();

    public boolean equals(Object object) {
        return A02().equals(object);
    }

    @Override // java.util.Map.Entry
    public Object getKey() {
        return A02().getKey();
    }

    @Override // java.util.Map.Entry
    public Object getValue() {
        return A02().getValue();
    }

    @Override // java.util.Map.Entry
    public int hashCode() {
        return A02().hashCode();
    }

    public Object setValue(Object value) {
        return A02().setValue(value);
    }
}
