package p000X;

import android.os.Binder;
import android.os.Parcelable;
import android.util.Size;
import android.util.SizeF;
import android.util.SparseArray;
import java.io.Serializable;

/* loaded from: classes11.dex */
public abstract class TIt {
    public static final Class[] A00 = {Serializable.class, Parcelable.class, String.class, SparseArray.class, Binder.class, Size.class, SizeF.class};

    public static final boolean A00(Object obj) {
        if (obj instanceof InterfaceC60166UBw) {
            InterfaceC60166UBw interfaceC60166UBw = (InterfaceC60166UBw) obj;
            U7U u7uB6W = interfaceC60166UBw.B6W();
            C58614TZn c58614TZn = C58614TZn.A00;
            C24750yX.A0K(c58614TZn, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutationPolicy<T of androidx.compose.runtime.SnapshotStateKt__SnapshotMutationPolicyKt.neverEqualPolicy>");
            if (u7uB6W != c58614TZn) {
                U7U u7uB6W2 = interfaceC60166UBw.B6W();
                C58616TZp c58616TZp = C58616TZp.A00;
                C24750yX.A0K(c58616TZp, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutationPolicy<T of androidx.compose.runtime.SnapshotStateKt__SnapshotMutationPolicyKt.structuralEqualityPolicy>");
                if (u7uB6W2 != c58616TZp) {
                    U7U u7uB6W3 = interfaceC60166UBw.B6W();
                    C58615TZo c58615TZo = C58615TZo.A00;
                    C24750yX.A0K(c58615TZo, AnonymousClass000.A00(30));
                    if (u7uB6W3 != c58615TZo) {
                        return false;
                    }
                }
            }
            Object value = interfaceC60166UBw.getValue();
            if (value != null) {
                return A00(value);
            }
        } else {
            if ((obj instanceof C0RO) && (obj instanceof Serializable)) {
                return false;
            }
            Class[] clsArr = A00;
            int i = 0;
            while (!clsArr[i].isInstance(obj)) {
                i++;
                if (i >= 7) {
                    return false;
                }
            }
        }
        return true;
    }
}
