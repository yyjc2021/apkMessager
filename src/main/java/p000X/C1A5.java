package p000X;

import java.lang.ref.Reference;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.1A5, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1A5 {
    public final ConcurrentHashMap A01 = new ConcurrentHashMap();
    public final ConcurrentHashMap A00 = new ConcurrentHashMap();

    public final Object A00(String str) {
        Reference reference = (Reference) this.A01.get(str);
        if (reference != null) {
            return reference.get();
        }
        return null;
    }
}
