package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.CYq, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C26209CYq {
    public MigColorScheme A00;

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C26209CYq) && C24750yX.areEqual(this.A00, ((C26209CYq) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MdsHostThemeConfig(colorScheme=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
