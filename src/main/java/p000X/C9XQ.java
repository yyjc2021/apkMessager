package p000X;

import com.google.common.base.Optional;
import com.google.common.base.Supplier;
import com.google.common.base.UltralightOptionalBridge;
import java.io.Serializable;

/* renamed from: X.9XQ */
/* loaded from: classes5.dex */
public final class C9XQ extends UltralightOptionalBridge implements Serializable {
    public C0M4 mLazyInjection;

    @Override // com.google.common.base.Optional
    public boolean equals(Object obj) {
        return (obj instanceof C9XQ) && this.mLazyInjection == ((C9XQ) obj).mLazyInjection;
    }

    @Override // com.google.common.base.Optional
    public Object get() {
        C0M4 c0m4 = this.mLazyInjection;
        if (c0m4 == null) {
            throw AnonymousClass001.A0P("This binding is not present so a value cannot be returned.  Please call isPresent() before calling get()");
        }
        Object obj = c0m4.get();
        if (obj != null) {
            return obj;
        }
        throw AnonymousClass001.A0R("The nullable provider returned a null value. If you want to handle null cases yourself, call .orNull() instead of .get() or check isPresent() first, which returns false for a null value.");
    }

    @Override // com.google.common.base.Optional
    public int hashCode() {
        C0M4 c0m4 = this.mLazyInjection;
        if (c0m4 == null) {
            return 0;
        }
        return c0m4.hashCode();
    }

    @Override // com.google.common.base.Optional
    public boolean isPresent() {
        C0M4 c0m4 = this.mLazyInjection;
        return (c0m4 == null || c0m4.get() == null) ? false : true;
    }

    @Override // com.google.common.base.Optional
    /* renamed from: or */
    public Object mo9or(Supplier supplier) {
        C0M4 c0m4 = this.mLazyInjection;
        return c0m4 == null ? supplier.get() : c0m4.get();
    }

    @Override // com.google.common.base.Optional
    public Object orNull() {
        C0M4 c0m4 = this.mLazyInjection;
        if (c0m4 == null) {
            return null;
        }
        return c0m4.get();
    }

    @Override // com.google.common.base.Optional
    public String toString() {
        C0M4 c0m4 = this.mLazyInjection;
        return AbstractC10760Rg.A0Z("OptionalOf: ", c0m4 == null ? "missing binding" : c0m4.toString());
    }

    @Override // com.google.common.base.Optional
    /* renamed from: or */
    public Optional mo8or(Optional optional) {
        throw AnonymousClass001.A0P("Or(Optional) is not supported with Ultralight Optionals");
    }

    @Override // com.google.common.base.Optional
    /* renamed from: or */
    public Object mo10or(Object obj) {
        C0M4 c0m4 = this.mLazyInjection;
        if (c0m4 != null) {
            return c0m4.get();
        }
        return obj;
    }
}
