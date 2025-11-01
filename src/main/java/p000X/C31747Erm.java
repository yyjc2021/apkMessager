package p000X;

import java.util.Date;

/* renamed from: X.Erm */
/* loaded from: classes7.dex */
public final class C31747Erm extends C0JW {
    public final Date A00;
    public final boolean A01;

    public C31747Erm(Date date, boolean z) {
        this.A01 = z;
        this.A00 = date;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C31747Erm) {
                C31747Erm c31747Erm = (C31747Erm) obj;
                if (this.A01 != c31747Erm.A01 || !C24750yX.areEqual(this.A00, c31747Erm.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A06(this.A01) + AnonymousClass001.A00(this.A00);
    }
}
