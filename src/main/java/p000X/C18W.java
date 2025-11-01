package p000X;

import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* renamed from: X.18W, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C18W {
    public final AnonymousClass468 A00;
    public final WeakHashMap A01 = new WeakHashMap(16);

    public C18W(AnonymousClass468 anonymousClass468) {
        this.A00 = anonymousClass468;
    }

    public final Object A00(Object obj) {
        Object obj2;
        WeakHashMap weakHashMap = this.A01;
        Reference reference = (Reference) weakHashMap.get(obj);
        if (reference != null && (obj2 = reference.get()) != null) {
            return obj2;
        }
        Object objBdr = this.A00.Bdr(obj);
        synchronized (this) {
            weakHashMap.put(obj, new WeakReference(objBdr));
        }
        return objBdr;
    }
}
