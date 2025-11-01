package p000X;

import java.util.Locale;

/* renamed from: X.Skq, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C57303Skq {
    public Locale A00;

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof C57303Skq)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return C24750yX.areEqual(this.A00.toLanguageTag(), ((C57303Skq) obj).A00.toLanguageTag());
    }

    public int hashCode() {
        return this.A00.toLanguageTag().hashCode();
    }

    public String toString() {
        return this.A00.toLanguageTag();
    }
}
