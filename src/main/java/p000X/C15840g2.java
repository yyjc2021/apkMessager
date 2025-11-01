package p000X;

import java.util.List;

/* renamed from: X.0g2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C15840g2 {
    public List A00;

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C15840g2) && C24750yX.areEqual(this.A00, ((C15840g2) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("BackupDataModel(entries=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
