package p000X;

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.functions.Function0;

/* renamed from: X.03U, reason: invalid class name */
/* loaded from: classes.dex */
public final class C03U implements C0K4, Serializable {
    public static final AtomicReferenceFieldUpdater A00 = AtomicReferenceFieldUpdater.newUpdater(C03U.class, Object.class, "_value");
    public volatile Object _value;

    /* renamed from: final, reason: not valid java name */
    public final Object f3873final;
    public volatile Function0 initializer;

    @Override // p000X.C0K4
    public Object getValue() {
        Object objInvoke = this._value;
        AnonymousClass018 anonymousClass018 = AnonymousClass018.A00;
        if (objInvoke == anonymousClass018) {
            Function0 function0 = this.initializer;
            if (function0 != null) {
                objInvoke = function0.invoke();
                if (AnonymousClass068.A00(this, anonymousClass018, objInvoke, A00)) {
                    this.initializer = null;
                }
            }
            return this._value;
        }
        return objInvoke;
    }

    @Override // p000X.C0K4
    public boolean isInitialized() {
        return this._value != AnonymousClass018.A00;
    }

    public C03U(Function0 function0) {
        this.initializer = function0;
        AnonymousClass018 anonymousClass018 = AnonymousClass018.A00;
        this._value = anonymousClass018;
        this.f3873final = anonymousClass018;
    }

    private final Object writeReplace() {
        return new C0DF(getValue());
    }

    public String toString() {
        return isInitialized() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
