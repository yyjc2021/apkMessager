package p000X;

/* renamed from: X.2aT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C53792aT extends C44W {
    public final CharSequence A00;

    public C53792aT(CharSequence charSequence) {
        if (charSequence != null) {
            this.A00 = charSequence;
        } else {
            AnonymousClass066.A00(charSequence);
            throw C0RU.createAndThrow();
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.A00.equals(((C53792aT) obj).A00);
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        return AbstractC10760Rg.A0i("**REDACTED", "**", hashCode());
    }
}
