package p000X;

import java.util.Set;

/* renamed from: X.CYp, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C26208CYp {
    public Set A00;

    public boolean equals(Object obj) {
        return (obj instanceof C26208CYp) && C24750yX.areEqual(this.A00, ((C26208CYp) obj).A00);
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        Set set = this.A00;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("StoredProcedureChangeSetNotificationOf(storedProcedureNames=");
        return AnonymousClass001.A0a(set, sbA0k);
    }
}
