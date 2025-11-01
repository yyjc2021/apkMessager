package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;
import java.io.Serializable;
import java.util.function.Supplier;

/* renamed from: X.RJu, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54713RJu implements Serializable, Supplier {
    public static final long serialVersionUID = 86241875189L;
    public Object value;

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (getClass() == obj.getClass()) {
            return AbstractC57752iI.A00(this.value, ((C54713RJu) obj).value);
        }
        return false;
    }

    @Override // java.util.function.Supplier
    public /* synthetic */ Object get() {
        return this.value;
    }

    public int hashCode() {
        Object obj = this.value;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public String toString() {
        Object obj = this.value;
        return obj != null ? obj.toString() : StrictModeDI.empty;
    }
}
