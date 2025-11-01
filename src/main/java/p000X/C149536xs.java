package p000X;

import java.io.Serializable;
import kotlin.jvm.functions.Function0;

/* renamed from: X.6xs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C149536xs implements C0K4, Serializable {
    public Object _value = C149546xt.A00;
    public final Function0 initializer;

    public C149536xs(Function0 function0) {
        this.initializer = function0;
    }

    @Override // p000X.C0K4
    public Object getValue() {
        Object obj = this._value;
        if (obj != C149546xt.A00) {
            return obj;
        }
        Object objInvoke = this.initializer.invoke();
        this._value = objInvoke;
        return objInvoke;
    }

    @Override // p000X.C0K4
    public boolean isInitialized() {
        return this._value != C149546xt.A00;
    }

    public String toString() {
        return isInitialized() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
