package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.2Yi */
/* loaded from: classes2.dex */
public final class C53072Yi extends C44W {
    public static final C53072Yi A01 = new C53072Yi("");
    public final String A00;

    public C53072Yi(String str) {
        if (str != null) {
            this.A00 = str;
        } else {
            AnonymousClass066.A00(str);
            throw C0RU.createAndThrow();
        }
    }

    @NeverInline
    public static C53072Yi A00(String str) {
        if (str != null) {
            return new C53072Yi(str);
        }
        AnonymousClass066.A00(str);
        throw C0RU.createAndThrow();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.A00.equals(((C53072Yi) obj).A00);
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        return AbstractC10760Rg.A0i("**REDACTED", "**", hashCode());
    }
}
