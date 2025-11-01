package p000X;

import com.facebook.profilo.core.TriggerRegistry;

/* renamed from: X.0yZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C24770yZ extends C0KV {
    public static final int A00 = TriggerRegistry.A00.A02("multi_process");

    @Override // p000X.C0KV
    public boolean A05(Object obj, Object obj2, long j, long j2) {
        if (j != j2) {
            return false;
        }
        if (obj == obj2) {
            return true;
        }
        if (obj == null || obj2 == null) {
            return false;
        }
        return obj.equals(obj2);
    }

    @Override // p000X.C0KV
    public boolean A04() {
        return false;
    }
}
