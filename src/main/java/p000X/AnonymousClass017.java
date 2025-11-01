package p000X;

import java.io.Serializable;
import kotlin.jvm.functions.Function0;

/* renamed from: X.017, reason: invalid class name */
/* loaded from: classes.dex */
public final class AnonymousClass017 implements C0K4, Serializable {
    public Object _value;
    public Function0 initializer;

    @Override // p000X.C0K4
    public Object getValue() {
        Object obj = this._value;
        if (obj != AnonymousClass018.A00) {
            return obj;
        }
        Function0 function0 = this.initializer;
        if (function0 == null) {
            C24750yX.A08();
            throw C0RU.createAndThrow();
        }
        Object objInvoke = function0.invoke();
        this._value = objInvoke;
        this.initializer = null;
        return objInvoke;
    }

    @Override // p000X.C0K4
    public boolean isInitialized() {
        return this._value != AnonymousClass018.A00;
    }

    private final Object writeReplace() {
        return new C0DF(getValue());
    }

    public String toString() {
        return isInitialized() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
