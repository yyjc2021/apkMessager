package p000X;

import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public abstract class MZ7 {
    public Object A00(Function1 function1, Function1 function12) {
        return this instanceof LZ2 ? function12.invoke(((LZ2) this).A00) : function1.invoke(((LZ1) this).A00);
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof MZ7) || !C24750yX.A0T(obj, this)) {
            return false;
        }
        MZ7 mz7 = (MZ7) obj;
        return C24750yX.areEqual(mz7 instanceof LZ2 ? ((LZ2) mz7).A00 : ((LZ1) mz7).A00, this instanceof LZ2 ? ((LZ2) this).A00 : ((LZ1) this).A00);
    }

    public int hashCode() {
        return C18N.A07(this instanceof LZ2 ? ((LZ2) this).A00 : ((LZ1) this).A00, getClass().hashCode());
    }
}
