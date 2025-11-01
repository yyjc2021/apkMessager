package p000X;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* renamed from: X.MEf, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46533MEf extends MNJ {
    public final MMG A00;

    public /* synthetic */ C46533MEf(MMG mmg, DefaultConstructorMarker defaultConstructorMarker, int i) {
        this.A00 = new MMG("NotAllowedError", null, false);
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C46533MEf) && C24750yX.areEqual(this.A00, ((C46533MEf) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Error(exception=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }

    public C46533MEf() {
        this(null, 0 == true ? 1 : 0, 1);
    }
}
