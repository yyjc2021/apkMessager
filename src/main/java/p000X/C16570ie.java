package p000X;

import java.util.List;

/* renamed from: X.0ie, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C16570ie {
    public String A00;
    public List A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C16570ie) {
                C16570ie c16570ie = (C16570ie) obj;
                if (!C24750yX.areEqual(this.A00, c16570ie.A00) || !C24750yX.areEqual(this.A01, c16570ie.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (this.A00.hashCode() * 31) + this.A01.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("BackupDataEntry(userId=");
        sbA0k.append(this.A00);
        sbA0k.append(", features=");
        return AnonymousClass001.A0a(this.A01, sbA0k);
    }
}
