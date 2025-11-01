package p000X;

import com.facebook.xapp.messaging.profiledirectory.model.ProfileDirectorySummary;

/* renamed from: X.70o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1509570o implements InterfaceC21900AcK {
    public final ProfileDirectorySummary A00;
    public final boolean A01;

    public C1509570o(ProfileDirectorySummary profileDirectorySummary, boolean z) {
        this.A01 = z;
        this.A00 = profileDirectorySummary;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C1509570o) {
                C1509570o c1509570o = (C1509570o) obj;
                if (this.A01 != c1509570o.A01 || !C24750yX.areEqual(this.A00, c1509570o.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A00, C2N6.A05(this.A01));
    }
}
