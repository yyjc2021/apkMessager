package p000X;

import android.util.SparseArray;
import java.lang.ref.WeakReference;

/* renamed from: X.Hd9, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36779Hd9 {
    public final C40366JBj A02;
    public final C40367JBk A03;
    public final SparseArray A01 = AbstractC36435HSq.A0f();
    public final SparseArray A00 = AbstractC36435HSq.A0f();

    public C36779Hd9(C40366JBj c40366JBj, C40367JBk c40367JBk) {
        this.A03 = c40367JBk;
        this.A02 = c40366JBj;
    }

    public static final C36509HWk A00(C36779Hd9 c36779Hd9, C118825ig c118825ig, int i) {
        String strValueOf = String.valueOf(i);
        C36509HWk c36509HWk = C36509HWk.A07;
        WeakReference weakReferenceA1C = AbstractC93734aB.A1C(c118825ig);
        return new C36509HWk(c36509HWk, null, null, strValueOf, ECG.A15(new C36782HdC(new C36780HdA(c36779Hd9, i), new C36781HdB(C273418w.A0B(((AbstractC36523HXa) c118825ig.A02).A07)), weakReferenceA1C)));
    }
}
