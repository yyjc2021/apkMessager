package p000X;

import java.io.Serializable;
import kotlin.jvm.functions.Function0;

/* renamed from: X.03b */
/* loaded from: classes.dex */
public final class C03b implements C0K4, Serializable {
    public Function0 initializer;
    public volatile Object _value = AnonymousClass018.A00;
    public final Object lock = this;

    @Override // p000X.C0K4
    public Object getValue() {
        Object objInvoke;
        Object obj = this._value;
        AnonymousClass018 anonymousClass018 = AnonymousClass018.A00;
        if (obj != anonymousClass018) {
            return obj;
        }
        synchronized (this.lock) {
            objInvoke = this._value;
            if (objInvoke == anonymousClass018) {
                Function0 function0 = this.initializer;
                if (function0 == null) {
                    C24750yX.A08();
                    throw C0RU.createAndThrow();
                }
                objInvoke = function0.invoke();
                this._value = objInvoke;
                this.initializer = null;
            }
        }
        return objInvoke;
    }

    @Override // p000X.C0K4
    public boolean isInitialized() {
        return this._value != AnonymousClass018.A00;
    }

    public C03b(Function0 function0) {
        this.initializer = function0;
    }

    private final Object writeReplace() {
        return new C0DF(getValue());
    }

    public String toString() {
        return isInitialized() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
