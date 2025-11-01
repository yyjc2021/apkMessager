package p000X;

import com.google.common.base.Function;

/* renamed from: X.0CW, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0CW {
    public static final C0CX A01 = new C0CX();
    public static final C0CW A02 = new C0CW(null);
    public final Object A00;

    public final C0CW A00(Function function) {
        Object obj = this.A00;
        if (obj != null) {
            return A01.A00(function.apply(obj));
        }
        C0CW c0cw = A02;
        C24750yX.A0K(c0cw, "null cannot be cast to non-null type com.facebook.common.util.Optional<U of com.facebook.common.util.Optional.map>");
        return c0cw;
    }

    public String toString() {
        Object obj = this.A00;
        if (obj == null) {
            return "Optional.empty()";
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Optional.of(");
        return AnonymousClass001.A0a(obj, sbA0k);
    }

    public C0CW(Object obj) {
        this.A00 = obj;
    }
}
